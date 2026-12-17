package de.Kiwis.Guns.Listener;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;

public class DeathMessage implements Listener {
    @EventHandler
    public void onDeath(PlayerDeathEvent e) {
        if (e.getDeathMessage().contains("blew up")) {
            e.setDeathMessage(e.getEntity().getDisplayName() + " Exploded on an anti-personnel mine =)");
        }
    }
}
