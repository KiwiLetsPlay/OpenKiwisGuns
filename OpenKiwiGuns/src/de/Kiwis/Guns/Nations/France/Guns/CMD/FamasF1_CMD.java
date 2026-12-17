package de.Kiwis.Guns.Nations.France.Guns.CMD;

import de.Kiwis.Guns.Config.Permissions.PermissionsManager;
import de.Kiwis.Guns.Config.Settings.SettingsManager;
import de.Kiwis.Main.main;
import de.Kiwis.Survival.ItemStack.ItemStackManager;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.ChatColor;

import java.util.ArrayList;
import java.util.List;

public class FamasF1_CMD implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender s, Command cmd, String arg2, String[] strings) {
        if (s instanceof Player) {
            Player p = (Player) s;

            if (SettingsManager.getbo("Setting.General.Permissions")) {
                if (!p.hasPermission(PermissionsManager.get("Permission.FamasF1.Famas_Gun"))) {
                    p.sendMessage(main.perm);
                    return false;
                }
            }

            ItemStack Famas = ItemStackManager.Famas();


            p.getInventory().addItem(Famas);
        }
        return false;
    }
}
