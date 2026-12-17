package de.Kiwis.Guns.Nations.Poland.Inventory;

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
    public static Inventory inv_Poland() {
        Inventory inv = Bukkit.createInventory(null, 9*3, ChatColor.WHITE + "Pol" + ChatColor.RED + "and");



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

        //Vis100
        ItemStack vis = new ItemStack(Material.BROWN_DYE ,1);
        vis.addUnsafeEnchantment(Enchantment.LURE, 1);
        ItemMeta vis_Meta = vis.getItemMeta();
        vis_Meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        vis_Meta.setCustomModelData(8);
        vis_Meta.setDisplayName(ChatColor.GOLD + "(FB Vis100)");
        List<String> lore0 = new ArrayList<String>();
        lore0.add(ChatColor.WHITE + "-------------------");
        lore0.add(ChatColor.LIGHT_PURPLE + "Click to Get"  );
        lore0.add(ChatColor.GRAY + "BulletType: 9 x 19mm");
        lore0.add(ChatColor.GRAY + "Weight: 0,695 kg(1.53lb)");
        lore0.add(ChatColor.GRAY + "GunType: Semi-automatic pistol");
        lore0.add(ChatColor.GRAY + "Country: Poland");
        lore0.add(ChatColor.WHITE + "-------------------");
        vis_Meta.setLore(lore0);
        lore0.clear();
        vis_Meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        vis.setItemMeta(vis_Meta);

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
                    inv.setItem(i,vis);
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


