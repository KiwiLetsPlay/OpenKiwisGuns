package de.Kiwis.Guns.Nations.Russia.Guns.Function;

import de.Kiwis.Guns.Config.Settings.SettingsManager;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.*;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.ProjectileHitEvent;

public class RG6_Explo implements Listener {
    public static String Ver = Bukkit.getServer().getVersion();
    @EventHandler
    public void onHit(ProjectileHitEvent e) {
        Entity entity = e.getEntity();
        if (entity instanceof Snowball) {
            if (((Snowball) entity).getCustomName() == (null)) {
                return;
            }
            if (((Snowball) entity).getCustomName().equals("RG6")) {

                Location loc = entity.getLocation();
                System.out.println(loc.getBlock().getType());
                World world = entity.getWorld();
                if (Ver.contains("1.20.4")) {
                    String mat = "PRIMED_TNT";
                    TNTPrimed tnt = (TNTPrimed) world.spawnEntity(loc, EntityType.valueOf(mat));
                    tnt.setFuseTicks(1);
                    tnt.setCustomNameVisible(false);
                }else if(Ver.contains("1.21")) {
                    String mat = "TNT";
                    TNTPrimed tnt = (TNTPrimed) world.spawnEntity(loc, EntityType.valueOf(mat));
                    tnt.setFuseTicks(1);
                    tnt.setCustomNameVisible(false);
                }






                Bukkit.getWorld(SettingsManager.get("Setting.General.WorldName")).playSound(loc, "kiwisguns:guns.rg6.explo", 10.0F, 1.0F);





            }
        }
    }
}
