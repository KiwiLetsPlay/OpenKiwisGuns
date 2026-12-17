package de.Kiwis.Guns.Nations.Russia.Guns.Function;

import de.Kiwis.Guns.Config.Permissions.PermissionsManager;
import de.Kiwis.Guns.Config.Settings.SettingsManager;
import de.Kiwis.Main.main;
import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.*;
import org.bukkit.entity.Player;
import org.bukkit.entity.Snowball;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.HashMap;
import java.util.UUID;

public class RG6_Function implements Listener {

    private final HashMap<UUID, Integer> shotsFired = new HashMap<>();
    private final HashMap<UUID, Boolean> reloading = new HashMap<>();
    private final HashMap<UUID, Long> lastClick = new HashMap<>();

    @SuppressWarnings("deprecation")
    @EventHandler
    public void onClick(PlayerInteractEvent e) {
        Player p = e.getPlayer();

        // Kein Item in Hand oder falsches Item
        if (p.getItemInHand() == null || p.getItemInHand().getItemMeta() == null) return;
        if (!p.getInventory().getItemInMainHand().getItemMeta().getDisplayName().equals(ChatColor.GOLD + "RG6")) return;
        if (e.getAction() != Action.RIGHT_CLICK_AIR && e.getAction() != Action.RIGHT_CLICK_BLOCK) return;

        // Doppelklick-Filter
        long now = System.currentTimeMillis();
        if (lastClick.containsKey(p.getUniqueId()) && now - lastClick.get(p.getUniqueId()) < 150) return;
        lastClick.put(p.getUniqueId(), now);

        // Nachlade-Sperre prüfen
        if (reloading.getOrDefault(p.getUniqueId(), false)) {
            p.spigot().sendMessage(ChatMessageType.ACTION_BAR,
                    TextComponent.fromLegacyText(ChatColor.RED + "🔄 Nachladen..."));
            return;
        }

        // Berechtigungen prüfen
        if (SettingsManager.getbo("Setting.General.Permissions")) {
            if (!p.hasPermission(PermissionsManager.get("Permission.RG6.RG_Use"))) {
                p.sendMessage(main.perm);
                return;
            }
        }

        // Munition entfernen
        boolean removed = removeAmmo(p);

        if (removed) {
            // Projektil abfeuern
            Snowball grenade = p.getWorld().spawn(p.getEyeLocation(), Snowball.class);
            grenade.setCustomName("RG6");
            grenade.setShooter(p);
            grenade.setVelocity(p.getLocation().getDirection().multiply(1.6));

            p.getWorld().playSound(p.getLocation(), "kiwisguns:guns.rg6.shot", 10.0F, 1.0F);

            // 🔢 Schüsse zählen (nur bei aktivem Reload)
            if (SettingsManager.getbo("Guns.Reload")) {
                int count = shotsFired.getOrDefault(p.getUniqueId(), 0) + 1;
                shotsFired.put(p.getUniqueId(), count);

                // Nach 6 Schüssen nachladen (nur wenn noch Munition vorhanden)
                if (count >= 6) {
                    if (hasAmmo(p)) {
                        startReload(p);
                    } else {
                        p.spigot().sendMessage(ChatMessageType.ACTION_BAR,
                                TextComponent.fromLegacyText(ChatColor.DARK_RED + "Out of Ammo!"));
                        p.getWorld().playSound(p.getLocation(), Sound.BLOCK_NOTE_BLOCK_HAT, 10.0F, 1.0F);
                        shotsFired.put(p.getUniqueId(), 0); // Reset trotzdem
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

    /**
     * Entfernt genau 1 "40 mm"-Granate aus dem Inventar
     */
    private boolean removeAmmo(Player p) {
        for (int i = 0; i < p.getInventory().getSize(); i++) {
            ItemStack item = p.getInventory().getItem(i);
            if (item == null) continue;
            ItemMeta meta = item.getItemMeta();
            if (meta == null) continue;

            // robust, farbunabhängig
            if ("40 mm".equalsIgnoreCase(ChatColor.stripColor(meta.getDisplayName()))) {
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

    /**
     * Prüft, ob der Spieler noch mindestens eine "40 mm" im Inventar hat
     */
    private boolean hasAmmo(Player p) {
        for (ItemStack item : p.getInventory().getContents()) {
            if (item == null || item.getItemMeta() == null) continue;
            if ("40 mm".equalsIgnoreCase(ChatColor.stripColor(item.getItemMeta().getDisplayName()))) {
                return true;
            }
        }
        return false;
    }

    /**
     * Startet den Nachladevorgang (3 Sekunden)
     */
    private void startReload(Player p) {
        reloading.put(p.getUniqueId(), true);
        shotsFired.put(p.getUniqueId(), 0);

        p.spigot().sendMessage(ChatMessageType.ACTION_BAR,
                TextComponent.fromLegacyText(ChatColor.YELLOW + "🔄 Reloading..."));
        p.getWorld().playSound(p.getLocation(), Sound.BLOCK_PISTON_EXTEND, 1.0F, 1.0F);

        // 3 Sekunden warten
        Bukkit.getScheduler().runTaskLater(main.getPlugin(main.class), () -> {
            reloading.put(p.getUniqueId(), false);
            p.spigot().sendMessage(ChatMessageType.ACTION_BAR,
                    TextComponent.fromLegacyText(ChatColor.GREEN + "✅ Reloaded!"));
            p.getWorld().playSound(p.getLocation(), Sound.BLOCK_PISTON_CONTRACT, 1.0F, 1.0F);
        }, 3 * 10L);
    }
}
