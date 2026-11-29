package com.barlinc.unusual_prehistory.entity.ai.goals;

import com.barlinc.unusual_prehistory.entity.mob.base.PrehistoricMob;

public class AmphibiousPanicGoal extends PrehistoricPanicGoal {

    public AmphibiousPanicGoal(PrehistoricMob mob, double speedModifier) {
        super(mob, speedModifier);
    }

    public AmphibiousPanicGoal(PrehistoricMob mob, double speedModifier, int radius, int height) {
        super(mob, speedModifier, radius, height);
    }

    public AmphibiousPanicGoal(PrehistoricMob mob, double speedModifier, int radius, int height, boolean shouldEscapeToWater) {
        super(mob, speedModifier, radius, height, shouldEscapeToWater);
    }
}
