package de.Kiwis.Guns.Inventorys.Events;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class InvClickAmmoMenu implements Listener {
    @EventHandler

    public static void onClick(InventoryClickEvent e) {

        Player p = (Player) e.getWhoClicked();
        if (!e.getView().getTitle().contains(ChatColor.GREEN + "Ammo Menu")) {
            return;
        }
        if (e.getCurrentItem()== null || !e.getCurrentItem().hasItemMeta()) {
            return;
        }
        if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.RED + "Locked")) {
            e.setCancelled(true);
            }
        if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.GRAY + "Return")) {
            e.setCancelled(true);
            p.openInventory(de.Kiwis.Guns.Inventorys.MainMenu_Inv.inv(p));
        }
        if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.GRAY + "(9x19mm round)")) {
            e.setCancelled(true);
            ItemStack Bullet = new ItemStack(Material.BROWN_DYE);
            //Bullet.addUnsafeEnchantment(Enchantment.DAMAGE_ALL, 1);
            ItemMeta Bullet_Meta = Bullet.getItemMeta();
            Bullet_Meta.setCustomModelData(12);
            Bullet_Meta.setDisplayName("9x19mm round");
            Bullet_Meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
            Bullet.setItemMeta(Bullet_Meta);

            Bullet.setAmount(9);
            p.getInventory().addItem(Bullet);
        }
        if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.GRAY + "(5,56 x 45mm round)")) {
            e.setCancelled(true);
            ItemStack Bullet = new ItemStack(Material.BROWN_DYE);
            //Bullet.addUnsafeEnchantment(Enchantment.DAMAGE_ALL, 1);
            ItemMeta Bullet_Meta = Bullet.getItemMeta();
            Bullet_Meta.setCustomModelData(11);
            Bullet_Meta.setDisplayName("5,56 x 45mm round");
            Bullet_Meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
            Bullet.setItemMeta(Bullet_Meta);

            Bullet.setAmount(30);
            p.getInventory().addItem(Bullet);
        }
        if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.GRAY + "(7,62 x 51mm round)")) {
            e.setCancelled(true);

            ItemStack Bullet = new ItemStack(Material.BROWN_DYE);
            //Bullet.addUnsafeEnchantment(Enchantment.DAMAGE_ALL, 1);
            ItemMeta Bullet_Meta = Bullet.getItemMeta();
            Bullet_Meta.setDisplayName("7,62 x 51mm round");
            Bullet_Meta.setCustomModelData(9);
            Bullet_Meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
            Bullet.setItemMeta(Bullet_Meta);


            Bullet.setAmount(10);
            p.getInventory().addItem(Bullet);
        }
        if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.GRAY + "40mm round")) {
            e.setCancelled(true);

            ItemStack Bullet = new ItemStack(Material.BROWN_DYE);
            //Bullet.addUnsafeEnchantment(Enchantment.DAMAGE_ALL, 1);
            ItemMeta Bullet_Meta = Bullet.getItemMeta();
            Bullet_Meta.setCustomModelData(14);
            Bullet_Meta.setDisplayName("40 mm");
            Bullet_Meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
            Bullet.setItemMeta(Bullet_Meta);;

            Bullet.setAmount(6);
            p.getInventory().addItem(Bullet);
        }
        if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.GRAY + "(4,6 x 30mm round)")) {
            e.setCancelled(true);

            ItemStack Bullet = new ItemStack(Material.BROWN_DYE);
            //Bullet.addUnsafeEnchantment(Enchantment.DAMAGE_ALL, 1);
            ItemMeta Bullet_Meta = Bullet.getItemMeta();
            Bullet_Meta.setCustomModelData(10);
            Bullet_Meta.setDisplayName("4,6 x 30mm round");
            Bullet_Meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
            Bullet.setItemMeta(Bullet_Meta);

            Bullet.setAmount(40);
            p.getInventory().addItem(Bullet);
        }
        if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.GRAY + "(7,62 x 39mm round)")) {
            e.setCancelled(true);

            ItemStack Bullet = new ItemStack(Material.BROWN_DYE);
            //Bullet.addUnsafeEnchantment(Enchantment.DAMAGE_ALL, 1);
            ItemMeta Bullet_Meta = Bullet.getItemMeta();
            Bullet_Meta.setCustomModelData(13);
            Bullet_Meta.setDisplayName("7,62 x 39mm round");
            Bullet_Meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
            Bullet.setItemMeta(Bullet_Meta);

            Bullet.setAmount(30);
            p.getInventory().addItem(Bullet);
        }
        if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.GRAY + "(12 Gauge round)")) {
            e.setCancelled(true);

            ItemStack tw_Bullet = new ItemStack(Material.BROWN_DYE);
            //Bullet.addUnsafeEnchantment(Enchantment.DAMAGE_ALL, 1);
            ItemMeta tw_Bullet_Meta = tw_Bullet.getItemMeta();
            tw_Bullet_Meta.setCustomModelData(15);
            tw_Bullet_Meta.setDisplayName("12 Gauge round");
            tw_Bullet_Meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
            tw_Bullet.setItemMeta(tw_Bullet_Meta);

            tw_Bullet.setAmount(8);
            p.getInventory().addItem(tw_Bullet);
        }

    }
}


