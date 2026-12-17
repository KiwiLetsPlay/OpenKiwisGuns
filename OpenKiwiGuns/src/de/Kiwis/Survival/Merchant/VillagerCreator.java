package de.Kiwis.Survival.Merchant;

import de.Kiwis.Guns.Config.Settings.SettingsManager;
import de.Kiwis.Survival.ItemStack.ItemStackManager;
import org.bukkit.*;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Villager;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.MerchantRecipe;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class VillagerCreator {
    public static byte villagerCount = 0;
    private static final Random random = new Random();

    public static boolean spawnCustomVillager(World world, double x, double y, double z) {
        if (villagerCount > SettingsManager.damage("Settings.General.Villagerint")) return false;
        villagerCount += 1;
        ItemStack Ak = ItemStackManager.Ak();
        ItemStack AkAmmo = ItemStackManager.AkAmmo();
        ItemStack HK = ItemStackManager.HK417();
        ItemStack MP = ItemStackManager.mp7();
        ItemStack HkAmmo = ItemStackManager.HkAmmo();
        ItemStack MPAmmo = ItemStackManager.MPAmmo();
        ItemStack Famas = ItemStackManager.Famas();
        ItemStack FamasAmmop = ItemStackManager.FamasAmmo();
        ItemStack Glock17 = ItemStackManager.Glock17();
        ItemStack GlockAmmo = ItemStackManager.GlockAmmo();
        ItemStack smoke = ItemStackManager.Smoke();
        ItemStack RG6 = ItemStackManager.RG6();
        ItemStack RG6Ammo = ItemStackManager.RG6Ammo();
        ItemStack Vis100 = ItemStackManager.Vis100();
        ItemStack Remington = ItemStackManager.Remington();
        ItemStack RemingtonAmmmo = ItemStackManager.RemingtonAmmo();
        ItemStack MK2 = ItemStackManager.MK2();





        Location villagerLocation = new Location(world, x, y, z);
        Villager villager = (Villager) world.spawnEntity(villagerLocation, EntityType.VILLAGER);

        Villager.Type randomType = Villager.Type.values()[random.nextInt(Villager.Type.values().length)];
        villager.setVillagerType(randomType);

        String randomName = VillagerNameGenerator.getRandomVillagerName();

        villager.setCustomName(randomName + ChatColor.GREEN + "Weapon Merchant");
        villager.setCustomNameVisible(true);
        villager.setAI(false);
        villager.getEquipment().setItemInMainHand(Ak);

        // Erstelle ein Handelsangebot für Kiwi Dollar
        ItemStack KiwiDollar = ItemStackManager.KiwiDollar();

        List<MerchantRecipe> trades = new ArrayList<>();
        List<Integer> ID = new ArrayList<>();


        // Füge das Trade-Angebot mit Goldnuggets hinzu
        KiwiDollar.setAmount(1);
        MerchantRecipe goldNuggetsTrade = new MerchantRecipe(new ItemStack(KiwiDollar), 1000);
        goldNuggetsTrade.addIngredient(new ItemStack(Material.GOLD_NUGGET, 30));
        trades.add(goldNuggetsTrade);

        // Füge mindestens 5 weitere zufällige Handelsangebote hinzu
        while (trades.size() < 8) {
            int i = random.nextInt()%20;
            if (i < 0 ) i *= -1;
            MerchantRecipe randomTrade = null;

            switch (i){
                case 0:
                    randomTrade = new MerchantRecipe(Ak, 3);
                    KiwiDollar.setAmount(35);
                    randomTrade.addIngredient(KiwiDollar);// soooooioo
                    break;
                case 1:
                    randomTrade = new MerchantRecipe(AkAmmo, 500);
                    KiwiDollar.setAmount(1);
                    randomTrade.addIngredient(KiwiDollar);
                    break;
                case 2:
                    randomTrade = new MerchantRecipe(HK, 3);
                    KiwiDollar.setAmount(45);
                    randomTrade.addIngredient(KiwiDollar);
                    break;
                case 3:
                    randomTrade = new MerchantRecipe(MP, 3);
                    KiwiDollar.setAmount(40);
                    randomTrade.addIngredient(KiwiDollar);
                    break;
                case 4:
                    randomTrade = new MerchantRecipe(HkAmmo, 250);
                    KiwiDollar.setAmount(5);
                    randomTrade.addIngredient(KiwiDollar);
                    break;
                case 5:
                    randomTrade = new MerchantRecipe(MPAmmo, 1000);
                    KiwiDollar.setAmount(1);
                    randomTrade.addIngredient(KiwiDollar);
                    break;
                case 6:
                    randomTrade = new MerchantRecipe(Famas,3);
                    KiwiDollar.setAmount(35);
                    randomTrade.addIngredient(KiwiDollar);
                    break;
                case 7:
                    randomTrade = new MerchantRecipe(FamasAmmop, 500);
                    KiwiDollar.setAmount(2);
                    randomTrade.addIngredient(KiwiDollar);
                    break;
                case 8:
                    randomTrade = new MerchantRecipe(Glock17, 3);
                    KiwiDollar.setAmount(45);
                    randomTrade.addIngredient(KiwiDollar);
                    break;
                case 9:
                    randomTrade = new MerchantRecipe(GlockAmmo, 250);
                    KiwiDollar.setAmount(5);
                    randomTrade.addIngredient(KiwiDollar);
                    break;
                case 10:
                    randomTrade = new MerchantRecipe(smoke, 4);
                    KiwiDollar.setAmount(40);
                    randomTrade.addIngredient(KiwiDollar);
                    break;
                case 11:
                    randomTrade = new MerchantRecipe(RG6, 1);
                    KiwiDollar.setAmount(120);
                    randomTrade.addIngredient(KiwiDollar);
                    break;
                case 12:
                    randomTrade = new MerchantRecipe(RG6Ammo, 50);
                    KiwiDollar.setAmount(50);
                    randomTrade.addIngredient(KiwiDollar);
                    break;
                case 13:
                    randomTrade = new MerchantRecipe(Vis100, 3);
                    KiwiDollar.setAmount(40);
                    randomTrade.addIngredient(KiwiDollar);
                    break;
                case 14:
                    randomTrade = new MerchantRecipe(Remington, 3);
                    KiwiDollar.setAmount(45);
                    randomTrade.addIngredient(KiwiDollar);
                    break;
                case 15:
                    randomTrade = new MerchantRecipe(RemingtonAmmmo, 100);
                    KiwiDollar.setAmount(2);
                    randomTrade.addIngredient(KiwiDollar);
                    break;
                case 16:
                    randomTrade = new MerchantRecipe(MK2, 3);
                    KiwiDollar.setAmount(50);
                    randomTrade.addIngredient(KiwiDollar);
                    break;
            }



            // Überprüfe, ob der Trade bereits in der Liste ist
            if (randomTrade != null) {
                if (!ID.contains(i)) {
                    ID.add(i);
                    trades.add(randomTrade);
                }
            }
        }

        // Setze die Handelsangebote für den Villager
        villager.setRecipes(trades);
        return true;
    }
}