package lv.id.bonne.animalpen.compat.regionsunexplored.data;

import lv.id.bonne.animalpen.AnimalPen;
import lv.id.bonne.animalpen.blocks.AnimalPenBlock;

import lv.id.bonne.animalpen.compat.regionsunexplored.AnimalPenCompatRegionsUnexplored;
import lv.id.bonne.animalpen.compat.regionsunexplored.registry.APCRUBlockRegistry;
import lv.id.bonne.animalpen.compat.regionsunexplored.registry.VariantRegistry;
import net.minecraft.core.Direction;
import net.minecraft.data.DataGenerator;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.client.model.generators.ConfiguredModel;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.client.model.generators.VariantBlockStateBuilder;
import net.minecraftforge.common.data.ExistingFileHelper;


public class ModBlockStateProvider extends BlockStateProvider
{
    public ModBlockStateProvider(DataGenerator output, ExistingFileHelper exFileHelper)
    {
        super(output, AnimalPenCompatRegionsUnexplored.MOD_ID, exFileHelper);
        this.existingFileHelper = exFileHelper;
    }


    ExistingFileHelper existingFileHelper;

    @Override
    protected void registerStatesAndModels()
    {
        // Fake file existence
        existingFileHelper.trackGenerated(
            AnimalPen.resourceOf("block/animal_pen_base"),
            PackType.CLIENT_RESOURCES,
            ".json",
            "models"
        );
        existingFileHelper.trackGenerated(
            AnimalPen.resourceOf("block/base_top"),
            PackType.CLIENT_RESOURCES,
            ".png",
            "textures"
        );
        existingFileHelper.trackGenerated(
            AnimalPen.resourceOf("block/base_side"),
            PackType.CLIENT_RESOURCES,
            ".png",
            "textures"
        );

        for (VariantRegistry variant : VariantRegistry.values())
        {
            this.registerVariant(variant);
        }
    }


    void registerVariant(VariantRegistry variant)
    {
        ResourceLocation texture = variant.getPlanksTexture();

        // Fake file existence
        existingFileHelper.trackGenerated(
            texture,
            PackType.CLIENT_RESOURCES,
            ".png",
            "textures"
        );

        ModelFile model = this.models()
            .withExistingParent(variant.getModelName(), AnimalPen.resourceOf("block/animal_pen_base"))
            .texture("0", AnimalPen.resourceOf("block/base_top"))
            .texture("2", texture)
            .texture("3", AnimalPen.resourceOf("block/base_side"))
            .texture("particle", AnimalPen.resourceOf("block/base_top"));

        this.drawerState(APCRUBlockRegistry.ANIMAL_PENS.get(variant.woodType).get(), model);
    }


    private void drawerState(Block block, ModelFile model)
    {
        VariantBlockStateBuilder builder = this.getVariantBuilder(block);

        builder.partialState().with(AnimalPenBlock.FACING, Direction.NORTH).
            addModels(new ConfiguredModel(model));
        builder.partialState().with(AnimalPenBlock.FACING, Direction.EAST).
            addModels(new ConfiguredModel(model, 0, 90, false));
        builder.partialState().with(AnimalPenBlock.FACING, Direction.SOUTH).
            addModels(new ConfiguredModel(model, 0, 180, false));
        builder.partialState().with(AnimalPenBlock.FACING, Direction.WEST).
            addModels(new ConfiguredModel(model, 0, 270, false));
    }
}
