package com.barlinc.unusual_prehistory.entity.mob.paleozoic;

import com.barlinc.unusual_prehistory.entity.ai.control.PrehistoricLookControl;
import com.barlinc.unusual_prehistory.entity.ai.control.PrehistoricMoveControl;
import com.barlinc.unusual_prehistory.entity.ai.control.PrehistoricSwimmingLookControl;
import com.barlinc.unusual_prehistory.entity.ai.control.PrehistoricSwimmingMoveControl;
import com.barlinc.unusual_prehistory.entity.ai.goals.AmphibiousEnterWaterGoal;
import com.barlinc.unusual_prehistory.entity.ai.goals.AmphibiousLeaveWaterGoal;
import com.barlinc.unusual_prehistory.entity.ai.goals.AmphibiousWanderGoal;
import com.barlinc.unusual_prehistory.entity.ai.goals.PrehistoricAvoidEntityGoal;
import com.barlinc.unusual_prehistory.entity.ai.goals.PrehistoricPanicGoal;
import com.barlinc.unusual_prehistory.entity.ai.goals.PrehistoricSwimGoal;
import com.barlinc.unusual_prehistory.entity.ai.goals.RandomSitGoal;
import com.barlinc.unusual_prehistory.entity.ai.navigation.SmoothAmphibiousNavigation;
import com.barlinc.unusual_prehistory.entity.mob.base.PrehistoricAmphibiousMob;
import com.barlinc.unusual_prehistory.registry.UP2Entities;
import com.barlinc.unusual_prehistory.registry.UP2Items;
import com.barlinc.unusual_prehistory.registry.UP2SoundEvents;
import com.barlinc.unusual_prehistory.registry.tags.UP2EntityTags;
import com.barlinc.unusual_prehistory.registry.tags.UP2ItemTags;
import com.barlinc.unusual_prehistory.utils.SmoothAnimationState;
import net.minecraft.core.BlockPos;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.server.players.OldUsersConverter;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.ForgeMod;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;
import java.util.UUID;

public class Hynerpeton extends PrehistoricAmphibiousMob {

    public final SmoothAnimationState swimIdleAnimationState = new SmoothAnimationState();
    public final SmoothAnimationState bask1AnimationState = new SmoothAnimationState();
    public final SmoothAnimationState bask2AnimationState = new SmoothAnimationState();

    private static final EntityDataAccessor<Boolean> BASK_ALT = SynchedEntityData.defineId(Hynerpeton.class, EntityDataSerializers.BOOLEAN);

    public Hynerpeton(EntityType<? extends PrehistoricAmphibiousMob> entityType, Level level) {
        super(entityType, level);
        this.setPathfindingMalus(BlockPathTypes.WATER, 0.0F);
        this.setSitCooldown(200 + this.getRandom().nextInt(200));
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(BASK_ALT, false);
    }

