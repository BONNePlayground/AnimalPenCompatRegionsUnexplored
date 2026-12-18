//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.compat.regionsunexplored.data.fabric;


import com.google.gson.JsonObject;

import lv.id.bonne.animalpen.compat.regionsunexplored.AnimalPenCompatRegionsUnexplored;
import lv.id.bonne.animalpen.compat.regionsunexplored.registry.VariantRegistry;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;


/**
 * Generates the English names of all pens into one shared file. Entries of woods the running loader does not
 * have are unused.
 */
public class ModLanguageProvider extends JsonFileProvider
{
    public ModLanguageProvider(FabricDataGenerator generator)
    {
        super(generator);
    }


    @Override
    protected void generate()
    {
        JsonObject lang = new JsonObject();

        for (VariantRegistry variant : VariantRegistry.values())
        {
            lang.addProperty("block." + AnimalPenCompatRegionsUnexplored.MOD_ID + "." + variant.getName(), "Animal Pen");
        }

        this.assets(VariantRegistry.Loader.BOTH, "lang",AnimalPenCompatRegionsUnexplored.resourceOf("en_us"), lang);
    }
}
