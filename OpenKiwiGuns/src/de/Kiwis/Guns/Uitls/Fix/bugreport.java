package de.Kiwis.Guns.Uitls.Fix;

import de.Kiwis.Main.main;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class bugreport implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender s, Command cmd, String string, String[] strings) {
        if ( s instanceof Player) {
            if (s.isOp()) {
                s.sendMessage(main.prefix + "Support needs the information so that it can help you explicitly");
                s.sendMessage("Minecraft-Version: " + Bukkit.getVersion());
                s.sendMessage("Plugin-Version: " + Bukkit.getPluginManager().getPlugin("KiwisGuns").getDescription().getVersion());
                s.sendMessage("Java-Version: " + Bukkit.getPluginManager().getPlugin("KiwisGuns").getDescription().getAPIVersion());
                s.sendMessage("other Plugins" + Bukkit.getServer().getPluginManager().getPlugins());
            }
        }
        return false;
    }
}
