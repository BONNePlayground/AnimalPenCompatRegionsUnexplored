//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.compat.regionsunexplored.data.fabric;


import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;


/**
 * Data generator for both loaders. Run it with {@code gradlew :fabric:runDatagen}; it writes into
 * {@code common/src/generated} (both loaders), {@code fabric/src/generated} and {@code neoforge/src/generated}
 * (woods that only that loader's Regions Unexplored has).
 * <p>
 * The providers write JSON from block ids instead of using block objects, because Regions Unexplored for Fabric
 * may not have the NeoForge-only woods, so their pens do not exist in the datagen run.
 */
public class RegionsUnexploredDataGenerator implements DataGeneratorEntrypoint
{
    @Override
    public void onInitializeDataGenerator(FabricDataGenerator generator)
    {
        FabricDataGenerator.Pack pack = generator.createPack();

        // Client
        pack.addProvider(ModModelProvider::new);
        pack.addProvider(ModLanguageProvider::new);

        // Server
        pack.addProvider(ModLootTableProvider::new);
        pack.addProvider(ModRecipeProvider::new);
        pack.addProvider(ModTagProvider::new);
    }
}
