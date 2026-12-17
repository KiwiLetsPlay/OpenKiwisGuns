package de.Kiwis.Guns.Nations.Macedonia.Mines.Functions;

import de.Kiwis.Main.main;
import org.bukkit.*;
import org.bukkit.block.Block;
import org.bukkit.entity.*;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.entity.EntityInteractEvent;
import org.bukkit.event.player.PlayerInteractAtEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.awt.event.FocusEvent;
import java.util.ArrayList;
import java.util.List;

public class PMA2_Function implements Listener {
    public static String Ver = Bukkit.getServer().getVersion();
    @EventHandler
    public void onInteract(PlayerInteractEvent e) {
        Player p = e.getPlayer();

        if (p.getItemInHand().getItemMeta() != null) {
            if (p.isSneaking()) {
                return;
            } else if (e.getAction() == Action.RIGHT_CLICK_BLOCK) {

                if (e.getPlayer().getInventory().getItemInHand().getItemMeta().getDisplayName()
                        .equals(ChatColor.GOLD + "PMA2")) {
                    Location loc = e.getClickedBlock().getLocation();

                    Block clickedBlock = e.getClickedBlock();
                    Material blockType = clickedBlock.getType();

                    ArmorStand armorStand = (ArmorStand) loc.getWorld().spawnEntity(loc.add(0, -0.9, 0), EntityType.ARMOR_STAND);

                    armorStand.setVisible(false);
                    armorStand.setGravity(false);
                    armorStand.setMarker(true);
                    armorStand.setCustomName("礦");
                    armorStand.setHelmet(new ItemStack(blockType));

                    ItemStack pma = new ItemStack(Material.GREEN_DYE);
                    ItemMeta pma_meta = pma.getItemMeta();
                    pma_meta.setDisplayName(ChatColor.GOLD + "PMA2");
                    List<String> Lore = new ArrayList<>();
                    Lore.add(ChatColor.GRAY + "----------------------");
                    Lore.add(ChatColor.GRAY + "Place on ground");
                    Lore.add(ChatColor.GRAY + "Weight: 135g (0.29lbs)");
                    Lore.add(ChatColor.GRAY + "Explosive weight: 95 grams TNT");
                    Lore.add(ChatColor.GRAY + "Operating pressure: 7 kg (15.4lbs)");
                    Lore.add(ChatColor.GRAY + "----------------------");
                    pma_meta.setLore(Lore);
                    Lore.clear();
                    pma.setItemMeta(pma_meta);

                    p.getInventory().removeItem(pma);

                }
            }

        }
    }

    @EventHandler
    public void onMove(PlayerMoveEvent e) {
        Player p = e.getPlayer();
        World world = p.getWorld();
        world.getNearbyEntities(p.getLocation(), 0.5, 2, 0.5).forEach(hitArmorStand -> {
            if (hitArmorStand.getCustomName() == null) {
                return ;
            }
            if (p.getGameMode() == GameMode.CREATIVE) {
                p.sendMessage(main.prefix + "You can't use this in creative mode!");
                return;
            }
            if (p.getGameMode() == GameMode.SPECTATOR) {
                p.sendMessage(main.prefix + "You can't use this in Spectator mode!");
                return;
            }
            if (hitArmorStand.getCustomName().equals("礦")) {
                if (Ver.contains("1.20.4")) {
                    String mat = "PRIMED_TNT";
                    TNTPrimed tnt = (TNTPrimed) world.spawnEntity(p.getLocation(), EntityType.valueOf(mat));
                    tnt.setFuseTicks(1);
                } else if (Ver.contains("1.21")) {
                    String mat = "TNT";
                    TNTPrimed tnt = (TNTPrimed) world.spawnEntity(p.getLocation(), EntityType.valueOf(mat));
                    tnt.setFuseTicks(1);
                }

                if (Ver.contains("1.20.4")){
                    String MAT = "EXPLOSION_HUGE";
                    p.spawnParticle(Particle.valueOf(MAT), p.getLocation(), 1);
                } else if (Ver.contains("1.21")) {
                    String MAT = "EXPLOSION";
                    p.spawnParticle(Particle.valueOf(MAT),p.getLocation(), 1);
                }


                LivingEntity entity = (LivingEntity) hitArmorStand;
                if (entity instanceof ArmorStand) {
                    entity.remove();
                } return;
            }
        });
    }

    /*@EventHandler
    public boolean onInteract2(PlayerInteractAtEntityEvent e) {
        Player p = e.getPlayer();
        Entity ent = e.getRightClicked();

        if (p.getItemInHand().getItemMeta() != null) {
        }
        if (e.getPlayer().getInventory().getItemInHand().getItemMeta().getDisplayName()
                .equals("Dev Mine Remover")) {
            ent.remove();
        }

        return true;
    }*/
}

