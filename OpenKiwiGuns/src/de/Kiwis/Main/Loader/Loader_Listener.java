package de.Kiwis.Main.Loader;

import de.Kiwis.Game.GunsSign_Function;
import de.Kiwis.Guns.Armour.Events.InvClickArmor;
import de.Kiwis.Guns.Inventorys.Events.InvClickAmmoMenu;
import de.Kiwis.Guns.Inventorys.Events.InvClickMainMenu;
import de.Kiwis.Guns.Listener.*;
import de.Kiwis.Main.main;
import de.Kiwis.Guns.Nations.Austria.Events.InvClickAustria;
import de.Kiwis.Guns.Nations.Austria.Guns.Function.Glock17_Functions;
import de.Kiwis.Guns.Nations.France.Events.InvClickFrance;
import de.Kiwis.Guns.Nations.France.Guns.Functions.Famas_Function;
import de.Kiwis.Guns.Nations.Germany.Events.InvClickGermany;
import de.Kiwis.Guns.Nations.Germany.Guns.Function.HK417_Functions;
import de.Kiwis.Guns.Nations.Germany.Guns.Function.MP7_Functions;
import de.Kiwis.Guns.Nations.Macedonia.Events.InvClickMacedonia;
import de.Kiwis.Guns.Nations.Macedonia.Mines.Functions.PMA2_Function;
import de.Kiwis.Guns.Nations.Poland.Events.InvClickPoland;
import de.Kiwis.Guns.Nations.Poland.Guns.Function.Vis100_Functions;
import de.Kiwis.Guns.Nations.Russia.Events.InvClickRussia;
import de.Kiwis.Guns.Nations.Russia.Guns.Function.AK47_Functions;
import de.Kiwis.Guns.Nations.Russia.Guns.Function.RG6_Explo;
import de.Kiwis.Guns.Nations.Russia.Guns.Function.RG6_Function;
import de.Kiwis.Guns.Nations.USA.Events.InvClickUSA;
import de.Kiwis.Guns.Nations.USA.Granate.mk2_explo;
import de.Kiwis.Guns.Nations.USA.Granate.mk_function;
import de.Kiwis.Guns.Nations.USA.Guns.Function.Remington870_Functions;
import de.Kiwis.Guns.Nations.UnitedKingdom.Events.InvClickUK;
import de.Kiwis.Guns.Nations.UnitedKingdom.Functions.SmokeFunction;
import de.Kiwis.Guns.Nations.UnitedKingdom.Functions.SmokeListner;
import de.Kiwis.Survival.Merchant.MerchantDeath;
import de.Kiwis.Survival.Merchant.MerchantSpawnSurvival;
import de.Kiwis.Survival.rezepte.Blueprint.Use.BluePrintUseListener;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;


public class Loader_Listener  {
    public void Load() {
        Bukkit.getPluginManager().registerEvents((Listener) new Blockplacelistener(), main.pl);
        Bukkit.getPluginManager().registerEvents((Listener) new Remington870_Functions(), main.pl);
        Bukkit.getPluginManager().registerEvents((Listener) new AK47_Functions(), main.pl);
        Bukkit.getPluginManager().registerEvents((Listener) new MP7_Functions(),main.pl);
        Bukkit.getPluginManager().registerEvents((Listener) new InvClickMainMenu(), main.pl);
        Bukkit.getPluginManager().registerEvents((Listener) new InvClickAmmoMenu(), main.pl);
        Bukkit.getPluginManager().registerEvents((Listener) new Blockplacelistener(), main.pl);
        Bukkit.getPluginManager().registerEvents((Listener) new Entity_Listener(), main.pl);
        Bukkit.getPluginManager().registerEvents((Listener) new JoinListener(), main.pl);
        Bukkit.getPluginManager().registerEvents((Listener) new HK417_Functions(), main.pl);
        Bukkit.getPluginManager().registerEvents((Listener) new Glock17_Functions(), main.pl);
        Bukkit.getPluginManager().registerEvents((Listener) new mk2_explo(), main.pl);
        Bukkit.getPluginManager().registerEvents((Listener) new mk_function(), main.pl);
        Bukkit.getPluginManager().registerEvents((Listener) new PlayerJoin(), main.pl);
        Bukkit.getPluginManager().registerEvents((Listener) new Famas_Function(), main.pl);
        Bukkit.getPluginManager().registerEvents((Listener) new PMA2_Function(),main.pl);
        Bukkit.getPluginManager().registerEvents((Listener) new DeathMessage(),main.pl);
        Bukkit.getPluginManager().registerEvents((Listener) new RG6_Function(), main.pl);
        Bukkit.getPluginManager().registerEvents((Listener) new RG6_Explo(),main.pl);
        Bukkit.getPluginManager().registerEvents((Listener) new Vis100_Functions(),main.pl);
        Bukkit.getPluginManager().registerEvents((Listener) new DyeWoolListener(),main.pl);
        Bukkit.getPluginManager().registerEvents((Listener) new SmokeListner(),main.pl);
        Bukkit.getPluginManager().registerEvents((Listener) new SmokeFunction(),main.pl);
        //Austria
        Bukkit.getPluginManager().registerEvents((Listener) new InvClickAustria(), main.pl);
        //Germany
        Bukkit.getPluginManager().registerEvents((Listener) new InvClickGermany(), main.pl);
        //Russia
        Bukkit.getPluginManager().registerEvents((Listener) new InvClickRussia(), main.pl);
        //USA
        Bukkit.getPluginManager().registerEvents((Listener) new InvClickUSA(), main.pl);
        //Macedonia
        Bukkit.getPluginManager().registerEvents((Listener) new InvClickMacedonia(),main.pl);
        //France
        Bukkit.getPluginManager().registerEvents((Listener) new InvClickFrance(),main.pl);
        //Poland
        Bukkit.getPluginManager().registerEvents((Listener) new InvClickPoland(),main.pl);
        //UnitedKingdom
        Bukkit.getPluginManager().registerEvents((Listener) new InvClickUK(), main.pl);
        //Armor
        Bukkit.getPluginManager().registerEvents((Listener) new InvClickArmor(), main.pl);
        // Block lIstener
        Bukkit.getPluginManager().registerEvents(new MerchantSpawnSurvival(), main.pl);

        Bukkit.getPluginManager().registerEvents(new GunsSign_Function(), main.pl);







        //Survival recipes
        Bukkit.getPluginManager().registerEvents((Listener) new BluePrintUseListener(), main.pl);
        //Listener Fürs Recipies Inv

        Bukkit.getPluginManager().registerEvents(new MerchantDeath(), main.pl);



       for (Player p : Bukkit.getOnlinePlayers()) {
           p.setPlayerListName("" + p.getPlayer().getName());
       }

    }
}
