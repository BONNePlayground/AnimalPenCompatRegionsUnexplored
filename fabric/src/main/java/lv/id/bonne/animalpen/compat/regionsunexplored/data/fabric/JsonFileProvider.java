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
     * Adds a resource pack file: {@code assets/<namespace>/<kind>/<path>.json}.
     */
    protected void assets(String kind, ResourceLocation id, JsonElement json)
    {
        this.add("assets", kind, id, json);
    }


    /**
     * Adds a data pack file: {@code data/<namespace>/<kind>/<path>.json}.
     */
    protected void data(String kind, ResourceLocation id, JsonElement json)
    {
        this.add("data", kind, id, json);
    }


    private void add(String pack, String kind, ResourceLocation id, JsonElement json)
    {
        Path path = this.generator.getOutputFolder().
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
