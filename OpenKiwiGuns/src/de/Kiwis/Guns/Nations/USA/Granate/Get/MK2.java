package de.Kiwis.Guns.Nations.USA.Granate.Get;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class MK2 {
    public ItemStack GetMK2() {
        ItemStack mk2 = new ItemStack(Material.YELLOW_DYE);
        ItemMeta mk2_meta = mk2.getItemMeta();
        mk2_meta.setDisplayName(ChatColor.GOLD + "MK2");
        mk2.setItemMeta(mk2_meta);
        return mk2;
    }
}
