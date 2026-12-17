package de.Kiwis.Guns.Inventorys;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class ammo_menu {
    public static Inventory inv(Player p) {
        Inventory inv1 = Bukkit.createInventory(null , 9 * 2, ChatColor.GREEN + "Ammo Menu");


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


        //Glock17 Bullet
        ItemStack Bullet_glock = new ItemStack(Material.BROWN_DYE);
        Bullet_glock.addUnsafeEnchantment(Enchantment.LURE, 1);
        ItemMeta Bullet_glock_Meta = Bullet_glock.getItemMeta();
        Bullet_glock_Meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        Bullet_glock_Meta.setCustomModelData(12);
        Bullet_glock_Meta.setDisplayName(ChatColor.GRAY + "(9x19mm round)");
        Bullet_glock_Meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        Bullet_glock.setItemMeta(Bullet_glock_Meta);


        //Famasf1Bullet
        ItemStack Famas_Bullet = new ItemStack(Material.BROWN_DYE);
        Famas_Bullet.addUnsafeEnchantment(Enchantment.LURE, 1);
        ItemMeta Famas_Bullet_Meta = Famas_Bullet.getItemMeta();
        Famas_Bullet_Meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        Famas_Bullet_Meta.setCustomModelData(11);
        Famas_Bullet_Meta.setDisplayName(ChatColor.GRAY + "(5,56 x 45mm round)");
        Famas_Bullet_Meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        Famas_Bullet.setItemMeta(Famas_Bullet_Meta);

        //HK417Bullet
        ItemStack HKBullet = new ItemStack(Material.BROWN_DYE);
        HKBullet.addUnsafeEnchantment(Enchantment.LURE, 1);
        ItemMeta HK_Bullet_Meta = HKBullet.getItemMeta();
        HK_Bullet_Meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        HK_Bullet_Meta.setCustomModelData(9);
        HK_Bullet_Meta.setDisplayName(ChatColor.GRAY + "(7,62 x 51mm round)");
        HK_Bullet_Meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        HKBullet.setItemMeta(HK_Bullet_Meta);



        //MP7 Bullet
        ItemStack mpBullet = new ItemStack(Material.BROWN_DYE);
        mpBullet.addUnsafeEnchantment(Enchantment.LURE, 1);
        ItemMeta mpBullet_Meta = mpBullet.getItemMeta();
        mpBullet_Meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        mpBullet_Meta.setCustomModelData(10);
        mpBullet_Meta.setDisplayName(ChatColor.GRAY + "(4,6 x 30mm round)");
        mpBullet_Meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        mpBullet.setItemMeta(mpBullet_Meta);


        //Ak47Bullet
        ItemStack akBullet = new ItemStack(Material.BROWN_DYE);
        akBullet.addUnsafeEnchantment(Enchantment.LURE, 1);
        ItemMeta akBullet_Meta = akBullet.getItemMeta();
        akBullet_Meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        akBullet_Meta.setCustomModelData(13);
        akBullet_Meta.setDisplayName(ChatColor.GRAY + "(7,62 x 39mm round)");
        akBullet_Meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        akBullet.setItemMeta(akBullet_Meta);

        //RG6Bullet
        ItemStack Bullet = new ItemStack(Material.BROWN_DYE);
        Bullet.addUnsafeEnchantment(Enchantment.LURE, 1);
        ItemMeta Bullet_Meta = Bullet.getItemMeta();
        Bullet_Meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        Bullet_Meta.setCustomModelData(14);
        Bullet_Meta.setDisplayName(ChatColor.GRAY + "(40mm round)");
        Bullet_Meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        Bullet.setItemMeta(Bullet_Meta);

        //Remington870Bullet
        ItemStack remingtonBullet = new ItemStack(Material.BROWN_DYE);
        remingtonBullet.addUnsafeEnchantment(Enchantment.LURE, 1);
        ItemMeta remingtonBullet_Meta = remingtonBullet.getItemMeta();
        remingtonBullet_Meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        remingtonBullet_Meta.setCustomModelData(15);
        remingtonBullet_Meta.setDisplayName(ChatColor.GRAY + "(12 Gauge round)");
        remingtonBullet_Meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        remingtonBullet.setItemMeta(remingtonBullet_Meta);




        for (int i = 0; i < 18; i++) {
            switch (i) {
                case 0:
                    inv1.setItem(i, Return);
                    break;
                case 1:
                    inv1.setItem(i, Bullet_glock);
                    break;
                case 2:
                    inv1.setItem(i, Famas_Bullet);
                    break;
                case 3:
                    inv1.setItem(i, HKBullet);
                    break;
                case 4:
                    inv1.setItem(i, mpBullet);
                    break;
                case 5:
                    inv1.setItem(i, akBullet);
                    break;
                    case 6:
                    inv1.setItem(i, Bullet);
                    break;
                case 7:
                    inv1.setItem(i, remingtonBullet);
                    break;
                case 9:
                    inv1.setItem(i, Return);
                    break;
                default:
                    inv1.setItem(i,empty);
                    break;
            }
        }
        return inv1;
    }
}
