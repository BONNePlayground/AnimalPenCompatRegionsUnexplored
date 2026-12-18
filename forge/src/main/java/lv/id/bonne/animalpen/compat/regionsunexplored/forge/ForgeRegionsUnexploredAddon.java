//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.compat.regionsunexplored.forge;


import java.util.EnumMap;
import java.util.Map;

import lv.id.bonne.animalpen.api.AnimalPenPlugin;
import lv.id.bonne.animalpen.compat.regionsunexplored.RegionsUnexploredAnimalPenAddon;
import lv.id.bonne.animalpen.compat.regionsunexplored.registry.VariantRegistry;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.regions_unexplored.world.level.block.state.properties.RuWoodTypes;


/**
 * Forge Animal Pen addon. Animal Pen finds it by the {@link AnimalPenPlugin} annotation.
 * Regions Unexplored 0.4.1 for Forge has the same 15 woods as for Fabric.
 */
@AnimalPenPlugin
public class ForgeRegionsUnexploredAddon extends RegionsUnexploredAnimalPenAddon
{
    @Override
    protected Map<VariantRegistry, WoodType> getWoodTypes()
    {
        Map<VariantRegistry, WoodType> woodTypes = new EnumMap<>(VariantRegistry.class);

        woodTypes.put(VariantRegistry.BAOBAB, RuWoodTypes.BAOBAB);
        woodTypes.put(VariantRegistry.BLACKWOOD, RuWoodTypes.BLACKWOOD);
        woodTypes.put(VariantRegistry.CHERRY, RuWoodTypes.CHERRY);
        woodTypes.put(VariantRegistry.CYPRESS, RuWoodTypes.CYPRESS);
        woodTypes.put(VariantRegistry.DEAD, RuWoodTypes.DEAD);
        woodTypes.put(VariantRegistry.EUCALYPTUS, RuWoodTypes.EUCALYPTUS);
        woodTypes.put(VariantRegistry.JOSHUA, RuWoodTypes.JOSHUA);
        woodTypes.put(VariantRegistry.LARCH, RuWoodTypes.LARCH);
        woodTypes.put(VariantRegistry.MAPLE, RuWoodTypes.MAPLE);
        woodTypes.put(VariantRegistry.MAUVE, RuWoodTypes.MAUVE);
        woodTypes.put(VariantRegistry.PALM, RuWoodTypes.PALM);
        woodTypes.put(VariantRegistry.PINE, RuWoodTypes.PINE);
        woodTypes.put(VariantRegistry.REDWOOD, RuWoodTypes.REDWOOD);
        woodTypes.put(VariantRegistry.SCULKWOOD, RuWoodTypes.SCULKWOOD);
        woodTypes.put(VariantRegistry.WILLOW, RuWoodTypes.WILLOW);

        return woodTypes;
    }
}
