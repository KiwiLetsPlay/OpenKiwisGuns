package de.Kiwis.Guns.Listener;

import de.Kiwis.Main.main;
import de.Kiwis.Main.Server.CheckPingStatusOfURLMain;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;


public class PlayerJoin implements Listener {
    public static void DoNot(){
        for (Player p : Bukkit.getOnlinePlayers()) {
            p.sendMessage(main.prefix + ChatColor.GREEN + " Texture servers are online");
        }
    }
    public static void Do(){
        for (Player p : Bukkit.getOnlinePlayers()) {
            p.sendMessage(main.prefix + ChatColor.GOLD + "Check servers...");
            p.sendMessage(main.prefix + ChatColor.RED + "Servers are currently experiencing a technical issue!");
            p.sendMessage(main.prefix + ChatColor.LIGHT_PURPLE + "Support: https://discord.gg/invite/K23W7AMyZH");
        }
    }
    @EventHandler
    public static void OnJoin(PlayerJoinEvent event) {
        Player p = event.getPlayer();
        try {
            CheckPingStatusOfURLMain.main();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
