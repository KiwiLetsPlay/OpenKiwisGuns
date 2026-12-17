package de.Kiwis.Guns.Nations.Austria.Inventory;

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
    public static Inventory inv_Austria() {
        Inventory inv = Bukkit.createInventory(null, 9*3, ChatColor.RED + "Au" + ChatColor.WHITE + "str" + ChatColor.RED + "ia");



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

        //Glock17
        ItemStack Glock = new ItemStack(Material.BROWN_DYE);
        Glock.addUnsafeEnchantment(Enchantment.LURE, 1);
        ItemMeta Glock_meta = Glock.getItemMeta();
        Glock_meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        Glock_meta.setCustomModelData(6);
        Glock_meta.setDisplayName(ChatColor.GOLD + "(Glock-17)");
        List<String> Glock_lore = new ArrayList<String>();
        Glock_lore.add(ChatColor.WHITE + "-------------------");
        Glock_lore.add(ChatColor.LIGHT_PURPLE + "Click to Get");
        Glock_lore.add(ChatColor.GRAY + "BulletType: 9x19mm");
        Glock_lore.add(ChatColor.GRAY + "Weight: 0.625 kg(1.377lb)");
        Glock_lore.add(ChatColor.GRAY + "GunType: HandGun");
        Glock_lore.add(ChatColor.GRAY + "Country: Austria");
        Glock_lore.add(ChatColor.WHITE + "-------------------");
        Glock_meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        Glock_meta.setLore(Glock_lore);
        Glock_lore.clear();
        Glock.setItemMeta(Glock_meta);



        //Glock17 Bullet
        ItemStack Bullet_glock = new ItemStack(Material.BROWN_DYE);
        Bullet_glock.addUnsafeEnchantment(Enchantment.LURE, 1);
        ItemMeta Bullet_glock_Meta = Bullet_glock.getItemMeta();
        Bullet_glock_Meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        Bullet_glock_Meta.setCustomModelData(12);
        Bullet_glock_Meta.setDisplayName(ChatColor.GRAY + "(9x19mm round)");
        Bullet_glock_Meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        Bullet_glock.setItemMeta(Bullet_glock_Meta);


        //Return
        ItemStack Return = new ItemStack(Material.WHITE_BANNER);
        ItemMeta Return_Meta = Return.getItemMeta();
        Return_Meta.setCustomModelData(15);
        Return_Meta.setDisplayName(ChatColor.GRAY + "Return");
        Return.setItemMeta(Return_Meta);


        for (int i = 0; i < 27; i++) {
            switch (i) {
                case 0:
                    inv.setItem(i,Return);
                    break;
                case 4:
                    inv.setItem(i,Glock);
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
                    inv.setItem(i,empty1);
                    break;
                case 18:
                    inv.setItem(i,Return);
                    break;
                case 22:
                    inv.setItem(i, Bullet_glock);
                    break;
                default:
                    inv.setItem(i, empty);
                    break;
            }
        }
        return inv;
    }
}
