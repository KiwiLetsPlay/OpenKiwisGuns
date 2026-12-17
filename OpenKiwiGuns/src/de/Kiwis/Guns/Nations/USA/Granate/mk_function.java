package de.Kiwis.Guns.Nations.USA.Granate;

import de.Kiwis.Guns.Config.Permissions.PermissionsManager;
import de.Kiwis.Guns.Config.Settings.SettingsManager;
import de.Kiwis.Main.main;
import org.bukkit.*;
import org.bukkit.entity.*;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;


public class mk_function implements Listener {
    @EventHandler
    public void onClick(PlayerInteractEvent e) {
        Player p = e.getPlayer();
            if (p.getItemInHand().getItemMeta() != null) {
                if (e.getAction() == Action.RIGHT_CLICK_AIR || e.getAction() == Action.RIGHT_CLICK_BLOCK) {
                    if (e.getPlayer().getInventory().getItemInMainHand().getItemMeta().getDisplayName().equals(ChatColor.GOLD + "MK2")){
                        if (SettingsManager.getbo("Setting.General.Permissions")) {
                            if (!p.hasPermission(PermissionsManager.get("Permission.MK2.MK_Use"))) {
                                p.sendMessage(main.perm);
                                return;
                            }
                        }

                        Location loc = p.getLocation();

                        Snowball g = p.getWorld().spawn(p.getEyeLocation(), Snowball.class);
                        g.setCustomName("mk2");
                        World w = p.getWorld();
                        g.setShooter(p);
                        
                        g.setVelocity(p.getLocation().getDirection().multiply(0.7));




                        p.getWorld().playSound(p.getPlayer().getLocation(), Sound.ENTITY_CREEPER_PRIMED, 10.0F, 1.0F);





                        ItemStack mk2 = new ItemStack(Material.BROWN_DYE);
                        ItemMeta mk2_meta = mk2.getItemMeta();
                        mk2_meta.setCustomModelData(17);
                        mk2_meta.setDisplayName(ChatColor.GOLD + "MK2");
                        mk2.setItemMeta(mk2_meta);


                       Bukkit.getScheduler().runTaskLater(main.pl, new Runnable() {
                           @Override
                           public void run() {
                               p.getInventory().removeItem(mk2);
                               //e.setCancelled(true);
                           }
                       },5);



                    }else {
                        if (p.getItemInHand().getItemMeta().getDisplayName().equals(ChatColor.GOLD + "MK2")) {
                            p.sendMessage("Error Mk_Functions.java");
                        }
                    }
                }
            }
        }
    }

