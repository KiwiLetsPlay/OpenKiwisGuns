package de.Kiwis.Guns.Nations.Macedonia.Inventory;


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
    public static Inventory inv_Macedonia() {
        Inventory inv = Bukkit.createInventory(null, 9 * 3, ChatColor.YELLOW + "Mac" + ChatColor.RED + "edo" + ChatColor.YELLOW + "nia");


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

        //PMA2
        ItemStack pma = new ItemStack(Material.HEAVY_WEIGHTED_PRESSURE_PLATE);
        ItemMeta pma_meta = pma.getItemMeta();
        pma_meta.setCustomModelData(1);
        pma.addUnsafeEnchantment(Enchantment.LURE,1);
        pma_meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        pma_meta.setDisplayName(ChatColor.GOLD + "(PMA2)");
        List<String> Lore = new ArrayList<>();
        Lore.add(ChatColor.GRAY + "----------------------");
        Lore.add(ChatColor.LIGHT_PURPLE + "Click to Get");
        Lore.add(ChatColor.GRAY + "Weight: 135g (0.29lbs)");
        Lore.add(ChatColor.GRAY + "Explosive weight: 95 grams TNT");
        Lore.add(ChatColor.GRAY + "Operating pressure: 7 kg (15.4lbs)");
        Lore.add(ChatColor.GRAY + "----------------------");
        pma_meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        pma_meta.setLore(Lore);
        Lore.clear();
        pma.setItemMeta(pma_meta);




        for (int i = 0; i < 27; i++) {
            switch (i) {
                case 0:
                    inv.setItem(i, Return);
                    break;
                case 4:
                    inv.setItem(i, pma);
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
                default:
                    inv.setItem(i, empty);
                    break;
            }
        }
        return inv;
    }
}
