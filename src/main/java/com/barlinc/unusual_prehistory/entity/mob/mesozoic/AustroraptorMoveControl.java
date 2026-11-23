package com.barlinc.unusual_prehistory.entity.mob.mesozoic;

import com.barlinc.unusual_prehistory.entity.ai.control.PrehistoricMoveControl;
import net.minecraft.util.Mth;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.phys.Vec3;

final class AustroraptorMoveControl extends PrehistoricMoveControl {

    private static final float WANDER_MAX_YAW_CHANGE = 30.0F;
    private static final float TARGET_CHASE_MAX_YAW_CHANGE = 30.0F;
    private static final double LOOKAHEAD_DISTANCE = 1.25D;
    private static final double MIN_HORIZONTAL_TARGET_DISTANCE_SQUARED = 1.0E-4D;

    AustroraptorMoveControl(Austroraptor mob) {
        super(mob, WANDER_MAX_YAW_CHANGE);
    }

    @Override
    public void rotateBody() {
        Path path = this.mob.getNavigation().getPath();

        if (path == null || path.isDone()) {
            if (this.mob.getTarget() == null) {
                return;
            }
            this.rotateToward(new Vec3(this.wantedX, this.wantedY, this.wantedZ));
            return;
        }

        if (this.mob.getTarget() == null) {
            super.rotateBody();
            return;
        }

        this.rotateToward(this.getSteeringTarget(path));
    }

    private void rotateToward(Vec3 target) {
        double xDiff = target.x - this.mob.getX();
        double zDiff = target.z - this.mob.getZ();
        if (xDiff * xDiff + zDiff * zDiff < MIN_HORIZONTAL_TARGET_DISTANCE_SQUARED) {
            return;
        }

        float targetAngle = (float) (Mth.atan2(zDiff, xDiff) * Mth.RAD_TO_DEG - 90.0F);
        this.mob.setYRot(this.rotlerp(this.mob.getYRot(), targetAngle, TARGET_CHASE_MAX_YAW_CHANGE));
    }

    private Vec3 getSteeringTarget(Path path) {
        Vec3 previous = this.mob.position();
        double remainingDistance = LOOKAHEAD_DISTANCE;
        int firstNode = Math.max(0, path.getNextNodeIndex());

        for (int nodeIndex = firstNode; nodeIndex < path.getNodeCount(); nodeIndex++) {
            Vec3 node = path.getEntityPosAtNode(this.mob, nodeIndex);
            double xDiff = node.x - previous.x;
            double zDiff = node.z - previous.z;
            double segmentLength = Math.sqrt(xDiff * xDiff + zDiff * zDiff);

            if (segmentLength > 1.0E-6D) {
                if (segmentLength >= remainingDistance) {
                    return previous.lerp(node, remainingDistance / segmentLength);
                }
                remainingDistance -= segmentLength;
            }

            previous = node;
        }

        return previous;
    }
}
