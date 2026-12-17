package de.Kiwis.Guns.Inventorys;

import de.Kiwis.Guns.Config.Permissions.PermissionsManager;
import org.bukkit.*;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.BannerMeta;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;


import java.util.ArrayList;
import java.util.List;

public class MainMenu_Inv {
	public static Inventory inv(Player p) {
		Inventory inv1 = Bukkit.createInventory(null, 9 * 4,  ChatColor.RED + "Kiwi's Guns" + ChatColor.GRAY + " >>> " + ChatColor.DARK_GRAY + "MainMenu");


		//Locked
		ItemStack empty = new ItemStack(Material.RED_STAINED_GLASS_PANE);
		ItemMeta empty_meta = empty.getItemMeta();
		empty_meta.setDisplayName(ChatColor.RED + "Locked");
		empty.setItemMeta(empty_meta);

		//Empty
		ItemStack empty1 = new ItemStack(Material.BLACK_STAINED_GLASS_PANE);
		ItemMeta empty1_meta = empty1.getItemMeta();
		empty1_meta.setDisplayName(" ");
		empty1.setItemMeta(empty1_meta);
		//Empty_White
		ItemStack empty_white = new ItemStack(Material.WHITE_STAINED_GLASS_PANE);
		ItemMeta empty_white_meta = empty_white.getItemMeta();
		empty_white_meta.setDisplayName(" ");
		empty_white.setItemMeta(empty_white_meta);

		//Textures

		ItemStack Chest_Texture = new ItemStack(Material.WHITE_BANNER);
		ItemMeta Chest_Texture_meta = Chest_Texture.getItemMeta();
		Chest_Texture_meta.setCustomModelData(11);
		Chest_Texture_meta.setDisplayName(ChatColor.GOLD + "Get The ResourcePack");
		List<String> Lore12 = new ArrayList<>();
		Lore12.add("Left click = Install Ingame");
		Lore12.add("Right click = Install Extern (if ingame Doesn't work)");
		Chest_Texture_meta.setLore(Lore12);
		Lore12.clear();
		Chest_Texture.setItemMeta(Chest_Texture_meta);


		//Armor

		ItemStack Armor = new ItemStack(Material.WHITE_BANNER);
		ItemMeta Armor_Meta = Armor.getItemMeta();
		Armor_Meta.setCustomModelData(12);
		Armor_Meta.setDisplayName(ChatColor.GRAY + "Armor");
		Armor.setItemMeta(Armor_Meta);

		//Support

		ItemStack Support = new ItemStack(Material.WHITE_BANNER);
		ItemMeta Support_Meta = Support.getItemMeta();
		Support_Meta.setCustomModelData(13);
		Support_Meta.setDisplayName(ChatColor.BLUE + "Support");
		List<String> Lore0 = new ArrayList<>();
		Lore0.add(ChatColor.LIGHT_PURPLE + "LeftClick: " + ChatColor.GOLD + "Discord Server");
		Lore0.add(ChatColor.LIGHT_PURPLE + "RightClick: " + ChatColor.GOLD + "Spigot Discussion");
		Support_Meta.setLore(Lore0);
		Lore0.clear();
		Support.setItemMeta(Support_Meta);

		//Website
		ItemStack Website = new ItemStack(Material.WHITE_BANNER);
		ItemMeta Website_Meta = Website.getItemMeta();
		Website_Meta.setCustomModelData(14);
		Website_Meta.setDisplayName(ChatColor.GOLD + "Website");
		Website.setItemMeta(Website_Meta);

		//Germany

		ItemStack Germany = new ItemStack(Material.WHITE_BANNER);
		ItemMeta Germany_Meta = (BannerMeta) Germany.getItemMeta();

		Germany_Meta.setCustomModelData(1);

		Germany_Meta.setDisplayName(ChatColor.BLACK + "Ge" + ChatColor.RED + "rma" + ChatColor.YELLOW + "ny");

		List<String> Lore1 = new ArrayList<>();
		Lore1.add(ChatColor.GRAY + "Available:");
		Lore1.add(ChatColor.GRAY + "[Rifle]");
		if (p.hasPermission(PermissionsManager.get("Permission.HK417.HK_Gun"))) {
			Lore1.add(ChatColor.GRAY + "- HK417");
		}
		Lore1.add(ChatColor.GRAY + "[Submachine gun]");
		if (p.hasPermission("Permission.MP7.MP_Gun")) {
			Lore1.add(ChatColor.GRAY + "-MP7 ");
		}
		Germany_Meta.setLore(Lore1);

		Germany.setItemMeta(Germany_Meta);


		//Austria

		ItemStack Austria = new ItemStack(Material.WHITE_BANNER);
		ItemMeta Austria_Meta = Austria.getItemMeta();
		Austria_Meta.setCustomModelData(5);
		Austria_Meta.setDisplayName(ChatColor.RED + "Au" + ChatColor.WHITE + "str" + ChatColor.RED + "ia");
		List<String> Lore2 = new ArrayList<>();
		Lore2.add(ChatColor.GRAY + "Available:");
		Lore2.add(ChatColor.GRAY + "[HandGun]");
		if (p.hasPermission(PermissionsManager.get("Permission.Glock17.Glock_Gun"))) {
			Lore2.add(ChatColor.GRAY + "- Glock17");
		}
		Austria_Meta.setLore(Lore2);
		Lore2.clear();
		Austria.setItemMeta(Austria_Meta);

		//Russia
		ItemStack Russia = new ItemStack(Material.WHITE_BANNER);
		ItemMeta Russia_Meta = Russia.getItemMeta();
		Russia_Meta.setCustomModelData(2);
		Russia_Meta.setDisplayName(ChatColor.WHITE + "Ru" + ChatColor.BLUE + "ss" + ChatColor.RED + "ia");
		List<String> Lore3 = new ArrayList<>();
		Lore3.add(ChatColor.GRAY + "Available:");
		Lore3.add(ChatColor.GRAY + "[Assault rifle]");
		if (p.hasPermission(PermissionsManager.get("Permission.Ak47.AK_Gun"))) {
			Lore3.add(ChatColor.GRAY + "- Ak47");
		}
		Russia_Meta.setLore(Lore3);
		Lore3.clear();
		Russia.setItemMeta(Russia_Meta);

		//USA
		ItemStack USA = new ItemStack(Material.WHITE_BANNER);
		ItemMeta USA_Meta = USA.getItemMeta();
		USA_Meta.setCustomModelData(8);
		USA_Meta.setDisplayName(ChatColor.WHITE + "U" + ChatColor.BLUE + "S" + ChatColor.RED + "A");
		List<String> Lore4 = new ArrayList<>();
		Lore4.add(ChatColor.GRAY + "Available:");
		Lore4.add(ChatColor.GRAY + "[Shotgun]");
		if (p.hasPermission(PermissionsManager.get("Permission.Remington870.Remington_Gun"))) {
			Lore4.add(ChatColor.GRAY + "- Remington870");
		}
		Lore4.add(ChatColor.GRAY + "[Grenade]");
		if (p.hasPermission(PermissionsManager.get("Permission.MK2.MK_Grande"))) {
			Lore4.add(ChatColor.GRAY + "- MK2");
		}
		USA_Meta.setLore(Lore4);
		Lore4.clear();
		USA.setItemMeta(USA_Meta);

		//France

		ItemStack France = new ItemStack(Material.WHITE_BANNER);
		ItemMeta France_meta = France.getItemMeta();
		France_meta.setCustomModelData(3);
		France_meta.setDisplayName(ChatColor.BLUE + "Fr" + ChatColor.WHITE + "an" + ChatColor.RED + "ce");
		List<String> Lore5 = new ArrayList<>();
		Lore5.add(ChatColor.GRAY + "Available:");
		Lore5.add(ChatColor.GRAY + "[Assault rifle]");
		if (p.hasPermission(PermissionsManager.get("Permission.FamasF1.Famas_Gun"))) {
			Lore5.add(ChatColor.GRAY + "- FamasF1");
		}
		France_meta.setLore(Lore5);
		Lore5.clear();
		France.setItemMeta(France_meta);

		//Macedonia
		ItemStack Macedonia = new ItemStack(Material.WHITE_BANNER);
		ItemMeta Macedonia_Meta = Macedonia.getItemMeta();
		Macedonia_Meta.setCustomModelData(4);
		Macedonia_Meta.setDisplayName(ChatColor.YELLOW + "Mac" + ChatColor.RED + "edo" + ChatColor.YELLOW + "nia");
		List<String> Lore6 = new ArrayList<>();
		Lore6.add(ChatColor.GRAY + "Available:");
		Lore6.add(ChatColor.GRAY + "[Antipersonnel mine]");
		if (p.hasPermission(PermissionsManager.get("Permissions.PMA2.PMA_Mine"))) {
			Lore6.add(ChatColor.GRAY + "- PMA2");
		}
		Macedonia_Meta.setLore(Lore6);
		Lore6.clear();
		Macedonia.setItemMeta(Macedonia_Meta);

		//Poland
		ItemStack Poland = new ItemStack(Material.WHITE_BANNER);
		ItemMeta Poland_Meta = Poland.getItemMeta();
		Poland_Meta.setCustomModelData(7);
		Poland_Meta.setDisplayName(ChatColor.WHITE + "Pol" + ChatColor.RED + "and");
		List<String> Lore7 = new ArrayList<>();
		Lore7.add(ChatColor.GRAY + "Available:");
		Lore7.add(ChatColor.GRAY + "[Semi-automatic pistol]");
		if (p.hasPermission(PermissionsManager.get("Permission.Vis100.Vis_Gun"))) {
			Lore7.add(ChatColor.GRAY + "- Vis100");
		}
		Poland_Meta.setLore(Lore7);
		Lore7.clear();
		Poland.setItemMeta(Poland_Meta);

		//UnitedKingdom
		ItemStack UK = new ItemStack(Material.WHITE_BANNER);
		ItemMeta UK_Meta = UK.getItemMeta();
		UK_Meta.setCustomModelData(6);
		UK_Meta.setDisplayName(ChatColor.BLUE + "Unite" + ChatColor.RED + "dkin" + ChatColor.WHITE + "gdom");
		List<String> Lore8 = new ArrayList<>();
		Lore8.add(ChatColor.GRAY + "Available:");

		UK_Meta.setLore(Lore8);
		Lore8.clear();
		UK.setItemMeta(UK_Meta);
		//Ammo Menu
		ItemStack Ammo = new ItemStack(Material.BROWN_DYE);
		ItemMeta Ammo_Meta = Ammo.getItemMeta();
		Ammo_Meta.setDisplayName(ChatColor.GRAY + "Ammo Menu");
		Ammo_Meta.setCustomModelData(13);
		Ammo.setItemMeta(Ammo_Meta);

		//Crafting Table
		ItemStack Crafting_Table = new ItemStack(Material.CRAFTING_TABLE);
		ItemMeta Crafting_Table_Meta = Crafting_Table.getItemMeta();
		Crafting_Table_Meta.setDisplayName(ChatColor.GRAY + "Crafting Recipes");
		Crafting_Table.setItemMeta(Crafting_Table_Meta);


		//Profile
		ItemStack Profile = new ItemStack(Material.PLAYER_HEAD);
		SkullMeta skullMeta = (SkullMeta) Profile.getItemMeta();
		skullMeta.setOwningPlayer(p); // setzt den Besitzer auf den Spieler

// Setze den Anzeigenamen
		skullMeta.setDisplayName("Name: " + p.getDisplayName() + " (Beta)");

// Baue die Lore
		List<String> loreProfile = new ArrayList<>();
		loreProfile.add(ChatColor.YELLOW + "ID: " + p.getUniqueId());
		loreProfile.add(ChatColor.WHITE + "________________________________________________");
		loreProfile.add(ChatColor.GRAY + "Health: " + ChatColor.GREEN + p.getHealth() + ChatColor.GRAY + "/" + ChatColor.GREEN + p.getMaxHealth());
		loreProfile.add(ChatColor.GRAY + "Level: " + ChatColor.GREEN + p.getLevel() + ChatColor.GRAY + " | Exp: " + ChatColor.GREEN + p.getExp());

		if (p.getKiller() == null) {
			loreProfile.add(ChatColor.GRAY + "Lastkiller: " + ChatColor.RED + "Nobody killed you!");
		} else {
			loreProfile.add(ChatColor.GRAY + "Lastkiller: " + ChatColor.GREEN + p.getKiller().getName());
		}

		if (p.getBedSpawnLocation() == null) {
			loreProfile.add(ChatColor.GRAY + "BedSpawnLocation: " + ChatColor.RED + "You don't have a Bed!");
		} else {
			loreProfile.add(ChatColor.GRAY + "BedSpawnLocation: " + ChatColor.GREEN +
					"X=" + p.getBedSpawnLocation().getBlockX() +
					" Y=" + p.getBedSpawnLocation().getBlockY() +
					" Z=" + p.getBedSpawnLocation().getBlockZ());
		}

		loreProfile.add(ChatColor.GRAY + "Location: " +
				"X=" + ChatColor.GREEN + p.getLocation().getBlockX() +
				ChatColor.GRAY + " Y=" + ChatColor.GREEN + p.getLocation().getBlockY() +
				ChatColor.GRAY + " Z=" + ChatColor.GREEN + p.getLocation().getBlockZ());


// Lore setzen und Meta anwenden
		skullMeta.setLore(loreProfile);
		Profile.setItemMeta(skullMeta);






		for (int i = 0; i < 36; i++) {
			switch (i) {
				case 0:
					inv1.setItem(i,Russia);
					break;
				case 1:
					inv1.setItem(i, Macedonia);
					break;
				case 2:
					inv1.setItem(i,Germany);
					break;
				case 3:
					inv1.setItem(i,France);
					break;
				case 4:
					inv1.setItem(i,Austria);
					break;
				case 5:
					inv1.setItem(i,UK);
					break;
				case 6:
					inv1.setItem(i,empty1);
					break;
				case 7:
					inv1.setItem(i,empty_white);
					break;
				case 8:
					inv1.setItem(i,Chest_Texture);
					break;
				case 9:
					inv1.setItem(i,Poland);
					break;
				case 10:
					inv1.setItem(i,USA);
					break;
				case 15:
					inv1.setItem(i,empty1);
					break;
				case 16:
					inv1.setItem(i,empty_white);
					break;
				case 17:
					inv1.setItem(i,Armor);
					break;
				case 27:
					inv1.setItem(i,Profile);
					break;
				case 18:
					inv1.setItem(i,empty1);
					break;
				case 19:
					inv1.setItem(i,empty1);
					break;
				case 20:
					inv1.setItem(i,empty1);
					break;
				case 21:
					inv1.setItem(i,empty1);
					break;
				case 22:
					inv1.setItem(i,empty1);
					break;
				case 23:
					inv1.setItem(i,empty1);
					break;
				case 24:
					inv1.setItem(i,empty1);
					break;
				case 25:
					inv1.setItem(i,empty_white);
					break;
				case 26:
					inv1.setItem(i,Support);
					break;
				case 28:
					inv1.setItem(i,empty1);
					break;
				case 30:
					inv1.setItem(i,Crafting_Table);
					break;
				case 31:
					inv1.setItem(i,empty1);
					break;
				case 32:
					inv1.setItem(i,empty1);
					break;
				case 34:
					inv1.setItem(i,empty_white);
					break;
				case 29:
					inv1.setItem(i,empty1);
					break;
				case 33:
					inv1.setItem(i,Ammo);
					break;
				case 35:
					inv1.setItem(i,Website);
					break;
				default:
					inv1.setItem(i,empty);
					break;
			}
		}
		return inv1;
	}
}