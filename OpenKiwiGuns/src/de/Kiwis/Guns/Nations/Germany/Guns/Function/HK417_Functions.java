package de.Kiwis.Guns.Nations.Germany.Guns.Function;

import de.Kiwis.Guns.Config.Damage.DamageManager;
import de.Kiwis.Guns.Config.Permissions.PermissionsManager;
import de.Kiwis.Guns.Config.Settings.SettingsManager;
import de.Kiwis.Main.main;
import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.*;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerItemHeldEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.UUID;

public class HK417_Functions implements Listener {

    private final HashMap<Player, ItemStack> helmsave = new HashMap<>();
    private final ArrayList<Player> aktiv = new ArrayList<>();
    private final HashMap<UUID, Boolean> reloading = new HashMap<>();
    public static String Ver = Bukkit.getServer().getVersion();

    @SuppressWarnings({"deprecation"})
    @EventHandler
    public void onInteract(PlayerInteractEvent e) {
        Player p = e.getPlayer();
        if (p.getItemInHand() == null || p.getItemInHand().getItemMeta() == null) return;

        if (e.getAction() == Action.RIGHT_CLICK_AIR || e.getAction() == Action.RIGHT_CLICK_BLOCK) {

            if (p.getItemInHand().getItemMeta().getDisplayName().equals(ChatColor.GOLD + "HK417")) {

                // 🔒 Nachlade-Sperre
                if (reloading.getOrDefault(p.getUniqueId(), false)) {
                    p.spigot().sendMessage(ChatMessageType.ACTION_BAR,
                            TextComponent.fromLegacyText(ChatColor.RED + "🔄 Nachladen..."));
                    return;
                }

                // 🔑 Berechtigung prüfen
                if (SettingsManager.getbo("Setting.General.Permissions")) {
                    if (!p.hasPermission(PermissionsManager.get("Permission.HK417.HK_Use"))) {
                        p.sendMessage(main.perm);
                        return;
                    }
                }

                // 🔫 Munition entfernen
                boolean removed = removeAmmo(p);

                if (removed) {
                    // Schuss erzeugen
                    Arrow bullet = p.getWorld().spawn(p.getEyeLocation(), Arrow.class);
                    bullet.setShooter(p);
                    bullet.setVelocity(p.getLocation().getDirection().multiply(4.5));
                    bullet.setDamage(DamageManager.damage("Damage.HK417.HK"));
                    p.getWorld().playSound(p.getLocation(), "kiwisguns:guns.hk417.shot", 10.0F, 1.0F);

                    // 🔁 Nach jedem Schuss nachladen (wenn aktiviert)
                    if (SettingsManager.getbo("Guns.Reload")) {
                        if (hasAmmo(p)) {
                            startReload(p);
                        } else {
                            // keine Munition mehr
                            p.spigot().sendMessage(ChatMessageType.ACTION_BAR,
                                    TextComponent.fromLegacyText(ChatColor.DARK_RED + "Out of Ammo!"));
                            p.getWorld().playSound(p.getLocation(), Sound.BLOCK_NOTE_BLOCK_HAT, 10.0F, 1.0F);
                        }
                    }

                } else {
                    // keine Munition
                    p.spigot().sendMessage(ChatMessageType.ACTION_BAR,
                            TextComponent.fromLegacyText(ChatColor.DARK_RED + "Out of Ammo!"));
                    p.getWorld().playSound(p.getLocation(), Sound.BLOCK_NOTE_BLOCK_HAT, 10.0F, 1.0F);
                }
            }
        }

        // 🔭 Zoom-Toggle (linksklick)
        if (e.getAction() == Action.LEFT_CLICK_AIR || e.getAction() == Action.LEFT_CLICK_BLOCK) {
            if (p.getItemInHand().getItemMeta().getDisplayName().equals(ChatColor.GOLD + "HK417")) {
                if (aktiv.contains(p)) {
                    // Zoom deaktivieren
                    p.getInventory().setHelmet(null);
                    p.setWalkSpeed(0.2F);
                    removeJumpEffect(p);
                    aktiv.remove(p);
                    if (helmsave.containsKey(p)) {
                        p.getInventory().setHelmet(helmsave.get(p));
                        helmsave.remove(p);
                    }
                } else {
                    // Zoom aktivieren
                    aktiv.add(p);
                    p.setWalkSpeed(-0.95F);
                    addJumpEffect(p);
                    ItemStack helm = p.getInventory().getHelmet();
                    if (helm != null) helmsave.put(p, helm);
                    ItemStack pumpkin = new ItemStack(Material.CARVED_PUMPKIN);
                    p.getInventory().setHelmet(pumpkin);
                }
            }
        }
    }

