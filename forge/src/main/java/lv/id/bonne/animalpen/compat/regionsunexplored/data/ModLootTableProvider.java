//
// Created by BONNe
// Copyright - 2025
//


package lv.id.bonne.animalpen.compat.regionsunexplored.data;


import com.mojang.datafixers.util.Pair;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Supplier;

import lv.id.bonne.animalpen.compat.regionsunexplored.registry.VariantRegistry;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.loot.BlockLoot;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.LootTables;
import net.minecraft.world.level.storage.loot.ValidationContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSet;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;


public class ModLootTableProvider extends LootTableProvider
{
    public ModLootTableProvider(DataGenerator arg)
    {
        super(arg);
        this.lootTables = List.of(Pair.of(ModBlockLootProvider::new, LootContextParamSets.BLOCK));
    }


    @Override
    protected List<Pair<Supplier<Consumer<BiConsumer<ResourceLocation, LootTable.Builder>>>, LootContextParamSet>> getTables()
    {
        return List.of(Pair.of(ModBlockLootProvider::new, LootContextParamSets.BLOCK));
    }


    protected void validate(Map<ResourceLocation, LootTable> tables, ValidationContext ctx)
    {
        tables.forEach((name, table) -> LootTables.validate(ctx, name, table));
    }


    private final List<Pair<Supplier<Consumer<BiConsumer<ResourceLocation, LootTable.Builder>>>, LootContextParamSet>> lootTables;


    public class ModBlockLootProvider extends BlockLoot
    {
        @Override
        protected void addTables()
        {
            this.getKnownBlocks().forEach(this::dropSelf);
        }


        protected Iterable<Block> getKnownBlocks()
        {
            return Arrays.stream(VariantRegistry.values()).map(VariantRegistry::getPen).toList();
        }
    }
}
