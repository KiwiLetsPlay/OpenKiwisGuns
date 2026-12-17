package de.Kiwis.Guns.Nations.USA.Inventory;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.List;

public class inv {
    public static Inventory inv_USA() {
        Inventory inv = Bukkit.createInventory(null, 9 * 3, ChatColor.WHITE + "U" + ChatColor.BLUE + "S" + ChatColor.RED + "A");


        //Locked
        ItemStack empty = new ItemStack(Material.RED_STAINED_GLASS_PANE);
        ItemMeta empty_meta = empty.getItemMeta();
        empty_meta.setDisplayName(ChatColor.RED + "Locked");
        empty.setItemMeta(empty_meta);

        //Empty
        ItemStack empty1 = new ItemStack(Material.BLACK_STAINED_GLASS_PANE);
        ItemMeta empty1_meta = empty1.getItemMeta();
        empty1_meta.setDisplayName(" ");
        empty1.setItemMeta(empty1_meta);

        //Return
        ItemStack Return = new ItemStack(Material.WHITE_BANNER);
        ItemMeta Return_Meta = Return.getItemMeta();
        Return_Meta.setCustomModelData(15);
        Return_Meta.setDisplayName(ChatColor.GRAY + "Return");
        Return.setItemMeta(Return_Meta);

        //Remington870
        ItemStack remington = new ItemStack(Material.BROWN_DYE, 1);
        remington.addUnsafeEnchantment(Enchantment.LURE, 1);
        ItemMeta remington_Meta = remington.getItemMeta();
        remington_Meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        remington_Meta.setCustomModelData(2);
        remington_Meta.setDisplayName(ChatColor.GOLD + "(Remington 870)");
        List<String> lore0 = new ArrayList<String>();
        lore0.add(ChatColor.WHITE + "-------------------");
        lore0.add(ChatColor.LIGHT_PURPLE + "Click to Get");
        lore0.add(ChatColor.GRAY + "BulletType: 12 gauge");
        lore0.add(ChatColor.GRAY + "Weight: 3.6 kg(7.0lb)");
        lore0.add(ChatColor.GRAY + "GunType: Shotgun");
        lore0.add(ChatColor.GRAY + "Country: USA");
        lore0.add(ChatColor.WHITE + "-------------------");
        remington_Meta.setLore(lore0);
        lore0.clear();
        remington_Meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        remington.setItemMeta(remington_Meta);

        //Remington870Bullet
        ItemStack remingtonBullet = new ItemStack(Material.BROWN_DYE);
        remingtonBullet.addUnsafeEnchantment(Enchantment.LURE, 1);
        ItemMeta remingtonBullet_Meta = remingtonBullet.getItemMeta();
        remingtonBullet_Meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        remingtonBullet_Meta.setCustomModelData(15);
        remingtonBullet_Meta.setDisplayName(ChatColor.GRAY + "(12 gauge)");
        remingtonBullet_Meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        remingtonBullet.setItemMeta(remingtonBullet_Meta);

        //MK2
        ItemStack mk2 = new ItemStack(Material.BROWN_DYE);
        ItemMeta mk2_meta = mk2.getItemMeta();
        mk2_meta.setCustomModelData(17);
        mk2_meta.setDisplayName(ChatColor.GOLD + "(MK2)");
        mk2.setItemMeta(mk2_meta);




        for (int i = 0; i < 27; i++) {
            switch (i) {
                case 0:
                    inv.setItem(i,Return);
                    break;
                case 4:
                    inv.setItem(i,remington);
                    break;
                case 7:
                    inv.setItem(i,empty1);
                    break;
                case 9:
                    inv.setItem(i,Return);
                    break;
                case 10:
                    inv.setItem(i,empty1);
                    break;
                case 11:
                    inv.setItem(i,empty1);
                    break;
                case 12:
                    inv.setItem(i,empty1);
                    break;
                case 13:
                    inv.setItem(i,empty1);
                    break;
                case 14:
                    inv.setItem(i,empty1);
                    break;
                case 15:
                    inv.setItem(i,empty1);
                    break;
                case 16:
                    inv.setItem(i,empty1);
                    break;
                case 17:
                    inv.setItem(i,mk2);
                    break;
                case 18:
                    inv.setItem(i,Return);
                    break;
                case 22:
                    inv.setItem(i, remingtonBullet);
                    break;
                case 25:
                    inv.setItem(i,empty1);
                    break;
                default:
                    inv.setItem(i, empty);
                    break;
            }
        }
        return inv;
    }
}