package de.Kiwis.Guns.Nations.USA.RocketLauncher;

import de.Kiwis.Guns.Config.Settings.SettingsManager;
import de.Kiwis.Main.main;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.List;

public class RPG_CMD implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender s, Command cmd, String arg, String[] strings) {
        Player p = (Player) s;
        if (SettingsManager.getbo("Setting.General.Permissions")) {
            if (!p.hasPermission("Permission.RPG.RPG_Gun")) {
                p.sendMessage(main.perm);
                return false;
            }
        }
        ItemStack RPG = new ItemStack(Material.LIGHT_BLUE_DYE);
        ItemMeta RPG_META = RPG.getItemMeta();
        RPG_META.setDisplayName(ChatColor.GOLD + "RPG (PSRL-1)");
        List<String> RPG_LORE = new ArrayList<>();
        RPG_LORE.add(ChatColor.WHITE + "-------------------");
        RPG_LORE.add(ChatColor.WHITE + "Rightclick to shoot");
        RPG_LORE.add(ChatColor.WHITE + "Ammo: 40 mm");
        RPG_LORE.add(ChatColor.WHITE + "Weight: 6,35 kg (14lb)");
        RPG_LORE.add(ChatColor.WHITE + "GunType: RPG");
        RPG_LORE.add(ChatColor.WHITE + "Manufacture: AirTronic USA");
        RPG_LORE.add(ChatColor.WHITE + "-------------------");
        RPG_META.setLore(RPG_LORE);
        RPG_LORE.clear();
        RPG.setItemMeta(RPG_META);

        p.getInventory().addItem(RPG);

        return true;
    }
}
