package de.Kiwis.Game;

import de.Kiwis.Guns.Config.Settings.SettingsManager;
import de.Kiwis.Main.main;
import de.Kiwis.Survival.ItemStack.ItemStackManager;
import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.block.Sign;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.SignChangeEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

import java.lang.reflect.Method;
import java.util.HashMap;

public class GunsSign_Function implements Listener {

    // ---------------- SIGN ERSTELLUNG ----------------
    @EventHandler
    public void onSignCreate(SignChangeEvent e) {
        Player p = e.getPlayer();


        if (!SettingsManager.getbo("Guns.sign")) return;


        if (!"[KiwisGuns]".equalsIgnoreCase(e.getLine(0))) return;


        if (!p.isOp()) {
            p.sendMessage(ChatColor.RED + "Only admins can create signs!");
            return;
        }

        String itemName = e.getLine(1);
        String amountStr = e.getLine(2);

        if (itemName == null || itemName.isEmpty() || amountStr == null || amountStr.isEmpty()) {
            p.sendMessage(ChatColor.RED + "⚠ Please write in line 2 = ItemName, line 3 = Amount !");
            return;
        }

        // 🔹 Test, ob das Item existiert
        if (getItemFromManager(itemName) == null) {
            p.sendMessage(ChatColor.RED + "❌ This item dosen't exist " + itemName + " Please go to https://kiwiletsplay.de/sites/kiwipedia/KiwisGuns/KiwisGuns.html");
            return;
        }

        // ✅ Schild formatieren
        e.setLine(0, ChatColor.BLACK  + "[" + ChatColor.GOLD + "KiwisGuns" + ChatColor.BLACK + "]");
        e.setLine(1, ChatColor.GREEN + itemName);
        e.setLine(2, ChatColor.BLACK + amountStr);
        e.setLine(3, ChatColor.GRAY + "click to get");

        p.sendMessage(ChatColor.GREEN + "✅ You created KiwisGuns-Sign:  " + ChatColor.YELLOW + itemName);
    }

    // ---------------- SIGN BENUTZEN ----------------
    @EventHandler
    public void onSignClick(PlayerInteractEvent e) {
        if (e.getClickedBlock() == null) return;
        Material type = e.getClickedBlock().getType();

        // Nur Schilder
        if (!type.name().contains("SIGN")) return;

        Sign sign = (Sign) e.getClickedBlock().getState();
        String line0 = ChatColor.stripColor(sign.getLine(0));
        String itemName = ChatColor.stripColor(sign.getLine(1));
        String amountStr = ChatColor.stripColor(sign.getLine(2));

        if (!"[KiwisGuns]".equalsIgnoreCase(line0)) return;
        if (!SettingsManager.getbo("Guns.sign")) return;

        Player p = e.getPlayer();
        int amount;

        try {
            amount = Integer.parseInt(amountStr);
        } catch (NumberFormatException ex) {
            p.sendMessage(ChatColor.RED + "❌ Wrong amount");
            return;
        }

        // 🔹 Hole das Item dynamisch aus ItemStackManager
        ItemStack baseItem = getItemFromManager(itemName);

        if (baseItem == null) {
            p.sendMessage(ChatColor.RED + "❌ Item not found: " + itemName);
            return;
        }

        ItemStack item = baseItem.clone();
        item.setAmount(amount);

        HashMap<Integer, ItemStack> leftover = p.getInventory().addItem(item);
        if (!leftover.isEmpty()) {
            p.getWorld().dropItemNaturally(p.getLocation(), item);
        }

        p.getWorld().playSound(p.getLocation(), Sound.ENTITY_ITEM_PICKUP, 1.0F, 1.0F);
        p.spigot().sendMessage(ChatMessageType.ACTION_BAR,
                TextComponent.fromLegacyText(ChatColor.GREEN + "✅ You get " + amount + "x " + itemName + " !"));
    }

    // ---------------- HELFER: Item via Reflection holen ----------------
    private ItemStack getItemFromManager(String name) {
        try {
            // Prüft, ob die Methode in ItemStackManager existiert
            Method method = ItemStackManager.class.getMethod(name);
            Object result = method.invoke(null); // static Methoden → null
            if (result instanceof ItemStack) {
                return (ItemStack) result;
            }
        } catch (Exception ignored) {}
        return null;
    }
}
