package de.Kiwis.Guns.Nations.Poland.Guns.CMD;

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
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.List;

public class Vis100_CMD implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender s, Command cmd, String string, String[] strings) {
        if (s instanceof Player) {
            Player p = (Player) s;

            if (SettingsManager.getbo("Setting.General.Permissions")) {
                if (!p.hasPermission(PermissionsManager.get("Permission.Vis100.Vis_Gun"))) {
                    p.sendMessage(main.perm);
                    return false;
                }
            }

            ItemStack vis = ItemStackManager.Vis100();

            p.getInventory().addItem(vis);

        }


        return true;
    }
}

