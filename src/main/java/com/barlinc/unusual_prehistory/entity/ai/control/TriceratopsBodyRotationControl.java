package com.barlinc.unusual_prehistory.entity.ai.control;

import com.barlinc.unusual_prehistory.entity.mob.mesozoic.Triceratops;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.control.BodyRotationControl;

public class TriceratopsBodyRotationControl extends BodyRotationControl {
    private static final int HISTORY_SIZE = 10;
    private static final double MOVE_THRESHOLD = 2.5E-7D;
    private final double[] historyX = new double[HISTORY_SIZE];
    private final double[] historyZ = new double[HISTORY_SIZE];
    private final Mob entity;
    private final float movingLag = 0.3F;
    private final float headLag = 0.2F;
    private final float stillLag = 0.05F;
    private final float bodyMax = 45.0F;
    private final float headMax = 22.5F;

    public TriceratopsBodyRotationControl(Mob entity) {
        super(entity);
        this.entity = entity;
    }

    @Override
    public void clientTick() {
        for (int i = HISTORY_SIZE - 1; i > 0; i--) {
            this.historyX[i] = this.historyX[i - 1];
            this.historyZ[i] = this.historyZ[i - 1];
        }
        this.historyX[0] = this.entity.getX();
        this.historyZ[0] = this.entity.getZ();

        if (this.entity instanceof Triceratops triceratops
                && triceratops.getAttackState() >= 21 && triceratops.getAttackState() <= 23) {
            this.entity.yBodyRot = this.entity.getYRot();
            this.entity.yHeadRot = this.entity.getYRot();
            return;
        }

        double dx = mean(this.historyX, 0) - mean(this.historyX, HISTORY_SIZE / 2);
        double dz = mean(this.historyZ, 0) - mean(this.historyZ, HISTORY_SIZE / 2);
        double distanceSquared = dx * dx + dz * dz;

        if (this.entity.getTarget() != null) {
            double tx = this.entity.getTarget().getX() - this.entity.getX();
            double tz = this.entity.getTarget().getZ() - this.entity.getZ();
            float angle = (float) (Mth.atan2(tz, tx) * (180.0F / Math.PI)) - 90.0F;
            this.entity.yBodyRot = approach(this.entity.yBodyRot, angle, this.movingLag, this.bodyMax);
            this.entity.yHeadRot = approach(this.entity.yHeadRot, angle, this.headLag, this.headMax);
        } else if (distanceSquared > MOVE_THRESHOLD) {
            float angle = (float) (Math.toDegrees(Math.atan2(dz, dx)) - 90.0D);
            this.entity.yBodyRot = approach(this.entity.yBodyRot, angle, this.movingLag, this.bodyMax);
            this.entity.yHeadRot = approach(this.entity.yHeadRot, this.entity.yBodyRot, this.headLag, this.headMax);
        } else {
            this.entity.yBodyRot = approach(this.entity.yBodyRot, this.entity.yHeadRot, this.stillLag, this.bodyMax);
        }
        float difference = Mth.wrapDegrees(this.entity.yHeadRot - this.entity.yBodyRot);
        this.entity.yHeadRot = this.entity.yBodyRot + Mth.clamp(difference, -this.headMax, this.headMax);
    }

    private static double mean(double[] values, int start) {
        double total = 0.0D;
        for (int i = 0; i < HISTORY_SIZE / 2; i++) total += values[start + i];
        return total / (HISTORY_SIZE / 2);
    }

    private static float approach(float current, float target, float factor, float limit) {
        float difference = Mth.clamp(Mth.wrapDegrees(target - current), -limit, limit);
        return current + difference * factor;
    }
}
