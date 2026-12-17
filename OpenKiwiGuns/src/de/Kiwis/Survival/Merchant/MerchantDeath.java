package de.Kiwis.Survival.Merchant;

import com.sun.tools.javac.Main;
import de.Kiwis.Main.main;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.*;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.scheduler.BukkitRunnable;

public class MerchantDeath implements Listener {
    @EventHandler
    public void onEntityDeath(EntityDeathEvent e) {
        Entity entity = e.getEntity();
        Player p = e.getEntity().getKiller();

        if (entity.getType() == EntityType.VILLAGER) {
            Villager villager = (Villager) entity;

            String customName = villager.getCustomName();
            if (customName != null && customName.contains("Weapon Merchant")) {
                for (Player qp : Bukkit.getOnlinePlayers()) {
                    qp.sendMessage(villager.getCustomName() + ChatColor.BLUE +" was killed by " + ChatColor.WHITE  + p.getName());
                }
                if (VillagerCreator.villagerCount > 0 ) VillagerCreator.villagerCount --;
                World world = villager.getWorld();
                Location loc = villager.getLocation();

                IronGolem ironGolem = (IronGolem) world.spawnEntity(loc, EntityType.IRON_GOLEM);
                IronGolem ironGolem1 = (IronGolem) world.spawnEntity(loc, EntityType.IRON_GOLEM);
                IronGolem ironGolem2 = (IronGolem) world.spawnEntity(loc, EntityType.IRON_GOLEM);
                IronGolem ironGolem3 = (IronGolem) world.spawnEntity(loc, EntityType.IRON_GOLEM);

                ironGolem.setTarget(p);
                ironGolem1.setTarget(p);
                ironGolem2.setTarget(p);
                ironGolem3.setTarget(p);

                ironGolem.setCustomName(ChatColor.GRAY + "Bodyguards");
                ironGolem1.setCustomName(ChatColor.GRAY + "Bodyguards");
                ironGolem2.setCustomName(ChatColor.GRAY + "Bodyguards");
                ironGolem3.setCustomName(ChatColor.GRAY + "Bodyguards");

                ironGolem.setCustomNameVisible(true);
                ironGolem1.setCustomNameVisible(true);
                ironGolem2.setCustomNameVisible(true);
                ironGolem3.setCustomNameVisible(true);


                // Verzögerung in Ticks (30 Sekunden)
                int despawnDelayTicks = 5 * 20;

                // Verwende einen BukkitRunnable, um den Iron Golem nach der Verzögerung zu entfernen
                new BukkitRunnable() {
                    @Override
                    public void run() {
                        if (!ironGolem.isDead()) {
                            ironGolem.remove();
                        }
                        if (!ironGolem1.isDead()) {
                            ironGolem1.remove();
                        }
                        if (!ironGolem2.isDead()) {
                            ironGolem2.remove();
                        }
                        if (!ironGolem3.isDead()) {
                            ironGolem3.remove();
                        }
                    }
                }.runTaskLater(main.pl, despawnDelayTicks);
            }
        }
    }
}

