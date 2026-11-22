package com.barlinc.unusual_prehistory.entity.ai.control;

import com.barlinc.unusual_prehistory.entity.mob.mesozoic.Lorrainosaurus;

public class LorrainosaurusSwimmingLookControl extends PrehistoricSwimmingLookControl {

    public LorrainosaurusSwimmingLookControl(Lorrainosaurus mob, int maxYRotFromCenter) {
        super(mob, maxYRotFromCenter);
    }

    @Override
    public void tick() {
        if (!mob.refuseToLook() && mob.getNavigation().isDone()) {
            super.tick();
        }
    }
}
