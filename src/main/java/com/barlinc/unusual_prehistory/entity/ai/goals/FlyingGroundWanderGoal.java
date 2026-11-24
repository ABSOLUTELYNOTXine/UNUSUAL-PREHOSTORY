package com.barlinc.unusual_prehistory.entity.ai.goals;

import com.barlinc.unusual_prehistory.entity.mob.base.PrehistoricFlyingMob;

public class FlyingGroundWanderGoal extends PrehistoricWanderGoal {

    private final PrehistoricFlyingMob flyingMob;

    public FlyingGroundWanderGoal(PrehistoricFlyingMob flyingMob, double speedModifier) {
        this(flyingMob, speedModifier, 120, 18, 7, true);
    }

    public FlyingGroundWanderGoal(PrehistoricFlyingMob flyingMob, double speedModifier, int interval, int radius, int height, boolean shouldAvoidWater) {
        super(flyingMob, speedModifier, radius, height, interval, shouldAvoidWater);
        this.flyingMob = flyingMob;
    }

    @Override
    public boolean canUse() {
        return !this.flyingMob.isFlying() && super.canUse();
    }

    @Override
    public boolean canContinueToUse() {
        return !this.flyingMob.isFlying() && super.canContinueToUse();
    }
}
