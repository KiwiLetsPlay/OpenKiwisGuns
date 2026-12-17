package de.Kiwis.Guns.Armour.Inventory;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.List;

public class Itemstacks {
    public static ItemStack Balastic_vest() {
        ItemStack Vest = new ItemStack(Material.CHAINMAIL_CHESTPLATE);
        Vest.addUnsafeEnchantment(Enchantment.PROJECTILE_PROTECTION, 10);
        ItemMeta Vest_meta = Vest.getItemMeta();
        Vest_meta.setCustomModelData(1);
        List<String> vest_lore = new ArrayList<>();
        vest_lore.add(ChatColor.WHITE + "-------------------");
        vest_lore.add(ChatColor.GRAY + "Your speed will be slowed down");
        vest_lore.add(ChatColor.GRAY + "because the vest is very heavy");
        vest_lore.add(ChatColor.WHITE + "-------------------");
        Vest_meta.setDisplayName(ChatColor.GOLD + "(Balastic Vest)");
        Vest_meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        Vest_meta.setLore(vest_lore);
        Vest.setItemMeta(Vest_meta);

        return Vest;
    }
        public static ItemStack Balastic_helmet(){
            ItemStack Helmet = new ItemStack(Material.CHAINMAIL_HELMET);
            Helmet.addUnsafeEnchantment(Enchantment.PROJECTILE_PROTECTION, 10);

            ItemMeta Helmet_meta = Helmet.getItemMeta();
            Helmet_meta.setCustomModelData(1);
            Helmet_meta.setDisplayName(ChatColor.GOLD + "(Balastic Helmet)");
            Helmet_meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
            Helmet.setItemMeta(Helmet_meta);
            return Helmet;

    }
    public static ItemStack nightvision;
    }

