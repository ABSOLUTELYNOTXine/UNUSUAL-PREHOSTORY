package com.barlinc.unusual_prehistory.entity.ai.control;

import com.barlinc.unusual_prehistory.entity.mob.mesozoic.Lorrainosaurus;
import net.minecraft.world.entity.ai.control.BodyRotationControl;

public class LorrainosaurusBodyRotationControl extends BodyRotationControl {

    protected final Lorrainosaurus mob;

    public LorrainosaurusBodyRotationControl(Lorrainosaurus mob) {
        super(mob);
        this.mob = mob;
    }

    @Override
    public void clientTick() {
        if (!mob.refuseToLook()) {
            super.clientTick();
        }
    }
}
