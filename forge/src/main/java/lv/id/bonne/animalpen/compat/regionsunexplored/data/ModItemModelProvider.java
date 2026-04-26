package lv.id.bonne.animalpen.compat.regionsunexplored.data;



import lv.id.bonne.animalpen.compat.regionsunexplored.AnimalPenCompatRegionsUnexplored;
import lv.id.bonne.animalpen.compat.regionsunexplored.registry.VariantRegistry;
import net.minecraft.data.DataGenerator;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;


public class ModItemModelProvider extends ItemModelProvider
{
    public ModItemModelProvider(DataGenerator output, ExistingFileHelper existingFileHelper)
    {
        super(output, AnimalPenCompatRegionsUnexplored.MOD_ID, existingFileHelper);
    }


    @Override
    protected void registerModels()
    {
        for (VariantRegistry variant : VariantRegistry.values())
        {
            this.withExistingParent(variant.getItemName(),
                this.modLoc(variant.getModelName()));
        }
    }
}
