package com.barlinc.unusual_prehistory.entity.ai.control;

import com.barlinc.unusual_prehistory.entity.mob.mesozoic.Lorrainosaurus;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.ai.attributes.Attributes;

public class LorrainosaurusLandMoveControl extends PrehistoricMoveControl {

    private static final float FULL_SPEED_TURN_ANGLE = 15.0F;
    private static final float STOP_TURN_ANGLE = 90.0F;

    public LorrainosaurusLandMoveControl(Lorrainosaurus mob) {
        super(mob, 30.0F);
    }

    @Override
    public void doMoveTo() {
        this.operation = Operation.WAIT;
        double x = this.wantedX - this.mob.getX();
        double y = this.wantedY - this.mob.getY();
        double z = this.wantedZ - this.mob.getZ();
        double distanceSqr = x * x + y * y + z * z;

        if (distanceSqr < 2.5000003E-7F) {
            this.mob.setSpeed(0.0F);
            this.mob.setZza(0.0F);
            return;
        }

        float movementAngle = (float) Mth.wrapDegrees(Mth.atan2(z, x) * Mth.RAD_TO_DEG - 90.0F);
        float degreesToTurn = Math.abs(Mth.wrapDegrees(this.mob.getYRot() - movementAngle));
        this.mob.setYRot(this.rotlerp(this.mob.getYRot(), movementAngle, this.maxYRotChange));

        float turnSpeed = 1.0F - Mth.clamp(
                (degreesToTurn - FULL_SPEED_TURN_ANGLE) / (STOP_TURN_ANGLE - FULL_SPEED_TURN_ANGLE),
                0.0F,
                1.0F
        );
        float speed = (float) (this.speedModifier * this.mob.getAttributeValue(Attributes.MOVEMENT_SPEED));
        this.mob.setSpeed(speed * turnSpeed);
        this.tryJump(x, y, z);
    }
}
