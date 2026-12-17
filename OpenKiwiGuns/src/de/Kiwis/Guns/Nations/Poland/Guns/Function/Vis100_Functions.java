package de.Kiwis.Guns.Nations.Poland.Guns.Function;

import de.Kiwis.Guns.Config.Damage.DamageManager;
import de.Kiwis.Guns.Config.Permissions.PermissionsManager;
import de.Kiwis.Guns.Config.Settings.SettingsManager;
import de.Kiwis.Main.main;
import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Sound;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.HashMap;
import java.util.UUID;

public class Vis100_Functions implements Listener {

    private final HashMap<UUID, Integer> shotsFired = new HashMap<>();
    private final HashMap<UUID, Boolean> reloading = new HashMap<>();

    @SuppressWarnings("deprecation")
    @EventHandler
    public void onInteract(PlayerInteractEvent e) {
        Player p = e.getPlayer();

        if (p.getItemInHand() == null || p.getItemInHand().getItemMeta() == null) return;
        if (!(e.getAction() == Action.RIGHT_CLICK_AIR || e.getAction() == Action.RIGHT_CLICK_BLOCK)) return;

        if (!p.getItemInHand().getItemMeta().getDisplayName().equals(ChatColor.GOLD + "FB Vis100")) return;

        // 🔒 Nachlade-Sperre
        if (reloading.getOrDefault(p.getUniqueId(), false)) {
            p.spigot().sendMessage(ChatMessageType.ACTION_BAR,
                    TextComponent.fromLegacyText(ChatColor.RED + "🔄 Nachladen..."));
            return;
        }

        // 🔑 Berechtigung prüfen
        if (SettingsManager.getbo("Setting.General.Permissions")) {
            if (!p.hasPermission(PermissionsManager.get("Permission.Vis100.Vis.Vis_Use"))) {
                p.sendMessage(main.perm);
                return;
            }
        }

        // 🔫 Munition entfernen
        boolean removed = removeAmmo(p);

        if (removed) {
            // Projektil abfeuern
            Arrow bullet = p.getWorld().spawn(p.getEyeLocation(), Arrow.class);
            bullet.setShooter(p);
            bullet.setVelocity(p.getLocation().getDirection().multiply(4.5));
            bullet.setDamage(DamageManager.damage("Damage.Vis100.Vis"));

            p.getWorld().playSound(p.getLocation(), "kiwisguns:guns.vis100.shot", 10.0F, 1.0F);

            // 🔢 Schüsse zählen (nur bei aktiviertem Reload)
            if (SettingsManager.getbo("Guns.Reload")) {
                int count = shotsFired.getOrDefault(p.getUniqueId(), 0) + 1;
                shotsFired.put(p.getUniqueId(), count);

                // Nach 9 Schüssen nachladen (nur wenn noch Munition vorhanden)
                if (count >= 9) {
                    if (hasAmmo(p)) {
                        startReload(p);
                    } else {
                        p.spigot().sendMessage(ChatMessageType.ACTION_BAR,
                                TextComponent.fromLegacyText(ChatColor.DARK_RED + "Out of Ammo!"));
                        p.getWorld().playSound(p.getLocation(), Sound.BLOCK_NOTE_BLOCK_HAT, 10.0F, 1.0F);
                        shotsFired.put(p.getUniqueId(), 0);
                    }
                }
            }

        } else {
            // Keine Munition
            p.spigot().sendMessage(ChatMessageType.ACTION_BAR,
                    TextComponent.fromLegacyText(ChatColor.DARK_RED + "Out of Ammo!"));
            p.getWorld().playSound(p.getLocation(), Sound.BLOCK_NOTE_BLOCK_HAT, 10.0F, 1.0F);
        }
    }

    /** Entfernt genau 1x "9x19mm round" aus dem Inventar */
    private boolean removeAmmo(Player p) {
        for (int i = 0; i < p.getInventory().getSize(); i++) {
            ItemStack item = p.getInventory().getItem(i);
            if (item == null) continue;
            ItemMeta meta = item.getItemMeta();
            if (meta == null) continue;

            if ("9x19mm round".equalsIgnoreCase(ChatColor.stripColor(meta.getDisplayName()))) {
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

    /** Prüft, ob noch "9x19mm round" im Inventar ist */
    private boolean hasAmmo(Player p) {
        for (ItemStack item : p.getInventory().getContents()) {
            if (item == null || item.getItemMeta() == null) continue;
            if ("9x19mm round".equalsIgnoreCase(ChatColor.stripColor(item.getItemMeta().getDisplayName()))) {
                return true;
            }
        }
        return false;
    }

    /** Startet Reload (3 Sekunden) */
    private void startReload(Player p) {
        reloading.put(p.getUniqueId(), true);
        shotsFired.put(p.getUniqueId(), 0);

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
}
