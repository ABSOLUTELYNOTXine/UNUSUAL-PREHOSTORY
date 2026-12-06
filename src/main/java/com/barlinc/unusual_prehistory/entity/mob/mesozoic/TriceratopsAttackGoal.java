package com.barlinc.unusual_prehistory.entity.mob.mesozoic;

import com.barlinc.unusual_prehistory.registry.UP2SoundEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.awt.geom.AffineTransform;
import java.util.EnumSet;
import java.util.List;

public class TriceratopsAttackGoal extends Goal {
    private static final int STRIKE_DURATION_TICKS = Triceratops.SWIPE_DURATION_TICKS;
    private static final int STRIKE_RECOVERY_TICKS = 12;
    private static final int STRIKE_HIT_TICK = Triceratops.SWIPE_IMPACT_TICK;
    private static final int WARNING_DURATION_TICKS = 80;
    private static final int CHARGE_DIRECTION_LOCK_TICK = 80;
    private static final int RAM_START_TICK = 80;
    private static final int RAM_END_TICK = 96;
    private static final double STRIKE_HITBOX_RADIUS_BONUS = 0.5D;
    private static final double CHARGE_TARGET_DISTANCE = 8.0D;
    private static final double CHARGE_MOVEMENT_SPEED_MULTIPLIER = 2.6D;

    private final Triceratops triceratops;
    private int animTime;
    private int strikeStartTick;
    private int strikeCooldownUntilTick;
    private int chargeCooldown;
    private int chargeStartTick;
    private Vec3 chargeMotion = Vec3.ZERO;
    private LivingEntity chargeTarget;
    private float chargeYaw;
    private boolean ramImpactSoundPlayed;
    private final Vec3 chargeOffset = new Vec3(0.0D, 1.4D, 3.5D);
    private final Vec3 strikeOffset = new Vec3(0.0D, 1.4D, 3.3D);

    public TriceratopsAttackGoal(Triceratops mob) {
        this.triceratops = mob;
        this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        LivingEntity target = this.triceratops.getTarget();
        boolean ready = target != null && target.isAlive();
        if (ready) {
            TriceratopsTrace.log(this.triceratops, "ATTACK_CAN_USE",
                    "target=" + target.getType() + "#" + target.getId());
        }
        return ready;
    }

    @Override
    public boolean canContinueToUse() {
        if (this.triceratops.getAttackState() == 23 && this.chargeTarget != null) {
            return this.chargeTarget.isAlive() && this.chargeTarget.level() == this.triceratops.level();
        }
        return this.canUse();
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }

    @Override
    public void start() {
        this.triceratops.setRunning(!this.triceratops.isVehicle());
        this.triceratops.setCharging(false);
        this.triceratops.setChargeWindup(false);
        this.triceratops.setAttackState(0);
        this.animTime = 0;
        this.strikeStartTick = 0;
        this.strikeCooldownUntilTick = 0;
        this.chargeCooldown = 0;
        this.chargeStartTick = this.triceratops.tickCount;
        this.chargeMotion = Vec3.ZERO;
        this.chargeTarget = null;
        this.chargeYaw = this.triceratops.getYRot();
        this.ramImpactSoundPlayed = false;
        TriceratopsTrace.log(this.triceratops, "ATTACK_GOAL_START",
                "animTime=" + this.animTime + " chargeCooldown=" + this.chargeCooldown);
    }

    @Override
    public void stop() {
        TriceratopsTrace.log(this.triceratops, "ATTACK_GOAL_STOP",
                "animTime=" + this.animTime + " chargeCooldown=" + this.chargeCooldown);
        this.triceratops.setRunning(false);
        this.triceratops.setCharging(false);
        this.triceratops.setChargeWindup(false);
        this.triceratops.setAttackState(0);
        this.strikeStartTick = 0;
        this.strikeCooldownUntilTick = 0;
        this.triceratops.getNavigation().stop();
        this.chargeTarget = null;
        this.chargeStartTick = 0;
    }

