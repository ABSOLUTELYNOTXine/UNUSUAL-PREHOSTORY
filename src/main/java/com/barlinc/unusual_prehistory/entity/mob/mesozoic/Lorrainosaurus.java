package com.barlinc.unusual_prehistory.entity.mob.mesozoic;

import com.barlinc.unusual_prehistory.UnusualPrehistory2;
import com.barlinc.unusual_prehistory.utils.LivingEntityAccessor;
import com.barlinc.unusual_prehistory.entity.ai.control.LorrainosaurusBodyRotationControl;
import com.barlinc.unusual_prehistory.entity.ai.control.LorrainosaurusSwimmingLookControl;
import com.barlinc.unusual_prehistory.entity.ai.control.PrehistoricLookControl;
import com.barlinc.unusual_prehistory.entity.ai.control.LorrainosaurusLandMoveControl;
import com.barlinc.unusual_prehistory.entity.ai.control.PrehistoricSwimmingMoveControl;
import com.barlinc.unusual_prehistory.entity.ai.goals.*;
import com.barlinc.unusual_prehistory.entity.ai.goals.update_6.LorrainosaurusAttackGoal;
import com.barlinc.unusual_prehistory.entity.mob.base.PrehistoricAmphibiousMob;
import com.barlinc.unusual_prehistory.entity.utils.GrabbingMob;
import com.barlinc.unusual_prehistory.utils.SmoothAnimationState;
import com.barlinc.unusual_prehistory.entity.utils.UP2Poses;
import com.barlinc.unusual_prehistory.registry.UP2Entities;
import com.barlinc.unusual_prehistory.registry.UP2SoundEvents;
import com.barlinc.unusual_prehistory.registry.tags.UP2EntityTags;
import com.barlinc.unusual_prehistory.registry.tags.UP2ItemTags;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.BodyRotationControl;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraftforge.common.ForgeMod;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public class Lorrainosaurus extends PrehistoricAmphibiousMob implements GrabbingMob {

    private static final EntityDataAccessor<Integer> HELD_MOB_ID = SynchedEntityData.defineId(Lorrainosaurus.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> GRAB_TIME = SynchedEntityData.defineId(Lorrainosaurus.class, EntityDataSerializers.INT);

    private static final float MAX_TILT = 45.0F;
    private static final float MAX_ROLL = 15.0F;
    private static final float ROLL_PER_YAW = 1.0F;

    private static final int IDLE_YAWN = 1;
    private static final int IDLE_NIP = 2;

    public int biteCooldown = 0;
    public int grabCooldown = 0;
    private int grabTicks;

    public final SmoothAnimationState attack1AnimationState = new SmoothAnimationState(1.0F);
    public final SmoothAnimationState attack2AnimationState = new SmoothAnimationState(1.0F);
    public final SmoothAnimationState yawnAnimationState = new SmoothAnimationState(1.0F);
    public final SmoothAnimationState nip1AnimationState = new SmoothAnimationState(1.0F);
    public final SmoothAnimationState nip2AnimationState = new SmoothAnimationState(1.0F);
    public final SmoothAnimationState grabStartAnimationState = new SmoothAnimationState(1.0F);
    public final SmoothAnimationState grabAnimationState = new SmoothAnimationState(1.0F);
    public final SmoothAnimationState aggroAnimationState = new SmoothAnimationState(1.0F);
    public final SmoothAnimationState swimIdleAnimationState = new SmoothAnimationState();

    private boolean attackAlt = false;
    private boolean nipAlt = false;

    private int grabStartTicks;

    public Lorrainosaurus(EntityType<? extends PrehistoricAmphibiousMob> entityType, Level level) {
        super(entityType, level);
        this.switchNavigator(true);
    }

    @Override
    protected BodyRotationControl createBodyControl() {
        return new LorrainosaurusBodyRotationControl(this);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 60.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.15F)
                .add(Attributes.ATTACK_DAMAGE, 10.0F)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.25D)
                .add(ForgeMod.STEP_HEIGHT_ADDITION.get(), 0.5D)
                .add(Attributes.FOLLOW_RANGE, 24.0D);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new EnterWaterGoal(this, 1.0D, 100, true));
        this.goalSelector.addGoal(1, new PrehistoricBabyPanicGoal(this, 2.0D, 16, 8));
        this.goalSelector.addGoal(2, new LorrainosaurusAttackGoal(this));
        this.goalSelector.addGoal(3, new TemptGoal(this, 1.2D, Ingredient.of(UP2ItemTags.DIET_CARNIVORE), false));
        this.goalSelector.addGoal(4, new PrehistoricSwimGoal(this, 1.0D, 40, 30, 15, 3, true));
        this.goalSelector.addGoal(5, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(5, new RandomLookAroundGoal(this));
        this.goalSelector.addGoal(6, new UP2IdleAnimationGoal(this, 60, IDLE_YAWN, false, 0.001F, this::canPlayIdles));
        this.goalSelector.addGoal(6, new UP2IdleAnimationGoal(this, 20, IDLE_NIP, false, 0.001F, this::canPlayIdles));
        this.targetSelector.addGoal(0, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(1, new PrehistoricNearestAttackableTargetGoal<>(this, LivingEntity.class, 100, true, true, entity -> entity.getType().is(UP2EntityTags.LORRAINOSAURUS_TARGETS)));
        this.targetSelector.addGoal(2, new PrehistoricNearestAttackableTargetGoal<>(this, Player.class, 100, true, true, this::canAttack));
    }

    @Override
    public void travel(Vec3 travelVector) {
        if (this.isEffectiveAi() && this.isInWater()) {
            this.moveRelative(this.getSpeed(), travelVector);
            this.move(MoverType.SELF, this.getDeltaMovement());
            this.setDeltaMovement(this.getDeltaMovement().scale(0.9D));
            if (this.horizontalCollision && this.isEyeInFluid(net.minecraft.tags.FluidTags.WATER) && this.isPathFinding()) {
                this.setDeltaMovement(this.getDeltaMovement().add(0.0D, 0.005D, 0.0D));
            }
        } else {
            super.travel(travelVector);
        }
    }

    @Override
    protected float getStandingEyeHeight(Pose pose, EntityDimensions dimensions) {
        return 1.1F * (this.isBaby() ? 0.5F : 1.0F);
    }

    protected void switchNavigator(boolean onLand) {
        if (onLand) {
            this.moveControl = new LorrainosaurusLandMoveControl(this);
            this.lookControl = new PrehistoricLookControl(this);
            this.isLandNavigator = true;
        } else {
            this.moveControl = new PrehistoricSwimmingMoveControl(this, 85, 5, 0.8F);
            this.lookControl = new LorrainosaurusSwimmingLookControl(this, 5);
            this.isLandNavigator = false;
        }
    }

    @Override
    public MobType getMobType() {
        return MobType.UNDEFINED;
    }

    @Override
    public boolean requiresCustomPersistence() {
        return true;
    }

    @Override
    public boolean isPushable() {
        return this.isBaby();
    }

    @Override
    public void remove(RemovalReason removalReason) {
        super.remove(removalReason);
        if (this.getHeldMobId() != -1) {
            this.setHeldMobId(-1);
        }
    }

    @Override
    public void tick() {
        super.tick();
        final boolean ground = !this.isInWaterOrBubble();
        if (!ground && isLandNavigator) {
            this.switchNavigator(false);
        }
        if (ground && !isLandNavigator) {
            this.switchNavigator(true);
        }

        if ((this.getPose() == UP2Poses.GRAB_START.get() || this.getPose() == UP2Poses.GRABBING.get()) && this.getHeldMobId() != -1) {
            this.positionHeldMob();
        }

        this.tickRotations(MAX_TILT, MAX_ROLL, ROLL_PER_YAW);
    }

    @Override
    public void setupAnimationStates() {
        this.swimIdleAnimationState.animateWhen(this.isInWaterOrBubble(), tickCount);
        this.idleAnimationState.animateWhen(!this.isInWaterOrBubble(), tickCount);
        this.aggroAnimationState.animateWhen(this.isAggressive() && !this.isInAttackPose(), tickCount);
        this.attack1AnimationState.animateWhen(this.getPose() == UP2Poses.ATTACKING.get() && !attackAlt, tickCount);
        this.attack2AnimationState.animateWhen(this.getPose() == UP2Poses.ATTACKING.get() && attackAlt, tickCount);
        this.grabStartAnimationState.animateWhen(this.getPose() == UP2Poses.GRAB_START.get(), tickCount);
        this.grabAnimationState.animateWhen(this.getPose() == UP2Poses.GRABBING.get(), tickCount);
        this.yawnAnimationState.animateWhen(this.getIdleState() == IDLE_YAWN, tickCount);
        this.nip1AnimationState.animateWhen(this.getIdleState() == IDLE_NIP && !nipAlt, tickCount);
        this.nip2AnimationState.animateWhen(this.getIdleState() == IDLE_NIP && nipAlt, tickCount);
    }

    private boolean isInAttackPose() {
        return this.getPose() == UP2Poses.GRAB_START.get() || this.getPose() == UP2Poses.ATTACKING.get() || this.getPose() == UP2Poses.GRABBING.get();
    }

    @Override
    public int getIdleAnimationCooldown(int idleState) {
        if (idleState == IDLE_YAWN) {
            return 700 + this.getRandom().nextInt(1200);
        }
        else if (idleState == IDLE_NIP) {
            return 800 + this.getRandom().nextInt(1200);
        }
        else {
            throw new IllegalStateException("Unexpected value: " + idleState);
        }
    }

    public boolean canPlayIdles(Entity entity) {
        return entity.isInWaterOrBubble();
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> key) {
        if (DATA_POSE.equals(key)) {
            if (this.getPose() == UP2Poses.ATTACKING.get()) {
                this.attackAlt = this.getRandom().nextBoolean();
            }
            else if (this.getPose() == UP2Poses.GRAB_START.get()) {
                this.grabStartTicks = 20;
            }
            else if (this.getPose() == UP2Poses.GRABBING.get()) {
                this.grabTicks = this.getGrabTime();
            }
        }
        if (IDLE_STATE.equals(key)) {
            if (this.getIdleState() == 2) {
                this.nipAlt = this.getRandom().nextBoolean();
            }
        }
    }

    public boolean canPickUpTarget(LivingEntity target) {
        if (((LivingEntityAccessor) target).unusualPrehistory2$isBeingGrabbed()) {
            return false;
        }
        if (target.getType().is(UP2EntityTags.LORRAINOSAURUS_CANT_GRAB)) {
            return false;
        }
        return (target.getBbWidth() < this.getBbWidth() && target.getBbHeight() < this.getBbHeight()) || target.getType().is(UP2EntityTags.LORRAINOSAURUS_CAN_GRAB);
    }

    private void positionHeldMob() {
        Entity entity = this.level().getEntity(this.getHeldMobId());
        if (entity != null) {
            if (grabTicks < this.getGrabTime()) {
                Vec3 heldPos = this.position().add(new Vec3(0.0F, 0.1F, 3.0F).yRot(-yBodyRot * ((float) Math.PI / 180F)));
                Vec3 minus = new Vec3(heldPos.x - entity.getX(), heldPos.y - entity.getY(), heldPos.z - entity.getZ());
                entity.setDeltaMovement(minus);
                entity.fallDistance = 0.0F;
                entity.setYRot(0.0F);
                entity.setYBodyRot(0.0F);
                entity.setYHeadRot(0.0F);
                entity.setXRot(0.0F);
                if (grabTicks < (this.getGrabTime() * 0.8F) && grabTicks % 30 == 0) {
                    entity.hurt(damageSources().mobAttack(this), (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE) * 0.25F);
                }
            }
        } else {
            this.setHeldMobId(-1);
        }
    }

    @Override
    public AABB getBoundingBoxForCulling() {
        return this.getBoundingBox().inflate(2);
    }

    @Override
    protected boolean usesDonorFoodInteractionRules() {
        return true;
    }

    @Override
    protected boolean shouldAutoEatFromMainHand() {
        return false;
    }

    @Override
    protected boolean shouldTickTailYaw() {
        return false;
    }

    @Override
    protected boolean usesDonorSittingSleepDamageRules() {
        return true;
    }

    @Override
    public void tickCooldowns() {
        if (this.isAlive() && !this.isNoAi()) {
            if (this.getEatCooldown() > 0 && this.canEat()) {
                this.setEatCooldown(this.getEatCooldown() - 1);
            }
            if (this.getLastHurtByMob() == null && this.getTarget() == null && this.canSleepCooldown() && !this.isBaby()) {
                if (this.getEepyCooldown() > 0) {
                    this.setEepyCooldown(this.getEepyCooldown() - 1);
                }
                if (!this.isEepy() && this.getSitCooldown() > 0 && !this.isSitting()) {
                    this.setSitCooldown(this.getSitCooldown() - 1);
                }
            }
            if (this.getSittingTicks() > 0) {
                this.setSittingTicks(this.getSittingTicks() - 1);
            }
            if (this.idleAnimationCooldown > 0 && !this.isEepy()) {
                this.idleAnimationCooldown--;
            }
        }

        if (!this.level().isClientSide) {
            if (this.biteCooldown > 0) {
                this.biteCooldown--;
            }
            if (this.grabCooldown > 0) {
                this.grabCooldown--;
            }
        }
        if (this.grabTicks > 0) {
            this.grabTicks--;
        }
        if (this.grabStartTicks > 0) {
            this.grabStartTicks--;
        }
        if (this.grabStartTicks == 0 && this.getPose() == UP2Poses.GRAB_START.get()) {
            if (this.getHeldMobId() != -1) {
                this.setPose(UP2Poses.GRABBING.get());
            } else {
                this.setPose(Pose.STANDING);
            }
        }
    }

    @Override
    public int getHealCooldown() {
        return this.isEepy() ? 50 : 150;
    }

    @Override
    public float getWalkAnimationSpeed() {
        return this.isBaby() ? 5.0F : 10.0F;
    }

    @Override
    public boolean killedEntity(net.minecraft.server.level.ServerLevel level, LivingEntity victim) {
        this.heal(this.getMaxHealth() * this.getKilledEntityHealMultiplier());
        return super.killedEntity(level, victim);
    }

    public float getKilledEntityHealMultiplier() {
        return 0.2F;
    }

    public boolean isFood(ItemStack stack) {
        return stack.is(UP2ItemTags.DIET_CARNIVORE);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(HELD_MOB_ID, -1);
        this.entityData.define(GRAB_TIME, 150 + this.getRandom().nextInt(50));
    }

    @Override
    public void setHeldMobId(int id) {
        int oldId = this.getHeldMobId();
        if (oldId != -1) {
            Entity oldEntity = this.level().getEntity(oldId);
            if (oldEntity instanceof LivingEntity living) {
                ((LivingEntityAccessor) living).unusualPrehistory2$setBeingGrabbed(false);
            }
        }
        this.entityData.set(HELD_MOB_ID, id);
        if (id != -1) {
            Entity entity = this.level().getEntity(id);
            if (entity instanceof LivingEntity living) {
                ((LivingEntityAccessor) living).unusualPrehistory2$setBeingGrabbed(true);
            }
        }
    }
    @Override
    public int getHeldMobId() {
        return entityData.get(HELD_MOB_ID);
    }

    public void setGrabTime(int grabTime) {
        this.entityData.set(GRAB_TIME, grabTime);
    }
    public int getGrabTime() {
        return entityData.get(GRAB_TIME);
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return UP2SoundEvents.LORRAINOSAURUS_HURT.get();
    }

    @Override
    @Nullable
    protected SoundEvent getDeathSound() {
        return UP2SoundEvents.LORRAINOSAURUS_DEATH.get();
    }

    @Override
    @Nullable
    protected SoundEvent getAmbientSound() {
        return UP2SoundEvents.LORRAINOSAURUS_IDLE.get();
    }

    @Nullable
    @Override
    public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob mob) {
        Lorrainosaurus baby = UP2Entities.LORRAINOSAURUS.get().create(level);
        if (baby != null) {
            baby.setVariantRawId(this.inheritVariantFrom(mob, this.getRandom()));
        }
        return baby;
    }

    @Override
    public ResourceLocation fallbackVariantTexture() {
        return UnusualPrehistory2.modPrefix("textures/entity/mob/lorrainosaurus/lorrainosaurus.png");
    }

}