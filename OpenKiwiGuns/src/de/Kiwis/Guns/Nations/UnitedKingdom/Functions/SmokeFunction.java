package de.Kiwis.Guns.Nations.UnitedKingdom.Functions;

import de.Kiwis.Guns.Config.Permissions.PermissionsManager;
import de.Kiwis.Guns.Config.Settings.SettingsManager;
import de.Kiwis.Main.main;
import org.bukkit.*;
import org.bukkit.entity.Player;
import org.bukkit.entity.Snowball;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class SmokeFunction implements Listener {
    @EventHandler
    public void onClick(PlayerInteractEvent e) {
        Player p = e.getPlayer();
        if (p.getItemInHand().getItemMeta() != null) {
            if (e.getAction() == Action.RIGHT_CLICK_AIR || e.getAction() == Action.RIGHT_CLICK_BLOCK) {
                if (e.getPlayer().getInventory().getItemInMainHand().getItemMeta().getDisplayName().equals(ChatColor.GOLD + "L83A1")){
                    if (SettingsManager.getbo("Setting.General.Permissions")) {
                        if (!p.hasPermission(PermissionsManager.get("Permission.L83A1.Smoke_Use"))) {
                            p.sendMessage(main.perm);
                            return;
                        }
                    }


                    Location loc = p.getLocation();

                    Snowball g = p.getWorld().spawn(p.getEyeLocation(), Snowball.class);
                    g.setCustomName("L83A1");
                    World w = p.getWorld();
                    g.setShooter(p);

                    g.setVelocity(p.getLocation().getDirection().multiply(0.7));


                    ItemStack smoke = new ItemStack(Material.BROWN_DYE);
                    ItemMeta smoke_meta = smoke.getItemMeta();
                    smoke_meta.setCustomModelData(16);
                    smoke_meta.setDisplayName(ChatColor.GOLD + "L83A1");
                    smoke.setItemMeta(smoke_meta);
                    p.getWorld().playSound(p.getPlayer().getLocation(), "kiwisguns:guns.rg6.shot", 10.0F, 1.0F);

                    Bukkit.getScheduler().runTaskLater(main.pl, new Runnable() {
                        @Override
                        public void run() {
                            p.getInventory().removeItem(smoke);
                            //e.setCancelled(true);
                        }
                    },5);



                }

            }
        }
    }
}
