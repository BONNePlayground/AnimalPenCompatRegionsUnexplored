//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.compat.regionsunexplored.data.fabric;


import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import lv.id.bonne.animalpen.AnimalPen;
import lv.id.bonne.animalpen.compat.regionsunexplored.AnimalPenCompatRegionsUnexplored;
import lv.id.bonne.animalpen.compat.regionsunexplored.registry.VariantRegistry;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.resources.ResourceLocation;


/**
 * Generates the pen recipes (two Regions Unexplored fences over three smooth stone slabs) and the advancements
 * that unlock them once the player has an animal cage.
 */
public class ModRecipeProvider extends JsonFileProvider
{
    public ModRecipeProvider(FabricDataOutput output)
    {
        super(output);
    }


    @Override
    protected void generate()
    {
        for (VariantRegistry variant : VariantRegistry.values())
        {
            ResourceLocation recipeId = variant.getPenId();

            this.data(variant.getLoader(), "recipe", recipeId, recipe(variant));
            this.data(variant.getLoader(),
                "advancement",
                AnimalPenCompatRegionsUnexplored.resourceOf("recipes/misc/" + variant.getName()),
                advancement(recipeId));
        }
    }


    private static JsonObject recipe(VariantRegistry variant)
    {
        JsonObject key = new JsonObject();
        key.add("F", item(variant.getFenceId().toString()));
        key.add("S", item("minecraft:smooth_stone_slab"));

        // Since 1.20.5 the result is an item stack with an `id`, while ingredients still use `item`.
        JsonObject result = new JsonObject();
        result.addProperty("id", variant.getPenId().toString());
        result.addProperty("count", 1);

        JsonObject recipe = new JsonObject();
        recipe.addProperty("type", "minecraft:crafting_shaped");
        // Same recipe book category as Animal Pen's own pens.
        recipe.addProperty("category", "misc");
        recipe.addProperty("group", "animal_pens");
        recipe.add("key", key);
        recipe.add("pattern", array("   ", "F F", "SSS"));
        recipe.add("result", result);

        return recipe;
    }


    private static JsonObject advancement(ResourceLocation recipeId)
    {
        JsonObject itemPredicate = new JsonObject();
        itemPredicate.add("items", array(ANIMAL_CAGE.toString()));

        JsonArray items = new JsonArray();
        items.add(itemPredicate);

        JsonObject hasCageConditions = new JsonObject();
        hasCageConditions.add("items", items);

        JsonObject hasCage = new JsonObject();
        hasCage.addProperty("trigger", "minecraft:inventory_changed");
        hasCage.add("conditions", hasCageConditions);

        JsonObject hasRecipeConditions = new JsonObject();
        hasRecipeConditions.addProperty("recipe", recipeId.toString());

        JsonObject hasRecipe = new JsonObject();
        hasRecipe.addProperty("trigger", "minecraft:recipe_unlocked");
        hasRecipe.add("conditions", hasRecipeConditions);

        JsonObject criteria = new JsonObject();
        criteria.add("has_animal_cage", hasCage);
        criteria.add("has_the_recipe", hasRecipe);

        JsonArray requirements = new JsonArray();
        requirements.add(array("has_animal_cage", "has_the_recipe"));

        JsonObject rewards = new JsonObject();
        rewards.add("recipes", array(recipeId.toString()));

        JsonObject advancement = new JsonObject();
        advancement.addProperty("parent", "minecraft:recipes/root");
        advancement.add("rewards", rewards);
        advancement.add("criteria", criteria);
        advancement.add("requirements", requirements);

        return advancement;
    }


    private static JsonObject item(String id)
    {
        JsonObject item = new JsonObject();
        item.addProperty("item", id);
        return item;
    }


    private static final ResourceLocation ANIMAL_CAGE = AnimalPen.resourceOf("animal_cage");
}
