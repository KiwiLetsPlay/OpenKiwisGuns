package de.Kiwis.Main;

import java.util.logging.Logger;


import de.Kiwis.Guns.Config.Damage.CreateDamage;
import de.Kiwis.Guns.Config.Info.CreateInfo;
import de.Kiwis.Guns.Config.Recipes.createRecipes;
import de.Kiwis.Guns.Config.Settings.CreateSettings;
import de.Kiwis.Guns.Config.Settings.SettingsManager;
import de.Kiwis.Guns.Listener.UpdateChecker;
import de.Kiwis.Main.Loader.Loader_Listener;
import de.Kiwis.Guns.Nations.France.Guns.CMD.Bullets.Famasf1_Bullet_cmd;
import de.Kiwis.Guns.Nations.France.Guns.CMD.FamasF1_CMD;
import de.Kiwis.Guns.Nations.Germany.Guns.CMD.Bullet.HK_Bullet_CMD;
import de.Kiwis.Guns.Nations.Germany.Guns.CMD.Bullet.MP7_Bullet_CMD;
import de.Kiwis.Guns.Nations.Germany.Guns.CMD.MP7_CMD;
import de.Kiwis.Guns.Nations.Macedonia.Mines.CMD.PMA2_CMD;
import de.Kiwis.Guns.Nations.Poland.Guns.CMD.Vis100_CMD;
import de.Kiwis.Guns.Nations.Russia.Guns.CMD.Bullet.RG6_Bullet_CMD;
import de.Kiwis.Guns.Nations.Russia.Guns.CMD.RG6_CMD;
import de.Kiwis.Guns.Nations.UnitedKingdom.Grenade.L83A1_CMD;
import de.Kiwis.Main.Server.CheckPingStatusOfURLMain;
import de.Kiwis.Guns.Uitls.CMD.Textures;
import de.Kiwis.Guns.Uitls.Fix.Zoom_fix;
import de.Kiwis.Guns.Nations.USA.Granate.mk2_cmd;
import de.Kiwis.Guns.Nations.Russia.Guns.CMD.Bullet.Dev_AK_Bullet_CMD;
import de.Kiwis.Guns.Nations.USA.Guns.CMD.Bullet.Dev_Remington_Bullet_CMD;
import de.Kiwis.Guns.Nations.Austria.Guns.CMD.Bullet.Glock_17_Bullet_CMD;
import de.Kiwis.Guns.Nations.Russia.Guns.CMD.Dev_AK_CMD;
import de.Kiwis.Guns.Nations.USA.Guns.CMD.Dev_Remington_CMD;
import de.Kiwis.Guns.Nations.Austria.Guns.CMD.Glock_17;
import de.Kiwis.Guns.Nations.Germany.Guns.CMD.HK417_CMD;
import de.Kiwis.Guns.Uitls.Guns_inv_open_CMD;
import de.Kiwis.Guns.Config.ConfigUpdate;
import de.Kiwis.Guns.Config.Permissions.CreatePermissions;
import de.Kiwis.Main.Server.PluginReporter;
import de.Kiwis.Survival.Merchant.VillagerSpawn;
import de.Kiwis.Survival.rezepte.Blueprint.Ammo.*;
import de.Kiwis.Survival.rezepte.Blueprint.Guns.*;
import de.Kiwis.Survival.rezepte.bauzunehoer.GunBody;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;

public class main extends JavaPlugin implements Listener {
    public static Plugin pl;


    public static String prefix = ChatColor.WHITE + "[" + ChatColor.RED + "Kiwi's Guns" + ChatColor.WHITE + "] ";
    public static String perm = main.prefix + ChatColor.RED + "You don't have the permission to do that!";
    public static String ItemWebDisable = main.prefix + "This item/Command is under maintence" + "\n" + prefix + "https://kiwiletsplay.de/sites/kiwisguns/service/Gun-ListDEV.php";
    public static String Message = "Kiwi's Guns V2 Update";
    public static String Ver = Bukkit.getServer().getVersion();
    private PluginReporter reporter;




