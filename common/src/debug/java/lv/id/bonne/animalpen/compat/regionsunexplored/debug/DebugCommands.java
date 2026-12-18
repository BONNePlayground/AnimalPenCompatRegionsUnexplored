//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.compat.regionsunexplored.debug;


import com.mojang.brigadier.CommandDispatcher;
import java.util.Optional;

import dev.architectury.event.events.common.CommandRegistrationEvent;
import lv.id.bonne.animalpen.compat.regionsunexplored.registry.VariantRegistry;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.state.BlockState;


/**
 * Development-only commands for checking every Regions Unexplored animal pen.
 * It lives in {@code common/src/debug/java}, which only the {@code debug} source sets of the Fabric and Forge
 * projects compile, so dev runs load it and the published jars never contain it.
 * <p>
 * {@code /animal_pens_debug regionsunexplored pens} builds, starting next to the player, one row per wood
 * variant that the running Regions Unexplored has: the pen in all four rotations, each standing on that
 * variant's planks, followed by a chest holding the pen item.
 */
public final class DebugCommands
{
    private DebugCommands()
    {
    }


    /**
     * Registers the commands. Called by the debug mod entry point of each loader.
     */
    public static void init()
    {
        CommandRegistrationEvent.EVENT.register((dispatcher, registry, selection) -> register(dispatcher));
    }


    /**
     * Registers {@code /animal_pens_debug regionsunexplored}. Other addons can add their own subcommand under
     * the same {@code animal_pens_debug} root.
     */
    private static void register(CommandDispatcher<CommandSourceStack> dispatcher)
    {
        dispatcher.register(Commands.literal("animal_pens_debug").
            requires(source -> source.hasPermission(2)).
            then(Commands.literal("regionsunexplored").
                then(Commands.literal("pens").
                    executes(context -> placePens(context.getSource())))));
    }


    private static int placePens(CommandSourceStack source)
    {
        ServerLevel level = source.getLevel();
        BlockPos origin = new BlockPos(source.getPosition()).offset(2, 0, 2);

        int row = 0;

        for (VariantRegistry variant : VariantRegistry.values())
        {
            Optional<Block> penBlock = variant.getPen();

            if (penBlock.isEmpty())
            {
                // This loader's Regions Unexplored does not have the wood.
                continue;
            }

            Block pen = penBlock.get();
            BlockPos rowStart = origin.offset(0, 0, row * SPACING);
            int column = 0;

            for (Direction facing : ROTATIONS)
            {
                BlockPos base = rowStart.offset(column * SPACING, 0, 0);

                placeOnPlanks(level, base, variant,
                    pen.defaultBlockState().setValue(HorizontalDirectionalBlock.FACING, facing));
                column++;
            }

            BlockPos chestBase = rowStart.offset(column * SPACING, 0, 0);
            placeOnPlanks(level, chestBase, variant,
                Blocks.CHEST.defaultBlockState().setValue(ChestBlock.FACING, Direction.SOUTH));

            if (level.getBlockEntity(chestBase.above()) instanceof ChestBlockEntity chest)
            {
                chest.setItem(0, new ItemStack(pen.asItem()));
            }

            row++;
        }

        int count = row;
        source.sendSuccess(Component.literal("Placed " + count + " animal pen variants in 4 rotations."), true);

        return count;
    }


    /**
     * Puts the variant's planks at {@code base} and {@code state} on top of them, clearing the block above
     * so pens are not obstructed.
     */
    private static void placeOnPlanks(ServerLevel level, BlockPos base, VariantRegistry variant,
        BlockState state)
    {
        level.setBlock(base, variant.getPlanks().defaultBlockState(), Block.UPDATE_ALL);
        level.setBlock(base.above(), state, Block.UPDATE_ALL);
        level.setBlock(base.above(2), Blocks.AIR.defaultBlockState(), Block.UPDATE_ALL);
    }


    private static final Direction[] ROTATIONS =
        { Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST };

    /** Blocks between the starts of two neighbouring pens in a row and between two rows. */
    private static final int SPACING = 2;
}
