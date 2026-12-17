package de.Kiwis.Guns.Nations.USA.Guns.Function;

import de.Kiwis.Guns.Config.Damage.DamageManager;
import de.Kiwis.Guns.Config.Settings.SettingsManager;
import de.Kiwis.Main.main;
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
import org.bukkit.util.Vector;
import de.Kiwis.Guns.Config.Permissions.PermissionsManager;
import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.TextComponent;

import java.util.HashMap;
import java.util.UUID;

public class Remington870_Functions implements Listener {

    private final HashMap<UUID, Integer> shotsFired = new HashMap<>();
    private final HashMap<UUID, Boolean> reloading = new HashMap<>();

    @SuppressWarnings("deprecation")
    @EventHandler
    public void onInteract(PlayerInteractEvent e) {
        Player p = e.getPlayer();

        if (p.getItemInHand() == null || p.getItemInHand().getItemMeta() == null) return;
        if (!(e.getAction() == Action.RIGHT_CLICK_AIR || e.getAction() == Action.RIGHT_CLICK_BLOCK)) return;

        if (!p.getItemInHand().getItemMeta().getDisplayName().equals(ChatColor.GOLD + "Remington 870")) return;

        // 🔒 Nachlade-Sperre
        if (reloading.getOrDefault(p.getUniqueId(), false)) {
            p.spigot().sendMessage(ChatMessageType.ACTION_BAR,
                    TextComponent.fromLegacyText(ChatColor.RED + "🔄 Nachladen..."));
            return;
        }

        // 🔑 Berechtigungen prüfen
        if (SettingsManager.getbo("Setting.General.Permissions")) {
            if (!p.hasPermission(PermissionsManager.get("Permission.Remington870.Remington_Use"))) {
                p.sendMessage(main.perm);
                return;
            }
        }

        // 🔫 Munition entfernen
        boolean removed = removeAmmo(p);

        if (removed) {
            // mehrere Kugeln (Shotgun-Streuung)
            shootPellets(p);

            // Rückstoß
            Vector recoil = new Vector(p.getLocation().getDirection().getX(), 0, p.getLocation().getDirection().getZ());
            p.setVelocity(recoil.multiply(-0.1));

            // 🔢 Nachladen prüfen (nur wenn aktiviert)
            if (SettingsManager.getbo("Guns.Reload")) {
                int count = shotsFired.getOrDefault(p.getUniqueId(), 0) + 1;
                shotsFired.put(p.getUniqueId(), count);

                if (count >= 8) {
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

    private void shootPellets(Player p) {
        double[] speeds = {1.5, 1.6, 1.4, 1.3, 1.2, 1.1, 1.7};
        for (double speed : speeds) {
            Arrow pellet = p.getWorld().spawn(p.getEyeLocation(), Arrow.class);
            pellet.setShooter(p);
            pellet.setVelocity(p.getLocation().getDirection().multiply(speed));
            pellet.setDamage(DamageManager.damage("Damage.Remington870.Remington"));
        }
        p.getWorld().playSound(p.getLocation(), "kiwisguns:guns.shotgun.shot", 1.0F, 1.0F);
    }

    /** Entfernt genau 1x "12 gauge" aus dem Inventar */
    private boolean removeAmmo(Player p) {
        for (int i = 0; i < p.getInventory().getSize(); i++) {
            ItemStack item = p.getInventory().getItem(i);
            if (item == null) continue;
            ItemMeta meta = item.getItemMeta();
            if (meta == null) continue;

            if ("12 gauge".equalsIgnoreCase(ChatColor.stripColor(meta.getDisplayName()))) {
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

    /** Prüft, ob noch "12 gauge" im Inventar ist */
    private boolean hasAmmo(Player p) {
        for (ItemStack item : p.getInventory().getContents()) {
            if (item == null || item.getItemMeta() == null) continue;
            if ("12 gauge".equalsIgnoreCase(ChatColor.stripColor(item.getItemMeta().getDisplayName()))) {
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
