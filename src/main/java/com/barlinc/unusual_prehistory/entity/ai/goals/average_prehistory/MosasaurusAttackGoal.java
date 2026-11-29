package com.barlinc.unusual_prehistory.entity.ai.goals.average_prehistory;

import com.barlinc.unusual_prehistory.entity.ai.goals.AttackGoal;
import com.barlinc.unusual_prehistory.entity.utils.UP2Poses;
import com.barlinc.unusual_prehistory.entity.utils.UP3Poses;
import com.barlinc.unusual_prehistory.registry.UP2SoundEvents;
import com.barlinc.unusual_prehistory.entity.mob.average_prehistory.Mosasaurus;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.LivingEntity;

import java.util.Objects;

public class MosasaurusAttackGoal extends AttackGoal {

    private final Mosasaurus mosasaurus;

    public MosasaurusAttackGoal(Mosasaurus mosasaurus) {
        super(mosasaurus);
        this.mosasaurus = mosasaurus;
    }

    @Override
    public void tick() {
        LivingEntity target = this.mosasaurus.getTarget();
        if (target != null) {
            double distanceToTarget = this.mosasaurus.getPerceivedTargetDistanceSquareForMeleeAttack(target);
            int attackState = this.mosasaurus.getAttackState();

            this.mosasaurus.getLookControl().setLookAt(target, 30F, 30F);

            if (attackState == 1) this.tickBite();
            else if (attackState == 2) this.tickGrab();
            else if (distanceToTarget <= this.mob.getBbWidth() * 2.5F * this.mob.getBbWidth() * 2.5F + target.getBbWidth()) {
                if (this.canGrab()) this.mosasaurus.setAttackState(2);
                else if (mosasaurus.biteCooldown == 0 && !this.canGrab()) this.mosasaurus.setAttackState(1);
            }
        }
    }

    private boolean canGrab() {
        return mosasaurus.grabCooldown == 0 && mosasaurus.canGrabTarget(mosasaurus.getTarget());
    }

    protected void tickBite() {
        this.timer++;
        LivingEntity target = mosasaurus.getTarget();
        if (timer == 1) {
            mosasaurus.setPose(UP2Poses.ATTACKING.get());
            mosasaurus.playSound(UP2SoundEvents.MOSASAURUS_ATTACK.get(), 2.0F,
                    1.0F * mosasaurus.getRandom().nextFloat() * 0.2F);
        }
        if (timer == 9) {
            if (mosasaurus.distanceTo(Objects.requireNonNull(target)) < getAttackReachSqr(target)) {
                this.mosasaurus.doHurtTarget(target);
                this.mosasaurus.strongKnockback(target, 3.0D, 0.1D);
                this.mosasaurus.swing(InteractionHand.MAIN_HAND);
            }
        }
        if (timer > 20) {
            this.timer = 0;
            this.mosasaurus.setAttackState(0);
            this.mosasaurus.biteCooldown = 7;
        }
    }

    protected void tickGrab() {
        this.timer++;
        LivingEntity target = mosasaurus.getTarget();
        if (timer == 1) {
            mosasaurus.setPose(UP2Poses.GRAB_START.get());
            mosasaurus.playSound(UP2SoundEvents.MOSASAURUS_ATTACK.get(), 2.0F,
                    1.0F * mosasaurus.getRandom().nextFloat() * 0.2F);
        }
        if (timer == 9) {
            if (mosasaurus.distanceTo(target) < 5.5F) {
                mosasaurus.setHeldMobId(target.getId());
            }
        }
        if (timer > 80 || (timer > 10 && mosasaurus.getHeldMobId() == -1)) {
            this.timer = 0;
            this.mosasaurus.setAttackState(0);
            this.mosasaurus.grabCooldown = 300 + mosasaurus.getRandom().nextInt(300);
            this.mosasaurus.setPose(UP3Poses.GRAB_END.get());
            if (mosasaurus.getHeldMobId() != -1) {
                this.mosasaurus.setHeldMobId(-1);
            }
        }
    }

    @Override
    protected double getAttackReachSqr(LivingEntity target) {
        return this.mob.getBbWidth() * 1.5F * this.mob.getBbWidth() * 1.5F + target.getBbWidth();
    }
}