    /** 🔫 Entfernt 1 Patrone "(7,62 x 51mm round)" */
    private boolean removeAmmo(Player p) {
        for (int i = 0; i < p.getInventory().getSize(); i++) {
            ItemStack item = p.getInventory().getItem(i);
            if (item == null) continue;
            ItemMeta meta = item.getItemMeta();
            if (meta == null) continue;

            if ("(7,62 x 51mm round)".equalsIgnoreCase(ChatColor.stripColor(meta.getDisplayName()))) {
                int newAmount = item.getAmount() - 1;
                if (newAmount > 0) {
                    item.setAmount(newAmount);
                    p.getInventory().setItem(i, item);
                } else {
                    p.getInventory().setItem(i, null);
                }
                p.updateInventory();
                return true;
            }
        }
        return false;
    }

    /** 🔍 Prüft, ob der Spieler noch Munition hat */
    private boolean hasAmmo(Player p) {
        for (ItemStack item : p.getInventory().getContents()) {
            if (item == null || item.getItemMeta() == null) continue;
            if ("(7,62 x 51mm round)".equalsIgnoreCase(ChatColor.stripColor(item.getItemMeta().getDisplayName()))) {
                return true;
            }
        }
        return false;
    }

    /** 🔁 Startet Reload (3 Sekunden) */
    private void startReload(Player p) {
        reloading.put(p.getUniqueId(), true);
        p.spigot().sendMessage(ChatMessageType.ACTION_BAR,
                TextComponent.fromLegacyText(ChatColor.YELLOW + "🔄 Reloading..."));
        p.getWorld().playSound(p.getLocation(), Sound.BLOCK_PISTON_EXTEND, 1.0F, 1.0F);

        Bukkit.getScheduler().runTaskLater(main.getPlugin(main.class), () -> {
            reloading.put(p.getUniqueId(), false);
            p.spigot().sendMessage(ChatMessageType.ACTION_BAR,
                    TextComponent.fromLegacyText(ChatColor.GREEN + "✅ Reloaded!"));
            p.getWorld().playSound(p.getLocation(), Sound.BLOCK_PISTON_CONTRACT, 1.0F, 1.0F);
        }, 3 * 10L);
    }

    private void addJumpEffect(Player p) {
        if (Ver.contains("1.20.4")) {
            p.addPotionEffect(new PotionEffect(PotionEffectType.getByName("JUMP"), Integer.MAX_VALUE, 200));
        } else if (Ver.contains("1.21")) {
            p.addPotionEffect(new PotionEffect(PotionEffectType.getByName("JUMP_BOOST"), Integer.MAX_VALUE, 200));
        }
    }

    private void removeJumpEffect(Player p) {
        if (Ver.contains("1.20.4")) {
            p.removePotionEffect(PotionEffectType.getByName("JUMP"));
        } else if (Ver.contains("1.21")) {
            p.removePotionEffect(PotionEffectType.getByName("JUMP_BOOST"));
        }
    }

    @EventHandler
    public void onItemHeld(PlayerItemHeldEvent e) {
        Player p = e.getPlayer();
        if (!aktiv.contains(p)) return;
        if (p.getInventory().getItemInMainHand() == null) return;
        if (!p.getInventory().getItemInMainHand().getItemMeta().getDisplayName().equals(ChatColor.GOLD + "HK417")) {
            p.getInventory().setHelmet(null);
            p.setWalkSpeed(0.2F);
            removeJumpEffect(p);
            aktiv.remove(p);
            if (helmsave.containsKey(p)) {
                p.getInventory().setHelmet(helmsave.get(p));
                helmsave.remove(p);
            }
        }
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onDeath(PlayerDeathEvent e) {
        Player p = e.getEntity();
        if (aktiv.contains(p)) {
            aktiv.remove(p);
            p.setWalkSpeed(0.2F);
        }
        if (helmsave.containsKey(p)) {
            p.getInventory().setHelmet(helmsave.get(p));
            helmsave.remove(p);
        }
    }
}