    @Override
    public void tick() {
        LivingEntity target = this.triceratops.getAttackState() == 23 && this.chargeTarget != null
                ? this.chargeTarget
                : this.triceratops.getTarget();
        if (target == null || !target.isAlive()) return;

        double distance = this.triceratops.distanceToSqr(target);
        TriceratopsTrace.log(this.triceratops, "ATTACK_GOAL_TICK",
                "animTime=" + this.animTime
                        + " strikeCooldownRemaining=" + Math.max(this.strikeCooldownUntilTick - this.triceratops.tickCount, 0)
                        + " chargeCooldown=" + this.chargeCooldown
                        + " targetDistanceSqr=" + distance
                        + " chargeMotion=" + this.chargeMotion
                        + " chargeYaw=" + this.chargeYaw);
        switch (this.triceratops.getAttackState()) {
            case 21, 22 -> this.tickStrikeAttack(target);
            case 23 -> this.tickChargeAttack(target);
            default -> {
                this.chargeCooldown = Math.max(this.chargeCooldown - 1, 0);
                this.faceTarget(target, 45.0F);
                this.triceratops.getLookControl().setLookAt(target, 30.0F, 30.0F);
                this.triceratops.getNavigation().moveTo(target, 1.0D);

                if (distance <= 36.0D) {
                    if (this.isFacingTarget(target, 22.5F)) {
                        this.triceratops.getNavigation().stop();
                        if (this.triceratops.tickCount >= this.strikeCooldownUntilTick) {
                            this.triceratops.setAttackState(this.triceratops.getRandom().nextInt(100) < 50 ? 21 : 22);
                            this.animTime = 0;
                            this.strikeStartTick = this.triceratops.tickCount;
                        }
                    }
                } else if (this.chargeCooldown <= 0 && !this.triceratops.isInWater()) {
                    this.chargeTarget = target;
                    this.triceratops.setCharging(true);
                    this.triceratops.setChargeWindup(true);
                    this.triceratops.setAttackState(23);
                    this.stopForChargeWindup();
                    this.animTime = 0;
                    this.chargeStartTick = this.triceratops.tickCount;
                    this.chargeMotion = Vec3.ZERO;
                    this.ramImpactSoundPlayed = false;
                }
            }
        }
    }

    private void tickStrikeAttack(LivingEntity target) {
        int previousAnimTime = this.animTime;
        this.animTime = this.triceratops.tickCount - this.strikeStartTick;
        this.triceratops.getNavigation().moveTo(target, 1.0D);
        this.faceTarget(target, 45.0F);

        if (this.crossedTick(previousAnimTime, this.animTime, 1)) {
            this.triceratops.playSound(UP2SoundEvents.PACHYRHINOSAURUS_ATTACK.get(),
                    1.0F, this.triceratops.getVoicePitch());
        }

        if (this.crossedTick(previousAnimTime, this.animTime, STRIKE_HIT_TICK)) {
            if (this.hitbox(this.strikeOffset,
                    0.6D + STRIKE_HITBOX_RADIUS_BONUS,
                    0.75D + STRIKE_HITBOX_RADIUS_BONUS,
                    0.6D + STRIKE_HITBOX_RADIUS_BONUS,
                    (float) this.triceratops.getAttributeValue(Attributes.ATTACK_DAMAGE),
                    1.5F, false, true)) {
                this.triceratops.playSound(UP2SoundEvents.PACHYRHINOSAURUS_HEADBUTT.get(),
                        1.0F, this.triceratops.getVoicePitch());
            }
        }

        if (this.animTime >= STRIKE_DURATION_TICKS) {
            this.animTime = 0;
            this.triceratops.setAttackState(0);
            this.strikeCooldownUntilTick = this.triceratops.tickCount + STRIKE_RECOVERY_TICKS;
        }
    }

