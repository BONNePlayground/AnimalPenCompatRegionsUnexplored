package lv.id.bonne.animalpen.compat.regionsunexplored.data;


import java.util.function.Consumer;

import lv.id.bonne.animalpen.AnimalPen;
import lv.id.bonne.animalpen.compat.regionsunexplored.registry.VariantRegistry;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.recipes.*;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.crafting.conditions.IConditionBuilder;
import net.minecraftforge.registries.ForgeRegistries;


public class ModRecipeProvider extends RecipeProvider implements IConditionBuilder
{
    public ModRecipeProvider(DataGenerator packOutput)
    {
        super(packOutput);
    }


    @Override
    public void buildCraftingRecipes(Consumer<FinishedRecipe> consumer)
    {
        for (VariantRegistry value : VariantRegistry.values())
        {
            animalPen(value.getPen(), value.getFence(), consumer);
        }
    }


    private void animalPen(Block pen, Item fence, Consumer<FinishedRecipe> consumer)
    {
        ShapedRecipeBuilder.shaped(pen).
            group("animal_pens").
            define('F', fence).
            define('S', Items.SMOOTH_STONE_SLAB).
            pattern("   ").
            pattern("F F").
            pattern("SSS").
            unlockedBy("has_animal_cage",
                has(ForgeRegistries.ITEMS.getValue(AnimalPen.resourceOf("animal_cage")).asItem())).
            save(consumer);
    }
}