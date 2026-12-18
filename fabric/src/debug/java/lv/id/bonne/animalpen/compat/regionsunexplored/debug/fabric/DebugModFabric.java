//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.compat.regionsunexplored.debug.fabric;


import lv.id.bonne.animalpen.compat.regionsunexplored.debug.DebugCommands;
import net.fabricmc.api.ModInitializer;


/**
 * Fabric entry point of the dev-only debug mod.
 */
public final class DebugModFabric implements ModInitializer
{
    @Override
    public void onInitialize()
    {
        DebugCommands.init();
    }
}
