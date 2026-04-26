package lv.id.bonne.animalpen.compat.regionsunexplored;

import lv.id.bonne.animalpen.compat.regionsunexplored.registry.APCRUBlockRegistry;
import lv.id.bonne.animalpen.compat.regionsunexplored.registry.APCRUItemRegistry;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;


// The value here should match an entry in the META-INF/mods.toml file
@Mod(AnimalPenCompatRegionsUnexplored.MOD_ID)
public class AnimalPenCompatRegionsUnexplored
{

    public final static String MOD_ID = "animal_pens_regions_unexplored_compat";


    public AnimalPenCompatRegionsUnexplored() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();

        APCRUBlockRegistry.REGISTRY.register(bus);
        APCRUItemRegistry.REGISTRY.register(bus);
    }
}
