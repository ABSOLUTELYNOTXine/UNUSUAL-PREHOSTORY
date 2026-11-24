package com.barlinc.unusual_prehistory.entity.ai.goals;

import com.barlinc.unusual_prehistory.entity.mob.base.PrehistoricFlyingMob;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

import java.util.EnumSet;

public class FlyingWanderGoal extends Goal {

    protected final PrehistoricFlyingMob mob;
    protected final double speedModifier;
    protected final int flightHeight;
    protected int pathCooldown;
    protected double x;
    protected double y;
    protected double z;

    public FlyingWanderGoal(PrehistoricFlyingMob mob, double speedModifier, int flightHeight) {
        this.setFlags(EnumSet.of(Flag.MOVE));
        this.flightHeight = flightHeight;
        this.speedModifier = speedModifier;
        this.mob = mob;
    }

    @Override
    public boolean canUse() {
        if (this.mob.isEepy() || this.mob.isVehicle() || (this.mob.getTarget() != null && this.mob.getTarget().isAlive())) {
            return false;
        }
        if (this.pathCooldown-- > 0 || this.mob.isPassenger()) {
            return false;
        }
        if (!this.mob.isFlying() && this.mob.getRandom().nextInt(200) != 0 && this.mob.fallDistance < 2.0F) {
            return false;
        }
        if (!this.mob.isFlying() && !this.mob.level().getBlockState(BlockPos.containing(this.mob.getEyePosition()).above()).isAir()) {
            return false;
        }

        Vec3 target = this.findFlightPos();
        this.x = target.x;
        this.y = target.y;
        this.z = target.z;
        return true;
    }

    @Override
    public void start() {
        if (this.mob.onGround()) {
            this.mob.addDeltaMovement(new Vec3(0.0D, 0.3D, 0.0D));
        }
        this.mob.setFlying(true);
        this.pathCooldown = this.mob.getRandom().nextInt(5);
        this.mob.getNavigation().moveTo(this.x, this.y, this.z, this.speedModifier);
    }

    @Override
    public boolean canContinueToUse() {
        return this.mob.isFlying() && !this.mob.getNavigation().isDone();
    }

    protected Vec3 findFlightPos() {
        Vec3 forward = this.mob.getViewVector(1.0F).normalize();
        Vec3 motion = this.mob.getDeltaMovement();
        Vec3 direction = motion.lengthSqr() > 0.02D ? motion.normalize() : forward;
        double forwardDistance = 6.0D + this.mob.getRandom().nextDouble() * 8.0D;
        double sideways = (this.mob.getRandom().nextDouble() - 0.5D) * 16.0D;
        Vec3 right = new Vec3(-direction.z, 0.0D, direction.x);
        Vec3 target = this.mob.position().add(direction.scale(forwardDistance)).add(right.scale(sideways));
        target = this.adjustFlightHeight(target);
        return this.clipFlightTarget(target);
    }

    @SuppressWarnings("deprecation")
    protected Vec3 adjustFlightHeight(Vec3 target) {
        BlockPos pos = BlockPos.containing(target);
        int desiredAboveGround = this.flightHeight + this.mob.getRandom().nextInt(3);
        BlockPos ground = pos.below();
        while (ground.getY() > this.mob.level().getMinBuildHeight()
                && !this.mob.level().getBlockState(ground).isSolid()
                && this.mob.level().getFluidState(ground).isEmpty()) {
            ground = ground.below();
        }
        double desiredY = ground.getY() + desiredAboveGround;
        double adjustedY = Mth.clamp(desiredY, this.mob.getY() - 3.0D, this.mob.getY() + 3.0D);
        return new Vec3(target.x, adjustedY, target.z);
    }

    protected Vec3 clipFlightTarget(Vec3 target) {
        Vec3 start = this.mob.position().add(0.0D, this.mob.getBbHeight() * 0.5D, 0.0D);
        BlockHitResult hit = this.mob.level().clip(new ClipContext(start, target, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this.mob));
        if (hit.getType() == HitResult.Type.MISS) {
            return target;
        }
        Vec3 normal = Vec3.atLowerCornerOf(hit.getDirection().getNormal());
        return hit.getLocation().add(normal.scale(0.75D));
    }
}
