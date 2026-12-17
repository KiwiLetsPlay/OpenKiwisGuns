package de.Kiwis.Main.Server;



import de.Kiwis.Guns.Listener.PlayerJoin;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

public class CheckPingStatusOfURLMain {
    public static final String BLACK = "\033[0;30m";   // BLACK
    public static final String RED = "\033[0;31m";     // RED
    public static final String GREEN = "\033[0;32m";   // GREEN
    public static final String YELLOW = "\033[0;33m";  // YELLOW
    public static final String BLUE = "\033[0;34m";    // BLUE
    public static final String PURPLE = "\033[0;35m";  // PURPLE
    public static final String CYAN = "\033[0;36m";    // CYAN
    public static final String WHITE = "\033[0;37m";   // WHITE
    public static String LINK = " (https://kiwiletsplay.de/sites/Downloads/Data/Textures/KiwisGuns-Textures2.0.0.zip?dl=1) ";
    public static void main() throws Exception {
        System.out.println(GREEN + "Check server status...." + WHITE);

        String status1 = getStatus("https://kiwiletsplay.de/sites/Downloads/Data/Textures/KiwisGuns-Textures2.0.0.zip?dl=1");
        System.out.println(YELLOW + "Texture site are " + status1);
    }

    public static String getStatus(String url) throws IOException {

        String result = "";
        try {
            URL urlObj = new URL(url);
            HttpURLConnection con = (HttpURLConnection) urlObj.openConnection();
            con.setRequestMethod("GET");
            // Set connection timeout
            con.setConnectTimeout(3000);
            con.connect();

            int code = con.getResponseCode();
            if (code == 200) {
                result = GREEN + "Online" + CYAN + LINK + WHITE;
                PlayerJoin.DoNot();
            }
        } catch (Exception e) {
            result = RED + "Off" + WHITE;
            PlayerJoin.Do();
        }
        return result;
    }

}