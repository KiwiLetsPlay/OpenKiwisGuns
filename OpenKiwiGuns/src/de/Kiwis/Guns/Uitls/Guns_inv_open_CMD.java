package de.Kiwis.Guns.Uitls;

import de.Kiwis.Guns.Config.Settings.SettingsManager;
import de.Kiwis.Guns.Inventorys.MainMenu_Inv;
import de.Kiwis.Main.main;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class Guns_inv_open_CMD implements CommandExecutor {

	@Override
	public boolean onCommand(CommandSender s, Command cmd, String arg2, String[] args) {
		if (s instanceof Player) {
			Player p = (Player) s;
			if (SettingsManager.getbo("Setting.General.Permissions")) {
				if (!p.hasPermission("Permission.General.GUI")) {
					p.sendMessage(main.perm);

					return false;
				} else {

				}
			}
		        p.openInventory(MainMenu_Inv.inv(p));

		}
		return true;
	}
}
