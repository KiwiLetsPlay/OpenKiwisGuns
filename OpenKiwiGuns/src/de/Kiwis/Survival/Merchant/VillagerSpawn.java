package de.Kiwis.Survival.Merchant;




import de.Kiwis.Guns.Config.Permissions.PermissionsManager;
import de.Kiwis.Guns.Config.Settings.SettingsManager;
import de.Kiwis.Main.main;
import de.Kiwis.Survival.ItemStack.ItemStackManager;
import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Sound;
import org.bukkit.block.Beacon;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;


public class VillagerSpawn implements CommandExecutor {
    private JavaPlugin plugin;

    public VillagerSpawn() {
    }

    public void SpawnVillagerCommand(JavaPlugin plugin) {
        this.plugin = plugin;
        // Registriere den Befehl in deinem Plugin
    }
    @Override
    public boolean onCommand(CommandSender sender, Command command, String commandLabel, String[] args) {
        if (sender instanceof Player) {
            Player p = (Player) sender;
            ItemStack KiwiDollar = ItemStackManager.KiwiDollar();
            if (!p.hasPermission(PermissionsManager.get("Permission.General.Merchant.Spawn"))) {
                p.sendMessage(main.perm);
                return false;
            }

            p.getInventory().addItem(KiwiDollar);

            // Rufe die Methode zum Spawnen des Villagers auf
            VillagerCreator.spawnCustomVillager(p.getWorld(), p.getLocation().getX(),
                    p.getLocation().getY(), p.getLocation().getZ());


            for(Player a : Bukkit.getOnlinePlayers()) {

                String message = ChatColor.DARK_RED + "An Weapons Merchant showed up";
                a.spigot().sendMessage(ChatMessageType.ACTION_BAR, TextComponent.fromLegacyText(message));
                a.getWorld().playSound(p.getPlayer().getLocation(), Sound.ENTITY_WITHER_SPAWN, 10.0F,
                        1.0F);



            }

            return true;
        } else {
            sender.sendMessage("Dieser Befehl kann nur von einem Spieler ausgeführt werden.");
            return false;
        }
    }
}

