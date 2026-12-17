package de.Kiwis.Guns.Config.Recipes;




import java.io.File;
import java.io.IOException;


public class createRecipes {
    public static File dir = new File("plugins/Kiwi's Guns");
    public static File RecipesConfig = new File(dir.getPath() + "/Recipes.yml");


    public static void CreateRecipes() {

        if (!dir.exists()) {
            dir.mkdir();
        }
        if (!RecipesConfig.exists()) {
            try {
                RecipesConfig.createNewFile();
                RecipesManager.Recipes();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
    public static void DeleteConfig() {
        RecipesConfig.delete();
    }


}
