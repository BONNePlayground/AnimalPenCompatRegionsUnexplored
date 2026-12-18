//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.compat.regionsunexplored.data.fabric;


import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import lv.id.bonne.animalpen.compat.regionsunexplored.registry.VariantRegistry;
import lv.id.bonne.animalpen.registries.AnimalPenTags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;


/**
 * Adds all pens to the {@code animal_pen:animal_pens} block and item tags. Both loaders share the tag files, so
 * pens of woods that only one loader has are optional entries: a missing required entry would break the tag.
 */
public class ModTagProvider extends JsonFileProvider
{
    public ModTagProvider(FabricDataGenerator generator)
    {
        super(generator);
    }


    @Override
    protected void generate()
    {
        JsonArray values = new JsonArray();

        for (VariantRegistry variant : VariantRegistry.values())
        {
            if (variant.getLoader() == VariantRegistry.Loader.BOTH)
            {
                values.add(variant.getPenId().toString());
            }
            else
            {
                JsonObject optional = new JsonObject();
                optional.addProperty("id", variant.getPenId().toString());
                optional.addProperty("required", false);
                values.add(optional);
            }
        }

        JsonObject tag = new JsonObject();
        tag.addProperty("replace", false);
        tag.add("values", values);

        this.data(VariantRegistry.Loader.BOTH, "tags/blocks", AnimalPenTags.ANIMAL_PEN_BLOCKS.location(), tag);
        this.data(VariantRegistry.Loader.BOTH, "tags/items", AnimalPenTags.ANIMAL_PEN_ITEMS.location(), tag.deepCopy());
    }
}
