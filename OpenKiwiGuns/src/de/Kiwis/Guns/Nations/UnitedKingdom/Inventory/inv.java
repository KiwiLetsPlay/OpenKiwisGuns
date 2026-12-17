package de.Kiwis.Guns.Nations.UnitedKingdom.Inventory;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class inv {
    public static Inventory inv_UnitedKingdom() {
        Inventory inv = Bukkit.createInventory(null, 9*3, ChatColor.BLUE + "Unite" + ChatColor.RED + "dkin" + ChatColor.WHITE + "gdom");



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

        //Smoke
        ItemStack smoke = new ItemStack(Material.BROWN_DYE);
        smoke.addUnsafeEnchantment(Enchantment.LURE,1);
        ItemMeta smoke_meta = smoke.getItemMeta();
        smoke_meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        smoke_meta.setCustomModelData(16);
        smoke_meta.setDisplayName(ChatColor.GOLD + "(L83A1)");
        smoke_meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        smoke.setItemMeta(smoke_meta);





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
                    inv.setItem(i,smoke);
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
                default:
                    inv.setItem(i, empty);
                    break;
            }
        }
        return inv;
    }
}