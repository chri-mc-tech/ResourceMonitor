package com.chridev.resourceMonitor;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;

import java.lang.management.ManagementFactory;
import java.lang.management.OperatingSystemMXBean;
import java.util.ArrayList;
import java.util.List;

public final class ResourceMonitor extends JavaPlugin {

    @Override
    public void onEnable() {
        saveDefaultConfig();
        getLogger().info("ResourceMonitor enabled!");
    }

    @Override
    public void onDisable() {
        getLogger().info("ResourceMonitor disabled!");
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) return true;

        if (!player.hasPermission("chridev.resourcemonitor.use")) {
            player.sendMessage(getConfig().getString("messages.no-permission"));
            return true;
        }

        if (args.length == 0 || args[0].equalsIgnoreCase("gui")) {
            openMonitorGUI(player);
            player.sendMessage(getConfig().getString("messages.gui-opened"));
            return true;
        }

        if (args[0].equalsIgnoreCase("reload")) {
            if (!player.hasPermission("chridev.resourcemonitor.reload")) {
                player.sendMessage(getConfig().getString("messages.no-permission"));
                return true;
            }
            reloadConfig();
            player.sendMessage("§aResourceMonitor configuration reloaded!");
            return true;
        }

        // fallback: unknown subcommand
        player.sendMessage("§cUnknown subcommand. Use /resourcemonitor [gui|reload]");
        return true;
    }

    private void openMonitorGUI(Player player) {
        String title = getConfig().getString("gui-title", "Server Resource Monitor");
        int size = getConfig().getInt("gui-size", 27);
        Inventory inv = Bukkit.createInventory(null, size, title);

        new BukkitRunnable() {
            @Override
            public void run() {
                if (!player.isOnline()) {
                    cancel();
                    return;
                }

                inv.clear();

                // RAM
                if (getConfig().getBoolean("show.ram", true)) {
                    long max = Runtime.getRuntime().maxMemory() / 1024 / 1024;
                    long total = Runtime.getRuntime().totalMemory() / 1024 / 1024;
                    long free = Runtime.getRuntime().freeMemory() / 1024 / 1024;
                    String lore = "Used: " + (total - free) + "MB / Max: " + max + "MB";
                    addItemToInv(inv, getConfig().getString("items.ram", "GREEN_WOOL"), getConfig().getString("colors.ram", "§a") + "RAM", lore);
                }

                // CPU
                if (getConfig().getBoolean("show.cpu", true)) {
                    OperatingSystemMXBean osBean = ManagementFactory.getOperatingSystemMXBean();
                    double cpuLoad = 0;
                    try {
                        cpuLoad = (double) osBean.getClass().getMethod("getSystemCpuLoad").invoke(osBean);
                    } catch (Exception ignored) {}
                    String lore = "CPU Usage: " + Math.round(cpuLoad * 100) + "%";
                    addItemToInv(inv, getConfig().getString("items.cpu", "RED_WOOL"), getConfig().getString("colors.cpu", "§c") + "CPU", lore);
                }

                // Players online
                if (getConfig().getBoolean("show.online-players", true)) {
                    int online = Bukkit.getOnlinePlayers().size();
                    addItemToInv(inv, getConfig().getString("items.online-players", "YELLOW_WOOL"),
                            getConfig().getString("colors.online-players", "§e") + "Online Players", "Players online: " + online);
                }

                // Loaded chunks
                if (getConfig().getBoolean("show.loaded-chunks", true)) {
                    int loadedChunks = Bukkit.getWorlds().stream().mapToInt(w -> w.getLoadedChunks().length).sum();
                    addItemToInv(inv, getConfig().getString("items.loaded-chunks", "PURPLE_WOOL"),
                            getConfig().getString("colors.loaded-chunks", "§d") + "Loaded Chunks", "Chunks loaded: " + loadedChunks);
                }

                // Plugins
                if (getConfig().getBoolean("show.plugins-memory", true)) {
                    StringBuilder loreBuilder = new StringBuilder();
                    for (var p : Bukkit.getPluginManager().getPlugins()) {
                        loreBuilder.append(p.getName()).append("\n");
                    }
                    addItemToInv(inv, getConfig().getString("items.plugins-memory", "ORANGE_WOOL"),
                            getConfig().getString("colors.plugins-memory", "§6") + "Plugins", loreBuilder.toString());
                }

                player.openInventory(inv);

            }
        }.runTaskTimer(this, 0L, getConfig().getInt("update-interval-ticks", 20));
    }

    private void addItemToInv(Inventory inv, String materialName, String displayName, String loreText) {
        Material mat = Material.getMaterial(materialName.toUpperCase());
        if (mat == null) mat = Material.PAPER;
        ItemStack item = new ItemStack(mat);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.setDisplayName(displayName);
            List<String> lore = new ArrayList<>();
            lore.add(loreText);
            meta.setLore(lore);
            item.setItemMeta(meta);
        }
        inv.addItem(item);
    }
}
