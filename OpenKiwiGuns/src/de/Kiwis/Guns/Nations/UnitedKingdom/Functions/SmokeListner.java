package de.Kiwis.Guns.Nations.UnitedKingdom.Functions;

import de.Kiwis.Main.main;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Particle;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Snowball;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scheduler.BukkitRunnable;


public class SmokeListner implements Listener {
        @EventHandler
        public void handleProjectile(ProjectileHitEvent e) {
            if (e.getEntity() instanceof Snowball) {
                if (e.getEntity().getCustomName() == null || !e.getEntity().getCustomName().equals("L83A1")) {
                    return;
                }
                Location loc = e.getEntity().getLocation();
                if (main.Ver.contains("1.20.4")) {
                    String mat = "SMOKE_LARGE";
                    loc.getWorld().spawnParticle(Particle.valueOf(mat), loc, 500, 1, 1, 1, 0.05);
                }else if(main.Ver.contains("1.21")) {
                    String mat = "LARGE_SMOKE";
                    loc.getWorld().spawnParticle(Particle.valueOf(mat), loc, 500, 1, 1, 1, 0.05);
                }
                Bukkit.getScheduler().runTaskLater(main.pl, new Runnable() {
                    @Override
                    public void run() {
                        loc.getWorld().spawnParticle(Particle.CAMPFIRE_SIGNAL_SMOKE, loc, 1200, 0.5, 0.5, 0.5, 0.01);
                    }
                }, 5L);
                Bukkit.getScheduler().runTaskLater(main.pl, new Runnable() {
                    @Override
                    public void run() {
                        loc.getWorld().spawnParticle(Particle.CAMPFIRE_SIGNAL_SMOKE, loc, 1200, 2, 2, 2, 0.001);
                    }
                }, 200L);
                new BukkitRunnable() {
                    int passedTime = 0;
                    PotionEffect effect = new PotionEffect(PotionEffectType.BLINDNESS, 200, 3, false, false);
                    PotionEffect effect2 = new PotionEffect(PotionEffectType.POISON, 20, 1, false, false);


                    @Override
                    public void run() {
                        if (passedTime > 440) {
                            cancel();
                            return;
                        }
                        for (Entity entity : loc.getWorld().getNearbyEntities(loc, 2.5, 2.5, 2.5)) {
                            effect.apply((LivingEntity) entity);
                            if (!((LivingEntity) entity).hasPotionEffect(PotionEffectType.POISON)) {
                                effect2.apply((LivingEntity) entity);
                            }

                        }


                        passedTime++;
                    }
                }.runTaskTimer(main.pl, 60L, 1L);


            }
        }
    }

