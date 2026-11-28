package com.barlinc.unusual_prehistory.entity.ai.control;

import com.barlinc.unusual_prehistory.entity.mob.mesozoic.Hesperornis;

public class HesperornisLandLookControl extends PrehistoricLookControl {

    public HesperornisLandLookControl(Hesperornis mob) {
        super(mob);
    }

    @Override
    public void tick() {
        if (!this.mob.getNavigation().isDone()
                || this.mob.getDeltaMovement().horizontalDistanceSqr() > 1.0E-4D) {
            this.mob.setYHeadRot(this.mob.yBodyRot);
            return;
        }
        super.tick();
    }
}
