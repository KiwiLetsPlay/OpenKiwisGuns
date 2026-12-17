package de.Kiwis.Guns.Nations.UnitedKingdom.Grenade;

import de.Kiwis.Guns.Config.Permissions.PermissionsManager;
import de.Kiwis.Guns.Config.Settings.SettingsManager;
import de.Kiwis.Main.main;
import de.Kiwis.Survival.ItemStack.ItemStackManager;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class L83A1_CMD implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender s, Command cmd, String string, String[] strings) {
        Player p = (Player) s;

        if (SettingsManager.getbo("Setting.General.Permissions")) {
            if (!p.hasPermission(PermissionsManager.get("Permission.L83A1.Smoke"))) {
                p.sendMessage(main.perm);
                return false;

            } else {

            }
        }


        ItemStack mk2 = ItemStackManager.Smoke();

        p.getInventory().addItem(mk2);


        return false;
    }
}

