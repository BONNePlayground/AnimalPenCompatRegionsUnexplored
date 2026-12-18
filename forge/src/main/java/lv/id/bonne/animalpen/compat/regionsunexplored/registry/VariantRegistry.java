//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.compat.regionsunexplored.registry;


import lv.id.bonne.animalpen.registries.AnimalPenBlockRegistry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.Material;
import net.minecraft.world.level.material.MaterialColor;
import net.minecraftforge.registries.RegistryObject;
import net.regions_unexplored.block.RegionsUnexploredBlocks;
import net.regions_unexplored.block.entity.RuWoodTypes;


public enum VariantRegistry
{
    BAOBAB(RuWoodTypes.BAOBAB, Material.WOOD, MaterialColor.WOOD, SoundType.WOOD, RegionsUnexploredBlocks.BAOBAB_PLANKS, RegionsUnexploredBlocks.BAOBAB_FENCE),
    BLACKWOOD(RuWoodTypes.BLACKWOOD, Material.WOOD, MaterialColor.TERRACOTTA_BLACK, SoundType.WOOD, RegionsUnexploredBlocks.BLACKWOOD_PLANKS, RegionsUnexploredBlocks.BLACKWOOD_FENCE),
    CHERRY(RuWoodTypes.CHERRY, Material.WOOD, MaterialColor.TERRACOTTA_PINK, SoundType.WOOD, RegionsUnexploredBlocks.CHERRY_PLANKS, RegionsUnexploredBlocks.CHERRY_FENCE),
    CYPRESS(RuWoodTypes.CYPRESS, Material.WOOD, MaterialColor.WOOD, SoundType.WOOD, RegionsUnexploredBlocks.CYPRESS_PLANKS, RegionsUnexploredBlocks.CYPRESS_FENCE),
    DEAD(RuWoodTypes.DEAD, Material.WOOD, MaterialColor.WOOD, SoundType.WOOD, RegionsUnexploredBlocks.DEAD_PLANKS, RegionsUnexploredBlocks.DEAD_FENCE),
    EUCALYPTUS(RuWoodTypes.EUCALYPTUS, Material.WOOD, MaterialColor.WOOD, SoundType.WOOD, RegionsUnexploredBlocks.EUCALYPTUS_PLANKS, RegionsUnexploredBlocks.EUCALYPTUS_FENCE),
    JOSHUA(RuWoodTypes.JOSHUA, Material.WOOD, MaterialColor.WOOD, SoundType.WOOD, RegionsUnexploredBlocks.JOSHUA_PLANKS, RegionsUnexploredBlocks.JOSHUA_FENCE),
    LARCH(RuWoodTypes.LARCH, Material.WOOD, MaterialColor.WOOD, SoundType.WOOD, RegionsUnexploredBlocks.LARCH_PLANKS, RegionsUnexploredBlocks.LARCH_FENCE),
    MAPLE(RuWoodTypes.MAPLE, Material.WOOD, MaterialColor.WOOD, SoundType.WOOD, RegionsUnexploredBlocks.MAPLE_PLANKS, RegionsUnexploredBlocks.MAPLE_FENCE),
    MAUVE(RuWoodTypes.MAUVE, Material.WOOD, MaterialColor.TERRACOTTA_PURPLE, SoundType.WOOD, RegionsUnexploredBlocks.MAUVE_PLANKS, RegionsUnexploredBlocks.MAUVE_FENCE),
    PALM(RuWoodTypes.PALM, Material.WOOD, MaterialColor.WOOD, SoundType.WOOD, RegionsUnexploredBlocks.PALM_PLANKS, RegionsUnexploredBlocks.PALM_FENCE),
    PINE(RuWoodTypes.PINE, Material.WOOD, MaterialColor.WOOD, SoundType.WOOD, RegionsUnexploredBlocks.PINE_PLANKS, RegionsUnexploredBlocks.PINE_FENCE),
    REDWOOD(RuWoodTypes.REDWOOD, Material.WOOD, MaterialColor.WOOD, SoundType.WOOD, RegionsUnexploredBlocks.REDWOOD_PLANKS, RegionsUnexploredBlocks.REDWOOD_FENCE),
    SCULKWOOD(RuWoodTypes.SCULKWOOD, Material.WOOD, MaterialColor.SAND, SoundType.WOOD, RegionsUnexploredBlocks.SCULKWOOD_PLANKS, RegionsUnexploredBlocks.SCULKWOOD_FENCE),
    WILLOW(RuWoodTypes.WILLOW, Material.WOOD, MaterialColor.WOOD, SoundType.WOOD, RegionsUnexploredBlocks.WILLOW_PLANKS, RegionsUnexploredBlocks.WILLOW_FENCE);


    VariantRegistry(WoodType woodType,
        Material woodMaterial,
        MaterialColor woodColor,
        SoundType woodSound,
        RegistryObject<Block> planks,
        RegistryObject<Block> fence)
    {
        this.woodType = woodType;
        this.woodMaterial = woodMaterial;
        this.woodColor = woodColor;
        this.woodSound = woodSound;
        this.planks = planks;
        this.fence = fence;
    }


    /**
     * Returns the block id path that Animal Pen gives this pen: `animal_pen_<wood>`, without the wood
     * type namespace (`minecraft:baobab` gives `animal_pen_baobab`).
     */
    public String getName()
    {
        return "animal_pen_" + this.getWoodName();
    }


    /**
     * Returns the wood type name without its namespace (`minecraft:baobab` gives `baobab`).
     */
    public String getWoodName()
    {
        String woodName = this.woodType.name().toLowerCase();

        return woodName.substring(woodName.indexOf(':') + 1);
    }


    /**
     * Returns the animal pen block that Animal Pen registered for this wood type.
     */
    public Block getPen()
    {
        return AnimalPenBlockRegistry.ANIMAL_PENS.get(this.woodType).get();
    }


    public ResourceLocation getPlanksTexture()
    {
        return ResourceLocation.fromNamespaceAndPath(
            this.planks.getId().getNamespace(),
            "block/" + this.planks.getId().getPath()
        );
    }


    /**
     * Returns the block model path, matching Animal Pen 2.6 layout: `block/animal_pen/<wood>`.
     */
    public String getModelName()
    {
        return "block/animal_pen/" + this.getWoodName();
    }


    public String getItemName()
    {
        return "item/" + this.getName();
    }



    public final WoodType woodType;


    public WoodType getWoodType()
    {
        return woodType;
    }


    public Material getMaterial()
    {
        return woodMaterial;
    }


    public MaterialColor getColor()
    {
        return woodColor;
    }


    public SoundType getSound()
    {
        return woodSound;
    }


    public Block getPlanks()
    {
        return this.planks.get();
    }


    public Item getFence()
    {
        return this.fence.get().asItem();
    }


    private final Material woodMaterial;

    private final MaterialColor woodColor;

    private final SoundType woodSound;

    private final RegistryObject<Block> planks;

    private final RegistryObject<Block> fence;
}
