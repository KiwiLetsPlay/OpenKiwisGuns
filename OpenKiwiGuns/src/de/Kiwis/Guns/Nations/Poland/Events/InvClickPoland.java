package de.Kiwis.Guns.Nations.Poland.Events;

import de.Kiwis.Guns.Nations.Austria.Guns.CMD.Bullet.Glock_17_Bullet_CMD;

import de.Kiwis.Guns.Nations.Poland.Guns.CMD.Vis100_CMD;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;

import static de.Kiwis.Guns.Inventorys.MainMenu_Inv.inv;

public class InvClickPoland implements Listener {
    @EventHandler
    public void onClick(InventoryClickEvent e) {
        Player p = (Player) e.getWhoClicked();
        if (!e.getView().getTitle().equalsIgnoreCase(ChatColor.WHITE + "Pol" + ChatColor.RED + "and")) {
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
        //Vis100
        if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.GOLD + "(FB Vis100)")){
            new Vis100_CMD().onCommand(p, null, null, null);
            e.setCancelled(true);
        }
        //GlockBullet
        if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.GRAY + "(9x19mm round)")){
            new Glock_17_Bullet_CMD().onCommand(p,null, null, null);
            e.setCancelled(true);
        }
        //Return
        if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.GRAY + "Return")) {
            p.openInventory(inv(p));
        }


    }
}

