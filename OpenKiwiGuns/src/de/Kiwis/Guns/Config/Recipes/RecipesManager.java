package de.Kiwis.Guns.Config.Recipes;


import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.IOException;

public class RecipesManager {
    public static YamlConfiguration cfg = YamlConfiguration.loadConfiguration(createRecipes.RecipesConfig);

    public static void Recipes() {
        cfg.options().header("// Each row in the crafting shape must contain exactly 3 characters.\n" +
                "// Every character must be either a space (' ') or a valid ingredient key (A–I).\n" +
                "// Null or shorter rows are not allowed and will cause an IllegalArgumentException.\n");
        cfg.set("AK.Recipe", "Material");
        cfg.set("AK.Recipe.Material1", "IRON_INGOT");
        cfg.set("AK.Recipe.Material2", "IRON_BLOCK");
        cfg.set("AK.Recipe.Material3", "OAK_PLANKS");
        cfg.set("AK.Recipe.Material4", "AIR");
        cfg.set("AK.Recipe.Material5", "AIR");
        cfg.set("AK.Recipe.Material6", "AIR");
        cfg.set("AK.Recipe.Material7", "AIR");
        cfg.set("AK.Recipe.Material8", "AIR");
        cfg.set("AK.Recipe.Material9", "AIR");
        cfg.set("AK.Recipe.MaterialLetter1", "A");
        cfg.set("AK.Recipe.MaterialLetter2", "B");
        cfg.set("AK.Recipe.MaterialLetter3", "C");
        cfg.set("AK.Recipe.MaterialLetter4", "D");
        cfg.set("AK.Recipe.MaterialLetter5", "E");
        cfg.set("AK.Recipe.MaterialLetter6", "F");
        cfg.set("AK.Recipe.MaterialLetter7", "G");
        cfg.set("AK.Recipe.MaterialLetter8", "H");
        cfg.set("AK.Recipe.MaterialLetter9", "I");
        cfg.set("AK.Recipe.ShapeRow1", "   ");
        cfg.set("AK.Recipe.ShapeRow2", "ABC");
        cfg.set("AK.Recipe.ShapeRow3", " A ");

        //RG6
        cfg.set("RG6.Recipe", "Material");
        cfg.set("RG6.Recipe.Material1", "IRON_INGOT");
        cfg.set("RG6.Recipe.Material2", "IRON_BLOCK");
        cfg.set("RG6.Recipe.Material3", "Lever");
        cfg.set("RG6.Recipe.Material4", "AIR");
        cfg.set("RG6.Recipe.Material5", "AIR");
        cfg.set("RG6.Recipe.Material6", "AIR");
        cfg.set("RG6.Recipe.Material7", "AIR");
        cfg.set("RG6.Recipe.Material8", "AIR");
        cfg.set("RG6.Recipe.Material9", "AIR");
        cfg.set("RG6.Recipe.MaterialLetter1", "A");
        cfg.set("RG6.Recipe.MaterialLetter2", "B");
        cfg.set("RG6.Recipe.MaterialLetter3", "C");
        cfg.set("RG6.Recipe.MaterialLetter4", "D");
        cfg.set("RG6.Recipe.MaterialLetter5", "E");
        cfg.set("RG6.Recipe.MaterialLetter6", "F");
        cfg.set("RG6.Recipe.MaterialLetter7", "G");
        cfg.set("RG6.Recipe.MaterialLetter8", "H");
        cfg.set("RG6.Recipe.MaterialLetter9", "I");
        cfg.set("RG6.Recipe.ShapeRow1", "   ");
        cfg.set("RG6.Recipe.ShapeRow2", "ABA");
        cfg.set("RG6.Recipe.ShapeRow3", "AC ");

        //PMA2
        cfg.set("PMA2.Recipe", "Material");
        cfg.set("PMA2.Recipe.Material1", "LIGHT_WEIGHTED_PRESSURE_PLATE");
        cfg.set("PMA2.Recipe.Material2", "TNT");
        cfg.set("PMA2.Recipe.Material3", "AIR");
        cfg.set("PMA2.Recipe.Material4", "AIR");
        cfg.set("PMA2.Recipe.Material5", "AIR");
        cfg.set("PMA2.Recipe.Material6", "AIR");
        cfg.set("PMA2.Recipe.Material7", "AIR");
        cfg.set("PMA2.Recipe.Material8", "AIR");
        cfg.set("PMA2.Recipe.Material9", "AIR");
        cfg.set("PMA2.Recipe.MaterialLetter1", "A");
        cfg.set("PMA2.Recipe.MaterialLetter2", "B");
        cfg.set("PMA2.Recipe.MaterialLetter3", "C");
        cfg.set("PMA2.Recipe.MaterialLetter4", "D");
        cfg.set("PMA2.Recipe.MaterialLetter5", "E");
        cfg.set("PMA2.Recipe.MaterialLetter6", "F");
        cfg.set("PMA2.Recipe.MaterialLetter7", "G");
        cfg.set("PMA2.Recipe.MaterialLetter8", "H");
        cfg.set("PMA2.Recipe.MaterialLetter9", "I");
        cfg.set("PMA2.Recipe.ShapeRow1", "AAA");
        cfg.set("PMA2.Recipe.ShapeRow2", "BBB");
        cfg.set("PMA2.Recipe.ShapeRow3", "BBB");
        // HK417
        cfg.set("HK417.Recipe", "Material");
        cfg.set("HK417.Recipe.Material1", "IRON_INGOT");
        cfg.set("HK417.Recipe.Material2", "IRON_BLOCK");
        cfg.set("HK417.Recipe.Material3", "LEVER");
        cfg.set("HK417.Recipe.Material4", "GLASS_PANE");
        cfg.set("HK417.Recipe.Material5", "AIR");
        cfg.set("HK417.Recipe.Material6", "AIR");
        cfg.set("HK417.Recipe.Material7", "AIR");
        cfg.set("HK417.Recipe.Material8", "AIR");
        cfg.set("HK417.Recipe.Material9", "AIR");
        cfg.set("HK417.Recipe.MaterialLetter1", "A");
        cfg.set("HK417.Recipe.MaterialLetter2", "B");
        cfg.set("HK417.Recipe.MaterialLetter3", "C");
        cfg.set("HK417.Recipe.MaterialLetter4", "D");
        cfg.set("HK417.Recipe.MaterialLetter5", "E");
        cfg.set("HK417.Recipe.MaterialLetter6", "F");
        cfg.set("HK417.Recipe.MaterialLetter7", "G");
        cfg.set("HK417.Recipe.MaterialLetter8", "H");
        cfg.set("HK417.Recipe.MaterialLetter9", "I");
        cfg.set("HK417.Recipe.ShapeRow1", "DAD");
        cfg.set("HK417.Recipe.ShapeRow2", "ABA");
        cfg.set("HK417.Recipe.ShapeRow3", " CA");
        // MP7
        cfg.set("MP7.Recipe", "Material");
        cfg.set("MP7.Recipe.Material1", "IRON_INGOT");
        cfg.set("MP7.Recipe.Material2", "TRIPWIRE_HOOK");
        cfg.set("MP7.Recipe.Material3", "AIR");
        cfg.set("MP7.Recipe.Material4", "AIR");
        cfg.set("MP7.Recipe.Material5", "AIR");
        cfg.set("MP7.Recipe.Material6", "AIR");
        cfg.set("MP7.Recipe.Material7", "AIR");
        cfg.set("MP7.Recipe.Material8", "AIR");
        cfg.set("MP7.Recipe.Material9", "AIR");
        cfg.set("MP7.Recipe.MaterialLetter1", "A");
        cfg.set("MP7.Recipe.MaterialLetter2", "B");
        cfg.set("MP7.Recipe.MaterialLetter3", "C");
        cfg.set("MP7.Recipe.MaterialLetter4", "D");
        cfg.set("MP7.Recipe.MaterialLetter5", "E");
        cfg.set("MP7.Recipe.MaterialLetter6", "F");
        cfg.set("MP7.Recipe.MaterialLetter7", "G");
        cfg.set("MP7.Recipe.MaterialLetter8", "H");
        cfg.set("MP7.Recipe.MaterialLetter9", "I");
        cfg.set("MP7.Recipe.ShapeRow1", "  B");
        cfg.set("MP7.Recipe.ShapeRow2", "AAA");
        cfg.set("MP7.Recipe.ShapeRow3", " A ");
        // Famas
        cfg.set("Famas.Recipe", "Material");
        cfg.set("Famas.Recipe.Material1", "IRON_INGOT");
        cfg.set("Famas.Recipe.Material2", "IRON_BLOCK");
        cfg.set("Famas.Recipe.Material3", "LEVER");
        cfg.set("Famas.Recipe.Material4", "AIR");
        cfg.set("Famas.Recipe.Material5", "AIR");
        cfg.set("Famas.Recipe.Material6", "AIR");
        cfg.set("Famas.Recipe.Material7", "AIR");
        cfg.set("Famas.Recipe.Material8", "AIR");
        cfg.set("Famas.Recipe.Material9", "AIR");
        cfg.set("Famas.Recipe.MaterialLetter1", "A");
        cfg.set("Famas.Recipe.MaterialLetter2", "B");
        cfg.set("Famas.Recipe.MaterialLetter3", "C");
        cfg.set("Famas.Recipe.MaterialLetter4", "D");
        cfg.set("Famas.Recipe.MaterialLetter5", "E");
        cfg.set("Famas.Recipe.MaterialLetter6", "F");
        cfg.set("Famas.Recipe.MaterialLetter7", "G");
        cfg.set("Famas.Recipe.MaterialLetter8", "H");
        cfg.set("Famas.Recipe.MaterialLetter9", "I");
        cfg.set("Famas.Recipe.ShapeRow1", " AA");
        cfg.set("Famas.Recipe.ShapeRow2", "ABA");
        cfg.set("Famas.Recipe.ShapeRow3", " CA");
        // Glock
        cfg.set("Glock.Recipe", "Material");
        cfg.set("Glock.Recipe.Material1", "IRON_INGOT");
        cfg.set("Glock.Recipe.Material2", "LEVER");
        cfg.set("Glock.Recipe.Material3", "AIR");
        cfg.set("Glock.Recipe.Material4", "AIR");
        cfg.set("Glock.Recipe.Material5", "AIR");
        cfg.set("Glock.Recipe.Material6", "AIR");
        cfg.set("Glock.Recipe.Material7", "AIR");
        cfg.set("Glock.Recipe.Material8", "AIR");
        cfg.set("Glock.Recipe.Material9", "AIR");
        cfg.set("Glock.Recipe.MaterialLetter1", "A");
        cfg.set("Glock.Recipe.MaterialLetter2", "B");
        cfg.set("Glock.Recipe.MaterialLetter3", "C");
        cfg.set("Glock.Recipe.MaterialLetter4", "D");
        cfg.set("Glock.Recipe.MaterialLetter5", "E");
        cfg.set("Glock.Recipe.MaterialLetter6", "F");
        cfg.set("Glock.Recipe.MaterialLetter7", "G");
        cfg.set("Glock.Recipe.MaterialLetter8", "H");
        cfg.set("Glock.Recipe.MaterialLetter9", "I");
        cfg.set("Glock.Recipe.ShapeRow1", "   ");
        cfg.set("Glock.Recipe.ShapeRow2", "AAA");
        cfg.set("Glock.Recipe.ShapeRow3", " BA");
        // smoke
        cfg.set("Smoke.Recipe", "Material");
        cfg.set("Smoke.Recipe.Material1", "IRON_INGOT");
        cfg.set("Smoke.Recipe.Material2", "INk_SAC");
        cfg.set("Smoke.Recipe.Material3", "GREEN_DYE");
        cfg.set("Smoke.Recipe.Material4", "GUNPOWDER");
        cfg.set("Smoke.Recipe.Material5", "AIR");
        cfg.set("Smoke.Recipe.Material6", "AIR");
        cfg.set("Smoke.Recipe.Material7", "AIR");
        cfg.set("Smoke.Recipe.Material8", "AIR");
        cfg.set("Smoke.Recipe.Material9", "AIR");
        cfg.set("Smoke.Recipe.MaterialLetter1", "A");
        cfg.set("Smoke.Recipe.MaterialLetter2", "B");
        cfg.set("Smoke.Recipe.MaterialLetter3", "C");
        cfg.set("Smoke.Recipe.MaterialLetter4", "D");
        cfg.set("Smoke.Recipe.MaterialLetter5", "E");
        cfg.set("Smoke.Recipe.MaterialLetter6", "F");
        cfg.set("Smoke.Recipe.MaterialLetter7", "G");
        cfg.set("Smoke.Recipe.MaterialLetter8", "H");
        cfg.set("Smoke.Recipe.MaterialLetter9", "I");
        cfg.set("Smoke.Recipe.ShapeRow1", " D ");
        cfg.set("Smoke.Recipe.ShapeRow2", "CBC");
        cfg.set("Smoke.Recipe.ShapeRow3", "ABA");
        // Vis
        cfg.set("Vis.Recipe", "Material");
        cfg.set("Vis.Recipe.Material1", "IRON_INGOT");
        cfg.set("Vis.Recipe.Material2", "LEVER");
        cfg.set("Vis.Recipe.Material3", "TRIPWIRE_HOOK");
        cfg.set("Vis.Recipe.Material4", "AIR");
        cfg.set("Vis.Recipe.Material5", "AIR");
        cfg.set("Vis.Recipe.Material6", "AIR");
        cfg.set("Vis.Recipe.Material7", "AIR");
        cfg.set("Vis.Recipe.Material8", "AIR");
        cfg.set("Vis.Recipe.Material9", "AIR");
        cfg.set("Vis.Recipe.MaterialLetter1", "A");
        cfg.set("Vis.Recipe.MaterialLetter2", "B");
        cfg.set("Vis.Recipe.MaterialLetter3", "C");
        cfg.set("Vis.Recipe.MaterialLetter4", "D");
        cfg.set("Vis.Recipe.MaterialLetter5", "E");
        cfg.set("Vis.Recipe.MaterialLetter6", "F");
        cfg.set("Vis.Recipe.MaterialLetter7", "G");
        cfg.set("Vis.Recipe.MaterialLetter8", "H");
        cfg.set("Vis.Recipe.MaterialLetter9", "I");
        cfg.set("Vis.Recipe.ShapeRow1", "  C");
        cfg.set("Vis.Recipe.ShapeRow2", "AAA");
        cfg.set("Vis.Recipe.ShapeRow3", " BA");
        // Remington
        cfg.set("Remington.Recipe", "Material");
        cfg.set("Remington.Recipe.Material1", "IRON_INGOT");
        cfg.set("Remington.Recipe.Material2", "IRON_BLOCK");
        cfg.set("Remington.Recipe.Material3", "OAK_PLANKS");
        cfg.set("Remington.Recipe.Material4", "OAK_SLAB");
        cfg.set("Remington.Recipe.Material5", "AIR");
        cfg.set("Remington.Recipe.Material6", "AIR");
        cfg.set("Remington.Recipe.Material7", "AIR");
        cfg.set("Remington.Recipe.Material8", "AIR");
        cfg.set("Remington.Recipe.Material9", "AIR");
        cfg.set("Remington.Recipe.MaterialLetter1", "A");
        cfg.set("Remington.Recipe.MaterialLetter2", "B");
        cfg.set("Remington.Recipe.MaterialLetter3", "C");
        cfg.set("Remington.Recipe.MaterialLetter4", "D");
        cfg.set("Remington.Recipe.MaterialLetter5", "E");
        cfg.set("Remington.Recipe.MaterialLetter6", "F");
        cfg.set("Remington.Recipe.MaterialLetter7", "G");
        cfg.set("Remington.Recipe.MaterialLetter8", "H");
        cfg.set("Remington.Recipe.MaterialLetter9", "I");
        cfg.set("Remington.Recipe.ShapeRow1", "   ");
        cfg.set("Remington.Recipe.ShapeRow2", "ABC");
        cfg.set("Remington.Recipe.ShapeRow3", "DA ");

        //Mk2
        cfg.set("Mk2.Recipe", "Material");
        cfg.set("Mk2.Recipe.Material1", "IRON_INGOT");
        cfg.set("Mk2.Recipe.Material2", "TNT");
        cfg.set("Mk2.Recipe.Material3", "GREEN_DYE");
        cfg.set("Mk2.Recipe.Material4", "GUNPOWDER");
        cfg.set("Mk2.Recipe.Material5", "AIR");
        cfg.set("Mk2.Recipe.Material6", "AIR");
        cfg.set("Mk2.Recipe.Material7", "AIR");
        cfg.set("Mk2.Recipe.Material8", "AIR");
        cfg.set("Mk2.Recipe.Material9", "AIR");
        cfg.set("Mk2.Recipe.MaterialLetter1", "A");
        cfg.set("Mk2.Recipe.MaterialLetter2", "B");
        cfg.set("Mk2.Recipe.MaterialLetter3", "C");
        cfg.set("Mk2.Recipe.MaterialLetter4", "D");
        cfg.set("Mk2.Recipe.MaterialLetter5", "E");
        cfg.set("Mk2.Recipe.MaterialLetter6", "F");
        cfg.set("Mk2.Recipe.MaterialLetter7", "G");
        cfg.set("Mk2.Recipe.MaterialLetter8", "H");
        cfg.set("Mk2.Recipe.MaterialLetter9", "I");
        cfg.set("Mk2.Recipe.ShapeRow1", " D ");
        cfg.set("Mk2.Recipe.ShapeRow2", "CBC");
        cfg.set("Mk2.Recipe.ShapeRow3", "ABA");
        // 9x19mm
        cfg.set("9x19mm.Recipe", "Material");
        cfg.set("9x19mm.Recipe.Material1", "GOLD_NUGGET");
        cfg.set("9x19mm.Recipe.Material2", "LIGHT_WEIGHTED_PRESSURE_PLATE");
        cfg.set("9x19mm.Recipe.Material3", "GUNPOWDER");
        cfg.set("9x19mm.Recipe.Material4", "AIR");
        cfg.set("9x19mm.Recipe.Material5", "AIR");
        cfg.set("9x19mm.Recipe.Material6", "AIR");
        cfg.set("9x19mm.Recipe.Material7", "AIR");
        cfg.set("9x19mm.Recipe.Material8", "AIR");
        cfg.set("9x19mm.Recipe.Material9", "AIR");
        cfg.set("9x19mm.Recipe.MaterialLetter1", "A");
        cfg.set("9x19mm.Recipe.MaterialLetter2", "B");
        cfg.set("9x19mm.Recipe.MaterialLetter3", "C");
        cfg.set("9x19mm.Recipe.MaterialLetter4", "D");
        cfg.set("9x19mm.Recipe.MaterialLetter5", "E");
        cfg.set("9x19mm.Recipe.MaterialLetter6", "F");
        cfg.set("9x19mm.Recipe.MaterialLetter7", "G");
        cfg.set("9x19mm.Recipe.MaterialLetter8", "H");
        cfg.set("9x19mm.Recipe.MaterialLetter9", "I");
        cfg.set("9x19mm.Recipe.ShapeRow1", " A ");
        cfg.set("9x19mm.Recipe.ShapeRow2", "ACA");
        cfg.set("9x19mm.Recipe.ShapeRow3", "ABA");
        cfg.set("9x19mm.Recipe.amount", 1);
        // 5,56x45mm
        cfg.set("5,56x45mm.Recipe", "Material");
        cfg.set("5,56x45mm.Recipe.Material1", "GOLD_INGOT");
        cfg.set("5,56x45mm.Recipe.Material2", "LIGHT_WEIGHTED_PRESSURE_PLATE");
        cfg.set("5,56x45mm.Recipe.Material3", "GUNPOWDER");
        cfg.set("5,56x45mm.Recipe.Material4", "COPPER_INGOT");
        cfg.set("5,56x45mm.Recipe.Material5", "AIR");
        cfg.set("5,56x45mm.Recipe.Material6", "AIR");
        cfg.set("5,56x45mm.Recipe.Material7", "AIR");
        cfg.set("5,56x45mm.Recipe.Material8", "AIR");
        cfg.set("5,56x45mm.Recipe.Material9", "AIR");
        cfg.set("5,56x45mm.Recipe.MaterialLetter1", "A");
        cfg.set("5,56x45mm.Recipe.MaterialLetter2", "B");
        cfg.set("5,56x45mm.Recipe.MaterialLetter3", "C");
        cfg.set("5,56x45mm.Recipe.MaterialLetter4", "D");
        cfg.set("5,56x45mm.Recipe.MaterialLetter5", "E");
        cfg.set("5,56x45mm.Recipe.MaterialLetter6", "F");
        cfg.set("5,56x45mm.Recipe.MaterialLetter7", "G");
        cfg.set("5,56x45mm.Recipe.MaterialLetter8", "H");
        cfg.set("5,56x45mm.Recipe.MaterialLetter9", "I");
        cfg.set("5,56x45mm.Recipe.ShapeRow1", " A ");
        cfg.set("5,56x45mm.Recipe.ShapeRow2", "ACA");
        cfg.set("5,56x45mm.Recipe.ShapeRow3", "DBD");
        cfg.set("5,56x45mm.Recipe.amount", 1);
        // 7,62x51mm
        cfg.set("7,62x51mm.Recipe", "Material");
        cfg.set("7,62x51mm.Recipe.Material1", "COPPER_INGOT");
        cfg.set("7,62x51mm.Recipe.Material2", "GUNPOWDER");
        cfg.set("7,62x51mm.Recipe.Material3", "GOLD_INGOT");
        cfg.set("7,62x51mm.Recipe.Material4", "LIGHT_WEIGHTED_PRESSURE_PLATE");
        cfg.set("7,62x51mm.Recipe.Material5", "AIR");
        cfg.set("7,62x51mm.Recipe.Material6", "AIR");
        cfg.set("7,62x51mm.Recipe.Material7", "AIR");
        cfg.set("7,62x51mm.Recipe.Material8", "AIR");
        cfg.set("7,62x51mm.Recipe.Material9", "AIR");
        cfg.set("7,62x51mm.Recipe.MaterialLetter1", "A");
        cfg.set("7,62x51mm.Recipe.MaterialLetter2", "B");
        cfg.set("7,62x51mm.Recipe.MaterialLetter3", "C");
        cfg.set("7,62x51mm.Recipe.MaterialLetter4", "D");
        cfg.set("7,62x51mm.Recipe.MaterialLetter5", "E");
        cfg.set("7,62x51mm.Recipe.MaterialLetter6", "F");
        cfg.set("7,62x51mm.Recipe.MaterialLetter7", "G");
        cfg.set("7,62x51mm.Recipe.MaterialLetter8", "H");
        cfg.set("7,62x51mm.Recipe.MaterialLetter9", "I");
        cfg.set("7,62x51mm.Recipe.ShapeRow1", " A ");
        cfg.set("7,62x51mm.Recipe.ShapeRow2", "ABA");
        cfg.set("7,62x51mm.Recipe.ShapeRow3", "CDC");
        cfg.set("7,62x51mm.Recipe.amount", 1);
        // 4,6x30mm
        cfg.set("4,6x30mm.Recipe", "Material");
        cfg.set("4,6x30mm.Recipe.Material1", "GOLD_INGOT");
        cfg.set("4,6x30mm.Recipe.Material2", "LIGHT_WEIGHTED_PRESSURE_PLATE");
        cfg.set("4,6x30mm.Recipe.Material3", "GUNPOWDER");
        cfg.set("4,6x30mm.Recipe.Material4", "GOLD_NUGGET");
        cfg.set("4,6x30mm.Recipe.Material5", "AIR");
        cfg.set("4,6x30mm.Recipe.Material6", "AIR");
        cfg.set("4,6x30mm.Recipe.Material7", "AIR");
        cfg.set("4,6x30mm.Recipe.Material8", "AIR");
        cfg.set("4,6x30mm.Recipe.Material9", "AIR");
        cfg.set("4,6x30mm.Recipe.MaterialLetter1", "A");
        cfg.set("4,6x30mm.Recipe.MaterialLetter2", "B");
        cfg.set("4,6x30mm.Recipe.MaterialLetter3", "C");
        cfg.set("4,6x30mm.Recipe.MaterialLetter4", "D");
        cfg.set("4,6x30mm.Recipe.MaterialLetter5", "E");
        cfg.set("4,6x30mm.Recipe.MaterialLetter6", "F");
        cfg.set("4,6x30mm.Recipe.MaterialLetter7", "G");
        cfg.set("4,6x30mm.Recipe.MaterialLetter8", "H");
        cfg.set("4,6x30mm.Recipe.MaterialLetter9", "I");
        cfg.set("4,6x30mm.Recipe.ShapeRow1", " D ");
        cfg.set("4,6x30mm.Recipe.ShapeRow2", "ACA");
        cfg.set("4,6x30mm.Recipe.ShapeRow3", "ABA");
        cfg.set("4,6x30mm.Recipe.amount", 1);
        // 7,62x39mm
        cfg.set("7,62x39mm.Recipe", "Material");
        cfg.set("7,62x39mm.Recipe.Material1", "GOLD_INGOT");
        cfg.set("7,62x39mm.Recipe.Material2", "LIGHT_WEIGHTED_PRESSURE_PLATE");
        cfg.set("7,62x39mm.Recipe.Material3", "GUNPOWDER");
        cfg.set("7,62x39mm.Recipe.Material4", "AIR");
        cfg.set("7,62x39mm.Recipe.Material5", "AIR");
        cfg.set("7,62x39mm.Recipe.Material6", "AIR");
        cfg.set("7,62x39mm.Recipe.Material7", "AIR");
        cfg.set("7,62x39mm.Recipe.Material8", "AIR");
        cfg.set("7,62x39mm.Recipe.Material9", "AIR");
        cfg.set("7,62x39mm.Recipe.MaterialLetter1", "A");
        cfg.set("7,62x39mm.Recipe.MaterialLetter2", "B");
        cfg.set("7,62x39mm.Recipe.MaterialLetter3", "C");
        cfg.set("7,62x39mm.Recipe.MaterialLetter4", "D");
        cfg.set("7,62x39mm.Recipe.MaterialLetter5", "E");
        cfg.set("7,62x39mm.Recipe.MaterialLetter6", "F");
        cfg.set("7,62x39mm.Recipe.MaterialLetter7", "G");
        cfg.set("7,62x39mm.Recipe.MaterialLetter8", "H");
        cfg.set("7,62x39mm.Recipe.MaterialLetter9", "I");
        cfg.set("7,62x39mm.Recipe.ShapeRow1", " A ");
        cfg.set("7,62x39mm.Recipe.ShapeRow2", "ACA");
        cfg.set("7,62x39mm.Recipe.ShapeRow3", "ABA");
        cfg.set("7,62x39mm.Recipe.amount", 1);
        // 40mm
        cfg.set("40mm.Recipe", "Material");
        cfg.set("40mm.Recipe.Material1", "IRON_INGOT");
        cfg.set("40mm.Recipe.Material2", "TNT");
        cfg.set("40mm.Recipe.Material3", "AIR");
        cfg.set("40mm.Recipe.Material4", "AIR");
        cfg.set("40mm.Recipe.Material5", "AIR");
        cfg.set("40mm.Recipe.Material6", "AIR");
        cfg.set("40mm.Recipe.Material7", "AIR");
        cfg.set("40mm.Recipe.Material8", "AIR");
        cfg.set("40mm.Recipe.Material9", "AIR");
        cfg.set("40mm.Recipe.MaterialLetter1", "A");
        cfg.set("40mm.Recipe.MaterialLetter2", "B");
        cfg.set("40mm.Recipe.MaterialLetter3", "C");
        cfg.set("40mm.Recipe.MaterialLetter4", "D");
        cfg.set("40mm.Recipe.MaterialLetter5", "E");
        cfg.set("40mm.Recipe.MaterialLetter6", "F");
        cfg.set("40mm.Recipe.MaterialLetter7", "G");
        cfg.set("40mm.Recipe.MaterialLetter8", "H");
        cfg.set("40mm.Recipe.MaterialLetter9", "I");
        cfg.set("40mm.Recipe.ShapeRow1", " A ");
        cfg.set("40mm.Recipe.ShapeRow2", "ABA");
        cfg.set("40mm.Recipe.ShapeRow3", "ABA");
        cfg.set("40mm.Recipe.amount", 1);
        //12 gauge
        cfg.set("12gauge.Recipe", "Material");
        cfg.set("12gauge.Recipe.Material1", "GOLD_NUGGET");
        cfg.set("12gauge.Recipe.Material2", "GOLD_INGOT");
        cfg.set("12gauge.Recipe.Material3", "GUNPOWDER");
        cfg.set("12gauge.Recipe.Material4", "IRON_NUGGET");
        cfg.set("12gauge.Recipe.Material5", "LIGHT_WEIGHTED_PRESSURE_PLATE");
        cfg.set("12gauge.Recipe.Material6", "COPPER_INGOT");
        cfg.set("12gauge.Recipe.Material7", "AIR");
        cfg.set("12gauge.Recipe.Material8", "AIR");
        cfg.set("12gauge.Recipe.Material9", "AIR");
        cfg.set("12gauge.Recipe.MaterialLetter1", "A");
        cfg.set("12gauge.Recipe.MaterialLetter2", "B");
        cfg.set("12gauge.Recipe.MaterialLetter3", "C");
        cfg.set("12gauge.Recipe.MaterialLetter4", "D");
        cfg.set("12gauge.Recipe.MaterialLetter5", "E");
        cfg.set("12gauge.Recipe.MaterialLetter6", "F");
        cfg.set("12gauge.Recipe.MaterialLetter7", "G");
        cfg.set("12gauge.Recipe.MaterialLetter8", "H");
        cfg.set("12gauge.Recipe.MaterialLetter9", "I");
        cfg.set("12gauge.Recipe.ShapeRow1", "AFA");
        cfg.set("12gauge.Recipe.ShapeRow2", "DCD");
        cfg.set("12gauge.Recipe.ShapeRow3", "BEB");
        cfg.set("12gauge.Recipe.amount", 1);
        // Save the configuration


        save(cfg);
    }

    private static void save(YamlConfiguration cfg) {
        try {
            cfg.save(createRecipes.RecipesConfig);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static String GetString(String key) {
        return (String) cfg.get(key);
    }

    public static Material GetMaterial(String key) {
        String materialName = cfg.getString(key);
        if (materialName != null) {
            try {
                return Material.valueOf(materialName.toUpperCase());
            } catch (IllegalArgumentException e) {
                System.out.println(ChatColor.RED + "Invalid material name: " + materialName);
            }
        }
        return null;
    }

    public static int Zahl(String key) {
        return cfg.getInt(key, 0); // Default to 0 if the key is not found


    }
}

