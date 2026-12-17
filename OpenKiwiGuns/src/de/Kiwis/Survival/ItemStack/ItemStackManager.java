package de.Kiwis.Survival.ItemStack;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.ArrayList;
import java.util.List;

public class ItemStackManager extends JavaPlugin {

    public static ItemStack KiwiDollar() {
        ItemStack KiwiDollar = new ItemStack(Material.GOLD_NUGGET);
        ItemMeta KiwiDollar_Meta = KiwiDollar.getItemMeta();
        KiwiDollar_Meta.setDisplayName(ChatColor.GREEN + "Kiwi Dollar");
        KiwiDollar_Meta.setCustomModelData(1);
        KiwiDollar.setItemMeta(KiwiDollar_Meta);
        return KiwiDollar;
    }
    public static ItemStack PMA2() {

        ItemStack pma = new ItemStack(Material.GREEN_DYE);
        ItemMeta pma_meta = pma.getItemMeta();
        pma_meta.setDisplayName(ChatColor.GOLD + "PMA2");
        List<String> Lore = new ArrayList<>();
        Lore.add(ChatColor.GRAY + "----------------------");
        Lore.add(ChatColor.GRAY + "Place on ground");
        Lore.add(ChatColor.GRAY + "Weight: 135g (0.29lbs)");
        Lore.add(ChatColor.GRAY + "Explosive weight: 95 grams TNT");
        Lore.add(ChatColor.GRAY + "Operating pressure: 7 kg (15.4lbs)");
        Lore.add(ChatColor.GRAY + "----------------------");
        pma_meta.setLore(Lore);
        Lore.clear();
        pma.setItemMeta(pma_meta);


        return pma;
    }
    public static ItemStack pmaBlueprint() {

        ItemStack pmablueprint = new ItemStack(Material.BROWN_DYE);
        ItemMeta pmablueprint_meta = pmablueprint.getItemMeta();
        pmablueprint_meta.setDisplayName(ChatColor.BLUE + "PMA2 BluePrint");
        pmablueprint_meta.setCustomModelData(18);
        List<String> lore0 = new ArrayList<String>();
        lore0.add(ChatColor.GRAY + "Right click to use");
        lore0.add(ChatColor.GOLD + "80% chance of success");
        pmablueprint_meta.setLore(lore0);
        lore0.clear();
        pmablueprint.setItemMeta(pmablueprint_meta);


        return pmablueprint;
    }
    public static  ItemStack Glock17() {
        ItemStack Glock = new ItemStack(Material.BROWN_DYE);
        // Glock.addUnsafeEnchantment(Enchantment.DAMAGE_ALL,1);
        ItemMeta Glock_meta = Glock.getItemMeta();
        Glock_meta.setCustomModelData(6);
        Glock_meta.setDisplayName(ChatColor.GOLD + "Glock-17");
        List<String> Glock_lore = new ArrayList<String>();
        Glock_lore.add(ChatColor.WHITE + "-------------------");
        Glock_lore.add(ChatColor.GRAY + "RightClick to shoot"  );
        Glock_lore.add(ChatColor.GRAY + "BulletType: 9x19mm");
        Glock_lore.add(ChatColor.GRAY + "Weight: 0.625 kg(1.377lb)");
        Glock_lore.add(ChatColor.GRAY + "GunType: HandGun");
        Glock_lore.add(ChatColor.GRAY + "Country: Austria");
        Glock_lore.add(ChatColor.WHITE + "-------------------");
        Glock_meta.setLore(Glock_lore);
        Glock_meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        Glock_lore.clear();
        Glock.setItemMeta(Glock_meta);
        return Glock;
    }
    public static ItemStack GlockBlueprint() {

        ItemStack GlockBlueprint = new ItemStack(Material.BROWN_DYE);
        ItemMeta GlockBlueprint_meta = GlockBlueprint.getItemMeta();
        GlockBlueprint_meta.setDisplayName(ChatColor.BLUE + "Glock 17 BluePrint");
        GlockBlueprint_meta.setCustomModelData(18);
        List<String> lore0 = new ArrayList<String>();
        lore0.add(ChatColor.GRAY + "Right click to use");
        lore0.add(ChatColor.GOLD + "80% chance of success");
        GlockBlueprint_meta.setLore(lore0);
        lore0.clear();
        GlockBlueprint.setItemMeta(GlockBlueprint_meta);


        return GlockBlueprint;
    }
    public static  ItemStack GlockAmmo() {
        ItemStack Bullet = new ItemStack(Material.BROWN_DYE);
        //Bullet.addUnsafeEnchantment(Enchantment.DAMAGE_ALL, 1);
        ItemMeta Bullet_Meta = Bullet.getItemMeta();
        Bullet_Meta.setCustomModelData(12);
        Bullet_Meta.setDisplayName("9x19mm round");
        Bullet_Meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        Bullet.setItemMeta(Bullet_Meta);
        return Bullet;
    }
    public static ItemStack GlockAmmoBlueprint() {

        ItemStack GlockAmmoBlueprint = new ItemStack(Material.BROWN_DYE);
        ItemMeta GlockAmmoBlueprint_meta = GlockAmmoBlueprint.getItemMeta();
        GlockAmmoBlueprint_meta.setDisplayName(ChatColor.BLUE + "9x19mm BluePrint");
        GlockAmmoBlueprint_meta.setCustomModelData(18);
        List<String> lore0 = new ArrayList<String>();
        lore0.add(ChatColor.GRAY + "Right click to use");
        lore0.add(ChatColor.GOLD + "80% chance of success");
        GlockAmmoBlueprint_meta.setLore(lore0);
        lore0.clear();
        GlockAmmoBlueprint.setItemMeta(GlockAmmoBlueprint_meta);


        return GlockAmmoBlueprint;
    }
    public static  ItemStack Famas() {
        ItemStack Famas = new ItemStack(Material.BROWN_DYE);
        ItemMeta Famas_meta = Famas.getItemMeta();
        Famas_meta.setCustomModelData(5);
        Famas_meta.setDisplayName(ChatColor.GOLD + "Famas F1");
        List<String> lore = new ArrayList<>();
        lore.add(ChatColor.WHITE + "-------------------");
        lore.add(ChatColor.GRAY + "RightClick to shoot"  );
        lore.add(ChatColor.GRAY + "BulletType: 5,56 x 45");
        lore.add(ChatColor.GRAY + "Weight: 3.61 kg (7.96 lb)");
        lore.add(ChatColor.GRAY + "GunType: Assault rifle");
        lore.add(ChatColor.GRAY + "Country: France");
        lore.add(ChatColor.WHITE + "-------------------");
        Famas_meta.setLore(lore);
        lore.clear();
        Famas.setItemMeta(Famas_meta);
        return Famas;
    }

