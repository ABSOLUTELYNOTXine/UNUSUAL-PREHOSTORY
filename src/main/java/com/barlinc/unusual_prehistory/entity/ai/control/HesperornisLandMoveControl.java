package com.barlinc.unusual_prehistory.entity.ai.control;

import com.barlinc.unusual_prehistory.entity.mob.mesozoic.Hesperornis;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.phys.Vec3;

public class HesperornisLandMoveControl extends PrehistoricMoveControl {

    private static final float TURN_IN_PLACE_THRESHOLD = 8.0F;
    private static final float TURN_SPEED = 18.0F;

    public HesperornisLandMoveControl(Hesperornis mob) {
        super(mob, TURN_SPEED);
    }

    @Override
    public void doMoveTo() {
        this.operation = Operation.WAIT;
        double x = this.wantedX - this.mob.getX();
        double y = this.wantedY - this.mob.getY();
        double z = this.wantedZ - this.mob.getZ();
        double length = x * x + y * y + z * z;

        if (length < 2.5000003E-7F) {
            this.stopHorizontalMovement();
            return;
        }

        float movementAngle = (float) Mth.wrapDegrees(
                Mth.atan2(z, x) * Mth.RAD_TO_DEG - 90.0F
        );
        float yawDifference = Mth.wrapDegrees(movementAngle - this.mob.getYRot());

        if (Math.abs(yawDifference) > TURN_IN_PLACE_THRESHOLD) {
            this.stopHorizontalMovement();
            float nextYaw = this.rotlerp(this.mob.getYRot(), movementAngle, TURN_SPEED);
            this.mob.setYRot(nextYaw);
            this.mob.setYBodyRot(nextYaw);
            this.mob.setYHeadRot(nextYaw);
            return;
        }

        float speed = (float) (this.speedModifier * this.mob.getAttributeValue(Attributes.MOVEMENT_SPEED));
        this.mob.setSpeed(speed);
        this.tryJump(x, y, z);
    }

    private void stopHorizontalMovement() {
        this.mob.setSpeed(0.0F);
        this.mob.setXxa(0.0F);
        this.mob.setYya(0.0F);
        this.mob.setZza(0.0F);
        Vec3 movement = this.mob.getDeltaMovement();
        this.mob.setDeltaMovement(0.0D, movement.y, 0.0D);
    }
}