    private void tickChargeAttack(LivingEntity target) {
        int previousAnimTime = this.animTime;
        this.animTime = this.triceratops.tickCount - this.chargeStartTick;
        if (previousAnimTime < CHARGE_DIRECTION_LOCK_TICK
                && this.animTime >= CHARGE_DIRECTION_LOCK_TICK) {
            double escapeDistance = this.triceratops.getAttributeValue(Attributes.FOLLOW_RANGE);
            double targetDistanceSqr = this.triceratops.distanceToSqr(target);
            if (targetDistanceSqr > escapeDistance * escapeDistance) {
                this.abortChargeBecauseTargetEscaped(target, targetDistanceSqr, escapeDistance);
                return;
            }
            this.triceratops.setTarget(target);
        }
        this.triceratops.setCharging(true);
        this.triceratops.setChargeWindup(this.animTime < WARNING_DURATION_TICKS);

        if (this.animTime < CHARGE_DIRECTION_LOCK_TICK) {
            this.stopForChargeWindup();
            this.faceTarget(target, 45.0F);
        } else if (this.animTime < RAM_END_TICK) {
            this.triceratops.getNavigation().stop();
            this.triceratops.setRunning(true);
            if (previousAnimTime < CHARGE_DIRECTION_LOCK_TICK) {
                this.faceTarget(target, 360.0F);
                this.lockChargeDirection(target);
            } else {
                this.lockChargeHeading();
            }
        } else {
            this.triceratops.getNavigation().stop();
            this.triceratops.setZza(0.0F);
            this.triceratops.getMoveControl().setWantedPosition(
                    this.triceratops.getX(),
                    this.triceratops.getY(),
                    this.triceratops.getZ(),
                    0.0D
            );
        }

        if (this.crossedTick(previousAnimTime, this.animTime, 3)
                || this.crossedTick(previousAnimTime, this.animTime, 26)) {
            this.triceratops.playSound(UP2SoundEvents.TRICERATOPS_WARN.get(),
                    1.75F, this.triceratops.getVoicePitch());
        }
        if (this.crossedTick(previousAnimTime, this.animTime, 10)
                || this.crossedTick(previousAnimTime, this.animTime, 33)) {
            this.triceratops.playSound(UP2SoundEvents.MAJUNGASAURUS_STEP.get(), 1.25F, 0.8F);
        }

        if (this.animTime >= RAM_START_TICK && this.animTime < RAM_END_TICK) {
            this.lockChargeHeading();
            if (!this.ramImpactSoundPlayed && this.hitbox(this.chargeOffset, 0.6D, 0.75D, 0.6D,
                    (float) this.triceratops.getAttributeValue(Attributes.ATTACK_DAMAGE) * 1.25F,
                    2.5F, true, false)) {
                this.triceratops.playSound(UP2SoundEvents.PACHYRHINOSAURUS_HEADBUTT.get(),
                        1.0F, this.triceratops.getVoicePitch());
                this.ramImpactSoundPlayed = true;
            }
        }

        TriceratopsTrace.log(this.triceratops, "CHARGE_PHASE",
                "animTime=" + this.animTime
                        + " previousAnimTime=" + previousAnimTime
                        + " phase=" + (this.animTime < RAM_START_TICK ? "WARN" : this.animTime < RAM_END_TICK ? "RAM" : "RECOVERY")
                        + " ramWindow=" + RAM_START_TICK + "-" + (RAM_END_TICK - 1)
                        + " chargeMotion=" + this.chargeMotion
                        + " chargeYaw=" + this.chargeYaw
                        + " impactSoundPlayed=" + this.ramImpactSoundPlayed);

        if (this.animTime >= RAM_END_TICK) {
            TriceratopsTrace.log(this.triceratops, "CHARGE_FINISH",
                    "animTime=" + this.animTime + " cooldownBeforeReset=" + this.chargeCooldown);
            this.animTime = 0;
            this.chargeStartTick = 0;
            this.triceratops.setCharging(false);
            this.triceratops.setChargeWindup(false);
            this.triceratops.setAttackState(0);
            this.chargeTarget = null;
            this.chargeCooldown = this.triceratops.getRandom().nextInt(100) + 50;
        }
    }

    private boolean crossedTick(int previousAnimTime, int currentAnimTime, int threshold) {
        return previousAnimTime < threshold && currentAnimTime >= threshold;
    }

    private void abortChargeBecauseTargetEscaped(LivingEntity target, double targetDistanceSqr,
                                                 double escapeDistance) {
        TriceratopsTrace.log(this.triceratops, "CHARGE_ESCAPE",
                "animTime=" + this.animTime
                        + " target=" + target.getType() + "#" + target.getId()
                        + " targetDistanceSqr=" + targetDistanceSqr
                        + " escapeRange=" + escapeDistance);

        this.triceratops.setTarget(null);
        this.triceratops.setRunning(false);
        this.triceratops.setCharging(false);
        this.triceratops.setChargeWindup(false);
        this.triceratops.setAttackState(0);
        this.triceratops.setZza(0.0F);
        this.triceratops.setDeltaMovement(
                0.0D,
                this.triceratops.getDeltaMovement().y,
                0.0D
        );
        this.triceratops.getNavigation().stop();
        this.triceratops.getMoveControl().setWantedPosition(
                this.triceratops.getX(),
                this.triceratops.getY(),
                this.triceratops.getZ(),
                0.0D
        );
        this.animTime = 0;
        this.chargeStartTick = 0;
        this.chargeMotion = Vec3.ZERO;
        this.chargeTarget = null;
        this.ramImpactSoundPlayed = false;
    }

    private void stopForChargeWindup() {
        this.triceratops.getNavigation().stop();
        this.triceratops.setRunning(false);
        this.triceratops.setDeltaMovement(
                0.0D,
                this.triceratops.getDeltaMovement().y,
                0.0D
        );
        this.triceratops.getMoveControl().setWantedPosition(
                this.triceratops.getX(),
                this.triceratops.getY(),
                this.triceratops.getZ(),
                0.0D
        );
    }