    public static ItemStack FamasBlueprint() {

        ItemStack FamasBlueprint = new ItemStack(Material.BROWN_DYE);
        ItemMeta FamasBlueprint_meta = FamasBlueprint.getItemMeta();
        FamasBlueprint_meta.setDisplayName(ChatColor.BLUE + "MP7 BluePrint");
        FamasBlueprint_meta.setCustomModelData(18);
        List<String> lore0 = new ArrayList<String>();
        lore0.add(ChatColor.GRAY + "Right click to use");
        lore0.add(ChatColor.GOLD + "80% chance of success");
        FamasBlueprint_meta.setLore(lore0);
        lore0.clear();
        FamasBlueprint.setItemMeta(FamasBlueprint_meta);


        return FamasBlueprint;
    }
    public static ItemStack FamasAmmo() {
        ItemStack Bullet = new ItemStack(Material.BROWN_DYE);
        //Bullet.addUnsafeEnchantment(Enchantment.DAMAGE_ALL, 1);
        ItemMeta Bullet_Meta = Bullet.getItemMeta();
        Bullet_Meta.setCustomModelData(11);
        Bullet_Meta.setDisplayName("5,56 x 45mm round");
        Bullet_Meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        Bullet.setItemMeta(Bullet_Meta);
        return Bullet;
    }
    public static ItemStack famasammoBlueprint() {

        ItemStack famasammoBlueprint = new ItemStack(Material.BROWN_DYE);
        ItemMeta famasammoBlueprint_meta = famasammoBlueprint.getItemMeta();
        famasammoBlueprint_meta.setDisplayName(ChatColor.BLUE + "5,56x45mm BluePrint");
        famasammoBlueprint_meta.setCustomModelData(18);
        List<String> lore0 = new ArrayList<String>();
        lore0.add(ChatColor.GRAY + "Right click to use");
        lore0.add(ChatColor.GOLD + "80% chance of success");
        famasammoBlueprint_meta.setLore(lore0);
        lore0.clear();
        famasammoBlueprint.setItemMeta(famasammoBlueprint_meta);


        return famasammoBlueprint;
    }
    public static ItemStack MK2() {
        ItemStack mk2 = new ItemStack(Material.BROWN_DYE);
        ItemMeta mk2_meta = mk2.getItemMeta();
        mk2_meta.setCustomModelData(17);
        mk2_meta.setDisplayName(ChatColor.GOLD + "MK2");
        mk2.setItemMeta(mk2_meta);
        return mk2;
    }
    public static ItemStack MKBlueprint() {

        ItemStack MKBlueprint = new ItemStack(Material.BROWN_DYE);
        ItemMeta MKBlueprint_meta = MKBlueprint.getItemMeta();
        MKBlueprint_meta.setDisplayName(ChatColor.BLUE + "MK2 BluePrint");
        MKBlueprint_meta.setCustomModelData(18);
        List<String> lore0 = new ArrayList<String>();
        lore0.add(ChatColor.GRAY + "Right click to use");
        lore0.add(ChatColor.GOLD + "80% chance of success");
        MKBlueprint_meta.setLore(lore0);
        lore0.clear();
        MKBlueprint.setItemMeta(MKBlueprint_meta);


        return MKBlueprint;
    }


