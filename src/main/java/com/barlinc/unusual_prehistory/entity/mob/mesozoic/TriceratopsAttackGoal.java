package com.barlinc.unusual_prehistory.entity.mob.mesozoic;

import com.barlinc.unusual_prehistory.registry.UP2SoundEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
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
    private final Triceratops triceratops;
    private int animTime;
    private int chargeCooldown;
    private Vec3 chargeMotion = Vec3.ZERO;
    private final Vec3 chargeOffset = new Vec3(0.0D, 1.4D, 3.5D);
    private final Vec3 strikeOffset = new Vec3(0.0D, 1.4D, 3.3D);

    public TriceratopsAttackGoal(Triceratops mob) {
        this.triceratops = mob;
        this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        return this.triceratops.getTarget() != null && this.triceratops.getTarget().isAlive();
    }

    @Override
    public void start() {
        this.triceratops.setRunning(!this.triceratops.isVehicle());
        this.triceratops.setCharging(false);
        this.triceratops.setAttackState(0);
        this.animTime = 0;
        this.chargeCooldown = 0;
    }

    @Override
    public void stop() {
        this.triceratops.setRunning(false);
        this.triceratops.setCharging(false);
        this.triceratops.setAttackState(0);
    }

    @Override
    public void tick() {
        LivingEntity target = this.triceratops.getTarget();
        if (target == null || !target.isAlive()) return;
        this.triceratops.lookAt(target, 30.0F, 30.0F);
        double distance = this.triceratops.distanceToSqr(target.getX(), target.getY(), target.getZ());
        switch (this.triceratops.getAttackState()) {
            case 21, 22 -> {
                this.tickStrikeAttack();
                this.triceratops.getNavigation().moveTo(target, 1.0D);
            }
            case 23 -> this.tickChargeAttack(target);
            default -> {
                this.chargeCooldown = Math.max(this.chargeCooldown - 1, 0);
                this.triceratops.getLookControl().setLookAt(target, 30.0F, 30.0F);
                this.triceratops.getNavigation().moveTo(target, 1.0D);
                if (distance <= 36.0D) {
                    this.triceratops.setAttackState(this.triceratops.getRandom().nextInt(100) < 50 ? 21 : 22);
                    this.animTime = 0;
                } else if (this.chargeCooldown <= 0 && !this.triceratops.isInWater()) {
                    this.triceratops.setCharging(false);
                    this.triceratops.setAttackState(23);
                    this.animTime = 0;
                }
            }
        }
    }

    private void tickStrikeAttack() {
        this.animTime++;
        if (this.animTime == 10) {
            hitbox(this.strikeOffset, 0.6D, 0.75D, 0.6D,
                    (float) this.triceratops.getAttributeValue(Attributes.ATTACK_DAMAGE), 1.5F, false, true);
            this.triceratops.playSound(UP2SoundEvents.VELOCIRAPTOR_KICK.get(), 0.75F, this.triceratops.getVoicePitch());
        }
        if (this.animTime >= 11) {
            this.animTime = 0;
            this.triceratops.setAttackState(0);
        }
    }

    private void tickChargeAttack(Entity target) {
        this.animTime++;
        this.triceratops.getNavigation().stop();
        this.triceratops.setCharging(this.animTime >= 46);
        this.triceratops.lookAt(target, 360.0F, 30.0F);
        this.triceratops.yBodyRot = this.triceratops.getYRot();

        if (this.animTime == 5 || this.animTime == 45) {
            this.triceratops.playSound(UP2SoundEvents.TRICERATOPS_WARN.get(), 1.75F, this.triceratops.getVoicePitch());
        }
        if (this.animTime == 18 || this.animTime == 58) {
            this.triceratops.playSound(UP2SoundEvents.MAJUNGASAURUS_STEP.get(), 1.25F, 0.8F);
        }
        if (this.animTime == 46) {
            Vec3 delta = target.position().subtract(this.triceratops.position());
            this.chargeMotion = new Vec3(delta.x, this.triceratops.getDeltaMovement().y, delta.z).normalize();
        }
        if (this.animTime >= 48 && this.animTime < 64) {
            this.triceratops.setDeltaMovement(this.chargeMotion.x * 0.88D, this.triceratops.getDeltaMovement().y, this.chargeMotion.z * 0.88D);
            hitbox(this.chargeOffset, 0.6D, 0.75D, 0.6D,
                    (float) this.triceratops.getAttributeValue(Attributes.ATTACK_DAMAGE) * 1.25F, 2.5F, true, false);
        }
        if (this.animTime >= 64) {
            this.animTime = 0;
            this.triceratops.setCharging(false);
            this.triceratops.setAttackState(0);
            this.chargeCooldown = this.triceratops.getRandom().nextInt(100) + 50;
        }
    }

    private void hitbox(Vec3 offset, double width, double height, double length, float damage, float knockback, boolean disableShield, boolean targetOnly) {
        if (!(this.triceratops.level() instanceof ServerLevel level)) return;
        Vec3 sourcePos = this.triceratops.position();
        Vec3 truePos = sourcePos.add(offset);
        double[] xz = {truePos.x, truePos.z};
        AffineTransform.getRotateInstance(Math.toRadians(this.triceratops.getYRot()), sourcePos.x, sourcePos.z).transform(xz, 0, xz, 0, 1);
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

            target.hurt(this.triceratops.damageSources().mobAttack(this.triceratops), damage);
            target.setLastHurtByMob(this.triceratops);
            target.knockback(knockback, knockbackX, knockbackZ);
        }
    }
}
