package de.Kiwis.Guns.Armour.Inventory;


import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.List;

public class inv {
    public static Inventory InvArmor() {
        Inventory inv = Bukkit.createInventory(null, 9*1, ChatColor.GRAY + "Armor   Ger:ENG:Fra:");

        //Locked
        ItemStack empty = new ItemStack(Material.RED_STAINED_GLASS_PANE);
        ItemMeta empty_meta = empty.getItemMeta();
        empty_meta.setDisplayName(ChatColor.RED + "Locked");
        empty.setItemMeta(empty_meta);

        //Return
        ItemStack Return = new ItemStack(Material.WHITE_BANNER);
        ItemMeta Return_Meta = Return.getItemMeta();
        Return_Meta.setCustomModelData(15);
        Return_Meta.setDisplayName(ChatColor.GRAY + "Return");
        Return.setItemMeta(Return_Meta);

        //Empty
        ItemStack empty1 = new ItemStack(Material.BLACK_STAINED_GLASS_PANE);
        ItemMeta empty1_meta = empty1.getItemMeta();
        empty1_meta.setDisplayName(" ");
        empty1.setItemMeta(empty1_meta);

        //SoilderHelmet


        //Bulletproofvest



        for (int i = 0; i < 8; i++) {
            switch (i) {
                case 0:
                    inv.setItem(i,Return);
                    break;
                case 1:
                    inv.setItem(i,empty1);
                    break;
                case 2:
                    inv.setItem(i, Itemstacks.Balastic_helmet());
                    break;
                case 3:
                    inv.setItem(i,Itemstacks.Balastic_vest());
                    break;
                default:
                    inv.setItem(i, empty);
                    break;
            }
        }
        return inv;
    }
}
