package de.Kiwis.Guns.Nations.Russia.Guns.CMD.Bullet;

import de.Kiwis.Guns.Config.Permissions.PermissionsManager;
import de.Kiwis.Guns.Config.Settings.SettingsManager;
import de.Kiwis.Main.main;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class RG6_Bullet_CMD implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender s, Command cmd, String arg2, String[] args) {
        if (s instanceof Player) {
            Player p = (Player) s;
            if (SettingsManager.getbo("Setting.General.Permissions")) {
                if (!p.hasPermission(PermissionsManager.get("Permission.RG6.RG_Bullet"))) {
                    p.sendMessage(main.perm);
                    return false;
                }
            }
            ItemStack Bullet = new ItemStack(Material.BROWN_DYE);
            //Bullet.addUnsafeEnchantment(Enchantment.DAMAGE_ALL, 1);
            ItemMeta Bullet_Meta = Bullet.getItemMeta();
            Bullet_Meta.setCustomModelData(14);
            Bullet_Meta.setDisplayName(ChatColor.GRAY + "40 mm");
            Bullet_Meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
            Bullet.setItemMeta(Bullet_Meta);


            Bullet.setAmount(6);
            p.getInventory().addItem(Bullet);

        }


        return true;
    }

}
