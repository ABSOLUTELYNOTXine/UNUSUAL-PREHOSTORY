package com.platypushasnohat.average_prehistory.entity.ai.goals;

import com.barlinc.unusual_prehistory.entity.ai.goals.AttackGoal;
import com.barlinc.unusual_prehistory.registry.UP2SoundEvents;
import com.platypushasnohat.average_prehistory.entity.Tyrannosaurus;
import com.platypushasnohat.average_prehistory.entity.utils.APPoses;
import com.platypushasnohat.average_prehistory.registry.APSoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.phys.Vec3;

public class TyrannosaurusMaulGoal extends AttackGoal {

    private final Tyrannosaurus tyrannosaurus;
    private Vec3 chargeDirection;
    private int collisionTicks;

    public TyrannosaurusMaulGoal(Tyrannosaurus tyrannosaurus) {
        super(tyrannosaurus);
        this.tyrannosaurus = tyrannosaurus;
        this.chargeDirection = Vec3.ZERO;
    }

    @Override
    public void start() {
        super.start();
        this.tyrannosaurus.setMaulCharging(false);
        if (tyrannosaurus.getHeldMobId() != -1) {
            this.tyrannosaurus.setHeldMobId(-1);
        }
        this.tyrannosaurus.setPose(Pose.STANDING);
    }

    @Override
    public void stop() {
        super.stop();
        this.tyrannosaurus.setMaulCharging(false);
        if (tyrannosaurus.getHeldMobId() != -1) {
            this.tyrannosaurus.setHeldMobId(-1);
        }
        this.tyrannosaurus.setMaulCooldown(300);
    }

    @Override
    public boolean canUse() {
        return super.canUse() && tyrannosaurus.canPickUpTarget(tyrannosaurus.getTarget()) && !this.isKnockedOut() && tyrannosaurus.getMaulCooldown() == 0 && tyrannosaurus.getPose() == Pose.STANDING && tyrannosaurus.isWithinYRange(tyrannosaurus.getTarget()) && !tyrannosaurus.isInWater();
    }

    @Override
    public boolean canContinueToUse() {
        return super.canContinueToUse() && !this.isKnockedOut() && tyrannosaurus.getMaulCooldown() == 0;
    }

    private boolean isKnockedOut() {
        return tyrannosaurus.isKnockedOut() || tyrannosaurus.getPose() == APPoses.KNOCKOUT.get() || tyrannosaurus.getPose() == APPoses.REVIVE.get();
    }

    @Override
    public void tick() {
        LivingEntity target = this.tyrannosaurus.getTarget();
        if (target != null) {
            double distanceToTarget = this.tyrannosaurus.getPerceivedTargetDistanceSquareForMeleeAttack(target);
            this.tyrannosaurus.getLookControl().setLookAt(target, 30F, 30F);

            if (tyrannosaurus.isMaulCharging()) {
                this.tickMaulCharge();
            }
            else if (tyrannosaurus.getAttackState() == 3) {
                this.tickMaul();
            }
            else {
                this.tyrannosaurus.getNavigation().moveTo(target, tyrannosaurus.getChaseSpeed());
                if (distanceToTarget < 256 && tyrannosaurus.getAttackState() == 0) {
                    this.tyrannosaurus.setMaulCharging(true);
                }
            }
        }
    }

    private void tickMaulCharge() {
        this.timer++;
        this.tyrannosaurus.getNavigation().stop();
        LivingEntity target = this.tyrannosaurus.getTarget();

        if (tyrannosaurus.horizontalCollision) {
            this.collisionTicks++;
        } else if (this.collisionTicks > 0) {
            this.collisionTicks--;
        }

        if (this.timer == 1) this.tyrannosaurus.setPose(APPoses.MAUL_START.get());

        if (this.timer == 18) this.tyrannosaurus.playSound(UP2SoundEvents.CARNOTAURUS_CHARGE.get(), 1.0F, tyrannosaurus.getVoicePitch());

        if (timer < 20) {
            this.tyrannosaurus.lookAt(target, 360F, 30F);
            this.tyrannosaurus.getLookControl().setLookAt(target, 30F, 30F);
        }

        if (this.timer > 20 && this.timer < 70) {
            this.chargeDirection = new Vec3(target.getX() - tyrannosaurus.getX(), target.getY() - tyrannosaurus.getY(), target.getZ() - tyrannosaurus.getZ()).normalize();
            float YRot = Mth.approachDegrees(tyrannosaurus.getYRot(), (float) (Mth.atan2(chargeDirection.z, chargeDirection.x) * (180F / Math.PI)) - 90.0F, 0.75F);
            float speed = 0.4F;
            this.tyrannosaurus.setYRot(YRot);
            this.tyrannosaurus.setYBodyRot(YRot);
            this.tyrannosaurus.setDeltaMovement(-Mth.sin(YRot * ((float) Math.PI / 180F)) * speed, tyrannosaurus.getDeltaMovement().y, Mth.cos(YRot * ((float) Math.PI / 180F)) * speed);

            if (tyrannosaurus.distanceTo(target) < tyrannosaurus.getBbWidth() + target.getBbWidth() + 1.3D) {
                this.timer = 0;
                this.tyrannosaurus.setAttackState(3);
                this.tyrannosaurus.setMaulCharging(false);
            }
        }

        if (this.timer > 70) {
            this.timer = 0;
            this.tyrannosaurus.setPose(APPoses.MAUL_FAIL.get());
            this.tyrannosaurus.setAttackState(0);
            this.tyrannosaurus.setMaulCharging(false);
            this.tyrannosaurus.setMaulCooldown(300);
        }

        if (this.collisionTicks > 15) {
            this.timer = 0;
            this.tyrannosaurus.setMaulCharging(false);
            this.tyrannosaurus.setPose(APPoses.MAUL_FAIL.get());
            this.tyrannosaurus.setMaulCooldown(300);
        }
    }

    private void tickMaul() {
        timer++;
        LivingEntity target = this.tyrannosaurus.getTarget();
        this.tyrannosaurus.getNavigation().stop();
        if (timer == 1) this.tyrannosaurus.setPose(APPoses.MAULING.get());
        if (timer == 8) this.tyrannosaurus.playSound(APSoundEvents.TYRANNOSAURUS_BITE.get(), 2.0F, tyrannosaurus.getVoicePitch());
        if (timer == 10) {
            if (this.isInAttackRange(target, 2.5D)) {
                this.tyrannosaurus.setHeldMobId(target.getId());
                if (!target.getPassengers().isEmpty()) {
                    for (Entity passenger : target.getPassengers()) {
                        passenger.stopRiding();
                    }
                }
                if (target.isPassenger()) target.stopRiding();
                if (target instanceof Mob mobTarget && mobTarget.isLeashed()) mobTarget.dropLeash(true, true);
                target.hurt(tyrannosaurus.damageSources().mobAttack(tyrannosaurus), (float) tyrannosaurus.getAttributeValue(Attributes.ATTACK_DAMAGE) * 0.4F);
                this.tyrannosaurus.swing(InteractionHand.MAIN_HAND);
            }
        }
        if (timer == 52) {
            if (tyrannosaurus.getHeldMobId() != -1) {
                this.tyrannosaurus.setHeldMobId(-1);
            }
        }
        if (timer > 60) {
            timer = 0;
            this.tyrannosaurus.setAttackState(0);
            this.tyrannosaurus.setMaulCooldown(300);
        }
    }

    @Override
    protected double getAttackReachSqr(LivingEntity target) {
        return this.mob.getBbWidth() * 2.1F * this.mob.getBbWidth() * 2.1F + target.getBbWidth();
    }
}