    public void onEnable() {
        pl = this;
        CreatePermissions.CreatePermissions();
        CreateSettings.CreateSettings();
        CreateDamage.CreateDamage();
        CreateInfo.CreateInfo();
        createRecipes.CreateRecipes();
        Bukkit.getScheduler().runTaskLater(pl, new Runnable() {
            @Override
            public void run() {
               if(SettingsManager.getbo("Settings.General.Crafting")) {
                   GunBody.crafting();
                   AK_Blueprint.crafting();
                   RG6_Blueprint.crafting();
                   HK417_Blueprint.crafting();
                   MP7_Blueprint.crafting();
                   Famas_Blueprint.crafting();
                   Glock17_Blueprint.crafting();
                   Smoke_Blueprint.crafting();
                   MK2_Blueprint.crafting();
                   Remington_Blueprint.crafting();
                   VIS_Blueprint.crafting();
                   GlockAmmo_Blueprint.crafting();
                   FamasAmmo_Blueprint.crafting();
                   HKAmmo_Blueprint.crafting();
                   MPammo_Blueprint.crafting();
                   AKAmmo_Blueprint.crafting();
                   RGAmmo_Blueprint.crafting();
                   RemingtonAmmo_Blueprint.crafting();
                   PMA_Blueprint.crafting();
                   MerchantBlueprint.crafting();
               }

            }
        }, 40L); // Verzögert um 1 Sekunde (20 Ticks)


        reporter = new PluginReporter(this); // Plugin-Instanz übergeben
        reporter.sendOnlinePing(); // Sofort Online-Ping senden
        reporter.startKeepAlive(); // Keep-Alive-Mechanismus starten



        Bukkit.getServer().getConsoleSender().sendMessage(prefix + "§f--------------------------------------------------------------------");
        Bukkit.getServer().getConsoleSender().sendMessage(prefix + "§fThis plugin collects the following data for support purposes:");
        Bukkit.getServer().getConsoleSender().sendMessage(prefix + "§f- Server IP address");
        Bukkit.getServer().getConsoleSender().sendMessage(prefix + "§f- Installed plugin version");
        Bukkit.getServer().getConsoleSender().sendMessage(prefix + "§f- Other technical diagnostics (if necessary)");
        Bukkit.getServer().getConsoleSender().sendMessage(prefix + "§eBy installing this plugin, you agree to this data collection.");
        Bukkit.getServer().getConsoleSender().sendMessage(prefix + "§aThe data is NOT shared with third parties.");
        Bukkit.getServer().getConsoleSender().sendMessage(prefix + "§aAccess is restricted to the plugin developers only.");
        Bukkit.getServer().getConsoleSender().sendMessage(prefix + "§7(Data is handled in accordance with applicable privacy laws.");
        Bukkit.getServer().getConsoleSender().sendMessage(prefix + "§f--------------------------------------------------------------------");

        Bukkit.getServer().getConsoleSender().sendMessage(prefix + Message);
        Bukkit.getServer().getConsoleSender().sendMessage(" ,--^----------,--------,-----,-------^--,");
        Bukkit.getServer().getConsoleSender().sendMessage(" | |||||||||   `--------'     |          O");
        Bukkit.getServer().getConsoleSender().sendMessage(" `+---------------------------^----------|");
        Bukkit.getServer().getConsoleSender().sendMessage("   `\\_,-------, _________________________|");
        Bukkit.getServer().getConsoleSender().sendMessage("     / XXXXXX /`|     /   " + ChatColor.GREEN + "Kiwis-Guns");
        Bukkit.getServer().getConsoleSender().sendMessage("    / XXXXXX /  `\\   /   " + ChatColor.GREEN + "Version: " + getDescription().getVersion());
        Bukkit.getServer().getConsoleSender().sendMessage("   / XXXXXX /\\______(  " + ChatColor.GREEN + "by KiwiLetsPlay");
        Bukkit.getServer().getConsoleSender().sendMessage("  / XXXXXX /");
        Bukkit.getServer().getConsoleSender().sendMessage(" / XXXXXX /");
        Bukkit.getServer().getConsoleSender().sendMessage("(________(");
        Bukkit.getServer().getConsoleSender().sendMessage(" `------'");


        Loader_Listener loader = new Loader_Listener();
        loader.Load();




        getCommand("guns.ak").setExecutor(new Dev_AK_CMD());
        getCommand("guns.ak.bullet").setExecutor(new Dev_AK_Bullet_CMD());
        getCommand("guns").setExecutor(new Guns_inv_open_CMD());
        getCommand("guns.remington").setExecutor(new Dev_Remington_CMD());
        getCommand("guns.remington.bullet").setExecutor(new Dev_Remington_Bullet_CMD());
        getCommand("guns.hk").setExecutor(new HK417_CMD());
        getCommand("guns.hk.bullet").setExecutor(new HK_Bullet_CMD());
        getCommand("guns.famasf1").setExecutor(new FamasF1_CMD());
        getCommand("guns.famasf1.bullet").setExecutor(new Famasf1_Bullet_cmd());
        getCommand("utils.zoom.fix").setExecutor(new Zoom_fix());
        getCommand("guns.glock17").setExecutor(new Glock_17());
        getCommand("guns.glock17.bullet").setExecutor(new Glock_17_Bullet_CMD());
        getCommand("explosiv.mk2").setExecutor(new mk2_cmd());
        getCommand("explosiv.pma2").setExecutor(new PMA2_CMD());
        getCommand("FileUpdate").setExecutor(new ConfigUpdate());
        getCommand("guns.mp7").setExecutor(new MP7_CMD());
        getCommand("guns.mp7.bullet").setExecutor(new MP7_Bullet_CMD());
        getCommand("guns.rg6").setExecutor(new RG6_CMD());
        getCommand("guns.rg6.bullet").setExecutor(new RG6_Bullet_CMD());
        getCommand("guns.vis100").setExecutor(new Vis100_CMD());
        getCommand("guns.vis100.bullet").setExecutor(new Glock_17_Bullet_CMD());
        getCommand("explosiv.smoke").setExecutor(new L83A1_CMD());

        getCommand("kiwis.tex").setExecutor(new Textures());
        getCommand("kiwis.merchant").setExecutor(new VillagerSpawn());

        if (SettingsManager.getbo("Settings.General.StandardMessage")) {

            for (Player p : Bukkit.getOnlinePlayers()) {
                p.sendMessage("___________________" + ChatColor.WHITE + "[" + ChatColor.RED + "Kiwi's Gun's" + ChatColor.WHITE + "]" + "_________________");

                p.sendMessage(ChatColor.WHITE + "                               Version: \n                                 " + ChatColor.GOLD + Bukkit.getPluginManager().getPlugin("KiwisGuns").getDescription().getVersion() + "\n");
                p.sendMessage(ChatColor.WHITE + "                               Creators: \n                " + ChatColor.GOLD + "KiwiLetsPlay | Timkru | Minimigamer\n");
                p.sendMessage(ChatColor.GOLD + "Check The new KiwiPedia on https://kiwiletsplay.de");
                p.sendMessage(ChatColor.GOLD + "If you like the plugin, please leave a review on SpigotMC.org");


                try {
                    CheckPingStatusOfURLMain.main();
                } catch (Exception e) {
                    e.printStackTrace();

                }
            }


            Logger logger = this.getLogger();
            Bukkit.getScheduler().scheduleSyncRepeatingTask(pl, new Runnable() {
                @Override
                public void run() {
                    new UpdateChecker((JavaPlugin) main.pl, 93315).getVersion(version -> {
                        if (pl.getDescription().getVersion().equalsIgnoreCase(version)) {
                            logger.info("There is not a new update available.");
                            for (Player p : Bukkit.getOnlinePlayers()) {
                                p.sendMessage("______________________________________________");
                            }
                        } else {
                            logger.info("There is a new update available." + ChatColor.WHITE + getDescription().getVersion() + " > " + version);
                            for (Player p : Bukkit.getOnlinePlayers()) {
                                p.sendMessage(ChatColor.DARK_RED + "There is a new update available. " + ChatColor.WHITE + getDescription().getVersion() + " > " + version);
                                p.sendMessage("______________________________________________");
                            }

                        }
                    });
                }
            }, 0, 20 * 60 * 60 * 24);
        }

    }
    @Override
    public void onDisable() {
        reporter.sendOfflinePing(); // Beim Stoppen Offline-Ping senden
    }
}
