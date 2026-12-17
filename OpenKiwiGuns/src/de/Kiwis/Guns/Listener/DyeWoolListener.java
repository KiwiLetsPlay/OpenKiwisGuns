package de.Kiwis.Guns.Listener;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.entity.TNTPrimed;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.SheepDyeWoolEvent;

public class DyeWoolListener implements Listener {

    public static String Ver = Bukkit.getServer().getVersion();

    @EventHandler
    public void onDye(SheepDyeWoolEvent e) {
        Player p = (Player) e.getPlayer();
        if (p.isSneaking()) {

            if (p.getInventory().getItemInMainHand().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.GOLD + "RG6")) {
                p.sendMessage("Oh no, the sheep stole your gun");
                Entity sh = e.getEntity();
                Location sloc = sh.getLocation();
                World world = e.getPlayer().getWorld();
                if (Ver.contains("1.20.4")) {
                    String Mat = "PRIMED_TNT";
                    TNTPrimed tnt = (TNTPrimed) world.spawnEntity(sloc, EntityType.valueOf(Mat));
                    tnt.setFuseTicks(1);
                } else if (Ver.contains("1.21")) {
                    String Mat = "TNT";
                    TNTPrimed tnt = (TNTPrimed) world.spawnEntity(sloc, EntityType.valueOf(Mat));
                    tnt.setFuseTicks(1);
                }
                return;
        }


        } else if (p.getInventory().getItemInMainHand().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.GOLD+"Glock-17")) {
            e.setCancelled(true);
        }
        if (p.getInventory().getItemInMainHand().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.GOLD+"Ak-47")) {
            e.setCancelled(true);
        }
        if (p.getInventory().getItemInMainHand().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.GOLD+"HK417")) {
            e.setCancelled(true);
        }
        if (p.getInventory().getItemInMainHand().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.GOLD+"MP7")) {
            e.setCancelled(true);
        }
        if (p.getInventory().getItemInMainHand().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.GOLD+"Famas F1")) {
            e.setCancelled(true);
        }
        if (p.getInventory().getItemInMainHand().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.GOLD+"RG6")) {
            e.setCancelled(true);
        }
        if (p.getInventory().getItemInMainHand().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.GOLD+"FB Vis100")) {
            e.setCancelled(true);
        }
        if (p.getInventory().getItemInMainHand().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.GOLD+"MK2")) {
            e.setCancelled(true);
        } 
    }
}
//Add für alle dyes in benutzung und namen