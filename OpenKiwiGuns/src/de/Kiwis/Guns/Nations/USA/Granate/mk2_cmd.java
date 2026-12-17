package de.Kiwis.Guns.Nations.USA.Granate;

import de.Kiwis.Guns.Config.Permissions.PermissionsManager;
import de.Kiwis.Guns.Config.Settings.SettingsManager;
import de.Kiwis.Main.main;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class mk2_cmd implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command command, String s, String[] strings) {
        Player p = (Player) sender;

        if (SettingsManager.getbo("Setting.General.Permissions")) {
            if (!p.hasPermission(PermissionsManager.get("Permission.MK2.MK_Grande"))) {
                p.sendMessage(main.perm);
                return false;

            } else {

            }
        }



            ItemStack mk2 = new ItemStack(Material.BROWN_DYE);
            ItemMeta mk2_meta = mk2.getItemMeta();
            mk2_meta.setCustomModelData(17);
            mk2_meta.setDisplayName(ChatColor.GOLD + "MK2");
            mk2.setItemMeta(mk2_meta);

            p.getInventory().addItem(mk2);





        return true;
    }
}
