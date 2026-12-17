package de.Kiwis.Survival.Merchant;

import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.*;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockPlaceEvent;

public class MerchantSpawnSurvival implements Listener {
    @EventHandler
    public void onPlace(BlockPlaceEvent e) {
        if (e.getBlockPlaced().getType().equals(Material.DIAMOND_BLOCK)) {
            Location loc = e.getBlock().getLocation();
            loc.setY(loc.getY() - 1);
            if (loc.getBlock().getType().equals(Material.TNT)) {




                boolean success = VillagerCreator.spawnCustomVillager(loc.getWorld(), loc.getX(), loc.getY(), loc.getZ());
                if (!success) return;
                e.getBlock().setType(Material.AIR);
                loc.getBlock().setType(Material.AIR);

                for (Player a : Bukkit.getOnlinePlayers()) {

                    String message = ChatColor.DARK_RED + "An Weapons Merchant showed up";
                    a.spigot().sendMessage(ChatMessageType.ACTION_BAR, TextComponent.fromLegacyText(message));
                    a.getWorld().playSound(e.getPlayer().getLocation(), Sound.ENTITY_WITHER_SPAWN, 10.0F,
                            1.0F);
                }
            }
        }
    }
}
