package de.Kiwis.Guns.Nations.Russia.Events;

import de.Kiwis.Guns.Nations.Russia.Guns.CMD.Bullet.Dev_AK_Bullet_CMD;
import de.Kiwis.Guns.Nations.Russia.Guns.CMD.Bullet.RG6_Bullet_CMD;
import de.Kiwis.Guns.Nations.Russia.Guns.CMD.Dev_AK_CMD;
import de.Kiwis.Guns.Nations.Russia.Guns.CMD.RG6_CMD;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;

import static de.Kiwis.Guns.Inventorys.MainMenu_Inv.inv;

public class InvClickRussia implements Listener {
    @EventHandler
    public void onClick(InventoryClickEvent e) {
        Player p = (Player) e.getWhoClicked();
        if (!e.getView().getTitle().equalsIgnoreCase(ChatColor.WHITE + "Ru" + ChatColor.BLUE + "ss" + ChatColor.RED + "ia")) {
            return;
        }
        if (e.getCurrentItem()== null || !e.getCurrentItem().hasItemMeta()) {
            return;
        }
        //Locked
        if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.RED+ "Locked")) {
            e.setCancelled(true);
        }
        //Empty
        if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(" ")) {
            e.setCancelled(true);
        }
        //Ak47
        if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.GOLD + "(AK-47)")) {
            new Dev_AK_CMD().onCommand(p, null, null, null);
            e.setCancelled(true);
        }
        //Ak47Bullet
        if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.GRAY + "(7,62 x 39mm round)")) {
            new Dev_AK_Bullet_CMD().onCommand(p, null, null, null);
            e.setCancelled(true);
        }
        //Rg6
        if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.GOLD + "(RG6)")) {
            new RG6_CMD().onCommand(p, null, null, null);
            e.setCancelled(true);
        }
        //Rg6Bullet
        if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.GRAY + "(40 mm)")) {
            new RG6_Bullet_CMD().onCommand(p, null, null, null);
            e.setCancelled(true);
        }
        //Return
        if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.GRAY + "Return")) {
            p.openInventory(inv(p));

        }


    }
}