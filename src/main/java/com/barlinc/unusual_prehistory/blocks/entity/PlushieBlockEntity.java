package com.barlinc.unusual_prehistory.blocks.entity;

import com.barlinc.unusual_prehistory.registry.UP2BlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

public class PlushieBlockEntity extends SyncedBlockEntity {

    private int squishTicks;
    private int previousSquishTicks;

    public PlushieBlockEntity(BlockPos pos, BlockState state) {
        super(UP2BlockEntities.PLUSHIE_BLOCK_ENTITY.get(), pos, state);
    }

    public void squish() {
        this.squishTicks = 4;
        this.setChanged();
    }

    public float getSquishAmount(float partialTicks) {
        return (this.previousSquishTicks + (this.squishTicks - this.previousSquishTicks) * partialTicks) / 4.0F;
    }

    public static void tick(Level level, BlockPos pos, BlockState state, PlushieBlockEntity blockEntity) {
        blockEntity.previousSquishTicks = blockEntity.squishTicks;
        if (blockEntity.squishTicks > 0) {
            blockEntity.squishTicks--;
        }
    }
}
