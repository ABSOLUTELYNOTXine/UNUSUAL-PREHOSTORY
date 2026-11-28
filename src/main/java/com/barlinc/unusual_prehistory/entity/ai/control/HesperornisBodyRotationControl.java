package com.barlinc.unusual_prehistory.entity.ai.control;

import com.barlinc.unusual_prehistory.entity.mob.mesozoic.Hesperornis;
import net.minecraft.world.entity.ai.control.BodyRotationControl;

public class HesperornisBodyRotationControl extends BodyRotationControl {

    private final Hesperornis hesperornis;

    public HesperornisBodyRotationControl(Hesperornis hesperornis) {
        super(hesperornis);
        this.hesperornis = hesperornis;
    }

    @Override
    public void clientTick() {
        if (!hesperornis.refuseToLook()) {
            super.clientTick();
        }
    }
}
