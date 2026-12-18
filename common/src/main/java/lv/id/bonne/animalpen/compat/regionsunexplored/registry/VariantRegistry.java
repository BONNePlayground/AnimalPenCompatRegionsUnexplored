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
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.material.Material;
import net.minecraft.world.level.material.MaterialColor;


/**
 * Every Regions Unexplored wood on 1.19.4. Regions Unexplored 0.4.1 has the same woods on Fabric and Forge, so all
 * are {@link Loader#BOTH}; {@link #getLoader()} stays for versions where the loaders differ. Blocks are looked up by
 * id, so this class works without Regions Unexplored classes.
 * <p>
 * The datagen writes the files of each wood into the generated folder of its loader, so keep the loader of each
 * wood in step with the woods registered in the Fabric and Forge addon classes.
 */
public enum VariantRegistry
{
    BAOBAB(Loader.BOTH, Material.WOOD, MaterialColor.WOOD),
    BLACKWOOD(Loader.BOTH, Material.WOOD, MaterialColor.TERRACOTTA_BLACK),
    CHERRY(Loader.BOTH, Material.WOOD, MaterialColor.TERRACOTTA_PINK),
    CYPRESS(Loader.BOTH, Material.WOOD, MaterialColor.WOOD),
    DEAD(Loader.BOTH, Material.WOOD, MaterialColor.WOOD),
    EUCALYPTUS(Loader.BOTH, Material.WOOD, MaterialColor.WOOD),
    JOSHUA(Loader.BOTH, Material.WOOD, MaterialColor.WOOD),
    LARCH(Loader.BOTH, Material.WOOD, MaterialColor.WOOD),
    MAPLE(Loader.BOTH, Material.WOOD, MaterialColor.WOOD),
    MAUVE(Loader.BOTH, Material.WOOD, MaterialColor.TERRACOTTA_PURPLE),
    PALM(Loader.BOTH, Material.WOOD, MaterialColor.WOOD),
    PINE(Loader.BOTH, Material.WOOD, MaterialColor.WOOD),
    REDWOOD(Loader.BOTH, Material.WOOD, MaterialColor.WOOD),
    SCULKWOOD(Loader.BOTH, Material.WOOD, MaterialColor.SAND),
    WILLOW(Loader.BOTH, Material.WOOD, MaterialColor.WOOD);


    VariantRegistry(Loader loader, Material woodMaterial, MaterialColor woodColor)
    {
        this.loader = loader;
        this.woodMaterial = woodMaterial;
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
        return new ResourceLocation(AnimalPenCompatRegionsUnexplored.REGIONS_UNEXPLORED,
            this.getWoodName() + "_planks");
    }


    public ResourceLocation getFenceId()
    {
        return new ResourceLocation(AnimalPenCompatRegionsUnexplored.REGIONS_UNEXPLORED,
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
        return new ResourceLocation(AnimalPenCompatRegionsUnexplored.REGIONS_UNEXPLORED,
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


    public Material getMaterial()
    {
        return this.woodMaterial;
    }


    public MaterialColor getColor()
    {
        return this.woodColor;
    }


    public SoundType getSound()
    {
        return SoundType.WOOD;
    }


    /**
     * Loaders whose Regions Unexplored version has a wood.
     */
    public enum Loader
    {
        BOTH,
        FABRIC,
        FORGE
    }


    private final Loader loader;

    private final Material woodMaterial;

    private final MaterialColor woodColor;
}
