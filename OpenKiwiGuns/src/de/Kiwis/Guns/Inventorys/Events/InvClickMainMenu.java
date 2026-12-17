package de.Kiwis.Guns.Inventorys.Events;

import de.Kiwis.Guns.Config.Settings.SettingsManager;
import de.Kiwis.Guns.Armour.Inventory.inv;
import de.Kiwis.Main.main;
import org.bukkit.ChatColor;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

import static de.Kiwis.Guns.Nations.Austria.Inventory.inv.inv_Austria;
import static de.Kiwis.Guns.Nations.France.Inventory.inv.inv_France;
import static de.Kiwis.Guns.Nations.Poland.Inventory.inv.inv_Poland;
import static de.Kiwis.Guns.Nations.Russia.Inventory.inv.inv_Russia;
import static de.Kiwis.Guns.Nations.UnitedKingdom.Inventory.inv.inv_UnitedKingdom;


public class InvClickMainMenu implements Listener {

	@EventHandler
	public void onClick(org.bukkit.event.inventory.InventoryClickEvent e) {
		Player p = (Player) e.getWhoClicked();
		if (!e.getView().getTitle().contains(ChatColor.DARK_GRAY + "MainMenu")) {
			return;
		}
		if (e.getCurrentItem()== null || !e.getCurrentItem().hasItemMeta()) {
			return;
		}
		//Textures
		if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.GOLD + "Get The ResourcePack")) {
			if (e.isLeftClick()) {
				p.getWorld().playSound(p.getPlayer().getLocation(), Sound.BLOCK_CHEST_OPEN, 10.0F,
						1.0F);
				p.setResourcePack(SettingsManager.get("Setting.General.ResourcePack"));
				e.setCancelled(true);
			} else if (e.isRightClick()) {
				 p.sendMessage(main.prefix + "Download the texture here: " + SettingsManager.get("Setting.General.ResourcePack"));
				 p.closeInventory();
				 e.setCancelled(true);
			}



		}
		//Armor
		if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.GRAY + "Armor")) {
			p.openInventory(inv.InvArmor());
		}
		//Empty
		if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(" ")) {
			e.setCancelled(true);
		}
		//Locked
		if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.RED + "Locked")) {
			e.setCancelled(true);
		}
		//Support
		if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.BLUE + "Support")) {
			if (e.isLeftClick()) {
				p.sendMessage(main.prefix + "Discord " + "https://discord.com/invite/K23W7AMyZH");
				p.closeInventory();
			}else if (e.isRightClick()) {
				p.sendMessage(main.prefix + "Spigot " + "https://www.spigotmc.org/threads/kiwis-guns.510794/");
				p.closeInventory();
			}
			e.setCancelled(true);
		}
		//Website
		if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.GOLD + "Website")){
			p.sendMessage(main.prefix + "https://kiwiletsplay.de/");
			p.closeInventory();
		}
		//Germany
		if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.BLACK + "Ge" + ChatColor.RED + "rma" + ChatColor.YELLOW + "ny")) {
			p.openInventory(de.Kiwis.Guns.Nations.Germany.Inventory.inv.inv_Germany());
		}
		//Austria
		if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.RED + "Au" + ChatColor.WHITE + "str" + ChatColor.RED + "ia")) {
			p.openInventory(inv_Austria());
		}
		//Russia
		if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.WHITE + "Ru" + ChatColor.BLUE + "ss" + ChatColor.RED + "ia")) {
			p.openInventory(inv_Russia());
		}
		//USA
		if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.WHITE + "U" + ChatColor.BLUE + "S" + ChatColor.RED + "A")) {
			p.openInventory(de.Kiwis.Guns.Nations.USA.Inventory.inv.inv_USA());
		}
		//France
		if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.BLUE + "Fr" + ChatColor.WHITE + "an" + ChatColor.RED + "ce")) {
			p.openInventory(inv_France());
			e.setCancelled(true);
		}
		//Macedonia
		if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.YELLOW + "Mac" + ChatColor.RED + "edo" + ChatColor.YELLOW + "nia")) {
			p.openInventory(de.Kiwis.Guns.Nations.Macedonia.Inventory.inv.inv_Macedonia());
			e.setCancelled(true);
		}
		//Poland
		if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.WHITE + "Pol" + ChatColor.RED + "and")) {
			p.openInventory(inv_Poland());
			e.setCancelled(true);
		}
		if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.BLUE + "Unite" + ChatColor.RED + "dkin" + ChatColor.WHITE + "gdom")) {
			p.openInventory(inv_UnitedKingdom());
			e.setCancelled(true);
		}
		//Profile
		if (e.getCurrentItem().getItemMeta().getDisplayName().contains("Name: ")) {
			e.setCancelled(true);
		}
		if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.GRAY + "Ammo Menu")) {
			p.openInventory(de.Kiwis.Guns.Inventorys.ammo_menu.inv(p));
			e.setCancelled(true);
		}
		if (e.getCurrentItem().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.GRAY + "Crafting Recipes")) {
			p.sendMessage(main.prefix + "You can find all crafting recipes in the wiki: https://kiwiletsplay.de/sites/kiwisguns/help/Crafting.html");
			e.setCancelled(true);
		}

	}
}
