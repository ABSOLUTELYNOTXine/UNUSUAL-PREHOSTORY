package com.barlinc.unusual_prehistory.entity.ai.goals;

import com.barlinc.unusual_prehistory.entity.mob.base.PrehistoricFlyingMob;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.ai.goal.Goal;

import java.util.EnumSet;

public class LandFromFlightGoal extends Goal {

    private final PrehistoricFlyingMob mob;
    private final int maxFlightTime;

    public LandFromFlightGoal(PrehistoricFlyingMob mob, int maxFlightTime) {
        this.mob = mob;
        this.maxFlightTime = maxFlightTime;
        this.setFlags(EnumSet.of(Flag.MOVE));
    }

    @Override
    public boolean canUse() {
        boolean timeToLand = this.mob.flightTicks > this.maxFlightTime && this.mob.getRandom().nextInt(20) == 0;
        return this.mob.isFlying() && (timeToLand || this.mob.getTarget() != null) && this.findLandingSpot() != null;
    }

    @Override
    public void start() {
        BlockPos ground = this.findLandingSpot();
        if (ground != null) {
            this.mob.getNavigation().moveTo(ground.getX() + 0.5D, ground.getY() + 1.0D, ground.getZ() + 0.5D, 1.0D);
        }
    }

    @Override
    public boolean canContinueToUse() {
        return this.mob.isFlying() && !this.mob.getNavigation().isDone();
    }

    @Override
    public void tick() {
        if (this.mob.onGround() || !this.mob.level().getBlockState(this.mob.blockPosition().below()).isAir()) {
            this.mob.setFlying(false);
        }
    }

    private BlockPos findLandingSpot() {
        BlockPos.MutableBlockPos pos = this.mob.blockPosition().mutable();
        for (int i = 0; i < 14; i++) {
            if (!this.mob.level().getBlockState(pos).isAir()) {
                return pos.immutable();
            }
            pos.move(0, -1, 0);
        }
        return null;
    }
}
