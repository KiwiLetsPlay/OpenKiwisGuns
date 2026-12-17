package de.Kiwis.Guns.Nations.Austria.Guns.Function;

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

public class Glock17_Functions implements Listener {

    private final HashMap<UUID, Integer> shotsFired = new HashMap<>();
    private final HashMap<UUID, Boolean> reloading = new HashMap<>();

    @SuppressWarnings("deprecation")
    @EventHandler
    public void onInteract(PlayerInteractEvent e) {
        Player p = e.getPlayer();

        if (p.getItemInHand() == null || p.getItemInHand().getItemMeta() == null) return;
        if (!(e.getAction() == Action.RIGHT_CLICK_AIR || e.getAction() == Action.RIGHT_CLICK_BLOCK)) return;

        if (!p.getItemInHand().getItemMeta().getDisplayName().equals(ChatColor.GOLD + "Glock-17")) return;

        // 🔒 Nachlade-Sperre
        if (reloading.getOrDefault(p.getUniqueId(), false)) {
            p.spigot().sendMessage(ChatMessageType.ACTION_BAR,
                    TextComponent.fromLegacyText(ChatColor.RED + "🔄 Nachladen..."));
            return;
        }

        // 🔑 Berechtigung prüfen
        if (SettingsManager.getbo("Setting.General.Permissions")) {
            if (!p.hasPermission(PermissionsManager.get("Permission.Glock17.Glock_Use"))) {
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
            bullet.setDamage(DamageManager.damage("Damage.Glock17.Glock"));
            p.getWorld().playSound(p.getLocation(), "kiwisguns:guns.glock17.shot", 10.0F, 1.0F);

            // 🔢 Zähler für Nachladen
            if (SettingsManager.getbo("Guns.Reload")) {
                int count = shotsFired.getOrDefault(p.getUniqueId(), 0) + 1;
                shotsFired.put(p.getUniqueId(), count);

                if (count >= 9) { // 🔫 Nach 9 Schuss nachladen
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

    /** 🔻 Entfernt 1x "9x19mm round" */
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

    /** 💡 Prüft, ob der Spieler noch Munition hat */
    private boolean hasAmmo(Player p) {
        for (ItemStack item : p.getInventory().getContents()) {
            if (item == null || item.getItemMeta() == null) continue;
            if ("9x19mm round".equalsIgnoreCase(ChatColor.stripColor(item.getItemMeta().getDisplayName()))) {
                return true;
            }
        }
        return false;
    }

    /** 🔁 Startet 3 Sekunden Nachladevorgang */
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
