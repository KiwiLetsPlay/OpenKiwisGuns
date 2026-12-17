package de.Kiwis.Guns.Nations.Germany.Guns.CMD;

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

import java.util.ArrayList;
import java.util.List;

public class MP7_CMD implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender s, Command cmd, String arg2, String[] args) {
        if (s instanceof Player) {
            Player p = (Player) s;
            if (SettingsManager.getbo("Setting.General.Permissions")) {
                if (!p.hasPermission(PermissionsManager.get("Permission.MP7.MP_Gun"))) {
                    p.sendMessage(main.perm);
                    return false;
                }
            }

            ItemStack MP7 = ItemStackManager.mp7();

            p.getInventory().addItem(MP7);

        }


        return true;
    }
}


