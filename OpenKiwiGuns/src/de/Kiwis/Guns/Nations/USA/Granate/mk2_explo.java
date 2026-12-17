package de.Kiwis.Guns.Nations.USA.Granate;

import de.Kiwis.Main.main;
import org.bukkit.*;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Snowball;
import org.bukkit.entity.TNTPrimed;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.plugin.Plugin;

public class mk2_explo implements Listener {
    @EventHandler
    public void onHit(ProjectileHitEvent e) {
        Entity entity = e.getEntity();
        if (entity instanceof Snowball) {
            if (((Snowball) entity).getCustomName() == (null)) {
                return;
            }
            if (((Snowball) entity).getCustomName().equals("mk2")) {
                Location loc = entity.getLocation();
                System.out.println(loc.getBlock().getType());
                World world = entity.getWorld();
                if (main.Ver.contains("1.20.4")){
                    String mat = "PRIMED_TNT";
                    TNTPrimed tnt = (TNTPrimed) world.spawnEntity(loc, EntityType.valueOf(mat));
                    tnt.setFuseTicks(10);
                    tnt.setCustomNameVisible(false);
                } else if (main.Ver.contains("1.21")) {
                    String mat = "TNT";
                    TNTPrimed tnt = (TNTPrimed) world.spawnEntity(loc, EntityType.valueOf(mat));
                    tnt.setFuseTicks(10);
                    tnt.setCustomNameVisible(false);
                }
            }
        }
    }
}
