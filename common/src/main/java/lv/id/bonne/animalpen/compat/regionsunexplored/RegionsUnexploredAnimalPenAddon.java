//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.compat.regionsunexplored;


import java.util.Map;

import lv.id.bonne.animalpen.api.AnimalPenAddon;
import lv.id.bonne.animalpen.api.AnimalPenRegistrar;
import lv.id.bonne.animalpen.compat.regionsunexplored.registry.VariantRegistry;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.WoodType;


/**
 * Animal Pen addon that registers an animal pen for every Regions Unexplored wood type in this mod's namespace.
 * <p>
 * Regions Unexplored has its wood types in a different class on each loader, so each loader subclass gives the wood
 * types its Regions Unexplored version has. Pens use the sound of their wood type, like Animal Pen's own pens.
 */
public abstract class RegionsUnexploredAnimalPenAddon implements AnimalPenAddon
{
    @Override
    public void register(AnimalPenRegistrar registrar)
    {
        this.getWoodTypes().forEach((variant, woodType) ->
            registrar.registerPen(woodType,
                () -> BlockBehaviour.Properties.of().
                    mapColor(variant.getColor()).
                    strength(1.0F).
                    sound(woodType.soundType()).
                    noOcclusion()));
    }


    /**
     * Returns the Regions Unexplored wood type of every variant that this loader's Regions Unexplored has.
     */
    protected abstract Map<VariantRegistry, WoodType> getWoodTypes();
}
