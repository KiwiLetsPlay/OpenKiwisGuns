package de.Kiwis.Guns.Config.Info;

import java.io.File;
import java.io.IOException;

public class CreateInfo {
        public static File dir = new File("plugins/Kiwi's Guns");
        public static File InfConfig = new File(dir.getPath() + "/Plugin-Info.yml");


        public static void CreateInfo() {

            if (!dir.exists()) {
                dir.mkdir();
            }
            if (!InfConfig.exists()) {
                try {
                    InfConfig.createNewFile();
                    InfoManager.Info();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        public static void DeleteInf() {
            InfConfig.delete();
        }


    }



