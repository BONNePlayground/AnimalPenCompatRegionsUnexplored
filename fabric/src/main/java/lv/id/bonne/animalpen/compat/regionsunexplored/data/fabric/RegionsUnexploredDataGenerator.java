//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.compat.regionsunexplored.data.fabric;


import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;


/**
 * Data generator for both loaders. Run it with {@code gradlew :fabric:runDatagen}; it writes into
 * {@code common/src/generated/common} (both loaders), {@code common/src/generated/fabric} and
 * {@code common/src/generated/forge}
 * (woods that only that loader's Regions Unexplored has).
 * <p>
 * The providers write JSON from block ids instead of using block objects, because Regions Unexplored for Fabric
 * does not have the Forge-only woods, so their pens do not exist in the datagen run.
 */
public class RegionsUnexploredDataGenerator implements DataGeneratorEntrypoint
{
    @Override
    public void onInitializeDataGenerator(FabricDataGenerator generator)
    {
        // Client
        generator.addProvider(ModModelProvider::new);
        generator.addProvider(ModLanguageProvider::new);

        // Server
        generator.addProvider(ModLootTableProvider::new);
        generator.addProvider(ModRecipeProvider::new);
        generator.addProvider(ModTagProvider::new);
    }
}
