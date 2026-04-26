package lv.id.bonne.animalpen.compat.regionsunexplored.data;



import lv.id.bonne.animalpen.compat.regionsunexplored.AnimalPenCompatRegionsUnexplored;
import lv.id.bonne.animalpen.compat.regionsunexplored.registry.VariantRegistry;
import net.minecraft.data.DataGenerator;
import net.minecraftforge.common.data.LanguageProvider;


public class ModLanguageProvider extends LanguageProvider
{
    public ModLanguageProvider(DataGenerator output)
    {
        super(output, AnimalPenCompatRegionsUnexplored.MOD_ID, "en_us");
    }


    @Override
    protected void addTranslations()
    {
        for (VariantRegistry variant : VariantRegistry.values())
        {
            this.add("block." + AnimalPenCompatRegionsUnexplored.MOD_ID + "." + variant.getName(), "Animal Pen");
        }
    }
}