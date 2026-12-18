//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.compat.regionsunexplored.debug.neoforge;


import lv.id.bonne.animalpen.compat.regionsunexplored.debug.DebugCommands;
import net.neoforged.fml.common.Mod;


/**
 * NeoForge entry point of the dev-only debug mod.
 */
@Mod(DebugModNeoForge.MOD_ID)
public final class DebugModNeoForge
{
    public DebugModNeoForge()
    {
        DebugCommands.init();
    }


    public static final String MOD_ID = "animal_pens_regions_unexplored_compat_debug";
}
