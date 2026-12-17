package de.Kiwis.Guns.Nations.USA.Events;

import de.Kiwis.Guns.Nations.USA.Granate.mk2_cmd;
import de.Kiwis.Guns.Nations.USA.Guns.CMD.Bullet.Dev_Remington_Bullet_CMD;
import de.Kiwis.Guns.Nations.USA.Guns.CMD.Dev_Remington_CMD;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;

import static de.Kiwis.Guns.Inventorys.MainMenu_Inv.inv;

public class InvClickUSA implements Listener {
    @EventHandler
    public void onClick(InventoryClickEvent e) {
        Player p = (Player) e.getWhoClicked();
        if (!e.getView().getTitle().equalsIgnoreCase(ChatColor.WHITE + "U" + ChatColor.BLUE + "S" + ChatColor.RED + "A")) {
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
        //Remington870
        if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.GOLD + "(Remington 870)")) {
            new Dev_Remington_CMD().onCommand(p, null, null, null);
            e.setCancelled(true);
        }
        //Remington870Bullet
        if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.GRAY + "(12 gauge)")) {
            new Dev_Remington_Bullet_CMD().onCommand(p, null, null, null);
            e.setCancelled(true);
        }
        //Return
        if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.GRAY + "Return")) {
            p.openInventory(inv(p));
        }
        //MK2
        if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.GOLD+ "(MK2)")){
            new mk2_cmd().onCommand(p,null,null,null);
            e.setCancelled(true);
        }


    }
}
