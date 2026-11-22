package com.barlinc.unusual_prehistory.entity.ai.goals.update_6;

import com.barlinc.unusual_prehistory.entity.ai.goals.AttackGoal;
import com.barlinc.unusual_prehistory.entity.mob.mesozoic.Lorrainosaurus;
import com.barlinc.unusual_prehistory.entity.utils.UP2Poses;
import com.barlinc.unusual_prehistory.registry.UP2SoundEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.behavior.BehaviorUtils;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public class LorrainosaurusAttackGoal extends AttackGoal {

    private static final int PATH_RECALCULATION_INTERVAL = 8;
    private static final double TARGET_REPATH_DISTANCE_SQR = 4.0D;

    private final Lorrainosaurus lorrainosaurus;
    private Vec3 wantedPos = null;
    private BlockPos lastPathTarget;
    private int pathRecalculationDelay;

    public LorrainosaurusAttackGoal(Lorrainosaurus lorrainosaurus) {
        super(lorrainosaurus);
        this.lorrainosaurus = lorrainosaurus;
    }

    @Override
    public void start() {
        super.start();
        this.wantedPos = null;
        this.lastPathTarget = null;
        this.pathRecalculationDelay = 0;
        this.lorrainosaurus.setGrabTime(150 + lorrainosaurus.getRandom().nextInt(50));
    }

    @Override
    public void stop() {
        super.stop();
        this.wantedPos = null;
        this.lastPathTarget = null;
        this.pathRecalculationDelay = 0;
        this.timer = 0;
    }

    @Override
    public void tick() {
        LivingEntity target = this.lorrainosaurus.getTarget();
        if (target == null) {
            return;
        }

        double distance = this.lorrainosaurus.distanceToSqr(target);
        int attackState = this.lorrainosaurus.getAttackState();

        if (this.wantedPos != null) {
            this.lorrainosaurus.getNavigation().moveTo(this.wantedPos.x, this.wantedPos.y, this.wantedPos.z, 1.5D);
        } else {
            this.lorrainosaurus.getLookControl().setLookAt(target, 30.0F, 30.0F);
        }

        if (attackState == 1) {
            this.tickBite();
        } else if (attackState == 2) {
            this.tickGrab();
        } else {
            boolean canGrabTarget = this.canGrab(target);
            boolean hasLineOfSight = this.lorrainosaurus.hasLineOfSight(target);

            if (hasLineOfSight && canGrabTarget && distance <= this.getAttackReachSqr(target, 1.0D)) {
                this.lorrainosaurus.getNavigation().stop();
                this.lorrainosaurus.setAttackState(2);
                this.lastPathTarget = null;
                this.pathRecalculationDelay = 0;
            } else if (hasLineOfSight && !canGrabTarget && this.lorrainosaurus.biteCooldown == 0 && distance <= this.getAttackReachSqr(target, 1.3D)) {
                this.lorrainosaurus.getNavigation().stop();
                this.lorrainosaurus.setAttackState(1);
                this.lastPathTarget = null;
                this.pathRecalculationDelay = 0;
            } else if (this.wantedPos == null) {
                this.updatePathToTarget(target);
            }

            if (!target.isInWaterOrBubble() && this.lorrainosaurus.horizontalCollision && this.lorrainosaurus.isInWaterOrBubble() && this.lorrainosaurus.tickCount % 2 == 0) {
                float rot = this.lorrainosaurus.getYRot() * ((float) Math.PI / 180.0F);
                this.lorrainosaurus.getNavigation().stop();
                this.lorrainosaurus.setDeltaMovement(this.lorrainosaurus.getDeltaMovement().add(-Mth.sin(rot) * 0.4F, 0.2D, Mth.cos(rot) * 0.4F));
            }
        }
    }

    private void updatePathToTarget(LivingEntity target) {
        BlockPos targetPos = target.blockPosition();
        if (this.pathRecalculationDelay > 0) {
            this.pathRecalculationDelay--;
        }

        boolean targetMoved = this.lastPathTarget == null || this.lastPathTarget.distSqr(targetPos) >= TARGET_REPATH_DISTANCE_SQR;
        boolean pathNearlyFinished = this.lorrainosaurus.getNavigation().isDone() && this.pathRecalculationDelay <= 2;
        if (targetMoved || pathNearlyFinished || this.pathRecalculationDelay <= 0) {
            boolean pathStarted = this.lorrainosaurus.getNavigation().moveTo(target, 1.5D);
            this.lastPathTarget = targetPos;
            this.pathRecalculationDelay = pathStarted ? PATH_RECALCULATION_INTERVAL : 4;
        }
    }

    protected double getAttackReachSqr(LivingEntity target, double distance) {
        return this.lorrainosaurus.getBbWidth() * distance * this.lorrainosaurus.getBbWidth() * distance + target.getBbWidth();
    }

    protected boolean canGrab(LivingEntity target) {
        return !target.isInWaterOrBubble() && lorrainosaurus.canPickUpTarget(target) && lorrainosaurus.grabCooldown == 0;
    }

    protected void tickBite() {
        this.timer++;
        LivingEntity target = lorrainosaurus.getTarget();
        this.lorrainosaurus.getNavigation().stop();
        if (timer == 1) {
            this.lorrainosaurus.setPose(UP2Poses.ATTACKING.get());
            this.lorrainosaurus.playSound(UP2SoundEvents.LORRAINOSAURUS_ATTACK.get(), 1.0F, 1.0F * lorrainosaurus.getRandom().nextFloat() * 0.2F);
        }
        if (timer == 10 && this.isInAttackRange(target, 2.0D)) {
            this.lorrainosaurus.doHurtTarget(target);
            this.lorrainosaurus.strongKnockback(target, 0.4D, 0.1D);
        }
        if (timer > 20) {
            this.timer = 0;
            this.lorrainosaurus.setPose(Pose.STANDING);
            this.lorrainosaurus.setAttackState(0);
            this.lorrainosaurus.biteCooldown = 10;
        }
    }

    protected void tickGrab() {
        this.timer++;
        LivingEntity target = lorrainosaurus.getTarget();
        if (timer == 1) {
            this.lorrainosaurus.getNavigation().stop();
            this.lorrainosaurus.setPose(UP2Poses.GRAB_START.get());
            this.lorrainosaurus.playSound(UP2SoundEvents.LORRAINOSAURUS_ATTACK.get(), 1.0F, 0.9F * lorrainosaurus.getRandom().nextFloat() * 0.2F);
        }
        if (timer == 10) {
            if (this.isInAttackRange(target, 2.0D)) {
                this.lorrainosaurus.setHeldMobId(target.getId());
            }
        }
        if (timer > 10 && timer <= lorrainosaurus.getGrabTime() && lorrainosaurus.getHeldMobId() != -1 && lorrainosaurus.getNavigation().isDone()) {
            Vec3 vec3 = this.getPosition();
            if (vec3 != null) {
                this.wantedPos = vec3;
            }
        }
        if (timer > lorrainosaurus.getGrabTime() || (timer > 11 && lorrainosaurus.getHeldMobId() == -1)) {
            this.timer = 0;
            this.wantedPos = null;
            this.lorrainosaurus.setAttackState(0);
            this.lorrainosaurus.setPose(Pose.STANDING);
            this.lorrainosaurus.getNavigation().stop();
            this.lastPathTarget = null;
            this.pathRecalculationDelay = 0;
            this.lorrainosaurus.grabCooldown = 150 + lorrainosaurus.getRandom().nextInt(100);
            this.lorrainosaurus.biteCooldown = 10;
            if (lorrainosaurus.getHeldMobId() != -1) {
                this.lorrainosaurus.setHeldMobId(-1);
            }
        }
    }

    @Nullable
    private Vec3 getPosition() {
        Vec3 vec3 = null;
        if (lorrainosaurus.isInWaterOrBubble()) {
            vec3 = BehaviorUtils.getRandomSwimmablePos(lorrainosaurus, 30, 15);
        } else {
            BlockPos blockPos = this.lorrainosaurus.blockPosition();
            BlockPos.MutableBlockPos mutablePos = blockPos.mutable();
            double nearestWaterDistanceSqr = Double.MAX_VALUE;
            for (int i = 0; i < 10; i++) {
                mutablePos.set(blockPos.getX() + this.lorrainosaurus.getRandom().nextInt(20) - 10, blockPos.getY() + this.lorrainosaurus.getRandom().nextInt(20) - 10, blockPos.getZ() + this.lorrainosaurus.getRandom().nextInt(20) - 10);
                if (this.lorrainosaurus.level().getFluidState(mutablePos).is(FluidTags.WATER)) {
                    Vec3 candidate = Vec3.atCenterOf(mutablePos);
                    double distanceSqr = this.lorrainosaurus.distanceToSqr(candidate);
                    if (distanceSqr < nearestWaterDistanceSqr) {
                        nearestWaterDistanceSqr = distanceSqr;
                        vec3 = candidate;
                    }
                }
            }
            return vec3;
        }
        if (vec3 == null) {
            Vec3 randomPos = DefaultRandomPos.getPos(lorrainosaurus, 10, 7);
            if (randomPos != null) {
                vec3 = randomPos;
            }
        }
        return vec3;
    }
}