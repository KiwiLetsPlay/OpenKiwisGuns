package de.Kiwis.Guns.Listener;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockPlaceEvent;

public class Blockplacelistener implements Listener {
	@EventHandler
	public void onplace(BlockPlaceEvent e) {
		if (e.getBlock().getType().equals(Material.STRUCTURE_VOID)) {
			
				e.setCancelled(true);
			
		}else if (e.getBlock() == null) {
			Bukkit.getConsoleSender().sendMessage("test");
		}
	}
}