    public static ItemStack Smoke(){
        ItemStack mk2 = new ItemStack(Material.BROWN_DYE);
        ItemMeta mk2_meta = mk2.getItemMeta();
        mk2_meta.setCustomModelData(16);
        mk2_meta.setDisplayName(ChatColor.GOLD + "L83A1");
        mk2.setItemMeta(mk2_meta);
        return mk2;
    }
    public static ItemStack SmokeBlueprint() {

        ItemStack SmokeBlueprint = new ItemStack(Material.BROWN_DYE);
        ItemMeta SmokeBlueprint_meta = SmokeBlueprint.getItemMeta();
        SmokeBlueprint_meta.setDisplayName(ChatColor.BLUE + "L83A1 BluePrint");
        SmokeBlueprint_meta.setCustomModelData(18);
        List<String> lore0 = new ArrayList<String>();
        lore0.add(ChatColor.GRAY + "Right click to use");
        lore0.add(ChatColor.GOLD + "80% chance of success");
        SmokeBlueprint_meta.setLore(lore0);
        lore0.clear();
        SmokeBlueprint.setItemMeta(SmokeBlueprint_meta);


        return SmokeBlueprint;
    }

    public static ItemStack Vis100() {
        ItemStack vis = new ItemStack(Material.BROWN_DYE ,1);
        // HK.addUnsafeEnchantment(Enchantment.DAMAGE_ALL, 1);
        ItemMeta vis_Meta = vis.getItemMeta();
        vis_Meta.setCustomModelData(8);
        vis_Meta.setDisplayName(ChatColor.GOLD + "FB Vis100");
        List<String> lore0 = new ArrayList<String>();
        lore0.add(ChatColor.WHITE + "-------------------");
        lore0.add(ChatColor.GRAY + "RightClick to shoot"  );
        lore0.add(ChatColor.GRAY + "BulletType: 9 x 19mm");
        lore0.add(ChatColor.GRAY + "Weight: 0,695 kg(1.53lb)");
        lore0.add(ChatColor.GRAY + "GunType: Semi-automatic pistol");
        lore0.add(ChatColor.GRAY + "Country: Poland");
        lore0.add(ChatColor.WHITE + "-------------------");
        vis_Meta.setLore(lore0);
        lore0.clear();
        vis_Meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        vis.setItemMeta(vis_Meta);
        return vis;
    }
    public static ItemStack Vis100Blueprint() {

        ItemStack Vis100Blueprint = new ItemStack(Material.BROWN_DYE);
        ItemMeta Vis100Blueprint_meta = Vis100Blueprint.getItemMeta();
        Vis100Blueprint_meta.setDisplayName(ChatColor.BLUE + "FB Vis 100 BluePrint");
        Vis100Blueprint_meta.setCustomModelData(18);
        List<String> lore0 = new ArrayList<String>();
        lore0.add(ChatColor.GRAY + "Right click to use");
        lore0.add(ChatColor.GOLD + "80% chance of success");
        Vis100Blueprint_meta.setLore(lore0);
        lore0.clear();
        Vis100Blueprint.setItemMeta(Vis100Blueprint_meta);


        return Vis100Blueprint;
    }
    public static ItemStack Remington() {
        ItemStack AK = new ItemStack(Material.BROWN_DYE,1);
        //AK.addUnsafeEnchantment(Enchantment.DAMAGE_ALL, 1);
        ItemMeta AK_Meta = AK.getItemMeta();
        AK_Meta.setCustomModelData(2);
        AK_Meta.setDisplayName(ChatColor.GOLD + "Remington 870");
        List<String> lore0 = new ArrayList<String>();
        lore0.add(ChatColor.WHITE + "-------------------");
        lore0.add(ChatColor.GRAY + "RightClick to shoot"  );
        lore0.add(ChatColor.GRAY + "BulletType: 12 gauge");
        lore0.add(ChatColor.GRAY + "Weight: 3.6 kg(7.0lb)");
        lore0.add(ChatColor.GRAY + "GunType: Shotgun");
        lore0.add(ChatColor.GRAY + "Country: USA");
        lore0.add(ChatColor.WHITE + "-------------------");
        AK_Meta.setLore(lore0);
        lore0.clear();
        AK_Meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        AK.setItemMeta(AK_Meta);
        return AK;
    }
    public static ItemStack RemingtonBlueprint() {

        ItemStack RemingtonBlueprint = new ItemStack(Material.BROWN_DYE);
        ItemMeta RemingtonBlueprint_meta = RemingtonBlueprint.getItemMeta();
        RemingtonBlueprint_meta.setDisplayName(ChatColor.BLUE + "Remington 870 BluePrint");
        RemingtonBlueprint_meta.setCustomModelData(18);
        List<String> lore0 = new ArrayList<String>();
        lore0.add(ChatColor.GRAY + "Right click to use");
        lore0.add(ChatColor.GOLD + "80% chance of success");
        RemingtonBlueprint_meta.setLore(lore0);
        lore0.clear();
        RemingtonBlueprint.setItemMeta(RemingtonBlueprint_meta);


        return RemingtonBlueprint;
    }
    public static ItemStack RemingtonAmmo() {
        ItemStack Bullet = new ItemStack(Material.BROWN_DYE);
        //Bullet.addUnsafeEnchantment(Enchantment.DAMAGE_ALL, 1);
        ItemMeta Bullet_Meta = Bullet.getItemMeta();
        Bullet_Meta.setDisplayName("12 gauge");
        Bullet_Meta.setCustomModelData(15);
        Bullet_Meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        Bullet.setItemMeta(Bullet_Meta);
        return Bullet;
    }
    public static ItemStack RemingtonammoBlueprint() {

        ItemStack RemingtonammoBlueprint = new ItemStack(Material.BROWN_DYE);
        ItemMeta RemingtonammoBlueprint_meta = RemingtonammoBlueprint.getItemMeta();
        RemingtonammoBlueprint_meta.setDisplayName(ChatColor.BLUE + "12gauge BluePrint");
        RemingtonammoBlueprint_meta.setCustomModelData(18);
        List<String> lore0 = new ArrayList<String>();
        lore0.add(ChatColor.GRAY + "Right click to use");
        lore0.add(ChatColor.GOLD + "80% chance of success");
        RemingtonammoBlueprint_meta.setLore(lore0);
        lore0.clear();
        RemingtonammoBlueprint.setItemMeta(RemingtonammoBlueprint_meta);


        return RemingtonammoBlueprint;
    }
    public static ItemStack RG6() {
        ItemStack RG6 =  new ItemStack(Material.BROWN_DYE);
        ItemMeta RG6_Meta = RG6.getItemMeta();
        RG6_Meta.setCustomModelData(7);
        RG6_Meta.setDisplayName(ChatColor.GOLD + "RG6");
        List<String> lore0 = new ArrayList<String>();
        lore0.add(ChatColor.WHITE + "-------------------");
        lore0.add(ChatColor.GRAY + "RightClick to shoot"  );
        lore0.add(ChatColor.GRAY + "BulletType: 40mm");
        lore0.add(ChatColor.GRAY + "Weight: 6.2 kg (13.67 lb)");
        lore0.add(ChatColor.GRAY + "GunType: Revolver grenade launcher");
        lore0.add(ChatColor.GRAY + "Country: Russia");
        lore0.add(ChatColor.WHITE + "-------------------");
        RG6_Meta.setLore(lore0);
        lore0.clear();
        RG6.setItemMeta(RG6_Meta);
        return RG6;
    }
    public static ItemStack GR6Blueprint() {

        ItemStack RG6Blueprint = new ItemStack(Material.BROWN_DYE);
        ItemMeta RG6Blueprint_meta = RG6Blueprint.getItemMeta();
        RG6Blueprint_meta.setDisplayName(ChatColor.BLUE + "RG6 BluePrint");
        RG6Blueprint_meta.setCustomModelData(18);
        List<String> lore0 = new ArrayList<String>();
        lore0.add(ChatColor.GRAY + "Right click to use");
        lore0.add(ChatColor.GOLD + "80% chance of success");
        RG6Blueprint_meta.setLore(lore0);
        lore0.clear();
        RG6Blueprint.setItemMeta(RG6Blueprint_meta);


        return RG6Blueprint;
    }
    public static ItemStack RG6Ammo() {
        ItemStack Bullet = new ItemStack(Material.BROWN_DYE);
        //Bullet.addUnsafeEnchantment(Enchantment.DAMAGE_ALL, 1);
        ItemMeta Bullet_Meta = Bullet.getItemMeta();
        Bullet_Meta.setCustomModelData(14);
        Bullet_Meta.setDisplayName(ChatColor.GRAY + "40 mm");
        Bullet_Meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        Bullet.setItemMeta(Bullet_Meta);
        return Bullet;
    }
    public static ItemStack RGammoBlueprint() {

        ItemStack RGammoBlueprint = new ItemStack(Material.BROWN_DYE);
        ItemMeta RGammoBlueprint_meta = RGammoBlueprint.getItemMeta();
        RGammoBlueprint_meta.setDisplayName(ChatColor.BLUE + "40mm BluePrint");
        RGammoBlueprint_meta.setCustomModelData(18);
        List<String> lore0 = new ArrayList<String>();
        lore0.add(ChatColor.GRAY + "Right click to use");
        lore0.add(ChatColor.GOLD + "80% chance of success");
        RGammoBlueprint_meta.setLore(lore0);
        lore0.clear();
        RGammoBlueprint.setItemMeta(RGammoBlueprint_meta);


        return RGammoBlueprint;
    }
    public static ItemStack mp7() {
        ItemStack MP7 = new ItemStack(Material.BROWN_DYE,1);
        ItemMeta MP7_Meta = MP7.getItemMeta();
        MP7_Meta.setCustomModelData(4);
        MP7_Meta.setDisplayName(ChatColor.GOLD + "MP7");
        List<String> lore0 = new ArrayList<String>();
        lore0.add(ChatColor.WHITE + "-------------------");
        lore0.add(ChatColor.GRAY + "RightClick to shoot"  );
        lore0.add(ChatColor.GRAY + "BulletType: 4,6 x 30mm");
        lore0.add(ChatColor.GRAY + "Weight: 1,90 kg(4.2lb)");
        lore0.add(ChatColor.GRAY + "GunType: Submachine gun");
        lore0.add(ChatColor.GRAY + "Country: Germany");
        lore0.add(ChatColor.WHITE + "-------------------");
        MP7_Meta.setLore(lore0);
        lore0.clear();
        MP7.setItemMeta(MP7_Meta);
        return MP7;
    }
    public static ItemStack MP7Blueprint() {

        ItemStack MP7Blueprint = new ItemStack(Material.BROWN_DYE);
        ItemMeta MP7Blueprint_meta = MP7Blueprint.getItemMeta();
        MP7Blueprint_meta.setDisplayName(ChatColor.BLUE + "MP7 BluePrint");
        MP7Blueprint_meta.setCustomModelData(18);
        List<String> lore0 = new ArrayList<String>();
        lore0.add(ChatColor.GRAY + "Right click to use");
        lore0.add(ChatColor.GOLD + "80% chance of success");
        MP7Blueprint_meta.setLore(lore0);
        lore0.clear();
        MP7Blueprint.setItemMeta(MP7Blueprint_meta);


        return MP7Blueprint;
    }
    public static ItemStack MPAmmo() {
        ItemStack mpBullet = new ItemStack(Material.BROWN_DYE);
        ItemMeta mpBullet_Meta = mpBullet.getItemMeta();
        mpBullet_Meta.setCustomModelData(10);
        mpBullet_Meta.setDisplayName("4,6 x 30mm round");
        mpBullet.setItemMeta(mpBullet_Meta);

        return mpBullet;
    }
    public static ItemStack MPammoBlueprint() {

        ItemStack MPammoBlueprint = new ItemStack(Material.BROWN_DYE);
        ItemMeta MPammoBlueprint_meta = MPammoBlueprint.getItemMeta();
        MPammoBlueprint_meta.setDisplayName(ChatColor.BLUE + "4,6x30mm BluePrint");
        MPammoBlueprint_meta.setCustomModelData(18);
        List<String> lore0 = new ArrayList<String>();
        lore0.add(ChatColor.GRAY + "Right click to use");
        lore0.add(ChatColor.GOLD + "80% chance of success");
        MPammoBlueprint_meta.setLore(lore0);
        lore0.clear();
        MPammoBlueprint.setItemMeta(MPammoBlueprint_meta);


        return MPammoBlueprint;
    }
    public static  ItemStack HK417() {
        ItemStack HK = new ItemStack(Material.BROWN_DYE,1);
        ItemMeta HK_Meta = HK.getItemMeta();
        HK_Meta.setCustomModelData(3);
        HK_Meta.setDisplayName(ChatColor.GOLD + "HK417");
        List<String> lore0 = new ArrayList<String>();
        lore0.add(ChatColor.WHITE + "-------------------");
        lore0.add(ChatColor.GRAY + "RightClick to shoot"  );
        lore0.add(ChatColor.GRAY + "BulletType: 7,62 × 51mm");
        lore0.add(ChatColor.GRAY + "Weight: 3,87 kg(8.5lb)");
        lore0.add(ChatColor.GRAY + "GunType: Battle rifle/Designated");
        lore0.add(ChatColor.GRAY + "Country: Germany");
        lore0.add(ChatColor.WHITE + "-------------------");
        HK_Meta.setLore(lore0);
        lore0.clear();
        HK_Meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        HK.setItemMeta(HK_Meta);
        return HK;
    }
    public static ItemStack HK417Blueprint() {

        ItemStack HK417Blueprint = new ItemStack(Material.BROWN_DYE);
        ItemMeta HK417Blueprint_meta = HK417Blueprint.getItemMeta();
        HK417Blueprint_meta.setDisplayName(ChatColor.BLUE + "HK417 BluePrint");
        HK417Blueprint_meta.setCustomModelData(18);
        List<String> lore0 = new ArrayList<String>();
        lore0.add(ChatColor.GRAY + "Right click to use");
        lore0.add(ChatColor.GOLD + "80% chance of success");
        HK417Blueprint_meta.setLore(lore0);
        lore0.clear();
        HK417Blueprint.setItemMeta(HK417Blueprint_meta);


        return HK417Blueprint;
    }
    public static ItemStack HkAmmo() {
        ItemStack Bullet = new ItemStack(Material.BROWN_DYE);
        //Bullet.addUnsafeEnchantment(Enchantment.DAMAGE_ALL, 1);
        ItemMeta Bullet_Meta = Bullet.getItemMeta();
        Bullet_Meta.setDisplayName("7,62 x 51mm round");
        Bullet_Meta.setCustomModelData(9);
        Bullet_Meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        Bullet.setItemMeta(Bullet_Meta);
        return Bullet;
    }
    public static ItemStack HKammoBlueprint() {

        ItemStack HKammoBlueprint = new ItemStack(Material.BROWN_DYE);
        ItemMeta HKammoBlueprint_meta = HKammoBlueprint.getItemMeta();
        HKammoBlueprint_meta.setDisplayName(ChatColor.BLUE + "7,62x51mm BluePrint");
        HKammoBlueprint_meta.setCustomModelData(18);
        List<String> lore0 = new ArrayList<String>();
        lore0.add(ChatColor.GRAY + "Right click to use");
        lore0.add(ChatColor.GOLD + "80% chance of success");
        HKammoBlueprint_meta.setLore(lore0);
        lore0.clear();
        HKammoBlueprint.setItemMeta(HKammoBlueprint_meta);


        return HKammoBlueprint;
    }
    public static  ItemStack Ak() {
        ItemStack AK = new ItemStack(Material.BROWN_DYE, 1);
        // AK.addUnsafeEnchantment(Enchantment.DAMAGE_ALL, 1);
        ItemMeta AK_Meta = AK.getItemMeta();
        AK_Meta.setCustomModelData(1);
        AK_Meta.setDisplayName(ChatColor.GOLD + "AK-47");
        List<String> lore1 = new ArrayList<String>();
        lore1.add(ChatColor.WHITE + "-------------------");
        lore1.add(ChatColor.GRAY + "RightClick to shoot");
        lore1.add(ChatColor.GRAY + "BulletType: 7,62 × 39mm");
        lore1.add(ChatColor.GRAY + "Weight: 4,3 kg(7.7lb)");
        lore1.add(ChatColor.GRAY + "GunType: Assault rifle");
        lore1.add(ChatColor.GRAY + "Country: Russia");
        lore1.add(ChatColor.WHITE + "-------------------");
        AK_Meta.setLore(lore1);
        lore1.clear();
        AK_Meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        AK.setItemMeta(AK_Meta);
        return AK;
    }
    public static ItemStack AkBlueprint() {

        ItemStack AKBlueprint = new ItemStack(Material.BROWN_DYE);
        ItemMeta AkBlueprint_meta = AKBlueprint.getItemMeta();
        AkBlueprint_meta.setDisplayName(ChatColor.BLUE + "AK47 BluePrint");
        AkBlueprint_meta.setCustomModelData(18);
        List<String> lore0 = new ArrayList<String>();
        lore0.add(ChatColor.GRAY + "Right click to use");
        lore0.add(ChatColor.GOLD + "80% chance of success");
        AkBlueprint_meta.setLore(lore0);
        lore0.clear();
        AKBlueprint.setItemMeta(AkBlueprint_meta);


        return AKBlueprint;
    }
    public static ItemStack AkAmmo() {


        ItemStack Bullet = new ItemStack(Material.BROWN_DYE);
        ItemMeta Bullet_Meta = Bullet.getItemMeta();
        Bullet_Meta.setCustomModelData(13);
        Bullet_Meta.setDisplayName("7,62 x 39mm round");
        Bullet_Meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        Bullet.setItemMeta(Bullet_Meta);
        return Bullet;
    }
    public static ItemStack AKammoBlueprint() {

        ItemStack AKammoBlueprint = new ItemStack(Material.BROWN_DYE);
        ItemMeta AKammoBlueprint_meta = AKammoBlueprint.getItemMeta();
        AKammoBlueprint_meta.setDisplayName(ChatColor.BLUE + "7,62x39mm BluePrint");
        AKammoBlueprint_meta.setCustomModelData(18);
        List<String> lore0 = new ArrayList<String>();
        lore0.add(ChatColor.GRAY + "Right click to use");
        lore0.add(ChatColor.GOLD + "80% chance of success");
        AKammoBlueprint_meta.setLore(lore0);
        lore0.clear();
        AKammoBlueprint.setItemMeta(AKammoBlueprint_meta);


        return AKammoBlueprint;
    }


    public static ItemStack Merchant() {
        ItemStack Merchant = new ItemStack(Material.BROWN_DYE);
        ItemMeta Merchant_Meta = Merchant.getItemMeta();
        Merchant_Meta.setDisplayName(ChatColor.BLUE + "Merchant Blueprint");
        Merchant_Meta.setCustomModelData(18);
        List<String> lore123 = new ArrayList<String>();
        lore123.add(ChatColor.GRAY + "Right click to use");
        lore123.add(ChatColor.GOLD + "95% chance of success");
        Merchant_Meta.setLore(lore123);
        lore123.clear();
        Merchant.setItemMeta(Merchant_Meta);

        
        return Merchant;
    }

}
