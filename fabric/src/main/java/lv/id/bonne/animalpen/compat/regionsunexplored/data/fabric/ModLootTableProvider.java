//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.compat.regionsunexplored.data.fabric;


import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import lv.id.bonne.animalpen.compat.regionsunexplored.AnimalPenCompatRegionsUnexplored;
import lv.id.bonne.animalpen.compat.regionsunexplored.registry.VariantRegistry;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;


/**
 * Generates block loot tables: every pen drops itself if it survives the explosion, like vanilla
 * {@code dropSelf}.
 */
public class ModLootTableProvider extends JsonFileProvider
{
    public ModLootTableProvider(FabricDataGenerator generator)
    {
        super(generator);
    }


    @Override
    protected void generate()
    {
        for (VariantRegistry variant : VariantRegistry.values())
        {
            JsonObject entry = new JsonObject();
            entry.addProperty("type", "minecraft:item");
            entry.addProperty("name", variant.getPenId().toString());

            JsonArray entries = new JsonArray();
            entries.add(entry);

            JsonObject condition = new JsonObject();
            condition.addProperty("condition", "minecraft:survives_explosion");

            JsonArray conditions = new JsonArray();
            conditions.add(condition);

            JsonObject pool = new JsonObject();
            pool.addProperty("rolls", 1.0);
            pool.addProperty("bonus_rolls", 0.0);
            pool.add("entries", entries);
            pool.add("conditions", conditions);

            JsonArray pools = new JsonArray();
            pools.add(pool);

            JsonObject table = new JsonObject();
            table.addProperty("type", "minecraft:block");
            table.add("pools", pools);

            this.data(variant.getLoader(),
                "loot_tables",
                AnimalPenCompatRegionsUnexplored.resourceOf("blocks/" + variant.getName()),
                table);
        }
    }
}
