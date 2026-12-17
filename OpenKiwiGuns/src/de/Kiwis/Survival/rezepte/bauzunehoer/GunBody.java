package de.Kiwis.Survival.rezepte.bauzunehoer;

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

public class GunBody {

    // Item Define
    public static String ItemName= ChatColor.RED + "GunBody";
    public static Material ItemResultMaterial = Material.STRUCTURE_VOID;

    // Item Texture
    public static int CustomTexture = 1;


    public static String ShapeRow1= "AAA";
    public static String ShapeRow2= "CBC";
    public static String ShapeRow3= "AAA";



    //Crafting Material Define
    // A
    public static Material ItemCraftingMaterial1 = Material.IRON_BLOCK;
    // B
    public static Material ItemCraftingMaterial2 = Material.DIAMOND;
    // C
    public static Material ItemCraftingMaterial3 = Material.IRON_NUGGET;

    // D
    public static Material ItemCraftingMaterial4 = Material.BARRIER;
    // E
    public static Material ItemCraftingMaterial5 = Material.BARRIER;
    // F
    public static Material ItemCraftingMaterial6 = Material.BARRIER;
    // G
    public static Material ItemCraftingMaterial7 = Material.BARRIER;
    // H
    public static Material ItemCraftingMaterial8 = Material.BARRIER;
    // I
    public static Material ItemCraftingMaterial9 = Material.BARRIER;


    public static void crafting() {


        ItemStack item = new ItemStack(ItemResultMaterial);
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(ItemName);
        meta.setCustomModelData(CustomTexture);
        item.setItemMeta(meta);
        NamespacedKey key = new NamespacedKey((Plugin) main.pl, "TestItem");
        ShapedRecipe recipe = new ShapedRecipe(key, item);

        //Set Recipe
        recipe.shape(ShapeRow1, ShapeRow2, ShapeRow3);


        //Item define
        recipe.setIngredient('A', ItemCraftingMaterial1);
        recipe.setIngredient('B', ItemCraftingMaterial2);
        recipe.setIngredient('C', ItemCraftingMaterial3);
        //recipe.setIngredient('D', ItemCraftingMaterial4);
        //recipe.setIngredient('E', ItemCraftingMaterial5);
        //recipe.setIngredient('F', ItemCraftingMaterial6);
        //recipe.setIngredient('G', ItemCraftingMaterial7);
        //recipe.setIngredient('H', ItemCraftingMaterial8);
        //recipe.setIngredient('I', ItemCraftingMaterial9);

        Bukkit.addRecipe(recipe);

        for (Player p : Bukkit.getOnlinePlayers()) {
        }
    }
}