package de.Kiwis.Guns.Uitls.CMD;

import de.Kiwis.Guns.Config.Settings.SettingsManager;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class Textures implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender s, Command cmd, String string, String[] strings) {
        if (s instanceof Player) {
            Player p = (Player) s;
            p.setResourcePack(SettingsManager.get("Setting.General.ResourcePack"));

        }
        return false;
    }
}
