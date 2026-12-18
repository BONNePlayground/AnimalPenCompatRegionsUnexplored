//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.compat.regionsunexplored;


import net.minecraft.resources.ResourceLocation;


/**
 * Shared constants. Animal pens are registered by {@link RegionsUnexploredAnimalPenAddon}, which Animal Pen
 * finds on each loader: the {@code animal_pen} entrypoint on Fabric and the {@code @AnimalPenPlugin} annotation
 * on NeoForge.
 */
public final class AnimalPenCompatRegionsUnexplored
{
    private AnimalPenCompatRegionsUnexplored()
    {
    }


    /**
     * Returns an id in this mod's namespace.
     */
    public static ResourceLocation resourceOf(String path)
    {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }


    public static final String MOD_ID = "animal_pens_regions_unexplored_compat";

    /**
     * Namespace of Regions Unexplored blocks and textures. It is the same on both loaders.
     */
    public static final String REGIONS_UNEXPLORED = "regions_unexplored";
}
