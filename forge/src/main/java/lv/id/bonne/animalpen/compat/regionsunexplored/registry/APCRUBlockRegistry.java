//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.compat.regionsunexplored.registry;


import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

import lv.id.bonne.animalpen.blocks.AnimalPenBlock;
import lv.id.bonne.animalpen.compat.regionsunexplored.AnimalPenCompatRegionsUnexplored;
import lv.id.bonne.animalpen.registries.AnimalPensCreativeTabRegistry;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;


public class APCRUBlockRegistry
{
    public static final DeferredRegister<Block> REGISTRY =
        DeferredRegister.create(ForgeRegistries.BLOCKS, AnimalPenCompatRegionsUnexplored.MOD_ID);


    public static final Map<WoodType, Supplier<Block>> ANIMAL_PENS;


    private static <T extends Block> Supplier<T> registerBlock(String name, Supplier<T> block)
    {
        RegistryObject<T> toReturn = REGISTRY.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }


    private static <T extends Block> RegistryObject<Item> registerBlockItem(String name, RegistryObject<T> block)
    {
        return APCRUItemRegistry.REGISTRY.register(name, () -> new BlockItem(block.get(),
            (new Item.Properties()).tab(AnimalPensCreativeTabRegistry.ANIMAL_PEN_TAB)));
    }


    public static void registerPen(VariantRegistry variant)
    {
        Supplier<Block> block = registerBlock(variant.getName(),
            () -> new AnimalPenBlock(BlockBehaviour.Properties.of(variant.getMaterial(), variant.getColor()).
                strength(1.0F).
                sound(variant.getSound()).
                noOcclusion()));

        ANIMAL_PENS.put(variant.getWoodType(), block);
    }


    static
    {
        ANIMAL_PENS = new HashMap<>();

        for (VariantRegistry value : VariantRegistry.values())
        {
            registerPen(value);
        }
    }
}
