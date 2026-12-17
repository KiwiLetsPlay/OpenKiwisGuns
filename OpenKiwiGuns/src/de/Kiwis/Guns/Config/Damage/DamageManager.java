package de.Kiwis.Guns.Config.Damage;

import org.bukkit.configuration.file.YamlConfiguration;

import java.io.IOException;

public class DamageManager {
    public static YamlConfiguration cfg = YamlConfiguration.loadConfiguration(CreateDamage.DmgConfig);

    public static void Damage() {
        cfg.options().header("Kiwi's Guns Settings\n" +
                "The damage is only multiplied 1 = 1x more damage (Deafult damage = 2)");
        cfg.set("Damage.Ak47.Ak", 3);
        cfg.set("Damage.Glock17.Glock", 3);
        cfg.set("Damage.HK417.HK", 100);
        cfg.set("Damage.Remington870.Remington", 5);
        cfg.set("Damage.MP7.MP", 3);
        cfg.set("Damage.FamasF1.Famas", 4);
        cfg.set("Damage.Vis100.Vis", 3);

        save(cfg);
    }
    private static void save(YamlConfiguration cfg) {
        try {
            cfg.save(CreateDamage.DmgConfig);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public static int damage(String key) {
        return cfg.getInt(key);
    }
    public static String test(String key) {
        return cfg.getString(key);
    }

}



