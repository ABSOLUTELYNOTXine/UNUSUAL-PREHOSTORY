package com.barlinc.unusual_prehistory.entity.mob.mesozoic;

import com.barlinc.unusual_prehistory.entity.ai.goals.AnurognathusPanicGoal;
import com.barlinc.unusual_prehistory.entity.ai.goals.AnurognathusRetaliationGoal;
import com.barlinc.unusual_prehistory.entity.ai.goals.EepyGoal;
import com.barlinc.unusual_prehistory.entity.ai.goals.FlyingGroundWanderGoal;
import com.barlinc.unusual_prehistory.entity.ai.goals.FlyingWanderGoal;
import com.barlinc.unusual_prehistory.entity.ai.goals.LandFromFlightGoal;
import com.barlinc.unusual_prehistory.entity.mob.base.PrehistoricFlyingMob;
import com.barlinc.unusual_prehistory.registry.UP2Entities;
import com.barlinc.unusual_prehistory.registry.UP2SoundEvents;
import com.barlinc.unusual_prehistory.registry.tags.UP2ItemTags;
import com.barlinc.unusual_prehistory.UnusualPrehistory2;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.nbt.Tag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.entity.BeehiveBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;

public class Anurognathus extends PrehistoricFlyingMob {

    private static final EntityDataAccessor<Integer> YAWN_TICKS = SynchedEntityData.defineId(Anurognathus.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> DEFENSIVE_BITE_TICKS = SynchedEntityData.defineId(Anurognathus.class, EntityDataSerializers.INT);
    private static final int MIN_YAWN_INTERVAL = 2000;
    private static final int MAX_YAWN_INTERVAL = 4000;
    private static final int MIN_NIGHT_YAWN_INTERVAL = 6000;
    private static final int MAX_NIGHT_YAWN_INTERVAL = 12000;
    private static final int YAWN_DURATION = 40;
    private static final int DEFENSIVE_BITE_DURATION = 12;
    private static final int DEFENSIVE_BITE_COOLDOWN = 60;

    private int nextYawnTicks;
    private int nextNightYawnTicks;
    private int defensiveBiteCooldown;
    private int stayOutOfHiveCountdown;
    private int remainingCooldownBeforeLocatingNewHive;
    @Nullable
    private BlockPos hivePos;
    @Nullable
    private LivingEntity pendingRetaliationTarget;
    private boolean retaliationSequenceActive;
    private boolean retaliationFleePending;

    public final com.barlinc.unusual_prehistory.utils.SmoothAnimationState yawnAnimationState = new com.barlinc.unusual_prehistory.utils.SmoothAnimationState(0.35F);
    public final com.barlinc.unusual_prehistory.utils.SmoothAnimationState defensiveBiteAnimationState = new com.barlinc.unusual_prehistory.utils.SmoothAnimationState(0.5F);

    public Anurognathus(EntityType<? extends PrehistoricFlyingMob> entityType, Level level) {
        super(entityType, level);
        this.setPathfindingMalus(BlockPathTypes.LEAVES, 0.0F);
        this.setMaxUpStep(1.15F);
        this.switchNavigator(true);
        this.nextYawnTicks = MIN_YAWN_INTERVAL + this.random.nextInt(MAX_YAWN_INTERVAL - MIN_YAWN_INTERVAL + 1);
        this.nextNightYawnTicks = MIN_NIGHT_YAWN_INTERVAL + this.random.nextInt(MAX_NIGHT_YAWN_INTERVAL - MIN_NIGHT_YAWN_INTERVAL + 1);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 10.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.225D)
                .add(Attributes.FLYING_SPEED, 0.65D)
                .add(Attributes.ATTACK_DAMAGE, 4.0D);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new AnurognathusRetaliationGoal(this));
        this.goalSelector.addGoal(2, new AnurognathusPanicGoal(this, 1.8D));
        this.goalSelector.addGoal(3, new TemptGoal(this, 1.2D, net.minecraft.world.item.crafting.Ingredient.of(UP2ItemTags.DIET_INSECTIVORE), true));
        this.goalSelector.addGoal(4, new FlyingGroundWanderGoal(this, 1.0D));
        this.goalSelector.addGoal(5, new LandFromFlightGoal(this, 200));
        this.goalSelector.addGoal(6, new FlyingWanderGoal(this, 1.0D, 7));
        this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 10.0F));
        this.goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        this.goalSelector.addGoal(8, new EepyGoal(this));
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (this.level().isClientSide) {
            return;
        }

        if (this.isInWaterOrBubble() && !this.isFlying()) {
            this.setFlying(true);
        }

        int yawnTicks = this.entityData.get(YAWN_TICKS);
        if (yawnTicks > 0) {
            if (this.canYawnNow() || this.canNightYawnNow()) {
                this.entityData.set(YAWN_TICKS, yawnTicks - 1);
            } else {
                this.entityData.set(YAWN_TICKS, 0);
            }
        } else if (this.canYawnNow() && --this.nextYawnTicks <= 0) {
            this.entityData.set(YAWN_TICKS, YAWN_DURATION);
            this.nextYawnTicks = MIN_YAWN_INTERVAL + this.random.nextInt(MAX_YAWN_INTERVAL - MIN_YAWN_INTERVAL + 1);
        } else if (this.canNightYawnNow() && --this.nextNightYawnTicks <= 0) {
            this.entityData.set(YAWN_TICKS, YAWN_DURATION);
            this.nextNightYawnTicks = MIN_NIGHT_YAWN_INTERVAL + this.random.nextInt(MAX_NIGHT_YAWN_INTERVAL - MIN_NIGHT_YAWN_INTERVAL + 1);
        }

        int biteTicks = this.entityData.get(DEFENSIVE_BITE_TICKS);
        if (biteTicks > 0) {
            this.entityData.set(DEFENSIVE_BITE_TICKS, biteTicks - 1);
        }
        if (this.defensiveBiteCooldown > 0) {
            this.defensiveBiteCooldown--;
        }
        if (this.stayOutOfHiveCountdown > 0) {
            this.stayOutOfHiveCountdown--;
        }
        if (this.remainingCooldownBeforeLocatingNewHive > 0) {
            this.remainingCooldownBeforeLocatingNewHive--;
        }
        if (this.tickCount % 20 == 0 && !this.isHiveValid()) {
            this.hivePos = null;
        }
    }

    private boolean canYawnNow() {
        return this.level().isDay()
                && this.onGround()
                && !this.isFlying()
                && !this.isEepy()
                && !this.isRunning()
                && !this.isSitting()
                && !this.isVehicle()
                && !this.isLeashed()
                && !this.isInWaterOrBubble()
                && !this.isInLava()
                && this.getTarget() == null;
    }

    private boolean canNightYawnNow() {
        Vec3 movement = this.getDeltaMovement();
        return this.level().isNight()
                && this.onGround()
                && !this.isFlying()
                && !this.isEepy()
                && !this.isRunning()
                && !this.isSitting()
                && !this.isVehicle()
                && !this.isPassenger()
                && !this.isLeashed()
                && !this.isInWaterOrBubble()
                && !this.isInLava()
                && this.getTarget() == null
                && this.getNavigation().isDone()
                && movement.horizontalDistanceSqr() <= 0.0025D
                && Math.abs(movement.y) <= 0.02D
                && !this.isDefensiveBiting()
                && !this.retaliationSequenceActive
                && this.pendingRetaliationTarget == null
                && !this.retaliationFleePending;
    }

    public boolean isYawning() {
        return this.entityData.get(YAWN_TICKS) > 0;
    }

    public boolean isDefensiveBiting() {
        return this.entityData.get(DEFENSIVE_BITE_TICKS) > 0;
    }

    @Nullable
    public LivingEntity getPendingRetaliationTarget() {
        return this.pendingRetaliationTarget;
    }

    @Nullable
    public LivingEntity consumePendingRetaliationTarget() {
        LivingEntity attacker = this.pendingRetaliationTarget;
        this.pendingRetaliationTarget = null;
        return attacker;
    }

    public void clearPendingRetaliationTarget() {
        this.pendingRetaliationTarget = null;
    }

    public boolean isRetaliationSequenceActive() {
        return this.retaliationSequenceActive;
    }

    public void setRetaliationSequenceActive(boolean active) {
        this.retaliationSequenceActive = active;
    }

    public boolean isRetaliationFleePending() {
        return this.retaliationFleePending;
    }

    public void requestRetaliationFlee() {
        this.retaliationFleePending = true;
    }

    public void clearRetaliationFleePending() {
        this.retaliationFleePending = false;
    }

    public boolean performDefensiveBite(LivingEntity attacker) {
        if (this.defensiveBiteCooldown > 0
                || !attacker.isAlive()
                || attacker.level() != this.level()
                || attacker == this
                || attacker.getType() == this.getType()
                || this.isAlliedTo(attacker)
                || this.distanceToSqr(attacker) > 6.25D) {
            return false;
        }

        this.entityData.set(DEFENSIVE_BITE_TICKS, DEFENSIVE_BITE_DURATION);
        this.defensiveBiteCooldown = DEFENSIVE_BITE_COOLDOWN;
        this.level().playSound(null, this.blockPosition(), UP2SoundEvents.ANUROGNATHUS_HISS.get(), SoundSource.NEUTRAL, 0.75F, 0.9F + this.random.nextFloat() * 0.2F);
        attacker.hurt(this.damageSources().mobAttack(this), 1.0F);
        return true;
    }

    @Override
    public boolean hurt(@NotNull DamageSource source, float amount) {
        boolean damaged = super.hurt(source, amount);
        if (!damaged || this.level().isClientSide) {
            return damaged;
        }

        this.entityData.set(YAWN_TICKS, 0);
        this.nextYawnTicks = MIN_YAWN_INTERVAL + this.random.nextInt(MAX_YAWN_INTERVAL - MIN_YAWN_INTERVAL + 1);
        this.nextNightYawnTicks = MIN_NIGHT_YAWN_INTERVAL + this.random.nextInt(MAX_NIGHT_YAWN_INTERVAL - MIN_NIGHT_YAWN_INTERVAL + 1);
        Entity sourceEntity = source.getEntity();
        if (this.defensiveBiteCooldown <= 0
                && !this.retaliationSequenceActive
                && this.pendingRetaliationTarget == null
                && sourceEntity instanceof LivingEntity attacker
                && attacker.isAlive()
                && attacker != this
                && attacker.getType() != this.getType()
                && !this.isAlliedTo(attacker)) {
            this.pendingRetaliationTarget = attacker;
        }
        return damaged;
    }

    @Override
    public Vec3 getEepyParticleVec() {
        return new Vec3(0.0D, this.getBbHeight() * 0.5F, this.getBbWidth() * 0.4F).yRot(-this.yBodyRot * ((float) Math.PI / 180.0F));
    }

    private boolean wantsToEnterHive() {
        if (this.stayOutOfHiveCountdown <= 0 && this.getTarget() == null) {
            boolean daytimeOrRaining = this.level().isRaining() || this.level().isDay();
            return daytimeOrRaining && !this.isHiveNearFire();
        }
        return false;
    }

    private boolean isHiveNearFire() {
        if (this.hivePos == null) {
            return false;
        }
        BlockEntity blockEntity = this.level().getBlockEntity(this.hivePos);
        return blockEntity instanceof BeehiveBlockEntity beehive && beehive.isFireNearby();
    }

    private boolean isHiveValid() {
        if (!this.hasHive() || this.isTooFarAway(this.hivePos)) {
            return false;
        }
        return this.level().getBlockEntity(this.hivePos) instanceof BeehiveBlockEntity;
    }

    private boolean isTooFarAway(BlockPos pos) {
        return !pos.closerThan(this.blockPosition(), 32.0D);
    }

    public void setStayOutOfHiveCountdown(int stayOutOfHiveCountdown) {
        this.stayOutOfHiveCountdown = stayOutOfHiveCountdown;
    }

    private boolean doesHiveHaveSpace(BlockPos pos) {
        BlockEntity blockEntity = this.level().getBlockEntity(pos);
        return blockEntity instanceof BeehiveBlockEntity beehive && !beehive.isFull();
    }

    public boolean hasHive() {
        return this.hivePos != null;
    }

    @Nullable
    public BlockPos getHivePos() {
        return this.hivePos;
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        if (this.hasHive()) {
            tag.put("hive_pos", NbtUtils.writeBlockPos(this.hivePos));
        }
        tag.putInt("CannotEnterHiveTicks", this.stayOutOfHiveCountdown);
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.hivePos = tag.contains("hive_pos", Tag.TAG_COMPOUND) ? NbtUtils.readBlockPos(tag.getCompound("hive_pos")) : null;
        this.stayOutOfHiveCountdown = tag.getInt("CannotEnterHiveTicks");
    }

    @Override
    protected float getStandingEyeHeight(@NotNull Pose pose, @NotNull EntityDimensions dimensions) {
        return 0.475F;
    }

    @Override
    public float getWalkTargetValue(@NotNull BlockPos pos, @NotNull LevelReader level) {
        if (this.isFlying()) {
            return level.getBlockState(pos).isAir() ? 10.0F : 0.0F;
        }
        return super.getWalkTargetValue(pos, level);
    }

    @Override
    public void travel(@NotNull Vec3 travelVec) {
        if (this.refuseToMove() && this.onGround()) {
            if (this.getNavigation().getPath() != null) {
                this.getNavigation().stop();
            }
            travelVec = travelVec.multiply(0.0D, 1.0D, 0.0D);
        }
        super.travel(travelVec);
    }

    @Override
    public boolean isEepyTime() {
        return !this.isFlying() && this.onGround() && this.level().isDay();
    }

    @Override
    @SuppressWarnings("deprecation")
    public boolean canBeAffected(@NotNull MobEffectInstance effectInstance) {
        return effectInstance.getEffect() != MobEffects.POISON && super.canBeAffected(effectInstance);
    }

    @Override
    public boolean isFood(@NotNull ItemStack stack) {
        return stack.is(UP2ItemTags.DIET_INSECTIVORE);
    }

    @Override
    public void setupAnimationStates() {
        this.idleAnimationState.animateWhen(!this.isFlying() && !this.isEepy() && !this.isYawning() && !this.isDefensiveBiting(), this.tickCount);
        this.flyAnimationState.animateWhen(this.isFlying() && !this.isRunning(), this.tickCount);
        this.flyFastAnimationState.animateWhen(this.isFlying() && this.isRunning(), this.tickCount);
        this.eepyAnimationState.animateWhen(this.isEepy(), this.tickCount);
        this.yawnAnimationState.animateWhen(this.isYawning(), this.tickCount);
        this.defensiveBiteAnimationState.animateWhen(this.isDefensiveBiting(), this.tickCount);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(YAWN_TICKS, 0);
        this.entityData.define(DEFENSIVE_BITE_TICKS, 0);
    }

    @Override
    public ResourceLocation fallbackVariantTexture() {
        return UnusualPrehistory2.modPrefix("textures/entity/mob/anurognathus/grass.png");
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return UP2SoundEvents.ANUROGNATHUS_IDLE.get();
    }

    @Override
    protected SoundEvent getHurtSound(@NotNull DamageSource source) {
        return UP2SoundEvents.ANUROGNATHUS_HURT.get();
    }

    @Override
    protected SoundEvent getDeathSound() {
        return UP2SoundEvents.ANUROGNATHUS_DEATH.get();
    }

    @Override
    @Nullable
    public AgeableMob getBreedOffspring(@NotNull ServerLevel level, @NotNull AgeableMob otherParent) {
        Anurognathus child = UP2Entities.ANUROGNATHUS.get().create(level);
        if (child != null) {
            child.setVariantRawId(this.inheritVariantFrom(otherParent, this.random));
        }
        return child;
    }
}
