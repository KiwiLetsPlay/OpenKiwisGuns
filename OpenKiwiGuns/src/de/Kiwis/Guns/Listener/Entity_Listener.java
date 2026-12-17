package de.Kiwis.Guns.Listener;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.inventory.ItemStack;

public class Entity_Listener implements Listener {
	 @EventHandler
	    public void ProjectileHit(ProjectileHitEvent event){

			 if (event.getEntity() instanceof Arrow) {
				 Arrow arrow = (Arrow) event.getEntity();
				 arrow.remove();

			 }

	    }


}
