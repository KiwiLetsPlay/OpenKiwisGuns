package de.Kiwis.Guns.Listener;

import de.Kiwis.Guns.Config.Settings.SettingsManager;
import de.Kiwis.Main.main;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

import java.util.Collection;

public class JoinListener implements Listener {
	@EventHandler
	public void onJoin(PlayerJoinEvent e) {
		Player p = e.getPlayer();
		if (SettingsManager.getbo("Setting.General.ResourcePack-Enable")) {
			p.setResourcePack(SettingsManager.get("Setting.General.ResourcePack"));

		}

		if (SettingsManager.getbo("Settings.General.StandardMessage")) {
			p.sendMessage("___________________" + ChatColor.WHITE + "[" + ChatColor.RED + "Kiwi's Gun's" + ChatColor.WHITE + "]" + "_________________");
			p.sendMessage(ChatColor.WHITE + "                               Version: \n                                 " + ChatColor.GOLD + Bukkit.getPluginManager().getPlugin("KiwisGuns").getDescription().getVersion() + "\n");
			p.sendMessage(ChatColor.WHITE + "                               Creators: \n                " + ChatColor.GOLD + "KiwiLetsPlay | Timkru | Minimigamer\n");
			p.sendMessage(ChatColor.GOLD + "Check The new KiwiPedia on https://kiwiletsplay.de");
			p.sendMessage("______________________________________________");

		}

	}
}
