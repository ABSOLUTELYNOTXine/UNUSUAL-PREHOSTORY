package com.barlinc.unusual_prehistory.entity.mob.mesozoic;

import com.barlinc.unusual_prehistory.entity.ai.control.PrehistoricMoveControl;
import net.minecraft.util.Mth;

final class AustroraptorMoveControl extends PrehistoricMoveControl {

    private static final float MAX_YAW_CHANGE = 30.0F;
    private static final float REVERSE_HEADING_THRESHOLD = 135.0F;
    private static final float PENDING_HEADING_TOLERANCE = 15.0F;
    private static final int REQUIRED_HEADING_CONFIRMATION_TICKS = 3;
    private static final double MIN_HORIZONTAL_TARGET_DISTANCE_SQUARED = 1.0E-4D;

    private float acceptedTargetAngle = Float.NaN;
    private float pendingTargetAngle = Float.NaN;
    private int pendingTargetTicks;

    AustroraptorMoveControl(Austroraptor mob) {
        super(mob, MAX_YAW_CHANGE);
    }

    @Override
    public void tick() {
        if (this.operation != Operation.MOVE_TO) {
            this.clearPendingHeading();
        }
        super.tick();
    }

    @Override
    public void rotateBody() {
        double xDiff = this.wantedX - this.mob.getX();
        double zDiff = this.wantedZ - this.mob.getZ();
        if (xDiff * xDiff + zDiff * zDiff < MIN_HORIZONTAL_TARGET_DISTANCE_SQUARED) {
            return;
        }

        float targetAngle = (float) Mth.wrapDegrees(
                Mth.atan2(zDiff, xDiff) * Mth.RAD_TO_DEG - 90.0F
        );

        if (Float.isNaN(this.acceptedTargetAngle)) {
            this.acceptedTargetAngle = targetAngle;
        }

        float targetChange = Math.abs(Mth.wrapDegrees(targetAngle - this.acceptedTargetAngle));
        if (targetChange >= REVERSE_HEADING_THRESHOLD) {
            if (Float.isNaN(this.pendingTargetAngle)
                    || Math.abs(Mth.wrapDegrees(targetAngle - this.pendingTargetAngle)) > PENDING_HEADING_TOLERANCE) {
                this.pendingTargetAngle = targetAngle;
                this.pendingTargetTicks = 1;
                return;
            }

            this.pendingTargetTicks++;
            if (this.pendingTargetTicks < REQUIRED_HEADING_CONFIRMATION_TICKS) {
                return;
            }
        }

        this.acceptedTargetAngle = targetAngle;
        this.clearPendingHeading();

        float yawDifference = Mth.wrapDegrees(targetAngle - this.mob.getYRot());
        this.mob.setYRot(this.mob.getYRot() + Mth.clamp(yawDifference, -MAX_YAW_CHANGE, MAX_YAW_CHANGE));
    }

    private void clearPendingHeading() {
        this.pendingTargetAngle = Float.NaN;
        this.pendingTargetTicks = 0;
        if (this.operation != Operation.MOVE_TO) {
            this.acceptedTargetAngle = Float.NaN;
        }
    }
}
