package de.Kiwis.Guns.Nations.Macedonia.Events;

import de.Kiwis.Guns.Nations.Macedonia.Mines.CMD.PMA2_CMD;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;

import static de.Kiwis.Guns.Inventorys.MainMenu_Inv.inv;

public class InvClickMacedonia implements Listener {
    @EventHandler
    public void onClick(InventoryClickEvent e) {
        Player p = (Player) e.getWhoClicked();
        if (!e.getView().getTitle().equalsIgnoreCase(ChatColor.YELLOW + "Mac" + ChatColor.RED + "edo" + ChatColor.YELLOW + "nia")) {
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
        //PMA2
        if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.GOLD + "(PMA2)")) {
            new PMA2_CMD().onCommand(p, null, null, null);
            e.setCancelled(true);
        }
        //Return
        if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.GRAY + "Return")) {
            p.openInventory(inv(p));

        }


    }
}