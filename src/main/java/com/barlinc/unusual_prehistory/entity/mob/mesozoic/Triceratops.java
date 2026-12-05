package com.barlinc.unusual_prehistory.entity.mob.mesozoic;

import com.barlinc.unusual_prehistory.entity.ai.control.TriceratopsBodyRotationControl;
import com.barlinc.unusual_prehistory.entity.ai.control.TriceratopsMoveControl;
import com.barlinc.unusual_prehistory.entity.ai.navigation.SmoothGroundNavigation;
import com.barlinc.unusual_prehistory.entity.mob.base.PrehistoricMob;
import com.barlinc.unusual_prehistory.registry.UP2Entities;
import com.barlinc.unusual_prehistory.registry.UP2SoundEvents;
import com.barlinc.unusual_prehistory.registry.tags.UP2BlockTags;
import com.barlinc.unusual_prehistory.registry.tags.UP2ItemTags;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.BodyRotationControl;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.GoalSelector;
import net.minecraft.world.entity.ai.goal.FollowOwnerGoal;
import net.minecraft.world.entity.ai.goal.SitWhenOrderedToGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class Triceratops extends PrehistoricMob {
    public static final float SWIPE_ANIMATION_SPEED = 1.6F;
    public static final float SWIPE_IMPACT_TIME_SECONDS = 0.45F;
    public static final int SWIPE_IMPACT_TICK = Math.round(SWIPE_IMPACT_TIME_SECONDS * 20.0F / SWIPE_ANIMATION_SPEED);
    public static final int SWIPE_DURATION_TICKS = Math.round(20.0F / SWIPE_ANIMATION_SPEED);
    private static final EntityDataAccessor<Boolean> CHARGING = SynchedEntityData.defineId(Triceratops.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> CHARGE_WINDUP = SynchedEntityData.defineId(Triceratops.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> GRAZING = SynchedEntityData.defineId(Triceratops.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> HEAD_SHAKING = SynchedEntityData.defineId(Triceratops.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> CHATTERING = SynchedEntityData.defineId(Triceratops.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> SADDLED = SynchedEntityData.defineId(Triceratops.class, EntityDataSerializers.BOOLEAN);

    public final AnimationState grazeAnimationState = new AnimationState();
    public final AnimationState headShakeAnimationState = new AnimationState();
    public final AnimationState chatterAnimationState = new AnimationState();
    public final AnimationState attackAnimationState = new AnimationState();
    public final AnimationState chargeAnimationState = new AnimationState();
    public final AnimationState sitStartAnimationState = new AnimationState();
    public final AnimationState sitAnimationState = new AnimationState();
    public final AnimationState sitEndAnimationState = new AnimationState();

    private boolean sitStateInitialized;
    private boolean lastOrderedToSit;
    private int sitTransitionTicks;
    private boolean hasRunningAttributes;
    private Vec3 traceLastPosition;
    private int traceTailTicks;

    public Triceratops(EntityType<? extends PrehistoricMob> type, Level level) {
        super(type, level);
        this.moveControl = new TriceratopsMoveControl(this);
        this.setMaxUpStep(1.25F);
        this.traceLastPosition = this.position();
        this.refreshDimensions();
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 120.0D)
                .add(Attributes.ARMOR, 12.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.15D)
                .add(Attributes.ATTACK_DAMAGE, 12.0D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.5D)
                .add(Attributes.FOLLOW_RANGE, 32.0D);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.addTracedGoal(this.goalSelector, 0, new FloatGoal(this), "FloatGoal");
        this.addTracedGoal(this.goalSelector, 0, new SitWhenOrderedToGoal(this), "SitWhenOrderedToGoal");
        this.addTracedGoal(this.goalSelector, 1, new IdleStateGoal(this), "IdleStateGoal");
        this.addTracedGoal(this.goalSelector, 2, new TriceratopsAttackGoal(this), "TriceratopsAttackGoal");
        this.addTracedGoal(this.goalSelector, 3, new TriceratopsFollowOwnerGoal(this, 1.2D, 5.0F, 2.0F, false), "TriceratopsFollowOwnerGoal");
        this.addTracedGoal(this.goalSelector, 4, new TriceratopsWanderGoal(this, 1.0D), "TriceratopsWanderGoal");
        this.addTracedGoal(this.goalSelector, 6, new TemptGoal(this, 1.1D, Ingredient.of(UP2ItemTags.TRICERATOPS_FOOD), false), "TemptGoal");
        this.addTracedGoal(this.targetSelector, 1, new OwnerHurtByTargetGoal(this), "OwnerHurtByTargetGoal");
        this.addTracedGoal(this.targetSelector, 1, new OwnerHurtTargetGoal(this), "OwnerHurtTargetGoal");
        this.addTracedGoal(this.targetSelector, 2, new HurtByTargetGoal(this), "HurtByTargetGoal");
    }

    private void addTracedGoal(GoalSelector selector, int priority, Goal goal, String label) {
        selector.addGoal(priority, new TriceratopsTraceGoal(this, label, priority, goal));
    }

    @Override
    protected @NotNull BodyRotationControl createBodyControl() {
        return new TriceratopsBodyRotationControl(this);
    }

    @Override
    protected net.minecraft.world.entity.ai.navigation.PathNavigation createNavigation(Level level) {
        return new SmoothGroundNavigation(this, level);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(CHARGING, false);
        this.entityData.define(CHARGE_WINDUP, false);
        this.entityData.define(GRAZING, false);
        this.entityData.define(HEAD_SHAKING, false);
        this.entityData.define(CHATTERING, false);
        this.entityData.define(SADDLED, false);
    }

    @Override
    public void tick() {
        super.tick();
        this.updateTraceState();

        boolean running = this.isRunning();
        if (running != this.hasRunningAttributes) {
            this.hasRunningAttributes = running;
            this.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(running ? 0.34D : 0.15D);
        }

        if (this.level().isClientSide) {
            updateAnimation(this.grazeAnimationState, this.isGrazing(), this.tickCount);
            updateAnimation(this.headShakeAnimationState, this.isHeadShaking(), this.tickCount);
            updateAnimation(this.chatterAnimationState, this.isChattering(), this.tickCount);
            int attackState = this.getAttackState();
            boolean chargeWarning = attackState == 23 && this.isChargeWindup();
            updateAnimation(this.attackAnimationState, attackState == 21 || attackState == 22 || chargeWarning, this.tickCount);
            updateAnimation(this.chargeAnimationState, attackState == 23 && this.isCharging() && !this.isChargeWindup(), this.tickCount);
            boolean idle = this.getDeltaMovement().horizontalDistanceSqr() < 1.0E-6D
                    && !this.isInWater() && !this.isSitting() && !this.isOrderedToSit()
                    && this.getAttackState() == 0;
            if (idle) this.idleAnimationState.startIfStopped(this.tickCount);
            else this.idleAnimationState.stop();
            this.updateSittingAnimationStates();
        }
    }

    public boolean isTraceLoggingActive() {
        LivingEntity target = this.getTarget();
        return !this.level().isClientSide
                && (this.traceTailTicks > 0
                || target != null && target.isAlive()
                || this.getAttackState() != 0
                || this.isCharging());
    }

    public Vec3 getTracePositionDelta() {
        return this.traceLastPosition == null ? Vec3.ZERO : this.position().subtract(this.traceLastPosition);
    }

    private void updateTraceState() {
        if (this.level().isClientSide) {
            return;
        }

        LivingEntity target = this.getTarget();
        boolean combatActive = target != null && target.isAlive()
                || this.getAttackState() != 0
                || this.isCharging();

        if (combatActive) {
            if (this.traceTailTicks == 0) {
                TriceratopsTrace.log(this, "TRACE_SESSION_START", "targetAcquiredOrAttackStarted=true");
            }
            this.traceTailTicks = 200;
        } else if (this.traceTailTicks > 0) {
            this.traceTailTicks--;
        }

        if (this.traceTailTicks > 0) {
            TriceratopsTrace.log(this, "ENTITY_TICK",
                    "postSuperTickDisplacement=" + this.getTracePositionDelta()
                            + " remainingTailTicks=" + this.traceTailTicks);
        }

        this.traceLastPosition = this.position();
    }

    private static void updateAnimation(AnimationState state, boolean active, int tickCount) {
        if (active) state.startIfStopped(tickCount);
        else state.stop();
    }

    private void updateSittingAnimationStates() {
        boolean orderedToSit = this.isOrderedToSit();
        if (!this.sitStateInitialized) {
            this.sitStateInitialized = true;
            this.lastOrderedToSit = orderedToSit;
            if (orderedToSit) this.sitTransitionTicks = 20;
        } else if (orderedToSit != this.lastOrderedToSit) {
            this.lastOrderedToSit = orderedToSit;
            this.sitTransitionTicks = 20;
        }

        boolean transitioning = this.sitTransitionTicks > 0;
        if (transitioning) this.sitTransitionTicks--;

        updateAnimation(this.sitStartAnimationState, transitioning && this.lastOrderedToSit, this.tickCount);
        updateAnimation(this.sitAnimationState, this.lastOrderedToSit && !transitioning, this.tickCount);
        updateAnimation(this.sitEndAnimationState, transitioning && !this.lastOrderedToSit, this.tickCount);
    }

    public boolean isSitStarting() {
        return this.sitTransitionTicks > 0 && this.lastOrderedToSit;
    }

    public boolean isSittingAnimation() {
        return this.lastOrderedToSit && this.sitTransitionTicks == 0;
    }

    public boolean isSitEnding() {
        return this.sitTransitionTicks > 0 && !this.lastOrderedToSit;
    }

    public void setCharging(boolean value) { this.entityData.set(CHARGING, value); }
    public boolean isCharging() { return this.entityData.get(CHARGING); }
    public void setChargeWindup(boolean value) { this.entityData.set(CHARGE_WINDUP, value); }
    public boolean isChargeWindup() { return this.entityData.get(CHARGE_WINDUP); }
    public void setGrazing(boolean value) { this.entityData.set(GRAZING, value); }
    public boolean isGrazing() { return this.entityData.get(GRAZING); }
    public void setHeadShaking(boolean value) { this.entityData.set(HEAD_SHAKING, value); }
    public boolean isHeadShaking() { return this.entityData.get(HEAD_SHAKING); }
    public void setChattering(boolean value) { this.entityData.set(CHATTERING, value); }
    public boolean isChattering() { return this.entityData.get(CHATTERING); }
    public void setSaddled(boolean value) { this.entityData.set(SADDLED, value); }
    public boolean isSaddled() { return this.entityData.get(SADDLED); }

    public boolean isFood(ItemStack stack) {
        return stack.is(UP2ItemTags.TRICERATOPS_FOOD);
    }

    @Override
    public boolean canOwnerCommand(Player ownerPlayer) {
        return true;
    }

    @Override
    public boolean isFollowingOwner() {
        return this.getCommand() == 2;
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (hand == InteractionHand.MAIN_HAND && !this.isTame() && !this.isBaby() && stack.is(UP2ItemTags.TRICERATOPS_TAMES)) {
            if (!player.getAbilities().instabuild) stack.shrink(1);
            this.playSound(SoundEvents.HORSE_EAT);
            if (!this.level().isClientSide) {
                if (this.random.nextInt(5) == 0) {
                    this.tame(player);
                    this.navigation.stop();
                    this.level().broadcastEntityEvent(this, (byte) 7);
                } else {
                    this.level().broadcastEntityEvent(this, (byte) 6);
                }
            }
            return InteractionResult.sidedSuccess(this.level().isClientSide);
        }

        if (this.isTame() && this.isOwnedBy(player)) {
            if (hand == InteractionHand.MAIN_HAND && stack.is(Items.SADDLE) && !this.isSaddled()) {
                this.usePlayerItem(player, hand, stack);
                this.setSaddled(true);
                this.playSound(SoundEvents.HORSE_SADDLE);
                return InteractionResult.sidedSuccess(this.level().isClientSide);
            }
            if (hand == InteractionHand.MAIN_HAND && stack.is(Items.SHEARS) && this.isSaddled()) {
                this.setSaddled(false);
                this.playSound(SoundEvents.SHEEP_SHEAR, 1.0F, 1.0F);
                if (!this.level().isClientSide) this.spawnAtLocation(Items.SADDLE);
                return InteractionResult.sidedSuccess(this.level().isClientSide);
            }
            if (hand == InteractionHand.MAIN_HAND && !player.isShiftKeyDown() && !this.isBaby() && this.isSaddled() && !this.isInWater() && !this.isOrderedToSit()) {
                if (!this.level().isClientSide && player.startRiding(this)) return InteractionResult.CONSUME;
            }
        }
        return super.mobInteract(player, hand);
    }

    @Override
    public boolean isPushable() {
        return !this.isOrderedToSit() && !this.isVehicle();
    }

    @Override
    public boolean canBeCollidedWith() {
        return true;
    }

    @Override
    public int getMaxHeadYRot() {
        return 15;
    }

    @Override
    protected SoundEvent getAmbientSound() { return UP2SoundEvents.TRICERATOPS_IDLE.get(); }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) { return UP2SoundEvents.TRICERATOPS_HURT.get(); }

    @Override
    protected SoundEvent getDeathSound() { return UP2SoundEvents.TRICERATOPS_DEATH.get(); }

    @Override
    public float getSoundVolume() { return 0.9F; }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (this.isInvulnerableTo(source)) return false;
        Entity attacker = source.getEntity();
        if (attacker != null && this.isTame() && !(attacker instanceof Player) && !(attacker instanceof net.minecraft.world.entity.projectile.AbstractArrow)) {
            amount = (amount + 1.0F) / 3.0F;
        }
        return super.hurt(source, amount);
    }

    @Nullable
    @Override
    public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob partner) {
        return UP2Entities.TRICERATOPS.get().create(level);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("Charging", this.isCharging());
        tag.putBoolean("Saddled", this.isSaddled());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.setCharging(tag.getBoolean("Charging"));
        this.setSaddled(tag.getBoolean("Saddled"));
    }

    @Override
    protected void playStepSound(BlockPos pos, net.minecraft.world.level.block.state.BlockState state) {
        this.playSound(UP2SoundEvents.MAJUNGASAURUS_STEP.get(), this.isCharging() ? 0.5F : 0.25F, 1.25F);
    }

    @Override
    protected void dropEquipment() {
        super.dropEquipment();
        if (this.isSaddled() && !this.level().isClientSide) this.spawnAtLocation(Items.SADDLE);
        this.setSaddled(false);
    }

    private static final class TriceratopsFollowOwnerGoal extends FollowOwnerGoal {
        private final Triceratops triceratops;
        private TriceratopsFollowOwnerGoal(Triceratops mob, double speed, float startDistance, float stopDistance, boolean teleport) {
            super(mob, speed, startDistance, stopDistance, teleport);
            this.triceratops = mob;
        }
        @Override
        public boolean canUse() {
            return this.triceratops.getCommand() == 2 && super.canUse();
        }
        @Override
        public boolean canContinueToUse() {
            return this.triceratops.getCommand() == 2 && super.canContinueToUse();
        }
    }

    private static final class TriceratopsWanderGoal extends WaterAvoidingRandomStrollGoal {
        private final Triceratops triceratops;

        private TriceratopsWanderGoal(Triceratops mob, double speed) {
            super(mob, speed);
            this.triceratops = mob;
        }

        @Override
        public boolean canUse() {
            return (!this.triceratops.isTame() || this.triceratops.getCommand() == 0) && super.canUse();
        }

        @Override
        public boolean canContinueToUse() {
            return (!this.triceratops.isTame() || this.triceratops.getCommand() == 0) && super.canContinueToUse();
        }
    }

    private static final class IdleStateGoal extends net.minecraft.world.entity.ai.goal.Goal {
        private final Triceratops trike;
        private int duration;
        private int cooldown;
        private int elapsed;
        private int state;
        private IdleStateGoal(Triceratops trike) {
            this.trike = trike;
        }
        @Override
        public boolean canUse() {
            if (this.cooldown > 0) {
                this.cooldown--;
                return false;
            }
            if (this.trike.getTarget() != null || this.trike.isInWater() || this.trike.isRunning() || this.trike.isSprinting()
                    || this.trike.isOrderedToSit() || this.trike.isGrazing() || this.trike.isHeadShaking() || this.trike.isChattering()) return false;
            if (this.trike.getRandom().nextInt(80) != 0) return false;
            boolean canGraze = this.trike.level().getBlockState(this.trike.blockPosition().below()).is(UP2BlockTags.TRICERATOPS_GRAZING_BLOCKS);
            int roll = this.trike.getRandom().nextInt(canGraze ? 35 : 25);
            if (canGraze && roll < 10) {
                this.state = 1;
                this.duration = 60;
                this.setFlags(java.util.EnumSet.of(Flag.MOVE, Flag.LOOK));
            } else if (roll < (canGraze ? 22 : 12)) {
                this.state = 2;
                this.duration = 40;
                this.setFlags(java.util.EnumSet.noneOf(Flag.class));
            } else {
                this.state = 3;
                this.duration = 60;
                this.setFlags(java.util.EnumSet.noneOf(Flag.class));
            }
            return true;
        }
        @Override
        public void start() {
            this.cooldown = this.state == 1 ? 150 : this.state == 2 ? 120 : 100;
            this.elapsed = 0;
            if (this.state == 1) this.trike.setGrazing(true);
            else if (this.state == 2) this.trike.setHeadShaking(true);
            else this.trike.setChattering(true);
            if (this.state == 1) this.trike.getNavigation().stop();
        }
        @Override
        public boolean canContinueToUse() {
            return this.duration > 0 && this.trike.getTarget() == null
                    && !this.trike.isRunning() && !this.trike.isOrderedToSit();
        }
        @Override
        public void tick() {
            this.duration--;
            this.elapsed++;
            if (this.state == 3 && this.elapsed == 5) {
                this.trike.playSound(UP2SoundEvents.TRICERATOPS_CHATTER.get(), 1.5F, this.trike.getVoicePitch());
            }
        }
        @Override
        public void stop() {
            this.trike.setGrazing(false);
            this.trike.setHeadShaking(false);
            this.trike.setChattering(false);
        }
    }
}
