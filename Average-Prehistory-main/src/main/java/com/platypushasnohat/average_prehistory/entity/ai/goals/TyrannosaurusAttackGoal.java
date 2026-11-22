package com.platypushasnohat.average_prehistory.entity.ai.goals;

import com.barlinc.unusual_prehistory.registry.UP2SoundEvents;
import com.platypushasnohat.average_prehistory.entity.Tyrannosaurus;
import com.platypushasnohat.average_prehistory.entity.utils.APPoses;
import com.platypushasnohat.average_prehistory.registry.APSoundEvents;
import com.barlinc.unusual_prehistory.UnusualPrehistory2;
import com.barlinc.unusual_prehistory.entity.ai.goals.AttackGoal;
import com.barlinc.unusual_prehistory.entity.utils.UP2Poses;
import com.barlinc.unusual_prehistory.events.ScreenShakeEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

import java.util.List;

public class TyrannosaurusAttackGoal extends AttackGoal {

    private final Tyrannosaurus tyrannosaurus;

    public TyrannosaurusAttackGoal(Tyrannosaurus tyrannosaurus) {
        super(tyrannosaurus);
        this.tyrannosaurus = tyrannosaurus;
    }

    @Override
    public boolean canUse() {
        return super.canUse() && !this.isKnockedOut() && tyrannosaurus.getPose() != APPoses.MAUL_FAIL.get();
    }

