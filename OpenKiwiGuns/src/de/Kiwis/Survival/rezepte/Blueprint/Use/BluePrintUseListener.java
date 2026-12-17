package de.Kiwis.Survival.rezepte.Blueprint.Use;

import de.Kiwis.Guns.Config.Recipes.RecipesManager;
import de.Kiwis.Main.main;
import de.Kiwis.Survival.ItemStack.ItemStackManager;
import de.Kiwis.Survival.Merchant.VillagerCreator;
import org.apache.commons.lang3.ObjectUtils;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;

import java.util.Random;

public class BluePrintUseListener implements Listener {
    @EventHandler
    public static void onIntact(PlayerInteractEvent e) {
        Player p = e.getPlayer();
        if (e.getHand() != EquipmentSlot.HAND) return;
        if (p.getItemInHand().getItemMeta() != null) {
            if (e.getPlayer().getInventory().getItemInMainHand().getItemMeta().getDisplayName() != null) {
                if (e.getAction() == Action.RIGHT_CLICK_BLOCK || e.getAction() == Action.RIGHT_CLICK_AIR) {

                    if (e.getPlayer().getInventory().getItemInMainHand().getItemMeta().getDisplayName().equals(ChatColor.BLUE + "AK47 BluePrint")) {

                        ItemStack AKBlueprint = ItemStackManager.AkBlueprint();

                        if (new Random().nextDouble() < 80.0 / 100.0) {


                            p.getInventory().removeItem(AKBlueprint);

                            ItemStack AK = ItemStackManager.Ak();

                            p.getInventory().addItem(AK);

                            e.setCancelled(true);


                        } else {
                            p.getInventory().removeItem(AKBlueprint);
                            p.sendMessage(main.prefix + "Oh no, that's not how it should happen. Try again.");
                        }


                    }
                    if (e.getPlayer().getInventory().getItemInMainHand().getItemMeta().getDisplayName().equals(ChatColor.BLUE + "RG6 BluePrint")) {

                        ItemStack RG6Blueprint = ItemStackManager.GR6Blueprint();

                        if (new Random().nextDouble() < 80.0 / 100.0) {


                            p.getInventory().removeItem(RG6Blueprint);

                            ItemStack RG6 = ItemStackManager.RG6();

                            p.getInventory().addItem(RG6);

                            e.setCancelled(true);


                        } else {
                            p.getInventory().removeItem(RG6Blueprint);
                            p.sendMessage(main.prefix + "Oh no, that's not how it should happen. Try again.");
                        }


                    }
                    if (e.getPlayer().getInventory().getItemInMainHand().getItemMeta().getDisplayName().equals(ChatColor.BLUE + "HK417 BluePrint")) {

                        ItemStack HK417Blueprint = ItemStackManager.HK417Blueprint();

                        if (new Random().nextDouble() < 80.0 / 100.0) {


                            p.getInventory().removeItem(HK417Blueprint);

                            ItemStack HK417 = ItemStackManager.HK417();

                            p.getInventory().addItem(HK417);

                            e.setCancelled(true);


                        } else {
                            p.getInventory().removeItem(HK417Blueprint);
                            p.sendMessage(main.prefix + "Oh no, that's not how it should happen. Try again.");
                        }


                    }
                    if (e.getPlayer().getInventory().getItemInMainHand().getItemMeta().getDisplayName().equals(ChatColor.BLUE + "MP7 BluePrint")) {

                        ItemStack MP7Blueprint = ItemStackManager.MP7Blueprint();

                        if (new Random().nextDouble() < 80.0 / 100.0) {


                            p.getInventory().removeItem(MP7Blueprint);

                            ItemStack MP7 = ItemStackManager.mp7();

                            p.getInventory().addItem(MP7);

                            e.setCancelled(true);


                        } else {
                            p.getInventory().removeItem(MP7Blueprint);
                            p.sendMessage(main.prefix + "Oh no, that's not how it should happen. Try again.");
                        }


                    }
                    if (e.getPlayer().getInventory().getItemInMainHand().getItemMeta().getDisplayName().equals(ChatColor.BLUE + "Famas F1 BluePrint")) {

                        ItemStack FamasBlueprint = ItemStackManager.FamasBlueprint();

                        if (new Random().nextDouble() < 80.0 / 100.0) {


                            p.getInventory().removeItem(FamasBlueprint);

                            ItemStack famas = ItemStackManager.Famas();

                            p.getInventory().addItem(famas);

                            e.setCancelled(true);


                        } else {
                            p.getInventory().removeItem(FamasBlueprint);
                            p.sendMessage(main.prefix + "Oh no, that's not how it should happen. Try again.");
                        }
                    }
                    if (e.getPlayer().getInventory().getItemInMainHand().getItemMeta().getDisplayName().equals(ChatColor.BLUE + "Glock 17 BluePrint")) {

                        ItemStack GlockBlueprint = ItemStackManager.GlockBlueprint();

                        if (new Random().nextDouble() < 80.0 / 100.0) {


                            p.getInventory().removeItem(GlockBlueprint);

                            ItemStack Glock = ItemStackManager.Glock17();

                            p.getInventory().addItem(Glock);

                            e.setCancelled(true);


                        } else {
                            p.getInventory().removeItem(GlockBlueprint);
                            p.sendMessage(main.prefix + "Oh no, that's not how it should happen. Try again.");
                        }
                    }
                    if (e.getPlayer().getInventory().getItemInMainHand().getItemMeta().getDisplayName().equals(ChatColor.BLUE + "9x19mm BluePrint")) {

                        ItemStack GlockAmmoBlueprint = ItemStackManager.GlockAmmoBlueprint();

                        if (new Random().nextDouble() < 80.0 / 100.0) {


                            p.getInventory().removeItem(GlockAmmoBlueprint);

                            ItemStack ammo = ItemStackManager.GlockAmmo();
                            ammo.setAmount(RecipesManager.Zahl("9x19mm.Recipe.amount"));
                            p.getInventory().addItem(ammo);


                            e.setCancelled(true);


                        } else {
                            p.getInventory().removeItem(GlockAmmoBlueprint);
                            p.sendMessage(main.prefix + "Oh no, that's not how it should happen. Try again.");
                        }
                    }

                    if (e.getPlayer().getInventory().getItemInMainHand().getItemMeta().getDisplayName().equals(ChatColor.BLUE + "5,56x45mm BluePrint")) {

                        ItemStack FamasAmmoBlueprint = ItemStackManager.famasammoBlueprint();

                        if (new Random().nextDouble() < 80.0 / 100.0) {


                            p.getInventory().removeItem(FamasAmmoBlueprint);

                            ItemStack ammo = ItemStackManager.FamasAmmo();
                            ammo.setAmount(RecipesManager.Zahl("5,56x45mm.Recipe.amount"));
                            p.getInventory().addItem(ammo);

                            e.setCancelled(true);


                        } else {
                            p.getInventory().removeItem(FamasAmmoBlueprint);
                            p.sendMessage(main.prefix + "Oh no, that's not how it should happen. Try again.");
                        }
                    }
                    if (e.getPlayer().getInventory().getItemInMainHand().getItemMeta().getDisplayName().equals(ChatColor.BLUE + "7,62x51mm BluePrint")) {

                        ItemStack AmmoBlueprint = ItemStackManager.HKammoBlueprint();

                        if (new Random().nextDouble() < 80.0 / 100.0) {


                            p.getInventory().removeItem(AmmoBlueprint);

                            ItemStack ammo = ItemStackManager.HkAmmo();
                            ammo.setAmount(RecipesManager.Zahl("7,62x51mm.Recipe.amount"));
                            p.getInventory().addItem(ammo);


                            e.setCancelled(true);


                        } else {
                            p.getInventory().removeItem(AmmoBlueprint);
                            p.sendMessage(main.prefix + "Oh no, that's not how it should happen. Try again.");
                        }
                    }
                    if (e.getPlayer().getInventory().getItemInMainHand().getItemMeta().getDisplayName().equals(ChatColor.BLUE + "4,6x30mm BluePrint")) {

                        ItemStack AmmoBlueprint = ItemStackManager.MPammoBlueprint();

                        if (new Random().nextDouble() < 80.0 / 100.0) {


                            p.getInventory().removeItem(AmmoBlueprint);

                            ItemStack ammo = ItemStackManager.MPAmmo();
                            ammo.setAmount(RecipesManager.Zahl("4,6x30mm.Recipe.amount"));

                            p.getInventory().addItem(ammo);


                            e.setCancelled(true);


                        } else {
                            p.getInventory().removeItem(AmmoBlueprint);
                            p.sendMessage(main.prefix + "Oh no, that's not how it should happen. Try again.");
                        }
                    }
                    if (e.getPlayer().getInventory().getItemInMainHand().getItemMeta().getDisplayName().equals(ChatColor.BLUE + "7,62x39mm BluePrint")) {

                        ItemStack AmmoBlueprint = ItemStackManager.AKammoBlueprint();

                        if (new Random().nextDouble() < 80.0 / 100.0) {


                            p.getInventory().removeItem(AmmoBlueprint);

                            ItemStack ammo = ItemStackManager.AkAmmo();
                            ammo.setAmount(RecipesManager.Zahl("7,62x39mm.Recipe.amount"));
                            p.getInventory().addItem(ammo);

                            e.setCancelled(true);


                        } else {
                            p.getInventory().removeItem(AmmoBlueprint);
                            p.sendMessage(main.prefix + "Oh no, that's not how it should happen. Try again.");
                        }
                    }
                    if (e.getPlayer().getInventory().getItemInMainHand().getItemMeta().getDisplayName().equals(ChatColor.BLUE + "40mm BluePrint")) {

                        ItemStack AmmoBlueprint = ItemStackManager.RGammoBlueprint();

                        if (new Random().nextDouble() < 80.0 / 100.0) {


                            p.getInventory().removeItem(AmmoBlueprint);

                            ItemStack ammo = ItemStackManager.RG6Ammo();
                            ammo.setAmount(RecipesManager.Zahl("40mm.Recipe.amount"));

                            p.getInventory().addItem(ammo);


                            e.setCancelled(true);


                        } else {
                            p.getInventory().removeItem(AmmoBlueprint);
                            p.sendMessage(main.prefix + "Oh no, that's not how it should happen. Try again.");
                        }
                    }
                    if (e.getPlayer().getInventory().getItemInMainHand().getItemMeta().getDisplayName().equals(ChatColor.BLUE + "12gauge BluePrint")) {

                        ItemStack AmmoBlueprint = ItemStackManager.RemingtonammoBlueprint();

                        if (new Random().nextDouble() < 80.0 / 100.0) {


                            p.getInventory().removeItem(AmmoBlueprint);

                            ItemStack ammo = ItemStackManager.RemingtonAmmo();
                            ammo.setAmount(RecipesManager.Zahl("12gauge.Recipe.amount"));

                             p.getInventory().addItem(ammo);


                            e.setCancelled(true);


                        } else {
                            p.getInventory().removeItem(AmmoBlueprint);
                            p.sendMessage(main.prefix + "Oh no, that's not how it should happen. Try again.");
                        }
                    }

                    if (e.getPlayer().getInventory().getItemInMainHand().getItemMeta().getDisplayName().equals(ChatColor.BLUE + "L83A1 BluePrint")) {

                        ItemStack SmokeBlueprint = ItemStackManager.SmokeBlueprint();

                        if (new Random().nextDouble() < 80.0 / 100.0) {


                            p.getInventory().removeItem(SmokeBlueprint);

                            ItemStack Smoke = ItemStackManager.Smoke();

                            p.getInventory().addItem(Smoke);

                            e.setCancelled(true);


                        } else {
                            p.getInventory().removeItem(SmokeBlueprint);
                            p.sendMessage(main.prefix + "Oh no, that's not how it should happen. Try again.");
                        }
                    }
                    if (e.getPlayer().getInventory().getItemInMainHand().getItemMeta().getDisplayName().equals(ChatColor.BLUE + "PMA2 BluePrint")) {

                        ItemStack pmaBlueprint = ItemStackManager.pmaBlueprint();

                        if (new Random().nextDouble() < 80.0 / 100.0) {


                            p.getInventory().removeItem(pmaBlueprint);

                            ItemStack pma = ItemStackManager.PMA2();

                            p.getInventory().addItem(pma);

                            e.setCancelled(true);


                        } else {
                            p.getInventory().removeItem(pmaBlueprint);
                            p.sendMessage(main.prefix + "Oh no, that's not how it should happen. Try again.");
                        }
                    }
                    if (e.getPlayer().getInventory().getItemInMainHand().getItemMeta().getDisplayName().equals(ChatColor.BLUE + "MK2 BluePrint")) {

                        ItemStack MKBlueprint = ItemStackManager.MKBlueprint();

                        if (new Random().nextDouble() < 80.0 / 100.0) {


                            p.getInventory().removeItem(MKBlueprint);

                            ItemStack MK = ItemStackManager.Smoke();

                            p.getInventory().addItem(MK);

                            e.setCancelled(true);


                        } else {
                            p.getInventory().removeItem(MKBlueprint);
                            p.sendMessage(main.prefix + "Oh no, that's not how it should happen. Try again.");
                        }
                    }
                    if (e.getPlayer().getInventory().getItemInMainHand().getItemMeta().getDisplayName().equals(ChatColor.BLUE + "Remington 870 BluePrint")) {

                        ItemStack RemingtonBlueprint = ItemStackManager.RemingtonBlueprint();

                        if (new Random().nextDouble() < 80.0 / 100.0) {


                            p.getInventory().removeItem(RemingtonBlueprint);

                            ItemStack Remington = ItemStackManager.Remington();

                            p.getInventory().addItem(Remington);

                            e.setCancelled(true);


                        } else {
                            p.getInventory().removeItem(RemingtonBlueprint);
                            p.sendMessage(main.prefix + "Oh no, that's not how it should happen. Try again.");
                        }
                    }
                    if (e.getPlayer().getInventory().getItemInMainHand().getItemMeta().getDisplayName().equals(ChatColor.BLUE + "FB Vis 100 BluePrint")) {

                        ItemStack VisBlueprint = ItemStackManager.Vis100Blueprint();

                        if (new Random().nextDouble() < 80.0 / 100.0) {


                            p.getInventory().removeItem(VisBlueprint);

                            ItemStack VIS = ItemStackManager.Vis100();

                            p.getInventory().addItem(VIS);

                            e.setCancelled(true);


                        } else {
                            p.getInventory().removeItem(VisBlueprint);
                            p.sendMessage(main.prefix + "Oh no, that's not how it should happen. Try again.");
                        }
                    }
                    if (e.getAction() == Action.RIGHT_CLICK_BLOCK) {
                        if (e.getPlayer().getInventory().getItemInMainHand().getItemMeta().getDisplayName().equals(ChatColor.BLUE + "Merchant Blueprint")) {
                            ItemStack Merchant = ItemStackManager.Merchant();

                            if (new Random().nextDouble() < 95.0 / 100.0) {


                                VillagerCreator.spawnCustomVillager(p.getWorld(), p.getLocation().getX(),
                                        p.getLocation().getY(), p.getLocation().getZ());


                                p.getInventory().removeItem(Merchant);


                                p.sendMessage("test");
                                e.setCancelled(true);


                                p.getInventory().removeItem(Merchant);


                            } else {
                                p.getInventory().removeItem(Merchant);
                                p.sendMessage(main.prefix + "Oh no, that's not how it should happen. Try again.");
                            }

                        }

                    }
                }
            }
        }
    }
}


