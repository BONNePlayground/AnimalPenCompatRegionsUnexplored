//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.compat.regionsunexplored.registry;


import java.util.Locale;
import java.util.Optional;

import lv.id.bonne.animalpen.compat.regionsunexplored.AnimalPenCompatRegionsUnexplored;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.MapColor;


/**
 * Every Regions Unexplored wood with a fence on 1.21.1. Regions Unexplored 0.6.3 has the same woods on Fabric and
 * NeoForge, so all are {@link Loader#BOTH}; {@link #getLoader()} stays for versions where the loaders differ. Its
 * alpha wood has no fence, so it gets no pen. Blocks are looked up by id, so this class works without Regions
 * Unexplored classes.
 * <p>
 * The datagen writes the files of each wood into the generated folder of its loader, so keep the loader of each
 * wood in step with the woods registered in the Fabric and NeoForge addon classes.
 */
public enum VariantRegistry
{
    BAOBAB(Loader.BOTH, MapColor.WOOD),
    BLACKWOOD(Loader.BOTH, MapColor.TERRACOTTA_BLACK),
    BLUE_BIOSHROOM(Loader.BOTH, MapColor.COLOR_LIGHT_BLUE),
    BRIMWOOD(Loader.BOTH, MapColor.COLOR_RED),
    COBALT(Loader.BOTH, MapColor.COLOR_BLUE),
    CYPRESS(Loader.BOTH, MapColor.WOOD),
    DEAD(Loader.BOTH, MapColor.WOOD),
    EUCALYPTUS(Loader.BOTH, MapColor.WOOD),
    GREEN_BIOSHROOM(Loader.BOTH, MapColor.COLOR_LIGHT_GREEN),
    JOSHUA(Loader.BOTH, MapColor.WOOD),
    KAPOK(Loader.BOTH, MapColor.WOOD),
    LARCH(Loader.BOTH, MapColor.WOOD),
    MAGNOLIA(Loader.BOTH, MapColor.COLOR_PINK),
    MAPLE(Loader.BOTH, MapColor.WOOD),
    PALM(Loader.BOTH, MapColor.WOOD),
    PINE(Loader.BOTH, MapColor.WOOD),
    PINK_BIOSHROOM(Loader.BOTH, MapColor.COLOR_PINK),
    REDWOOD(Loader.BOTH, MapColor.WOOD),
    SOCOTRA(Loader.BOTH, MapColor.WOOD),
    WILLOW(Loader.BOTH, MapColor.WOOD),
    WISTERIA(Loader.BOTH, MapColor.COLOR_PURPLE),
    YELLOW_BIOSHROOM(Loader.BOTH, MapColor.COLOR_YELLOW);


    VariantRegistry(Loader loader, MapColor woodColor)
    {
        this.loader = loader;
        this.woodColor = woodColor;
    }


    /**
     * Returns the wood name without a namespace, e.g. {@code baobab}.
     */
    public String getWoodName()
    {
        return this.name().toLowerCase(Locale.ROOT);
    }


    /**
     * Returns the block id path that Animal Pen gives this pen: {@code animal_pen_<wood>}.
     */
    public String getName()
    {
        return "animal_pen_" + this.getWoodName();
    }


    /**
     * Returns the id of the animal pen block that Animal Pen registers in this mod's namespace.
     */
    public ResourceLocation getPenId()
    {
        return AnimalPenCompatRegionsUnexplored.resourceOf(this.getName());
    }


    /**
     * Returns the animal pen block, or empty if the running Regions Unexplored does not have this wood.
     */
    public Optional<Block> getPen()
    {
        return BuiltInRegistries.BLOCK.getOptional(this.getPenId());
    }


    public ResourceLocation getPlanksId()
    {
        return ResourceLocation.fromNamespaceAndPath(AnimalPenCompatRegionsUnexplored.REGIONS_UNEXPLORED,
            this.getWoodName() + "_planks");
    }


    public ResourceLocation getFenceId()
    {
        return ResourceLocation.fromNamespaceAndPath(AnimalPenCompatRegionsUnexplored.REGIONS_UNEXPLORED,
            this.getWoodName() + "_fence");
    }


    /**
     * Returns the Regions Unexplored planks block.
     */
    public Block getPlanks()
    {
        return BuiltInRegistries.BLOCK.get(this.getPlanksId());
    }


    public ResourceLocation getPlanksTexture()
    {
        return ResourceLocation.fromNamespaceAndPath(AnimalPenCompatRegionsUnexplored.REGIONS_UNEXPLORED,
            "block/" + this.getWoodName() + "_planks");
    }


    /**
     * Returns the block model path, matching Animal Pen 2.6 layout: {@code block/animal_pen/<wood>}.
     */
    public String getModelName()
    {
        return "block/animal_pen/" + this.getWoodName();
    }


    public String getItemName()
    {
        return "item/" + this.getName();
    }


    public Loader getLoader()
    {
        return this.loader;
    }


    public MapColor getColor()
    {
        return this.woodColor;
    }


    /**
     * Loaders whose Regions Unexplored version has a wood.
     */
    public enum Loader
    {
        BOTH,
        FABRIC,
        NEOFORGE
    }


    private final Loader loader;

    private final MapColor woodColor;
}
