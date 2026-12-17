package de.Kiwis.Guns.Nations.France.Events;

import de.Kiwis.Guns.Nations.France.Guns.CMD.Bullets.Famasf1_Bullet_cmd;
import de.Kiwis.Guns.Nations.France.Guns.CMD.FamasF1_CMD;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;

import static de.Kiwis.Guns.Inventorys.MainMenu_Inv.inv;

public class InvClickFrance implements Listener {
    @EventHandler
    public void onClick(InventoryClickEvent e) {
        Player p = (Player) e.getWhoClicked();
        if (!e.getView().getTitle().equalsIgnoreCase(ChatColor.BLUE + "Fr" + ChatColor.WHITE + "an" + ChatColor.RED + "ce")) {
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
        //Famas
        if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.GOLD + "(Famas F1)")) {
            new FamasF1_CMD().onCommand(p, null, null, null);
            e.setCancelled(true);
        }
        //FamasF1Bullet
        if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.GRAY + "(5,56 x 45mm round)")) {
            new Famasf1_Bullet_cmd().onCommand(p, null, null, null);
            e.setCancelled(true);
        }
        //Return
        if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.GRAY + "Return")) {
            p.openInventory(inv(p));

        }


    }
}