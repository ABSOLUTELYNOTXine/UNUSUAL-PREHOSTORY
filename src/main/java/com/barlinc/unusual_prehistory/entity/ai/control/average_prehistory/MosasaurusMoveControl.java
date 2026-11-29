package com.barlinc.unusual_prehistory.entity.ai.control.average_prehistory;

import com.barlinc.unusual_prehistory.entity.mob.average_prehistory.Mosasaurus;
import net.minecraft.world.entity.ai.control.SmoothSwimmingMoveControl;

public class MosasaurusMoveControl extends SmoothSwimmingMoveControl {

    private final Mosasaurus mosasaurus;

    public MosasaurusMoveControl(
            Mosasaurus mosasaurus,
            int maxTurnX,
            int maxTurnY,
            float inWaterSpeedModifier
    ) {
        super(mosasaurus, maxTurnX, maxTurnY, inWaterSpeedModifier, 1.0F, false);
        this.mosasaurus = mosasaurus;
    }

    @Override
    public void tick() {
        if (!this.mosasaurus.refuseToMove()) {
            super.tick();
        }
    }
}
