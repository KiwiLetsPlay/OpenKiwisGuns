package de.Kiwis.Guns.Nations.France.Guns.CMD.Bullets;

import de.Kiwis.Guns.Config.Settings.SettingsManager;
import de.Kiwis.Main.main;
import de.Kiwis.Survival.ItemStack.ItemStackManager;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import de.Kiwis.Guns.Config.Permissions.PermissionsManager;

public class Famasf1_Bullet_cmd implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender s, Command cmd, String arg2, String[] args) {
        if (s instanceof Player) {
            Player p = (Player) s;

            if (SettingsManager.getbo("Setting.General.Permissions")) {
                if (!p.hasPermission(PermissionsManager.get("Permission.FamasF1.Famas_Bullet"))) {
                    p.sendMessage(main.perm);
                    return false;
                }
            }
            ItemStack Bullet = ItemStackManager.FamasAmmo();


            Bullet.setAmount(30);
            p.getInventory().addItem(Bullet);

        }


        return true;
    }

}

