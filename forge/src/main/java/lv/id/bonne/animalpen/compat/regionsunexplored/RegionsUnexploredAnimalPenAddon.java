//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.compat.regionsunexplored;


import lv.id.bonne.animalpen.api.AnimalPenAddon;
import lv.id.bonne.animalpen.api.AnimalPenPlugin;
import lv.id.bonne.animalpen.api.AnimalPenRegistrar;
import lv.id.bonne.animalpen.compat.regionsunexplored.registry.VariantRegistry;
import net.minecraft.world.level.block.state.BlockBehaviour;


/**
 * Animal Pen addon entry point. Animal Pen finds it by the {@link AnimalPenPlugin} annotation and registers
 * an animal pen for every Regions Unexplored wood type in this mod's namespace.
 */
@AnimalPenPlugin
public class RegionsUnexploredAnimalPenAddon implements AnimalPenAddon
{
    @Override
    public void register(AnimalPenRegistrar registrar)
    {
        for (VariantRegistry variant : VariantRegistry.values())
        {
            registrar.registerPen(variant.getWoodType(),
                () -> BlockBehaviour.Properties.of(variant.getMaterial(), variant.getColor()).
                    strength(1.0F).
                    sound(variant.getSound()).
                    noOcclusion());
        }
    }
}
