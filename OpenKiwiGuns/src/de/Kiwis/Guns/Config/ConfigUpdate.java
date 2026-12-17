package de.Kiwis.Guns.Config;

import de.Kiwis.Guns.Config.Damage.CreateDamage;
import de.Kiwis.Guns.Config.Info.CreateInfo;
import de.Kiwis.Guns.Config.Permissions.CreatePermissions;
import de.Kiwis.Guns.Config.Recipes.createRecipes;
import de.Kiwis.Guns.Config.Settings.CreateSettings;
import de.Kiwis.Guns.Config.Settings.SettingsManager;
import de.Kiwis.Main.main;
import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class ConfigUpdate implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender s, Command command, String string, String[] strings) {
        if (s instanceof Player) {
            Player p = (Player) s;
            if (SettingsManager.getbo("Setting.General.Permissions")) {
                if (!p.isOp()) {
                    p.sendMessage(main.perm);
                    return false;
                }
            }

                CreatePermissions.DeleteConfig();
                CreateSettings.DeleteSet();
                CreateInfo.DeleteInf();
                CreateDamage.DeleteDamage();
                createRecipes.DeleteConfig();
            //p.sendMessage(main.prefix + "Data is now "+ ChatColor.RED + "deleted");

            String message = "Data is now "+ ChatColor.RED + "deleted";
            p.spigot().sendMessage(ChatMessageType.ACTION_BAR, TextComponent.fromLegacyText(message));
            Bukkit.getScheduler().runTaskLater(main.pl, new Runnable() {
                @Override
                public void run() {
                  //  p.sendMessage(main.prefix + "Data Will be"+ChatColor.YELLOW+" rebuilt...");
                    String message = "Data Will be"+ChatColor.YELLOW+" rebuilt...";
                    p.spigot().sendMessage(ChatMessageType.ACTION_BAR, TextComponent.fromLegacyText(message));
                }
            }, 20L);

            Bukkit.getScheduler().runTaskLater(main.pl, new Runnable() {
                @Override
                public void run() {

                    CreatePermissions.CreatePermissions();
                    CreateSettings.CreateSettings();
                    CreateDamage.CreateDamage();
                    CreateInfo.CreateInfo();
                    createRecipes.CreateRecipes();

                   // p.sendMessage(main.prefix + "Data has been"+ChatColor.GREEN+" Updated!");
                   String message = "Data has been"+ChatColor.GREEN+" Updated!";
                    p.spigot().sendMessage(ChatMessageType.ACTION_BAR, TextComponent.fromLegacyText(message));
                }
            },60L);
                //Bukkit.getServer().reload();
            }

        return true;
    }
}
