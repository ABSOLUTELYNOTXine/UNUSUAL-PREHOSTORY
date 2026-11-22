package com.barlinc.unusual_prehistory.blocks.entity;

import com.barlinc.unusual_prehistory.registry.UP2BlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

public class ExtraDataBlockEntity extends BlockEntity {

    private UUID owner;
    private int hatchTime;
    private int totalHatchTime;

    public ExtraDataBlockEntity(BlockPos pos, BlockState state) {
        super(UP2BlockEntities.EXTRA_DATA_BLOCK_ENTITY.get(), pos, state);
    }

    public UUID getOwner() {
        return owner;
    }

    public void setOwner(UUID owner) {
        this.owner = owner;
        this.setChanged();
    }

    @Override
    protected void saveAdditional(@NotNull CompoundTag compoundTag) {
        super.saveAdditional(compoundTag);
        if (owner != null) compoundTag.putUUID("Owner", owner);
        if (hatchTime > 0) compoundTag.putInt("HatchTime", hatchTime);
        if (totalHatchTime > 0) compoundTag.putInt("TotalHatchTime", totalHatchTime);
    }

    @Override
    public void load(@NotNull CompoundTag compoundTag) {
        super.load(compoundTag);
        if (compoundTag.hasUUID("Owner")) owner = compoundTag.getUUID("Owner");
        hatchTime = compoundTag.getInt("HatchTime");
        totalHatchTime = compoundTag.getInt("TotalHatchTime");
    }

    public int getHatchTime() {
        return hatchTime;
    }

    public void setHatchTime(int hatchTime) {
        this.hatchTime = hatchTime;
        this.setChanged();
    }

    public int getTotalHatchTime() {
        return totalHatchTime;
    }

    public void setTotalHatchTime(int totalHatchTime) {
        this.totalHatchTime = totalHatchTime;
        this.setChanged();
    }
}
