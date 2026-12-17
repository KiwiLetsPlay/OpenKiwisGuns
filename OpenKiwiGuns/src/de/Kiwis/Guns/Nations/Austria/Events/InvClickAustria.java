package de.Kiwis.Guns.Nations.Austria.Events;

import de.Kiwis.Guns.Nations.Austria.Guns.CMD.Bullet.Glock_17_Bullet_CMD;
import de.Kiwis.Guns.Nations.Austria.Guns.CMD.Glock_17;
import de.Kiwis.Guns.Inventorys.MainMenu_Inv;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;

public class InvClickAustria implements Listener {
    @EventHandler
    public void onClick(InventoryClickEvent e) {
        Player p = (Player) e.getWhoClicked();
        if (!e.getView().getTitle().equalsIgnoreCase(ChatColor.RED + "Au" + ChatColor.WHITE + "str" + ChatColor.RED + "ia")) {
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
        if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.GOLD + "(Glock-17)")){
            new Glock_17().onCommand(p, null, null, null);
            e.setCancelled(true);
        }
        //GlockBullet
        if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.GRAY + "(9x19mm round)")){
            new Glock_17_Bullet_CMD().onCommand(p,null, null, null);
            e.setCancelled(true);
        }
        //Return
        if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.GRAY + "Return")) {
            p.openInventory(MainMenu_Inv.inv(p));
        }


    }
}
