package com.barlinc.unusual_prehistory.entity.ai.goals;

import com.barlinc.unusual_prehistory.entity.mob.update_1.Velociraptor;
import com.barlinc.unusual_prehistory.registry.UP2SoundEvents;
import com.barlinc.unusual_prehistory.registry.tags.UP2BlockTags;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;

public class VelociraptorPushButtonsGoal extends PressButtonGoal {
    private final Velociraptor velociraptor;

    public VelociraptorPushButtonsGoal(Velociraptor mob, double speedModifier, int searchRange, int verticalSearchRange) {
        super(mob, speedModifier, searchRange, verticalSearchRange);
        this.velociraptor = mob;
    }

    @Override
    public boolean canUse() {
        return this.velociraptor.canPushButton() && super.canUse();
    }

    @Override
    public void tick() {
        if (!this.isReachedTarget() && this.velociraptor.getRandom().nextFloat() < 0.05F) {
            this.velociraptor.playSound(UP2SoundEvents.VELOCIRAPTOR_SEARCH.get(), 0.15F, 1.0F);
        }
        super.tick();
    }

    @Override
    protected boolean isValidTarget(LevelReader level, @NotNull BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        return state.getBlock() instanceof ButtonBlock
                && state.is(UP2BlockTags.VELOCIRAPTOR_BUTTONS)
                && !state.getValue(ButtonBlock.POWERED);
    }
}
