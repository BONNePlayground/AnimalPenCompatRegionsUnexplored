package lv.id.bonne.animalpen.compat.regionsunexplored.data;

import lv.id.bonne.animalpen.AnimalPen;
import lv.id.bonne.animalpen.blocks.AnimalPenBlock;

import lv.id.bonne.animalpen.compat.regionsunexplored.AnimalPenCompatRegionsUnexplored;
import lv.id.bonne.animalpen.compat.regionsunexplored.registry.VariantRegistry;
import net.minecraft.core.Direction;
import net.minecraft.data.DataGenerator;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.client.model.generators.MultiPartBlockStateBuilder;
import net.minecraftforge.common.data.ExistingFileHelper;


/**
 * Generates block states and block models in the Animal Pen 2.6 layout: every pen model is
 * `block/animal_pen/<wood>` with parent `animal_pen:block/animal_pen/base` and the `plank` texture, and
 * the block state is a multipart that adds the farmland and hay bale decoration models.
 */
public class ModBlockStateProvider extends BlockStateProvider
{
    public ModBlockStateProvider(DataGenerator output, ExistingFileHelper exFileHelper)
    {
        super(output, AnimalPenCompatRegionsUnexplored.MOD_ID, exFileHelper);
        this.existingFileHelper = exFileHelper;
    }


    @Override
    protected void registerStatesAndModels()
    {
        // Models from Animal Pen are not visible to the data generator.
        this.trackModel(BASE_MODEL);
        this.trackModel(FARM_MODEL);
        this.trackModel(HAY_MODEL);

        ModelFile farm = this.models().getExistingFile(FARM_MODEL);
        ModelFile hay = this.models().getExistingFile(HAY_MODEL);

        for (VariantRegistry variant : VariantRegistry.values())
        {
            this.registerVariant(variant, farm, hay);
        }
    }


    private void registerVariant(VariantRegistry variant, ModelFile farm, ModelFile hay)
    {
        ResourceLocation texture = variant.getPlanksTexture();

        // Textures from Regions Unexplored are not visible to the data generator.
        this.existingFileHelper.trackGenerated(texture, PackType.CLIENT_RESOURCES, ".png", "textures");

        ModelFile model = this.models().
            withExistingParent(variant.getModelName(), BASE_MODEL).
            texture("plank", texture);

        this.penState(variant.getPen(), model, farm, hay);
    }


    /**
     * Adds the pen model and its decoration models for every facing direction.
     */
    private void penState(Block block, ModelFile model, ModelFile farm, ModelFile hay)
    {
        MultiPartBlockStateBuilder builder = this.getMultipartBuilder(block);

        for (Direction direction : new Direction[] { Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST })
        {
            int rotation = ((int) direction.toYRot() + 180) % 360;

            builder.part().modelFile(model).rotationY(rotation).addModel().
                condition(AnimalPenBlock.FACING, direction).end();
            builder.part().modelFile(farm).rotationY(rotation).addModel().
                condition(AnimalPenBlock.FACING, direction).
                condition(AnimalPenBlock.DECORATION, AnimalPenBlock.Decoration.FARM).end();
            builder.part().modelFile(hay).rotationY(rotation).addModel().
                condition(AnimalPenBlock.FACING, direction).
                condition(AnimalPenBlock.DECORATION, AnimalPenBlock.Decoration.HAYBALE).end();
        }
    }


    private void trackModel(ResourceLocation model)
    {
        this.existingFileHelper.trackGenerated(model, PackType.CLIENT_RESOURCES, ".json", "models");
    }


    private final ExistingFileHelper existingFileHelper;

    private static final ResourceLocation BASE_MODEL = AnimalPen.resourceOf("block/animal_pen/base");

    private static final ResourceLocation FARM_MODEL = AnimalPen.resourceOf("block/animal_pen/decoration/farm");

    private static final ResourceLocation HAY_MODEL = AnimalPen.resourceOf("block/animal_pen/decoration/hay");
}
