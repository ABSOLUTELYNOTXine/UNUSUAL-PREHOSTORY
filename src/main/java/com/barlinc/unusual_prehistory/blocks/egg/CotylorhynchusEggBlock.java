package com.barlinc.unusual_prehistory.blocks.egg;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;

import java.util.function.Supplier;

public class CotylorhynchusEggBlock extends EggBlock {

    private static final VoxelShape SHAPE = Block.box(2.0D, 0.0D, 2.0D, 15.0D, 14.0D, 15.0D);

    public CotylorhynchusEggBlock(Properties properties, Supplier<EntityType<?>> hatchedEntity) {
        super(properties, hatchedEntity, 13, 14, false);
    }

    @Override
    public @NotNull VoxelShape getShape(@NotNull BlockState state, @NotNull BlockGetter level, @NotNull BlockPos pos, @NotNull CollisionContext context) {
        return SHAPE;
    }

    @Override
    public void tick(@NotNull BlockState state, @NotNull ServerLevel level, @NotNull BlockPos pos, @NotNull RandomSource random) {
        if (!this.canHatch(level, pos)) {
            level.scheduleTick(pos, this, 200);
            return;
        }

        super.tick(state, level, pos, random);

        BlockState currentState = level.getBlockState(pos);
        if (!currentState.is(this)) {
            return;
        }

        int delay = EggBlock.hatchBoost(level, pos) ? 4000 : 8000;
        level.scheduleTick(pos, this, delay + random.nextInt(300));
    }
}
