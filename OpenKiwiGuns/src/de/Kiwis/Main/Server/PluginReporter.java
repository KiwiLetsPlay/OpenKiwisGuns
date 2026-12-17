package de.Kiwis.Main.Server;


import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URI;
import java.net.URL;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class PluginReporter {

    private final Plugin plugin;
    private final String reportUrl = "https://kiwiletsplay.de/sites/kiwisguns/service/ping.php"; // Deine URL
    private final String serverIp;

    public PluginReporter(Plugin plugin) {
        this.plugin = plugin;
        this.serverIp = getExternalIp(); // Externe IP abrufen

    }

    public void sendOnlinePing() {

        sendPing("online");
    }

    public void sendOfflinePing() {

        sendPing("offline");
    }

    public void startKeepAlive() {

        new BukkitRunnable() {
            @Override
            public void run() {
                sendPing("online");
            }
        }.runTaskTimerAsynchronously(plugin, 20 * 60 * 5, 20 * 60 * 5); // Alle 5 Minuten
    }

    private void sendPing(String status) {

        new BukkitRunnable() {
            @Override
            public void run() {
                try {
                    HttpClient client = HttpClient.newHttpClient();

                    String query = "?serverIp=" + URLEncoder.encode(serverIp, "UTF-8") +
                            "&pluginVersion=" + URLEncoder.encode(plugin.getDescription().getVersion(), "UTF-8") +
                            "&status=" + URLEncoder.encode(status, "UTF-8");

                    HttpRequest request = HttpRequest.newBuilder()
                            .uri(new URI("https://kiwiletsplay.de/sites/kiwisguns/service/ping.php"))
                            .header("Content-Type", "application/x-www-form-urlencoded")
                            .POST(HttpRequest.BodyPublishers.ofString(query))
                            .build();

                    HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());




                } catch (Exception e) {

                }
            }
        }.runTaskAsynchronously(plugin);
    }

    private String getExternalIp() {

        try {
            URL url = new URL("https://checkip.amazonaws.com");
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(url.openStream()))) {
                String ip = reader.readLine();
                return ip;
            }
        } catch (Exception e) {
            return "Fehler beim Abrufen der IP!";
        }
    }
}