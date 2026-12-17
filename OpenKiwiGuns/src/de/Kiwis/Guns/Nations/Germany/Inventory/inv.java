package de.Kiwis.Guns.Nations.Germany.Inventory;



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
    public static Inventory inv_Germany() {
        Inventory inv = Bukkit.createInventory(null, 9 * 3, ChatColor.BLACK + "Ge" + ChatColor.RED + "rma" + ChatColor.YELLOW + "ny");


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

        //HK417
        ItemStack HK = new ItemStack(Material.BROWN_DYE,1);
        HK.addUnsafeEnchantment(Enchantment.LURE, 1);
        ItemMeta HK_Meta = HK.getItemMeta();
        HK_Meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        HK_Meta.setCustomModelData(3);
        HK_Meta.setDisplayName(ChatColor.GOLD + "(HK417)");
        List<String> lore01 = new ArrayList<String>();
        lore01.add(ChatColor.WHITE + "-------------------");
        lore01.add(ChatColor.LIGHT_PURPLE + "Click to Get");
        lore01.add(ChatColor.GRAY + "BulletType: 7,62 x 51mm");
        lore01.add(ChatColor.GRAY + "Weight: 3,87 kg(8.5lb)");
        lore01.add(ChatColor.GRAY + "GunType: Battle rifle/Designated");
        lore01.add(ChatColor.GRAY + "Country: Germany");
        lore01.add(ChatColor.WHITE + "-------------------");
        HK_Meta.setLore(lore01);
        lore01.clear();
        HK_Meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        HK.setItemMeta(HK_Meta);

        //HK417Bullet
        ItemStack HKBullet = new ItemStack(Material.BROWN_DYE);
        HKBullet.addUnsafeEnchantment(Enchantment.LURE, 1);
        ItemMeta Bullet_Meta = HKBullet.getItemMeta();
        Bullet_Meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        Bullet_Meta.setCustomModelData(9);
        Bullet_Meta.setDisplayName(ChatColor.GRAY + "(7,62 x 51mm round)");
        Bullet_Meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        HKBullet.setItemMeta(Bullet_Meta);

        //MP7
        ItemStack MP7 = new ItemStack(Material.BROWN_DYE,1);
        MP7.addUnsafeEnchantment(Enchantment.LURE, 1);
        ItemMeta MP7_Meta = MP7.getItemMeta();
        MP7_Meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        MP7_Meta.setCustomModelData(4);
        MP7_Meta.setDisplayName(ChatColor.GOLD + "(MP7)");
        List<String> lore0 = new ArrayList<String>();
        lore0.add(ChatColor.WHITE + "-------------------");
        lore0.add(ChatColor.LIGHT_PURPLE + "Click to Get");
        lore0.add(ChatColor.GRAY + "BulletType: 4,6 x 30mm");
        lore0.add(ChatColor.GRAY + "Weight: 1,90 kg(4.2lb)");
        lore0.add(ChatColor.GRAY + "GunType: Submachine gun");
        lore0.add(ChatColor.GRAY + "Country: Germany");
        lore0.add(ChatColor.WHITE + "-------------------");
        MP7_Meta.setLore(lore0);
        lore0.clear();
        MP7_Meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        MP7.setItemMeta(MP7_Meta);

        //MP7 Bullet
        ItemStack mpBullet = new ItemStack(Material.BROWN_DYE);
        mpBullet.addUnsafeEnchantment(Enchantment.LURE, 1);
        ItemMeta mpBullet_Meta = mpBullet.getItemMeta();
        mpBullet_Meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        mpBullet_Meta.setCustomModelData(10);
        mpBullet_Meta.setDisplayName(ChatColor.GRAY + "(4,6 x 30mm round)");
        mpBullet_Meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        mpBullet.setItemMeta(mpBullet_Meta);





        for (int i = 0; i < 27; i++) {
            switch (i) {
                case 0:
                    inv.setItem(i,Return);
                    break;
                case 4:
                    inv.setItem(i,HK);
                    break;
                case 6:
                    inv.setItem(i,MP7);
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
                    inv.setItem(i, HKBullet);
                    break;
                case 24:
                    inv.setItem(i, mpBullet);
                    break;
                    default:
                    inv.setItem(i, empty);
                    break;
            }
        }
        return inv;
    }
}