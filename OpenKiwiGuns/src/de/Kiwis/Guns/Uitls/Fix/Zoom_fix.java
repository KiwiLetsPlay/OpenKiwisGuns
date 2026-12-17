package de.Kiwis.Guns.Uitls.Fix;

import de.Kiwis.Guns.Config.Settings.SettingsManager;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import de.Kiwis.Main.main;

public class Zoom_fix implements CommandExecutor {

	@Override
	public boolean onCommand(CommandSender s, Command cmd, String arg2, String[] arg3) {
		Player p = (Player) s;
		if (SettingsManager.getbo("Setting.General.Permissions")) {
			if (!p.isOp()) {
				p.sendMessage(main.perm);
				return false;
			}
		}
			p.setWalkSpeed(0.2F);
			p.getInventory().setHelmet(null);
			p.sendMessage(main.prefix + "You fix the Zoom.\n" + "Please Contact the support");

		return true;
	}

}