    private void lockChargeDirection(LivingEntity target) {
        Vec3 delta = new Vec3(
                target.getX() - this.triceratops.getX(),
                0.0D,
                target.getZ() - this.triceratops.getZ()
        );

        if (delta.lengthSqr() < 1.0E-6D) {
            float yaw = this.triceratops.getYRot() * Mth.DEG_TO_RAD;
            delta = new Vec3(-Mth.sin(yaw), 0.0D, Mth.cos(yaw));
        }

        this.chargeMotion = delta.normalize();
        this.chargeYaw = this.triceratops.getYRot();
        this.lockChargeHeading();
    }

    private void lockChargeHeading() {
        this.triceratops.setYRot(this.chargeYaw);
        this.triceratops.yBodyRot = this.chargeYaw;
        this.triceratops.yHeadRot = this.chargeYaw;
        this.triceratops.getMoveControl().setWantedPosition(
                this.triceratops.getX() + this.chargeMotion.x * CHARGE_TARGET_DISTANCE,
                this.triceratops.getY(),
                this.triceratops.getZ() + this.chargeMotion.z * CHARGE_TARGET_DISTANCE,
                CHARGE_MOVEMENT_SPEED_MULTIPLIER
        );
        this.triceratops.setZza(1.0F);
        this.triceratops.getLookControl().setLookAt(
                this.triceratops.getX() + this.chargeMotion.x * 8.0D,
                this.triceratops.getEyeY(),
                this.triceratops.getZ() + this.chargeMotion.z * 8.0D,
                360.0F,
                30.0F
        );
    }

    private boolean isFacingTarget(LivingEntity target, float tolerance) {
        float targetYaw = this.getTargetYaw(target);
        float difference = Math.abs(Mth.wrapDegrees(targetYaw - this.triceratops.getYRot()));
        return difference <= tolerance;
    }

    private float getTargetYaw(LivingEntity target) {
        double dx = target.getX() - this.triceratops.getX();
        double dz = target.getZ() - this.triceratops.getZ();
        return (float) (Mth.atan2(dz, dx) * Mth.RAD_TO_DEG - 90.0F);
    }

    private void faceTarget(LivingEntity target, float maxTurn) {
        float currentYaw = this.triceratops.getYRot();
        float targetYaw = this.getTargetYaw(target);
        float difference = Mth.wrapDegrees(targetYaw - currentYaw);
        float nextYaw = currentYaw + Mth.clamp(difference, -maxTurn, maxTurn);

        this.triceratops.setYRot(nextYaw);
        this.triceratops.yBodyRot = nextYaw;
        this.triceratops.yHeadRot = nextYaw;
    }

    private boolean hitbox(Vec3 offset, double width, double height, double length,
                           float damage, float knockback, boolean disableShield, boolean targetOnly) {
        if (!(this.triceratops.level() instanceof ServerLevel level)) return false;
        boolean damagedTarget = false;

        Vec3 sourcePos = this.triceratops.position();
        Vec3 truePos = sourcePos.add(offset);
        double[] xz = {truePos.x, truePos.z};
        AffineTransform.getRotateInstance(
                Math.toRadians(this.triceratops.getYRot()),
                sourcePos.x,
                sourcePos.z
        ).transform(xz, 0, xz, 0, 1);

        BlockPos center = BlockPos.containing(xz[0], truePos.y, xz[1]);
        AABB area = new AABB(center).inflate(width, height, length);
        List<LivingEntity> targets = level.getEntitiesOfClass(LivingEntity.class, area);

        for (LivingEntity target : targets) {
            if (target == this.triceratops || (targetOnly && target != this.triceratops.getTarget())) continue;

            if (disableShield && target instanceof Player player && player.isBlocking()) {
                if (player.getMainHandItem().is(Items.SHIELD) || player.getOffhandItem().is(Items.SHIELD)) {
                    player.getCooldowns().addCooldown(Items.SHIELD, 100);
                    level.broadcastEntityEvent(player, (byte) 30);
                }
            }

            Vec3 knockbackDirection = this.triceratops.position().subtract(target.position()).normalize();
            double horizontalFactor = 1.0D - Math.abs(knockbackDirection.y);
            double knockbackX = horizontalFactor > 1.0E-6D ? knockbackDirection.x / horizontalFactor : 0.0D;
            double knockbackZ = horizontalFactor > 1.0E-6D ? knockbackDirection.z / horizontalFactor : 0.0D;

            if (target.hurt(this.triceratops.damageSources().mobAttack(this.triceratops), damage)) {
                damagedTarget = true;
            }
            target.setLastHurtByMob(this.triceratops);
            target.knockback(knockback, knockbackX, knockbackZ);
        }
        return damagedTarget;
    }
}
