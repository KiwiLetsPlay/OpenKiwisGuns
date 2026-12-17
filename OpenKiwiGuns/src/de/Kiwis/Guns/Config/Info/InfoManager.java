package de.Kiwis.Guns.Config.Info;

import org.bukkit.Bukkit;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.IOException;

public class InfoManager {
    public static YamlConfiguration cfg = YamlConfiguration.loadConfiguration(CreateInfo.InfConfig);

    public static void Info() {
        cfg.options().header("Kiwi's Guns Settings\n"
                        + "Minecraft-Version: " + Bukkit.getVersion() + "\n"
                        + "Plugin-Version: " + Bukkit.getPluginManager().getPlugin("KiwisGuns").getDescription().getVersion() + "\n"
                        + "Author: " + Bukkit.getPluginManager().getPlugin("KiwisGuns").getDescription().getAuthors() + "\n"
                        + "Java-Version: " + Bukkit.getPluginManager().getPlugin("KiwisGuns").getDescription().getAPIVersion() +"\n"
                        + "Description: " + Bukkit.getPluginManager().getPlugin("KiwisGuns").getDescription().getDescription() + "\n"
                        + "Website: " + Bukkit.getPluginManager().getPlugin("KiwisGuns").getDescription().getWebsite() +  "\n"
                        + "Commands: " + Bukkit.getPluginManager().getPlugin("KiwisGuns").getDescription().getCommands() + "\n"
                        + "Libraries: " + Bukkit.getPluginManager().getPlugin("KiwisGuns").getDescription().getLibraries() + "\n"
                        + "Contributors: " + "[Timkru, Minimigamer]" + "\n");
        save(cfg);
    }

    private static void save(YamlConfiguration cfg) {
        try {
            cfg.save(CreateInfo.InfConfig);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
