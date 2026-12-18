package lv.id.bonne.animalpen.compat.regionsunexplored.data;


import org.jetbrains.annotations.Nullable;

import java.util.Arrays;

import lv.id.bonne.animalpen.compat.regionsunexplored.AnimalPenCompatRegionsUnexplored;
import lv.id.bonne.animalpen.compat.regionsunexplored.registry.VariantRegistry;
import lv.id.bonne.animalpen.registries.AnimalPenTags;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.tags.BlockTagsProvider;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.ExistingFileHelper;


public class ModItemTagProvider extends ItemTagsProvider
{
    public ModItemTagProvider(DataGenerator arg,
        BlockTagsProvider arg2,
        @Nullable ExistingFileHelper existingFileHelper)
    {
        super(arg, arg2, AnimalPenCompatRegionsUnexplored.MOD_ID, existingFileHelper);
    }


    @Override
    protected void addTags()
    {
        TagAppender<Item> tag = this.tag(AnimalPenTags.ANIMAL_PEN_ITEMS);

        Arrays.stream(VariantRegistry.values()).
            map(VariantRegistry::getPen).
            map(Block::asItem).
            forEach(tag::add);
    }
}
