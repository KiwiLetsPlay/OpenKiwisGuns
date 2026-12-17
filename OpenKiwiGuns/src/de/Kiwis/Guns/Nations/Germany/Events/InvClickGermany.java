package de.Kiwis.Guns.Nations.Germany.Events;

import de.Kiwis.Guns.Nations.Germany.Guns.CMD.Bullet.HK_Bullet_CMD;
import de.Kiwis.Guns.Nations.Germany.Guns.CMD.Bullet.MP7_Bullet_CMD;
import de.Kiwis.Guns.Nations.Germany.Guns.CMD.HK417_CMD;
import de.Kiwis.Guns.Nations.Germany.Guns.CMD.MP7_CMD;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;

import static de.Kiwis.Guns.Inventorys.MainMenu_Inv.inv;

public class InvClickGermany implements Listener {
    @EventHandler
    public void onClick(InventoryClickEvent e) {
        Player p = (Player) e.getWhoClicked();
        if (!e.getView().getTitle().equalsIgnoreCase(ChatColor.BLACK + "Ge" + ChatColor.RED + "rma" + ChatColor.YELLOW + "ny")) {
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
        //HK417
        if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.GOLD + "(HK417)")) {
            new HK417_CMD().onCommand(p, null, null, null);
            e.setCancelled(true);
        }
        //HK417Bullet
        if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.GRAY + "(7,62 x 51mm round)")) {
            new HK_Bullet_CMD().onCommand(p, null, null, null);
            e.setCancelled(true);
        }
        //MP7
        if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.GOLD + "(MP7)")) {
            new MP7_CMD().onCommand(p,null,null,null);
            e.setCancelled(true);
        }
        if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.GRAY + "(4,6 x 30mm round)"))
            new MP7_Bullet_CMD().onCommand(p,null,null,null);
        e.setCancelled(true);
        //Return
        if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.GRAY + "Return")) {
            p.openInventory(inv(p));

        }


    }
}