    @Override
    public boolean canContinueToUse() {
        return super.canContinueToUse() && !this.isKnockedOut();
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
            if (this.tyrannosaurus.getAttackState() == 1) {
                this.tickBite();
            }
            else if (this.tyrannosaurus.getAttackState() == 2) {
                this.tickStomp();
            }
            else if (this.tyrannosaurus.getAttackState() == 3) {
                this.tickTackle();
            }
            else if (this.tyrannosaurus.getAttackState() == 4) {
                this.tickRoar();
            }
            else {
                this.tyrannosaurus.getNavigation().moveTo(target, tyrannosaurus.getChaseSpeed());
                if (distanceToTarget <= this.getAttackReachSqr(target) && tyrannosaurus.stompCooldown == 0 && tyrannosaurus.getRandom().nextFloat() < 0.3F && !tyrannosaurus.isInWater()) {
                    tyrannosaurus.setAttackState(2);
                }
                if (distanceToTarget <= this.getBiteReachSqr(target) && tyrannosaurus.biteCooldown == 0) {
                    tyrannosaurus.setAttackState(1);
                }
                if (distanceToTarget <= this.getBiteReachSqr(target) && tyrannosaurus.tackleCooldown == 0 && tyrannosaurus.getRandom().nextFloat() < 0.45F) {
                    tyrannosaurus.setAttackState(3);
                }
                if (tyrannosaurus.roarCooldown == 0 && tyrannosaurus.getHealth() < tyrannosaurus.getMaxHealth() * 0.5F) {
                    tyrannosaurus.setAttackState(4);
                }
            }
        }
    }

    private void tickBite() {
        timer++;
        LivingEntity target = this.tyrannosaurus.getTarget();
        this.tyrannosaurus.getNavigation().stop();
        if (timer == 1) this.tyrannosaurus.setPose(UP2Poses.ATTACKING.get());
        if (timer == 13) this.tyrannosaurus.playSound(APSoundEvents.TYRANNOSAURUS_BITE.get(), 2.0F, tyrannosaurus.getVoicePitch());
        if (timer == 15) {
            if (this.isInAttackRange(target, 1.75D)) {
                this.tyrannosaurus.doHurtTarget(target);
                this.tyrannosaurus.swing(InteractionHand.MAIN_HAND);
            }
        }
        if (timer > 30) {
            timer = 0;
            this.tyrannosaurus.setAttackState(0);
        }
    }

    private void tickTackle() {
        timer++;
        this.tyrannosaurus.getNavigation().stop();
        if (timer == 1) this.tyrannosaurus.setPose(APPoses.TACKLING.get());
        if (timer == 10) this.tyrannosaurus.playSound(APSoundEvents.TYRANNOSAURUS_BITE.get(), 2.0F, tyrannosaurus.getVoicePitch());
        if (timer == 12) {
            this.hurtNearbyEntities();
        }
        if (timer > 60) {
            timer = 0;
            this.tyrannosaurus.setAttackState(0);
        }
    }

    private void tickStomp() {
        timer++;
        this.tyrannosaurus.getNavigation().stop();
        if (timer == 1) this.tyrannosaurus.setPose(APPoses.STOMPING.get());
        if (timer == 30) {
            for (LivingEntity entity : tyrannosaurus.level().getEntitiesOfClass(LivingEntity.class, tyrannosaurus.getBoundingBox().inflate(5D))) {
                boolean unreachable = entity.getY() > tyrannosaurus.getY() && entity.distanceTo(tyrannosaurus) > 5;
                if (entity == tyrannosaurus || entity.isAlliedTo(tyrannosaurus) || unreachable || entity == tyrannosaurus.getOwner()) {
                    continue;
                }
                Vec3 vec3 = tyrannosaurus.position().add(0.0, 2.0F, 0.0);
                Vec3 vec32 = entity.getEyePosition().subtract(vec3);
                Vec3 vec33 = vec32.normalize();
                entity.hurt(tyrannosaurus.damageSources().mobAttack(tyrannosaurus), (float) tyrannosaurus.getAttributeValue(Attributes.ATTACK_DAMAGE));
                double knockbackResistanceY = 0.25 * (1.0 - entity.getAttributeValue(Attributes.KNOCKBACK_RESISTANCE));
                double knockbackResistance = 2.0 * (1.0 - entity.getAttributeValue(Attributes.KNOCKBACK_RESISTANCE));
                entity.push(vec33.x() * knockbackResistance, vec33.y() * knockbackResistanceY, vec33.z() * knockbackResistance);
                if (entity.isDamageSourceBlocked(tyrannosaurus.damageSources().mobAttack(tyrannosaurus)) && entity instanceof Player player) {
                    player.disableShield(true);
                }
            }
            this.tyrannosaurus.playSound(SoundEvents.ANVIL_PLACE, 2.0F, 1.0F / (tyrannosaurus.getRandom().nextFloat() * 0.4F + 0.8F));
            UnusualPrehistory2.PROXY.screenShake(new ScreenShakeEvent(tyrannosaurus.position(), 20, 3.5F, 16, false));
            this.tyrannosaurus.level().broadcastEntityEvent(tyrannosaurus, (byte) 40);
        }
        if (timer > 60) {
            timer = 0;
            this.tyrannosaurus.setAttackState(0);
        }
    }

    private void tickRoar() {
        this.timer++;
        LivingEntity target = this.tyrannosaurus.getTarget();
        this.tyrannosaurus.getNavigation().stop();
        this.tyrannosaurus.lookAt(target, 360F, 30F);
        this.tyrannosaurus.getLookControl().setLookAt(target, 30F, 30F);

        if (timer == 1) tyrannosaurus.setPose(Pose.ROARING);
        if (timer == 25) {
            this.tyrannosaurus.playSound(UP2SoundEvents.CARNOTAURUS_ROAR.get(), 2.5F, 0.9F);
            tyrannosaurus.roar();
        }

        if (this.timer > 80) {
            this.timer = 0;
            this.tyrannosaurus.setAttackState(0);
        }
    }

    private void hurtNearbyEntities() {
        List<LivingEntity> nearbyEntities = tyrannosaurus.level().getNearbyEntities(LivingEntity.class, TargetingConditions.forCombat(), tyrannosaurus, tyrannosaurus.getBoundingBox().inflate(2.7));
        if (!nearbyEntities.isEmpty()) {
            nearbyEntities.stream().filter(entity -> !entity.is(tyrannosaurus) && !entity.isAlliedTo(tyrannosaurus)).limit(5).forEach(entity -> {
                if (tyrannosaurus.getOwner() != null && entity.is(tyrannosaurus.getOwner())) {
                    return;
                }
                if (entity.hurt(entity.damageSources().mobAttack(this.tyrannosaurus), (float) this.tyrannosaurus.getAttributeValue(Attributes.ATTACK_DAMAGE))) {
                    this.tyrannosaurus.playSound(UP2SoundEvents.CARNOTAURUS_HEADBUTT.get(), 1.0F, tyrannosaurus.getVoicePitch());
                }
                this.tyrannosaurus.strongKnockback(entity, 1.7D, 0.7D);
                if (entity.isDamageSourceBlocked(tyrannosaurus.damageSources().mobAttack(tyrannosaurus)) && entity instanceof Player player) {
                    player.disableShield(true);
                }
                this.tyrannosaurus.swing(InteractionHand.MAIN_HAND);
            });
        }
    }

    @Override
    protected double getAttackReachSqr(LivingEntity target) {
        return this.mob.getBbWidth() * 1.5F * this.mob.getBbWidth() * 1.5F + target.getBbWidth();
    }

    protected double getBiteReachSqr(LivingEntity target) {
        return this.mob.getBbWidth() * 1.9F * this.mob.getBbWidth() * 1.9F + target.getBbWidth();
    }
}
