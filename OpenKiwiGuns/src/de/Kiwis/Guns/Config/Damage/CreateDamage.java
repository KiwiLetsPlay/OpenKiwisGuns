package de.Kiwis.Guns.Config.Damage;


import java.io.File;
import java.io.IOException;


    public class CreateDamage {
        public static File dir = new File("plugins/Kiwi's Guns");
        public static File DmgConfig = new File(dir.getPath() + "/Damage.yml");


        public static void CreateDamage() {

            if (!dir.exists()) {
                dir.mkdir();
            }
            if (!DmgConfig.exists()) {
                try {
                    DmgConfig.createNewFile();
                    DamageManager.Damage();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        public static void DeleteDamage() {
            DmgConfig.delete();
        }


    }


