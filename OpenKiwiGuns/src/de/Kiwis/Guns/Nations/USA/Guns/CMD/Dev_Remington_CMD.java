package de.Kiwis.Guns.Nations.USA.Guns.CMD;

import java.util.ArrayList;
import java.util.List;

import de.Kiwis.Guns.Config.Settings.SettingsManager;
import de.Kiwis.Main.main;
import de.Kiwis.Survival.ItemStack.ItemStackManager;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import de.Kiwis.Guns.Config.Permissions.PermissionsManager;

public class Dev_Remington_CMD implements CommandExecutor {
	@Override
	public boolean onCommand(CommandSender s, Command cmd, String arg2, String[] args) {
		if (s instanceof Player) {
			Player p = (Player) s;

			if (SettingsManager.getbo("Setting.General.Permissions")) {
				if (!p.hasPermission(PermissionsManager.get("Permission.Remington870.Remington_Gun"))) {
					p.sendMessage(main.perm);
					return false;
				}
			}
				
				 ItemStack AK = ItemStackManager.Remington();
				 
			     p.getInventory().addItem(AK);

			}


		return true;
	}
}
