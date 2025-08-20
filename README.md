# ResourceMonitor

**ResourceMonitor** is a Minecraft server plugin currently in development. It is designed to provide server administrators with real-time monitoring of critical server resources, such as CPU usage, RAM usage, TPS, loaded entities, loaded chunks, and plugin resource usage. The plugin features an interactive GUI that updates dynamically, giving a clear and immediate overview of server performance.

---

## ⚠️ Disclaimer

**ResourceMonitor** is still in development. Use it at your own risk. By using this plugin, you acknowledge and agree to the following:

1. **No Liability**: The developer, ChriDev, is not responsible for any damages, crashes, data loss, or server issues that may occur from the use of this plugin.
2. **Experimental Features**: Features may change, break, or be removed at any time. This plugin is not guaranteed to be stable or fully compatible with all server environments.
3. **Server Performance**: While designed to monitor performance efficiently, the plugin may still introduce minor server lag depending on your server’s specifications and installed plugins.
4. **No Support Guarantee**: Because this is a personal project in development, there is no guarantee of official support. Questions and feature requests may be addressed, but response times are not guaranteed.
5. **Updates**: Frequent updates may occur as new features are developed or bugs are fixed. Make sure to back up your server before updating the plugin.

---

## ⚙️ Features (Planned)

- Real-time monitoring of server CPU, RAM, TPS, entities, and chunks.
- GUI displaying the top plugins consuming the most RAM/CPU.
- Configurable GUI update frequency.
- Customizable messages and formatting in English.
- Permission-based commands for managing the plugin (`/resourcemonitor gui` and `/resourcemonitor reload`).
- Fully configurable via `config.yml`.

---

## 📌 Installation

1. Place the compiled `ResourceMonitor.jar` file into your server’s `plugins` folder.
2. Start your server to generate the default `config.yml` and GUI files.
3. Customize the `config.yml` as needed.
4. Use `/resourcemonitor gui` to open the monitoring GUI.
5. Use `/resourcemonitor reload` to reload the configuration without restarting the server.

---

## ⚡ Notes

- This plugin requires **PaperMC 1.21.1** or later.
- Requires **Java 21** to run correctly.
- All commands are prefixed under `/resourcemonitor`.
- Permissions are prefixed under `chridev.resourcemonitor.*`.

---

## 💡 Contribution

This is a personal project by ChriDev. Contributions are welcome, but please be aware that features and code structure may change rapidly due to ongoing development. Pull requests and suggestions are appreciated, but there is no guarantee they will be merged.

---

## 🔒 Disclaimer Reminder

By using this plugin, you explicitly agree that **ChriDev** is not responsible for any issues, damages, or losses caused by the plugin. Use responsibly and always back up your server before installing or updating any plugin.

---

*Thank you for checking out ResourceMonitor! Feedback and ideas are welcome as this project continues to evolve.*
