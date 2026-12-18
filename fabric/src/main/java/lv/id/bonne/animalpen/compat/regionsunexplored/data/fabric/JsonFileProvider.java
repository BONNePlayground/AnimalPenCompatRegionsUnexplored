//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.compat.regionsunexplored.data.fabric;


import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.io.IOException;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

import lv.id.bonne.animalpen.compat.regionsunexplored.registry.VariantRegistry;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.resources.ResourceLocation;


/**
 * Base of the data providers: subclasses add JSON files by resource id, and this class writes them.
 */
public abstract class JsonFileProvider implements DataProvider
{
    protected JsonFileProvider(FabricDataGenerator generator)
    {
        this.generator = generator;
    }


    /**
     * Adds every file of this provider with {@link #assets} and {@link #data}.
     */
    protected abstract void generate();


    @Override
    public void run(CachedOutput output) throws IOException
    {
        this.files.clear();
        this.generate();

        for (Map.Entry<Path, JsonElement> file : this.files.entrySet())
        {
            DataProvider.saveStable(output, file.getValue(), file.getKey());
        }
    }


    @Override
    public String getName()
    {
        return this.getClass().getSimpleName();
    }


    /**
     * Adds a resource pack file: {@code <loader>/assets/<namespace>/<kind>/<path>.json}.
     *
     * @param loader Loaders that ship the file, see {@link #folder}.
     */
    protected void assets(VariantRegistry.Loader loader, String kind, ResourceLocation id, JsonElement json)
    {
        this.add(loader, "assets", kind, id, json);
    }


    /**
     * Adds a data pack file: {@code <loader>/data/<namespace>/<kind>/<path>.json}.
     *
     * @param loader Loaders that ship the file, see {@link #folder}.
     */
    protected void data(VariantRegistry.Loader loader, String kind, ResourceLocation id, JsonElement json)
    {
        this.add(loader, "data", kind, id, json);
    }


    /**
     * Returns the output subfolder for files of the given loaders. Each is a resource root of its own project:
     * {@code common} goes into both loader jars, {@code fabric} and {@code forge} only into that loader's jar
     * and dev runs. So a loader never sees loot tables or recipes for pens it does not register.
     */
    private static String folder(VariantRegistry.Loader loader)
    {
        return switch (loader)
        {
            case BOTH -> "common";
            case FABRIC -> "fabric";
            case FORGE -> "forge";
        };
    }


    private void add(VariantRegistry.Loader loader, String pack, String kind, ResourceLocation id, JsonElement json)
    {
        Path path = this.generator.getOutputFolder().
            resolve(folder(loader)).
            resolve(pack).
            resolve(id.getNamespace()).
            resolve(kind).
            resolve(id.getPath() + ".json");

        if (this.files.put(path, json) != null)
        {
            throw new IllegalStateException("Duplicate file " + path);
        }
    }


    protected static JsonArray array(String... values)
    {
        JsonArray array = new JsonArray();

        for (String value : values)
        {
            array.add(value);
        }

        return array;
    }


    private final FabricDataGenerator generator;

    private final Map<Path, JsonElement> files = new LinkedHashMap<>();
}
