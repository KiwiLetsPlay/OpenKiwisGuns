package de.Kiwis.Survival.Merchant;

import org.bukkit.ChatColor;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class VillagerNameGenerator {

    private static final List<String> villagerNames = new ArrayList<>();

    static {
        // Füge die gewünschten Namen für den Villager hinzu
        villagerNames.add("Ammo Annie "+ ChatColor.GRAY + " | ");
        villagerNames.add("Bullet Bill"+ ChatColor.GRAY + " | ");
        villagerNames.add("Shotgun Sally"+ ChatColor.GRAY + " | ");
        villagerNames.add("Revolver Rick" + ChatColor.GRAY + " | ");
        villagerNames.add("Glock Gloria" + ChatColor.GRAY + " | ");
        villagerNames.add("Magnum Mike"+ ChatColor.GRAY + " | ");
        villagerNames.add("Rifle Rosie"+ ChatColor.GRAY + " | ");
        villagerNames.add("Pistol Pete"+ ChatColor.GRAY + " | ");
        villagerNames.add("Ammo Andy"+ ChatColor.GRAY + " | ");
        villagerNames.add("Sniper Steve"+ ChatColor.GRAY + " | ");
        villagerNames.add("Musket Mary"+ ChatColor.GRAY + " | ");
        villagerNames.add("Gatling Gun Gary"+ ChatColor.GRAY + " | ");
        villagerNames.add("Firearm Fiona"+ ChatColor.GRAY + " | ");
        villagerNames.add("Bazooka Bob"+ ChatColor.GRAY + " | ");
        villagerNames.add("Trigger Tim"+ ChatColor.GRAY + " | ");
        villagerNames.add("Carbine Carla"+ ChatColor.GRAY + " | ");
        villagerNames.add("Minigun Max"+ ChatColor.GRAY + " | ");
        villagerNames.add("Shell Sherry"+ ChatColor.GRAY + " | ");
        villagerNames.add("Ammo Al"+ ChatColor.GRAY + " | ");
        villagerNames.add("Musket Matt"+ ChatColor.GRAY + " | ");
        villagerNames.add("Winchester Wendy"+ ChatColor.GRAY + " | ");
        villagerNames.add("Rifle Ron"+ ChatColor.GRAY + " | ");
        villagerNames.add("Scope Sarah"+ ChatColor.GRAY + " | ");
        villagerNames.add("Colt Cody"+ ChatColor.GRAY + " | ");
        villagerNames.add("Beretta Brenda"+ ChatColor.GRAY + " | ");
        villagerNames.add("Handgun Hank"+ ChatColor.GRAY + " | ");
        villagerNames.add("Tommy Gun Tanya"+ ChatColor.GRAY + " | ");
        villagerNames.add("Grenade Gus"+ ChatColor.GRAY + " | ");
        villagerNames.add("Smith & Wesson Sally"+ ChatColor.GRAY + " | ");
        villagerNames.add("Shotgun Sam"+ ChatColor.GRAY + " | ");
        villagerNames.add("Uzi Ulysses"+ ChatColor.GRAY + " | ");
        villagerNames.add("Bulletproof Betty"+ ChatColor.GRAY + " | ");
        villagerNames.add("Ammo Art"+ ChatColor.GRAY + " | ");
        villagerNames.add("Glocky Gloria"+ ChatColor.GRAY + " | ");
        villagerNames.add("Molotov Mike"+ ChatColor.GRAY + " | ");
        villagerNames.add("Dynamite Dave"+ ChatColor.GRAY + " | ");
        villagerNames.add("AK-47 Andy"+ ChatColor.GRAY + " | ");
        villagerNames.add("Sniper Sally"+ ChatColor.GRAY + " | ");
        villagerNames.add("Cap Gun Carl"+ ChatColor.GRAY + " | ");
        villagerNames.add("Crossbow Carol"+ ChatColor.GRAY + " | ");
        villagerNames.add("Bayonet Ben"+ ChatColor.GRAY + " | ");
        villagerNames.add("Ammo Arnold"+ ChatColor.GRAY + " | ");
        villagerNames.add("Six-Shooter Sue"+ ChatColor.GRAY + " | ");
        villagerNames.add("Machine Gun Marty"+ ChatColor.GRAY + " | ");
        villagerNames.add("Winchester Wilma"+ ChatColor.GRAY + " | ");
        villagerNames.add("Blunderbuss Bob"+ ChatColor.GRAY + " | ");
        villagerNames.add("Magnum Molly"+ ChatColor.GRAY + " | ");
        villagerNames.add("Flare Gun Frank"+ ChatColor.GRAY + " | ");
        villagerNames.add("Revolver Rita"+ ChatColor.GRAY + " | ");
        villagerNames.add("Ammo Aaron"+ ChatColor.GRAY + " | ");
        villagerNames.add("Deadeye Dan"+ ChatColor.GRAY + " | ");
        villagerNames.add("Ricochet Ruby"+ ChatColor.GRAY + " | ");
        villagerNames.add("Smokeless Joe"+ ChatColor.GRAY + " | ");
        villagerNames.add("Desert Eagle Dave"+ ChatColor.GRAY + " | ");
        villagerNames.add("Gunpowder Gail"+ ChatColor.GRAY + " | ");
        villagerNames.add("Luger Linda"+ ChatColor.GRAY + " | ");
        villagerNames.add("Cartridge Charlie"+ ChatColor.GRAY + " | ");
        villagerNames.add("Peacemaker Paul"+ ChatColor.GRAY + " | ");
        villagerNames.add("Sawed-Off Steve"+ ChatColor.GRAY + " | ");
        villagerNames.add("Gunpowder Gary"+ ChatColor.GRAY + " | ");
        villagerNames.add("Double-Barrel Bonnie"+ ChatColor.GRAY + " | ");
        villagerNames.add("Snub-Nose Nancy"+ ChatColor.GRAY + " | ");
        villagerNames.add("Hammerless Harry"+ ChatColor.GRAY + " | ");
        villagerNames.add("Black-Powder Betty"+ ChatColor.GRAY + " | ");
        villagerNames.add("Hollow-Point Helen"+ ChatColor.GRAY + " | ");
        villagerNames.add("Lever-Action Larry"+ ChatColor.GRAY + " | ");
        villagerNames.add("Silencer Susan"+ ChatColor.GRAY + " | ");
        villagerNames.add("Scoped Sally"+ ChatColor.GRAY + " | ");
        villagerNames.add("Shotshell Sharon"+ ChatColor.GRAY + " | ");
        villagerNames.add("Pepperbox Penny"+ ChatColor.GRAY + " | ");
        villagerNames.add("Scoped Sandra"+ ChatColor.GRAY + " | ");
        villagerNames.add("Ricochet Ryan"+ ChatColor.GRAY + " | ");
        villagerNames.add("Smokeless Jane"+ ChatColor.GRAY + " | ");
        villagerNames.add("Gunpowder Gwen"+ ChatColor.GRAY + " | ");
        villagerNames.add("Cartridge Cheryl"+ ChatColor.GRAY + " | ");
        villagerNames.add("Peacemaker Pete"+ ChatColor.GRAY + " | ");
        villagerNames.add("Sawed-Off Stella"+ ChatColor.GRAY + " | ");
        villagerNames.add("Snoop Smokin' Dog"+ ChatColor.GRAY + " | ");
        villagerNames.add("Revolver Ocelot"+ ChatColor.GRAY + " | ");
        // Füge weitere Namen nach Bedarf hinzu
    }

    public static String getRandomVillagerName() {
        // Wähle zufälligen Namen aus der Liste
        Random random = new Random();
        int randomIndex = random.nextInt(villagerNames.size());
        return villagerNames.get(randomIndex);
    }
}