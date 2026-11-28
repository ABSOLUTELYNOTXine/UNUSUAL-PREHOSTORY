package com.barlinc.unusual_prehistory.entity.ai.control;

import com.barlinc.unusual_prehistory.entity.mob.mesozoic.Hesperornis;

public class HesperornisLandBodyRotationControl extends PrehistoricBodyRotationControl {

    private final Hesperornis hesperornis;
    private boolean walkingYawLocked;
    private float walkingYaw;

    public HesperornisLandBodyRotationControl(Hesperornis mob) {
        super(mob);
        this.hesperornis = mob;
    }

    @Override
    public void clientTick() {
        if (!this.hesperornis.isInWaterOrBubble() && this.isWalking()) {
            if (!this.walkingYawLocked) {
                this.walkingYaw = this.hesperornis.getYRot();
                this.walkingYawLocked = true;
            }

            this.hesperornis.setYRot(this.walkingYaw);
            this.hesperornis.setYBodyRot(this.walkingYaw);
            this.hesperornis.setYHeadRot(this.walkingYaw);
            return;
        }

        this.walkingYawLocked = false;
        super.clientTick();
    }

    private boolean isWalking() {
        double dx = this.hesperornis.getX() - this.hesperornis.xo;
        double dz = this.hesperornis.getZ() - this.hesperornis.zo;
        return dx * dx + dz * dz > 2.5000003E-7F;
    }
}