    private void setBaskAlt(boolean baskAlt) {
        this.entityData.set(BASK_ALT, baskAlt);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new PrehistoricPanicGoal(this, 1.6D, 10, 4, true));
        this.goalSelector.addGoal(1, new PrehistoricAvoidEntityGoal<>(this, LivingEntity.class, 10.0F, 1.6D, true, entity -> entity.getType().is(UP2EntityTags.DIPLOCAULUS_AVOIDS)));
        this.goalSelector.addGoal(2, new TemptGoal(this, 1.2D, Ingredient.of(UP2ItemTags.DIET_PISCIVORE), false));
        this.goalSelector.addGoal(3, new HynerpetonLeaveWaterGoal(this));
        this.goalSelector.addGoal(3, new AmphibiousEnterWaterGoal(this, 1.0D));
        this.goalSelector.addGoal(5, new PrehistoricSwimGoal(this, 1.0D, 80));
        this.goalSelector.addGoal(5, new AmphibiousWanderGoal(this, 1.0D));
        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(6, new RandomLookAroundGoal(this));
        this.goalSelector.addGoal(4, new HynerpetonBaskGoal(this));
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 10.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.24F)
                .add(ForgeMod.STEP_HEIGHT_ADDITION.get(), 0.5D);
    }

    @Override
    protected @NotNull SmoothAmphibiousNavigation createNavigation(@NotNull Level level) {
        return new SmoothAmphibiousNavigation(this, level);
    }

    protected void switchNavigator(boolean onLand) {
        if (onLand) {
            this.moveControl = new PrehistoricMoveControl(this);
            this.lookControl = new PrehistoricLookControl(this);
            this.isLandNavigator = true;
        } else {
            this.moveControl = new PrehistoricSwimmingMoveControl(this, 85, 10, 0.15F);
            this.lookControl = new PrehistoricSwimmingLookControl(this, 10);
            this.isLandNavigator = false;
        }
    }

    @Override
    public void travel(@NotNull Vec3 travelVec) {
        this.clampMovementVelocity();
        if (this.refuseToMove() && this.onGround()) {
            if (this.getNavigation().getPath() != null) {
                this.getNavigation().stop();
            }
            if (this.isSitting()) {
                Vec3 movement = this.getDeltaMovement();
                this.setDeltaMovement(0.0D, movement.y, 0.0D);
            }
            travelVec = travelVec.multiply(0.0D, 1.0D, 0.0D);
        }
        if (this.isEffectiveAi() && this.isInWater()) {
            this.moveRelative(this.getSpeed(), travelVec);
            this.clampMovementVelocity();
            this.move(MoverType.SELF, this.getDeltaMovement());
            this.setDeltaMovement(this.getDeltaMovement().scale(0.9D));
            if (this.horizontalCollision && this.isEyeInFluid(FluidTags.WATER) && this.getNavigation().getPath() != null) {
                this.setDeltaMovement(this.getDeltaMovement().add(0.0D, 0.005D, 0.0D));
            }
        } else {
            super.travel(travelVec);
        }
        this.clampMovementVelocity();
    }

    private void clampMovementVelocity() {
        Vec3 movement = this.getDeltaMovement();
        double movementSpeed = this.getAttributeValue(Attributes.MOVEMENT_SPEED);
        double maxHorizontalSpeed = movementSpeed * (this.isInWaterOrBubble() ? 0.9D : 1.6D);
        double horizontalSpeed = movement.horizontalDistance();
        if (horizontalSpeed > maxHorizontalSpeed && maxHorizontalSpeed > 0.0D) {
            double scale = maxHorizontalSpeed / horizontalSpeed;
            this.setDeltaMovement(movement.x * scale, movement.y, movement.z * scale);
        }
    }

    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    public void push(@NotNull Entity entity) {
    }

    @Override
    public void push(double x, double y, double z) {
    }

    @Override
    public void knockback(double strength, double x, double z) {
    }

    @Override
    public boolean isFood(ItemStack stack) {
        return stack.is(UP2ItemTags.DIET_PISCIVORE);
    }

    @Override
    public boolean refuseToLook() {
        return this.isEepy();
    }

    @Override
    protected float getStandingEyeHeight(Pose pose, EntityDimensions dimensions) {
        return 0.3F;
    }

    @Override
    public void tick() {
        super.tick();
        boolean ground = !this.isInWaterOrBubble();
        if (!ground && this.isLandNavigator) {
            this.switchNavigator(false);
        }
        if (ground && !this.isLandNavigator) {
            this.switchNavigator(true);
        }
        this.clampMovementVelocity();
    }

    @Override
    public void setupAnimationStates() {
        this.idleAnimationState.animateWhen(!this.isInWaterOrBubble() && !this.isSitting(), this.tickCount);
        this.swimIdleAnimationState.animateWhen(this.isInWaterOrBubble() && !this.isSitting(), this.tickCount);
        boolean baskAlt = this.entityData.get(BASK_ALT);
        this.bask1AnimationState.animateWhen(this.isSitting() && !baskAlt, this.tickCount);
        this.bask2AnimationState.animateWhen(this.isSitting() && baskAlt, this.tickCount);
    }

    @Override
    public boolean fromBucket() {
        return false;
    }

    @Override
    public void setFromBucket(boolean fromBucket) {
    }

    @Override
    public boolean canBucket() {
        return true;
    }

    @Override
    public @NotNull ItemStack getBucketItemStack() {
        return new ItemStack(UP2Items.HYNERPETON_BUCKET.get());
    }

    @Override
    public @NotNull SoundEvent getPickupSound() {
        return SoundEvents.BUCKET_EMPTY_FISH;
    }

    @Override
    public void saveToBucketTag(@NotNull ItemStack bucket) {
        super.saveToBucketTag(bucket);
        CompoundTag compoundTag = bucket.getOrCreateTag();
        compoundTag.putBoolean("Pacified", this.isPacified());
        if (this.getOwnerUUID() != null) {
            compoundTag.putUUID("Owner", this.getOwnerUUID());
        }
    }

    @Override
    public void loadFromBucketTag(@NotNull CompoundTag compoundTag) {
        super.loadFromBucketTag(compoundTag);
        if (compoundTag.contains("Pacified", Tag.TAG_BYTE)) {
            this.setPacifiedTicks(compoundTag.getBoolean("Pacified") ? -1 : 0);
        }
        UUID owner = null;
        if (compoundTag.hasUUID("Owner")) {
            owner = compoundTag.getUUID("Owner");
        } else if (compoundTag.contains("Owner", Tag.TAG_STRING) && this.getServer() != null) {
            owner = OldUsersConverter.convertMobOwnerIfNecessary(this.getServer(), compoundTag.getString("Owner"));
        }
        if (owner != null) {
            try {
                this.setOwnerUUID(owner);
                this.setTame(true);
            } catch (Throwable throwable) {
                this.setTame(false);
            }
        }
    }

    @Nullable
    @Override
    public AgeableMob getBreedOffspring(@NotNull ServerLevel level, @NotNull AgeableMob partner) {
        return UP2Entities.HYNERPETON.get().create(level);
    }

    @Override
    @Nullable
    protected SoundEvent getAmbientSound() {
        return UP2SoundEvents.HYNERPETON_IDLE.get();
    }

    @Override
    @Nullable
    protected SoundEvent getHurtSound(@NotNull net.minecraft.world.damagesource.DamageSource source) {
        return UP2SoundEvents.HYNERPETON_HURT.get();
    }

    @Override
    @Nullable
    protected SoundEvent getDeathSound() {
        return UP2SoundEvents.HYNERPETON_DEATH.get();
    }

    @Override
    protected void playStepSound(@NotNull BlockPos pos, @NotNull net.minecraft.world.level.block.state.BlockState state) {
        this.playSound(UP2SoundEvents.HYNERPETON_STEP.get(), 0.15F, 1.0F);
    }

    @Override
    public int getAmbientSoundInterval() {
        return 200;
    }

    private static class HynerpetonLeaveWaterGoal extends AmphibiousLeaveWaterGoal {

        private HynerpetonLeaveWaterGoal(Hynerpeton hynerpeton) {
            super(hynerpeton, 1.0D);
        }

        @Override
        public void tick() {
        }
    }

    private static class HynerpetonBaskGoal extends RandomSitGoal {

        private final Hynerpeton hynerpeton;

        private HynerpetonBaskGoal(Hynerpeton hynerpeton) {
            super(hynerpeton);
            this.hynerpeton = hynerpeton;
            this.setFlags(EnumSet.of(Goal.Flag.MOVE));
        }

        @Override
        public void start() {
            super.start();
            this.hynerpeton.setBaskAlt(this.hynerpeton.getRandom().nextBoolean());
        }
    }
}