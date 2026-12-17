package de.Kiwis.Survival.rezepte.Blueprint.Ammo;

import de.Kiwis.Guns.Config.Recipes.RecipesManager;
import de.Kiwis.Main.main;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.ShapedRecipe;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.Plugin;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class GlockAmmo_Blueprint {

        // Item Define
        public static String ItemName= ChatColor.BLUE + "9x19mm BluePrint";
        public static Material ItemResultMaterial = Material.BROWN_DYE;

        // Item Texture
        public static int CustomTexture = 18;


        public static String ShapeRow1= RecipesManager.GetString("9x19mm.Recipe.ShapeRow1");
        public static String ShapeRow2= RecipesManager.GetString("9x19mm.Recipe.ShapeRow2");
        public static String ShapeRow3= RecipesManager.GetString("9x19mm.Recipe.ShapeRow3");



        //Crafting Material Define
        // A
        public static Material ItemCraftingMaterial1 = RecipesManager.GetMaterial("9x19mm.Recipe.Material1");
        // B
        public static Material ItemCraftingMaterial2 = RecipesManager.GetMaterial("9x19mm.Recipe.Material2");
        // C
        public static Material ItemCraftingMaterial3 = RecipesManager.GetMaterial("9x19mm.Recipe.Material3");
        // D
        public static Material ItemCraftingMaterial4 = RecipesManager.GetMaterial("9x19mm.Recipe.Material4");
        // E
        public static Material ItemCraftingMaterial5 = RecipesManager.GetMaterial("9x19mm.Recipe.Material5");
        // F
        public static Material ItemCraftingMaterial6 = RecipesManager.GetMaterial("9x19mm.Recipe.Material6");
        // G
        public static Material ItemCraftingMaterial7 = RecipesManager.GetMaterial("9x19mm.Recipe.Material7");
        // H
        public static Material ItemCraftingMaterial8 = RecipesManager.GetMaterial("9x19mm.Recipe.Material8");
        // I
        public static Material ItemCraftingMaterial9 = RecipesManager.GetMaterial("9x19mm.Recipe.Material9");


        public static void crafting() {
            ItemStack item = new ItemStack(ItemResultMaterial);
            ItemMeta meta = item.getItemMeta();
            meta.setDisplayName(ItemName);
            List<String> lore0 = new ArrayList<String>();
            lore0.add(ChatColor.GRAY + "Right click to use");
            lore0.add(ChatColor.GOLD + "80% chance of success");
            meta.setLore(lore0);
            lore0.clear();
            meta.setCustomModelData(CustomTexture);
            item.setItemMeta(meta);
            NamespacedKey key = new NamespacedKey((Plugin) main.pl, "9x19mm_Blueprint");
            ShapedRecipe recipe = new ShapedRecipe(key, item);

            //Set Recipe
            recipe.shape(ShapeRow1, ShapeRow2, ShapeRow3);

            Set<Character> used = new HashSet<>();
            for (char c : (ShapeRow1 + ShapeRow2 + ShapeRow3).toCharArray()) {
                if (c != ' ') used.add(c);
            }

            //Item define
            if (used.contains('A')) recipe.setIngredient('A', ItemCraftingMaterial1);
            if (used.contains('B')) recipe.setIngredient('B', ItemCraftingMaterial2);
            if (used.contains('C')) recipe.setIngredient('C', ItemCraftingMaterial3);
            if (used.contains('D')) recipe.setIngredient('D', ItemCraftingMaterial4);
            if (used.contains('E')) recipe.setIngredient('E', ItemCraftingMaterial5);
            if (used.contains('F')) recipe.setIngredient('F', ItemCraftingMaterial6);
            if (used.contains('G')) recipe.setIngredient('G', ItemCraftingMaterial7);
            if (used.contains('H')) recipe.setIngredient('H', ItemCraftingMaterial8);
            if (used.contains('I')) recipe.setIngredient('I', ItemCraftingMaterial9);


            Bukkit.addRecipe(recipe);

            for (Player p : Bukkit.getOnlinePlayers()) {
            }
        }
    }


