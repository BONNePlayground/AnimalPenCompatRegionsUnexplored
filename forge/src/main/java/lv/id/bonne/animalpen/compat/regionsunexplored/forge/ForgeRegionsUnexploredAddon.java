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
import net.regions_unexplored.data.block.RuWoodTypes;


/**
 * Forge Animal Pen addon. Animal Pen finds it by the {@link AnimalPenPlugin} annotation.
 * Regions Unexplored 0.5.3 for Forge has the shared woods plus brimwood, cobalt, kapok, magnolia, socotra and
 * the four bioshrooms.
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
        woodTypes.put(VariantRegistry.BLUE_BIOSHROOM, RuWoodTypes.BLUE_BIOSHROOM);
        woodTypes.put(VariantRegistry.BRIMWOOD, RuWoodTypes.BRIMWOOD);
        woodTypes.put(VariantRegistry.COBALT, RuWoodTypes.COBALT);
        woodTypes.put(VariantRegistry.CYPRESS, RuWoodTypes.CYPRESS);
        woodTypes.put(VariantRegistry.DEAD, RuWoodTypes.DEAD);
        woodTypes.put(VariantRegistry.EUCALYPTUS, RuWoodTypes.EUCALYPTUS);
        woodTypes.put(VariantRegistry.GREEN_BIOSHROOM, RuWoodTypes.GREEN_BIOSHROOM);
        woodTypes.put(VariantRegistry.JOSHUA, RuWoodTypes.JOSHUA);
        woodTypes.put(VariantRegistry.KAPOK, RuWoodTypes.KAPOK);
        woodTypes.put(VariantRegistry.LARCH, RuWoodTypes.LARCH);
        woodTypes.put(VariantRegistry.MAGNOLIA, RuWoodTypes.MAGNOLIA);
        woodTypes.put(VariantRegistry.MAPLE, RuWoodTypes.MAPLE);
        woodTypes.put(VariantRegistry.MAUVE, RuWoodTypes.MAUVE);
        woodTypes.put(VariantRegistry.PALM, RuWoodTypes.PALM);
        woodTypes.put(VariantRegistry.PINE, RuWoodTypes.PINE);
        woodTypes.put(VariantRegistry.PINK_BIOSHROOM, RuWoodTypes.PINK_BIOSHROOM);
        woodTypes.put(VariantRegistry.REDWOOD, RuWoodTypes.REDWOOD);
        woodTypes.put(VariantRegistry.SOCOTRA, RuWoodTypes.SOCOTRA);
        woodTypes.put(VariantRegistry.WILLOW, RuWoodTypes.WILLOW);
        woodTypes.put(VariantRegistry.YELLOW_BIOSHROOM, RuWoodTypes.YELLOW_BIOSHROOM);

        return woodTypes;
    }
}
