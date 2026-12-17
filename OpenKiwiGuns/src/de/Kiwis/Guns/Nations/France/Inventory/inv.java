package de.Kiwis.Guns.Nations.France.Inventory;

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
    public static Inventory inv_France() {
        Inventory inv = Bukkit.createInventory(null, 9 * 3, ChatColor.BLUE + "Fr" + ChatColor.WHITE + "an" + ChatColor.RED + "ce");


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

        //FamasF1
        ItemStack Famas = new ItemStack(Material.BROWN_DYE);
        Famas.addUnsafeEnchantment(Enchantment.LURE, 1);
        ItemMeta Famas_meta = Famas.getItemMeta();
        Famas_meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        Famas_meta.setCustomModelData(5);
        Famas_meta.setDisplayName(ChatColor.GOLD + "(Famas F1)");
        List<String> lore = new ArrayList<>();
        lore.add(ChatColor.WHITE + "-------------------");
        lore.add(ChatColor.LIGHT_PURPLE + "Click to Get");
        lore.add(ChatColor.GRAY + "BulletType: 5,56 x 45");
        lore.add(ChatColor.GRAY + "Weight: 3.61 kg (7.96 lb)");
        lore.add(ChatColor.GRAY + "GunType: Assault rifle");
        lore.add(ChatColor.GRAY + "Country: France");
        lore.add(ChatColor.WHITE + "-------------------");
        Famas_meta.setLore(lore);
        lore.clear();
        Famas_meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        Famas.setItemMeta(Famas_meta);

        //Famasf1Bullet
        ItemStack Bullet = new ItemStack(Material.BROWN_DYE);
        Bullet.addUnsafeEnchantment(Enchantment.LURE, 1);
        ItemMeta Bullet_Meta = Bullet.getItemMeta();
        Bullet_Meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        Bullet_Meta.setCustomModelData(11);
        Bullet_Meta.setDisplayName(ChatColor.GRAY + "(5,56 x 45mm round)");
        Bullet_Meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        Bullet.setItemMeta(Bullet_Meta);


        for (int i = 0; i < 27; i++) {
            switch (i) {
                case 0:
                    inv.setItem(i, Return);
                    break;
                case 4:
                    inv.setItem(i, Famas);
                    break;
                case 9:
                    inv.setItem(i, Return);
                    break;
                case 10:
                    inv.setItem(i, empty1);
                    break;
                case 11:
                    inv.setItem(i, empty1);
                    break;
                case 12:
                    inv.setItem(i, empty1);
                    break;
                case 13:
                    inv.setItem(i, empty1);
                    break;
                case 14:
                    inv.setItem(i, empty1);
                    break;
                case 15:
                    inv.setItem(i, empty1);
                    break;
                case 16:
                    inv.setItem(i, empty1);
                    break;
                case 17:
                    inv.setItem(i, empty1);
                    break;
                case 18:
                    inv.setItem(i, Return);
                    break;
                case 22:
                    inv.setItem(i, Bullet);
                    break;
                default:
                    inv.setItem(i, empty);
                    break;
            }
        }
        return inv;
    }
}
