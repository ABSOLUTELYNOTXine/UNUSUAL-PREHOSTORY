package com.barlinc.unusual_prehistory.entity.mob.average_prehistory;

import com.barlinc.unusual_prehistory.entity.ai.goals.*;
import com.barlinc.unusual_prehistory.entity.ai.goals.TyrannosaurusAttackGoal;
import com.barlinc.unusual_prehistory.entity.ai.goals.TyrannosaurusMaulGoal;
import com.barlinc.unusual_prehistory.entity.utils.UP3Poses;
import com.barlinc.unusual_prehistory.registry.AP2Entities;
import com.barlinc.unusual_prehistory.registry.AP2Resources;
import com.barlinc.unusual_prehistory.registry.AP2MobEffects;
import com.barlinc.unusual_prehistory.registry.AP2SoundEvents;
import com.barlinc.unusual_prehistory.registry.tags.AP2EntityTags;
import com.barlinc.unusual_prehistory.utils.UP2Math;
import com.barlinc.unusual_prehistory.UnusualPrehistory2;
import com.barlinc.unusual_prehistory.entity.ai.navigation.SmoothGroundPathNavigation;
import com.barlinc.unusual_prehistory.entity.base.PrehistoricMob;
import com.barlinc.unusual_prehistory.entity.utils.KeybindUsingMount;
import com.barlinc.unusual_prehistory.entity.utils.UP2Poses;
import com.barlinc.unusual_prehistory.events.ScreenShakeEvent;
import com.barlinc.unusual_prehistory.registry.UP2Network;
import com.barlinc.unusual_prehistory.network.MountedEntityKeyPacket;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.BodyRotationControl;
import net.minecraft.world.entity.ai.control.LookControl;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;

public class Tyrannosaurus extends PrehistoricMob implements KeybindUsingMount {

    private static final EntityDataAccessor<Boolean> KNOCKED_OUT = SynchedEntityData.defineId(Tyrannosaurus.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDimensions SITTING_DIMENSIONS = EntityDimensions.scalable(2.6F, 3.4F);
    private static final EntityDimensions KNOCKED_OUT_DIMENSIONS = EntityDimensions.scalable(2.6F, 2.98F);
    private static final EntityDataAccessor<Integer> HELD_MOB_ID = SynchedEntityData.defineId(Tyrannosaurus.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> ANGRY = SynchedEntityData.defineId(Tyrannosaurus.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> MAUL_CHARGING = SynchedEntityData.defineId(Tyrannosaurus.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> SHAKING_OFF = SynchedEntityData.defineId(Tyrannosaurus.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> MAUL_COOLDOWN = SynchedEntityData.defineId(Tyrannosaurus.class, EntityDataSerializers.INT);

    public final AnimationState bite1AnimationState = new AnimationState();
    public final AnimationState bite2AnimationState = new AnimationState();
    public final AnimationState roarAnimationState = new AnimationState();
    public final AnimationState knockoutAnimationState = new AnimationState();
    public final AnimationState knockedOutAnimationState = new AnimationState();
    public final AnimationState reviveAnimationState = new AnimationState();
    public final AnimationState stompRightAnimationState = new AnimationState();
    public final AnimationState stompLeftAnimationState = new AnimationState();
    public final AnimationState maulStartAnimationState = new AnimationState();
    public final AnimationState maulChargeAnimationState = new AnimationState();
    public final AnimationState maulAnimationState = new AnimationState();
    public final AnimationState maulFailAnimationState = new AnimationState();
    public final AnimationState tackleAnimationState = new AnimationState();
    public final AnimationState swimAnimationState = new AnimationState();
    public final AnimationState shakeAnimationState = new AnimationState();

    private int biteTicks;
    private int knockoutTicks;
    private int reviveTicks;
    private int stompTicks;
    private int tackleTicks;
    private int roarTicks;
    private int maulStartTicks;
    private int maulTicks;
    private int maulFailTicks;

    private double lastStompX = 0;
    private double lastStompZ = 0;
    private float screenShakeAmount;

    public int biteCooldown = 0;
    public int stompCooldown = 0;
    public int tackleCooldown = 0;
    public int roarCooldown = 0;

    private boolean collectedLoot = false;
    private final List<ItemStack> knockoutItems = new ArrayList<>();

    public static final ResourceLocation KNOCKOUT_LOOT = AP2Resources.modPrefix("gameplay/tyrannosaurus");

    public Tyrannosaurus(EntityType<? extends PrehistoricMob> entityType, Level level) {
        super(entityType, level);
        this.setMaxUpStep(1.5F);
        this.lookControl = new TyrannosaurusLookControl(this);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new PrehistoricSitWhenOrderedToGoal(this) {
            public boolean canUse() {
                return super.canUse() && !Tyrannosaurus.this.isKnockedOut();
            }
        });
        this.goalSelector.addGoal(2, new TyrannosaurusMaulGoal(this));
        this.goalSelector.addGoal(3, new TyrannosaurusAttackGoal(this));
        this.goalSelector.addGoal(4, new PrehistoricFollowOwnerGoal(this, 1.1D, 5.0F, 2.0F, false) {
            public boolean canUse() {
                return super.canUse() && !Tyrannosaurus.this.isKnockedOut();
            }
        });
        this.goalSelector.addGoal(5, new FollowParentGoal(this, 1.1D));
        this.goalSelector.addGoal(6, new PrehistoricRandomStrollGoal(this, 1) {
            public boolean canUse() {
                return super.canUse() && !Tyrannosaurus.this.isKnockedOut();
            }
        });
        this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 10.0F) {
            public boolean canUse() {
                return super.canUse() && !Tyrannosaurus.this.isKnockedOut();
            }
        });
        this.goalSelector.addGoal(7, new RandomLookAroundGoal(this) {
            public boolean canUse() {
                return super.canUse() && !Tyrannosaurus.this.isKnockedOut();
            }
        });
        this.goalSelector.addGoal(6, new TyrannosaurusIdleShakeGoal(this));
        this.targetSelector.addGoal(0, new HurtByTargetGoal(this) {
            public boolean canUse() {
                return super.canUse() && !Tyrannosaurus.this.isKnockedOut();
            }
        });
        this.targetSelector.addGoal(1, new PrehistoricOwnerHurtByTargetGoal(this) {
            public boolean canUse() {
                return super.canUse() && !Tyrannosaurus.this.isKnockedOut();
            }
        });
        this.targetSelector.addGoal(2, new PrehistoricOwnerHurtTargetGoal(this) {
            public boolean canUse() {
                return super.canUse() && !Tyrannosaurus.this.isKnockedOut();
            }
        });
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 300.0D)
                .add(Attributes.ATTACK_DAMAGE, 19.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.15F)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0F)
                .add(Attributes.ARMOR, 4.0F)
                .add(Attributes.FOLLOW_RANGE, 64.0D);
    }

    @Override
    protected @NotNull PathNavigation createNavigation(@NotNull Level level) {
        SmoothGroundPathNavigation navigation = new SmoothGroundPathNavigation(this, level);
        navigation.setCanWalkOverFences(true);
        return navigation;
    }

    @Override
    protected @NotNull BodyRotationControl createBodyControl() {
        return new TyrannosaurusBodyRotationControl(this);
    }

    @Override
    public void travel(@NotNull Vec3 travelVec) {
        if (this.isKnockedOut() || this.getPose() == UP3Poses.KNOCKOUT.get() || this.getPose() == UP3Poses.REVIVE.get() || this.getPose() == UP3Poses.MAUL_FAIL.get()) {
            if (this.getNavigation().getPath() != null) {
                this.getNavigation().stop();
            }
            travelVec = Vec3.ZERO;
        }
        super.travel(travelVec);
    }

    @Override
    public boolean refuseToMove() {
        return (this.isKnockedOut() || this.getPose() == UP3Poses.MAUL_FAIL.get() || this.getPose() == UP3Poses.KNOCKOUT.get() || this.getPose() == UP3Poses.REVIVE.get()) && super.refuseToMove();
    }

    @Override
    public boolean isPushable() {
        return !this.isKnockedOut() && !this.isInSittingPose();
    }

    @Override
    public @NotNull EntityDimensions getDimensions(@NotNull Pose pose) {
        if (this.isKnockedOut()) return KNOCKED_OUT_DIMENSIONS.scale(this.getScale());
        else if (this.isInSittingPose()) return SITTING_DIMENSIONS.scale(this.getScale());
        else return super.getDimensions(pose);
    }

    private void stompEffect() {
        Vec3 groundedVec = UP2Math.getGroundBelowPosition(level(), new Vec3(this.getRandomX(2), this.getY() + 0.25F, this.getRandomZ(2)));
        BlockPos ground = BlockPos.containing(groundedVec.subtract(0, 0.5F, 0));
        BlockState state = this.level().getBlockState(ground);
        for (int i = 0; i <= (this.getRandom().nextInt(50) + 80); i++) {
            this.level().addParticle(new BlockParticleOption(ParticleTypes.BLOCK, state), true, this.getRandomX(2), this.getY() + 0.25F, this.getRandomZ(2), 0.0D, 0.0D, 0.0D);
        }
    }

    @Override
    public void handleEntityEvent(byte id) {
        if (id == 39) {
            this.roarEffect();
        }
        if (id == 40) {
            this.stompEffect();
        }
        super.handleEntityEvent(id);
    }

    public boolean isWithinYRange(LivingEntity target) {
        if (target == null) {
            return false;
        }
        return Math.abs(target.getY() - this.getY()) < 2;
    }

    public boolean canPickUpTarget(LivingEntity target) {
        if (target == null) {
            return false;
        }
        if (target.getType().is(AP2EntityTags.TYRANNOSAURUS_CANT_PICK_UP)) {
            return false;
        }
        return (target.getBbWidth() < 2.6F && target.getBbHeight() < 4.5F) || target.getType().is(AP2EntityTags.TYRANNOSAURUS_CAN_PICK_UP);
    }

    public double getChaseSpeed() {
        return this.isAngry() ? 2.25D : 2.0D;
    }

    public void roar() {
        if (this.isAlive()) {
            this.level().broadcastEntityEvent(this, (byte) 39);
            this.addEffect(new MobEffectInstance(AP2MobEffects.TYRANT_RAMPAGE.get(), 600, 0));
            this.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 600, 4));
            this.gameEvent(GameEvent.ENTITY_ROAR);
        }
    }

    private void roarEffect() {
        for(int i = 0; i < 10; ++i) {
            double d0 = this.random.nextGaussian() * 0.02D;
            double d1 = this.random.nextGaussian() * 0.02D;
            double d2 = this.random.nextGaussian() * 0.02D;
            this.level().addParticle(ParticleTypes.ANGRY_VILLAGER, this.getRandomX(1.0D), this.getRandomY() + 1.0D, this.getRandomZ(1.0D), d0, d1, d2);
        }
    }

    @Override
    public boolean killedEntity(@NotNull ServerLevel level, @NotNull LivingEntity victim) {
        this.heal(20);
        return super.killedEntity(level, victim);
    }

    @Override
    public boolean isInSitPoseTransition() {
        long l = this.getSitPoseTime();
        return l < (long) (this.isMobSitting() ? 20 : 30);
    }

    @Override
    public boolean isVisuallySitting() {
        return this.isMobSitting() && this.getSitPoseTime() < 20L && this.getSitPoseTime() >= 0L;
    }

    @Override
    public void tick() {
        super.tick();

        if (this.getPose() == UP3Poses.MAULING.get() && this.getHeldMobId() != -1) {
            this.positionHeldMob();
        }

        if (screenShakeAmount > 0) screenShakeAmount = Math.max(0, screenShakeAmount - 0.34F);

        if (this.getPose() == Pose.STANDING && !this.level().isClientSide) {
            if (biteCooldown > 0) biteCooldown--;
            if (!this.isInWaterOrBubble()) {
                if (roarCooldown > 0) roarCooldown--;
                if (stompCooldown > 0) stompCooldown--;
                if (tackleCooldown > 0) tackleCooldown--;
            }
        }

        if (!this.isKnockedOut() && this.onGround() && !this.isInFluidType() && this.walkAnimation.speed() > 0.1F && !this.isBaby()) {
            this.tickFootsteps();
        }

        this.lastStompX = this.getX();
        this.lastStompZ = this.getZ();
        this.tickPlayerBite();

        if (!this.isInWaterOrBubble() && this.getPose() == Pose.STANDING && !this.level().isClientSide) {
            if (this.getMaulCooldown() > 0) this.setMaulCooldown(this.getMaulCooldown() - 1);
        }

        this.setAngry(this.getHealth() < this.getMaxHealth() * 0.5 && !this.isBaby());
    }

    @Override
    public void setupAnimationCooldowns() {
        if (this.biteTicks > 0) biteTicks--;
        if (this.biteTicks == 0 && this.getPose() == UP2Poses.ATTACKING.get()) {
            this.biteCooldown = this.isAngry() ? 12 : 16;
            this.setPose(Pose.STANDING);
        }
        if (this.stompTicks > 0) stompTicks--;
        if (this.stompTicks == 0 && this.getPose() == UP3Poses.STOMPING.get()) {
            this.stompCooldown = 50 + this.getRandom().nextInt(50);
            this.setPose(Pose.STANDING);
        }

        if (this.roarTicks > 0) roarTicks--;
        if (this.roarTicks == 0 && this.getPose() == Pose.ROARING) {
            this.setPose(Pose.STANDING);
            this.roarCooldown = 200 + this.getRandom().nextInt(250);
        }

        if (this.maulStartTicks > 0) maulStartTicks--;
        if (this.maulStartTicks == 0 && this.getPose() == UP3Poses.MAUL_START.get()) this.setPose(UP3Poses.MAUL_CHARGE.get());
        if (this.maulTicks > 0) maulTicks--;
        if (this.maulTicks == 0 && this.getPose() == UP3Poses.MAULING.get()) this.setPose(Pose.STANDING);

        if (this.maulFailTicks > 0) maulFailTicks--;
        if (this.maulFailTicks == 0 && this.getPose() == UP3Poses.MAUL_FAIL.get()) this.setPose(Pose.STANDING);

        if (this.tackleTicks > 0) tackleTicks--;
        if (this.tackleTicks == 0 && this.getPose() == UP3Poses.TACKLING.get()) {
            this.setPose(Pose.STANDING);
            this.tackleCooldown = 80 + this.getRandom().nextInt(80);
        }

        if (this.knockoutTicks > 0) knockoutTicks--;
        if (this.knockoutTicks == 0 && this.getPose() == UP3Poses.KNOCKOUT.get()) {
            this.setPose(Pose.STANDING);
            this.setKnockedOut(true);
        }
        if (this.reviveTicks > 0) reviveTicks--;
        if (this.reviveTicks == 0 && this.getPose() == UP3Poses.REVIVE.get()) this.setPose(Pose.STANDING);
    }

    private void tickFootsteps() {
        float f = (float) Math.cos(this.walkAnimation.position() * 0.46F - 1.5F);
        if (Math.abs(f) < 0.2) {
            if (screenShakeAmount <= 0.3) {
                this.playSound(AP2SoundEvents.TYRANNOSAURUS_STEP.get(), 1.5F, 0.9F + this.getRandom().nextFloat() * 0.25F);
                UnusualPrehistory2.PROXY.screenShake(new ScreenShakeEvent(this.position(), 5, 1.5F, 10, false));
            }
            screenShakeAmount = 1F;
        }
    }

    @Override
    protected void actuallyHurt(@NotNull DamageSource source, float amount) {
        if (this.getHealth() - amount <= 0 && !this.isKnockedOut() && !this.isBaby() && !this.isPacified() && !source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
            this.knockout();
        }
        else super.actuallyHurt(source, amount);
    }

    public void knockout() {
        this.setHealth(20);
        this.setPose(UP3Poses.KNOCKOUT.get());
        this.setTarget(null);
        this.setAggressive(false);
        this.setAttackState(0);
        if (!collectedLoot) {
            populateKnockoutItems();
        }
        if (!knockoutItems.isEmpty()) {
            ItemStack currentStack = ItemStack.EMPTY;
            while (!knockoutItems.isEmpty() || !currentStack.isEmpty()) {
                if (currentStack.isEmpty()) {
                    currentStack = knockoutItems.remove(0);
                }
                if (currentStack.getCount() > 0) {
                    ItemStack one = currentStack.copy();
                    one.setCount(1);
                    currentStack.shrink(1);
                    spawnAtLocation(one);
                }
            }
        }
    }

    private void tickPlayerBite() {
        if (!this.level().isClientSide) {
            if (this.biteCooldown <= 0
                    && this.getPose() == UP2Poses.ATTACKING.get()
                    && this.hasControllingPassenger()) {
                if (biteTicks == 18) {
                    this.level().playSound(null, this, AP2SoundEvents.TYRANNOSAURUS_BITE.get(), SoundSource.PLAYERS, 2.0F, this.getVoicePitch());
                }
                if (biteTicks <= 15 && biteTicks > 13) {
                    this.biteNearbyEntities();
                    this.swing(InteractionHand.MAIN_HAND);
                }
            }
            return;
        }

        Player player = UnusualPrehistory2.PROXY.getClientSidePlayer();
        if (player != null
                && player.isPassengerOfSameVehicle(this)
                && UnusualPrehistory2.PROXY.isKeyDown(3)
                && this.getPose() != UP2Poses.ATTACKING.get()) {
            UP2Network.sendPacketToServer(new MountedEntityKeyPacket(this.getId(), player.getId(), 3));
        }
    }

    private void biteNearbyEntities() {
        List<LivingEntity> nearbyEntities = this.level().getNearbyEntities(LivingEntity.class, TargetingConditions.forCombat(), this, this.getBoundingBox().inflate(2));
        if (!nearbyEntities.isEmpty()) {
            LivingEntity entity = nearbyEntities.get(0);
            if (!entity.is(this) && !this.isAlliedTo(entity)) {
                entity.hurt(entity.damageSources().mobAttack(this), (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE));
                entity.knockback((float) this.getAttribute(Attributes.ATTACK_KNOCKBACK).getValue(), this.position().x - entity.getX(), this.position().z - entity.getZ());
                this.swing(InteractionHand.MAIN_HAND);
            }
        }
    }

    @Override
    public boolean isAlliedTo(@NotNull Entity entity) {
        if (entity instanceof Tyrannosaurus) {
            return this.getTeam() != null && this.getTeam().equals(entity.getTeam());
        }
        return super.isAlliedTo(entity);
    }

    @Override
    public boolean wantsToAttack(@NotNull LivingEntity living, @NotNull LivingEntity owner) {
        if (this.isKnockedOut() || this.getPose() == UP3Poses.KNOCKOUT.get() || this.getPose() == UP3Poses.REVIVE.get()) return false;
        else return super.wantsToAttack(living, owner);
    }

    private void positionHeldMob() {
        Entity entity = level().getEntity(this.getHeldMobId());
        if (entity != null) {
            if (maulTicks < 50) {
                Vec3 heldMobPos = this.getHeldMobPos();
                Vec3 minus = new Vec3(heldMobPos.x - entity.getX(), heldMobPos.y - entity.getY(), heldMobPos.z - entity.getZ());
                entity.setDeltaMovement(minus);
                if (maulTicks % 10 == 0) {
                    entity.hurt(damageSources().mobAttack(this), (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE) * 0.5F);
                }
            } else {
                entity.setDeltaMovement(entity.getDeltaMovement().scale(0.6F));
            }
        }
    }

    public Vec3 getHeldMobPos() {
        Vec3 jaw = new Vec3(0, -1.6F, 5.5F);
        if (this.getPose() == UP3Poses.MAULING.get()) {
            if (maulTicks < 50) {
                jaw = jaw.yRot(0.4F * (float) Math.cos(this.tickCount * 0.8F));
            }
        }
        Vec3 head = jaw.xRot(-this.getXRot() * ((float) Math.PI / 180F)).yRot(-this.getYHeadRot() * ((float) Math.PI / 180F));
        return this.getEyePosition().add(head);
    }

    @Override
    public void setupAnimationStates() {
        if (this.biteTicks == 0 && (this.bite1AnimationState.isStarted() || this.bite2AnimationState.isStarted())) {
            this.bite1AnimationState.stop();
            this.bite2AnimationState.stop();
        }
        if (this.stompTicks == 0 && (this.stompRightAnimationState.isStarted() || this.stompLeftAnimationState.isStarted())) {
            this.stompRightAnimationState.stop();
            this.stompLeftAnimationState.stop();
        }

        if (this.roarTicks == 0 && this.roarAnimationState.isStarted()) this.roarAnimationState.stop();
        if (this.knockoutTicks == 0 && this.knockoutAnimationState.isStarted()) this.knockoutAnimationState.stop();
        if (this.reviveTicks == 0 && this.reviveAnimationState.isStarted()) this.reviveAnimationState.stop();

        if (this.maulStartTicks == 0 && this.maulStartAnimationState.isStarted()) this.maulStartAnimationState.stop();
        if (this.maulTicks == 0 && this.maulAnimationState.isStarted()) this.maulAnimationState.stop();

        if (this.maulFailTicks == 0 && this.maulFailAnimationState.isStarted()) this.maulFailAnimationState.stop();

        if (this.tackleTicks == 0 && this.tackleAnimationState.isStarted()) this.tackleAnimationState.stop();

        this.idleAnimationState.animateWhen(this.canPlayIdleAnimation(), this.tickCount);
        this.shakeAnimationState.animateWhen(this.isShakingOff(), this.tickCount);
        this.knockedOutAnimationState.animateWhen(this.isKnockedOut(), this.tickCount);
        this.swimAnimationState.animateWhen(!this.isKnockedOut() && this.getPose() != UP3Poses.STOMPING.get() && this.getPose() != UP3Poses.MAUL_START.get() && this.getPose() != UP3Poses.MAULING.get() && this.getPose() != UP3Poses.MAUL_FAIL.get() && this.getPose() != UP3Poses.TACKLING.get() && this.isInWaterOrBubble(), this.tickCount);

        if (this.isMobVisuallySitting()) {
            this.sitEndAnimationState.stop();
            this.bite1AnimationState.stop();
            this.bite2AnimationState.stop();
            this.idleAnimationState.stop();
            this.stompLeftAnimationState.stop();
            this.stompRightAnimationState.stop();

            if (this.isVisuallySitting()) {
                this.sitStartAnimationState.startIfStopped(this.tickCount);
                this.sitAnimationState.stop();
            } else {
                this.sitStartAnimationState.stop();
                this.sitAnimationState.startIfStopped(this.tickCount);
            }
        } else {
            this.sitStartAnimationState.stop();
            this.sitAnimationState.stop();
            this.sitEndAnimationState.animateWhen(this.isInSitPoseTransition() && this.getSitPoseTime() >= 0L, this.tickCount);
        }
    }

    private boolean canPlayIdleAnimation() {
        return !this.isShakingOff() && !this.isKnockedOut() && this.getPose() != UP3Poses.STOMPING.get() && this.getPose() != UP3Poses.MAUL_START.get() && this.getPose() != UP3Poses.MAULING.get() && this.getPose() != UP3Poses.MAUL_FAIL.get() && this.getPose() != UP3Poses.TACKLING.get();
    }

    @Override
    public boolean canBeCollidedWith() {
        return this.isMobSitting() || this.isKnockedOut();
    }

    @Override
    public void calculateEntityAnimation(boolean flying) {
        float f1 = (float) Mth.length(this.getX() - this.lastStompX, 0, this.getZ() - this.lastStompZ);
        float walkSpeed = 4.0F;
        if (isVehicle()) {
            walkSpeed = 1.5F;
        }
        float f2 = Math.min(f1 * walkSpeed, 1.0F);
        walkAnimation.update(f2, 0.4F);
    }

    @Override
    public void onSyncedDataUpdated(@NotNull EntityDataAccessor<?> entityDataAccessor) {
        if (KNOCKED_OUT.equals(entityDataAccessor)) {
            this.refreshDimensions();
        }
        if (DATA_POSE.equals(entityDataAccessor)) {
            if (this.getPose() == UP2Poses.ATTACKING.get()) {
                this.biteTicks = 30;
                if (this.getRandom().nextBoolean()) this.bite1AnimationState.start(this.tickCount);
                else this.bite2AnimationState.start(this.tickCount);
            }
            else if (this.getPose() == UP3Poses.KNOCKOUT.get()) {
                this.knockoutTicks = 20;
                this.knockoutAnimationState.start(this.tickCount);
            }
            else if (this.getPose() == UP3Poses.REVIVE.get()) {
                this.reviveTicks = 60;
                this.reviveAnimationState.start(this.tickCount);
            }
            else if (this.getPose() == UP3Poses.STOMPING.get()) {
                this.stompTicks = 60;
                if (this.getRandom().nextBoolean()) this.stompRightAnimationState.start(this.tickCount);
                else this.stompLeftAnimationState.start(this.tickCount);
            }
            else if (this.getPose() == Pose.ROARING) {
                this.roarTicks = 80;
                this.roarAnimationState.start(this.tickCount);
            }
            else if (this.getPose() == UP3Poses.MAUL_START.get()) {
                this.maulStartTicks = 30;
                this.maulStartAnimationState.start(this.tickCount);
            }
            else if (this.getPose() == UP3Poses.MAUL_CHARGE.get()) {
                this.maulStartAnimationState.stop();
                this.maulChargeAnimationState.start(this.tickCount);
            }
            else if (this.getPose() == UP3Poses.MAULING.get()) {
                this.maulTicks = 60;
                this.maulChargeAnimationState.stop();
                this.maulStartAnimationState.stop();
                this.maulAnimationState.start(this.tickCount);
            }
            else if (this.getPose() == UP3Poses.MAUL_FAIL.get()) {
                this.maulFailTicks = 60;
                this.maulChargeAnimationState.stop();
                this.maulStartAnimationState.stop();
                this.maulFailAnimationState.start(this.tickCount);
            }
            else if (this.getPose() == UP3Poses.TACKLING.get()) {
                this.tackleTicks = 60;
                this.tackleAnimationState.start(this.tickCount);
            }
            else if (this.getPose() == Pose.STANDING) {
                this.bite1AnimationState.stop();
                this.bite2AnimationState.stop();
                this.stompLeftAnimationState.stop();
                this.stompRightAnimationState.stop();
                this.maulStartAnimationState.stop();
                this.maulChargeAnimationState.stop();
                this.maulAnimationState.stop();
                this.tackleAnimationState.stop();
                this.maulFailAnimationState.stop();
            }
        }
        super.onSyncedDataUpdated(entityDataAccessor);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(KNOCKED_OUT, false);
        this.entityData.define(HELD_MOB_ID, -1);
        this.entityData.define(ANGRY, false);
        this.entityData.define(MAUL_CHARGING, false);
        this.entityData.define(SHAKING_OFF, false);
        this.entityData.define(MAUL_COOLDOWN, 200);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag compoundTag) {
        super.addAdditionalSaveData(compoundTag);
        compoundTag.putBoolean("KnockedOut", this.isKnockedOut());
        compoundTag.putInt("MaulCooldown", this.getMaulCooldown());
        compoundTag.putBoolean("Angry", this.isAngry());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag compoundTag) {
        super.readAdditionalSaveData(compoundTag);
        this.setKnockedOut(compoundTag.getBoolean("KnockedOut"));
        this.setMaulCooldown(compoundTag.getInt("MaulCooldown"));
        this.setAngry(compoundTag.getBoolean("Angry"));
    }

    public boolean isKnockedOut() {
        return this.entityData.get(KNOCKED_OUT);
    }

    public void setKnockedOut(boolean knockedOut) {
        this.entityData.set(KNOCKED_OUT, knockedOut);
    }

    public void setHeldMobId(int id) {
        this.entityData.set(HELD_MOB_ID, id);
    }

    public int getHeldMobId() {
        return this.entityData.get(HELD_MOB_ID);
    }

    public Entity getHeldMob() {
        int id = this.getHeldMobId();
        return id == -1 ? null : level().getEntity(id);
    }

    public void setAngry(boolean angry) {
        this.entityData.set(ANGRY, angry);
    }

    public boolean isAngry() {
        return this.entityData.get(ANGRY);
    }

    public void setMaulCharging(boolean charging) {
        this.entityData.set(MAUL_CHARGING, charging);
    }

    public boolean isMaulCharging() {
        return this.entityData.get(MAUL_CHARGING);
    }

    public boolean isShakingOff() {
        return this.entityData.get(SHAKING_OFF);
    }

    public void setShakingOff(boolean shakingOff) {
        this.entityData.set(SHAKING_OFF, shakingOff);
    }

    public void setMaulCooldown(int cooldown) {
        this.entityData.set(MAUL_COOLDOWN, cooldown);
    }

    public int getMaulCooldown() {
        return this.entityData.get(MAUL_COOLDOWN);
    }

    @Override
    public @Nullable AgeableMob getBreedOffspring(@NotNull ServerLevel serverLevel, @NotNull AgeableMob ageableMob) {
        return AP2Entities.TYRANNOSAURUS.get().create(serverLevel);
    }

    @Nullable
    @Override
    protected SoundEvent getAmbientSound() {
        return AP2SoundEvents.TYRANNOSAURUS_IDLE.get();
    }

    @Nullable
    @Override
    protected SoundEvent getHurtSound(@NotNull DamageSource damageSourceIn) {
        return AP2SoundEvents.TYRANNOSAURUS_HURT.get();
    }

    @Nullable
    @Override
    protected SoundEvent getDeathSound() {
        return AP2SoundEvents.TYRANNOSAURUS_DEATH.get();
    }

    @Override
    protected void playStepSound(@NotNull BlockPos pos, @NotNull BlockState state) {
    }

    @Override
    public int getAmbientSoundInterval() {
        return 200;
    }

    @Override
    public @NotNull InteractionResult mobInteract(Player player, @NotNull InteractionHand hand) {
        ItemStack itemstack = player.getItemInHand(hand);
        InteractionResult type = super.mobInteract(player, hand);

        if (!this.isTame() && this.isKnockedOut() && itemstack.is(Items.ENCHANTED_GOLDEN_APPLE)) {
            if (!player.getAbilities().instabuild) {
                itemstack.shrink(1);
            }
            this.gameEvent(GameEvent.ENTITY_INTERACT);
            this.tame(player);
            this.level().broadcastEntityEvent(this, (byte) 10);
            this.playSound(SoundEvents.ZOMBIE_VILLAGER_CONVERTED, this.getSoundVolume(), this.getVoicePitch() / (this.getRandom().nextFloat() * 0.4F + 0.8F));
            this.setPose(UP3Poses.REVIVE.get());
            this.setKnockedOut(false);
            this.setPacified(true);
            this.heal(220);
            return InteractionResult.SUCCESS;
        }
        return type;
    }

    @Override
    protected @NotNull Vec3 getRiddenInput(Player player, @NotNull Vec3 vec3) {
        float f = player.zza < 0.0F ? 0.5F : 1.0F;
        return this.refuseToMove() ? Vec3.ZERO : new Vec3(player.xxa * 0.35F, 0.0D, player.zza * 0.8F * f);
    }

    @Override
    protected void tickRidden(@NotNull Player player, @NotNull Vec3 vec3) {
        super.tickRidden(player, vec3);
        if (player.zza > 0.0F && this.isMobSitting() && !this.isInSitPoseTransition()) {
            this.stopSitting();
        }
        if (player.zza != 0 || player.xxa != 0) {
            this.setRot(player.getYRot(), player.getXRot() * 0.25F);
            this.setYHeadRot(player.getYHeadRot());
            this.setTarget(null);
        }
    }

    @Override
    protected float getRiddenSpeed(@NotNull Player rider) {
        return (float) (this.getAttributeValue(Attributes.MOVEMENT_SPEED));
    }

    @Override
    public LivingEntity getControllingPassenger() {
        Entity entity = this.getFirstPassenger();
        if (entity instanceof Player) {
            return (Player) entity;
        } else {
            return null;
        }
    }

    @Override
    public void positionRider(@NotNull Entity passenger, @NotNull MoveFunction moveFunction) {
        if (this.isPassengerOfSameVehicle(passenger) && passenger instanceof LivingEntity && !this.touchingUnloadedChunk()) {
            Vec3 seatOffset = new Vec3(0F, 0.6F, 0.2F).yRot((float) Math.toRadians(-this.yBodyRot));
            passenger.setYBodyRot(this.yBodyRot);
            passenger.fallDistance = 0.0F;
            moveFunction.accept(passenger, this.getX() + seatOffset.x, this.getY() + seatOffset.y + this.getPassengersRidingOffset(), this.getZ() + seatOffset.z);
        } else {
            super.positionRider(passenger, moveFunction);
        }
    }

    @Override
    public @NotNull Vec3 getDismountLocationForPassenger(@NotNull LivingEntity livingEntity) {
        return new Vec3(this.getX(), this.getBoundingBox().minY, this.getZ());
    }

    @Override
    protected void removePassenger(@NotNull Entity passenger) {
        super.removePassenger(passenger);
        if (!this.level().isClientSide) {
            if (this.getCommand() == 1 && !this.isMobSitting()) {
                this.startSitting();
            }
        }
    }

    @Override
    public boolean canOwnerCommand(Player ownerPlayer) {
        return ownerPlayer.isShiftKeyDown();
    }

    @Override
    public boolean canOwnerMount(Player player) {
        return !this.isBaby();
    }

    @Override
    public void onKeyPacket(Entity keyPresser, int type) {
        if (keyPresser.isPassengerOfSameVehicle(this)) {
            if (type == 3) {
                if (this.getPose() == Pose.STANDING && this.biteCooldown <= 0) {
                    this.setYHeadRot(keyPresser.getYHeadRot());
                    this.setXRot(keyPresser.getXRot());
                    this.setPose(UP2Poses.ATTACKING.get());
                }
            }
        }
    }

    private void populateKnockoutItems() {
        DamageSource damageSource = getLastDamageSource();
        if (damageSource != null) {
            LootTable loottable = this.level().getServer().getLootData().getLootTable(KNOCKOUT_LOOT);
            LootParams.Builder lootparams$builder = (new LootParams.Builder((ServerLevel) this.level())).withParameter(LootContextParams.THIS_ENTITY, this).withParameter(LootContextParams.ORIGIN, this.position()).withParameter(LootContextParams.DAMAGE_SOURCE, damageSource).withOptionalParameter(LootContextParams.KILLER_ENTITY, damageSource.getEntity()).withOptionalParameter(LootContextParams.DIRECT_KILLER_ENTITY, damageSource.getDirectEntity());
            if (this.lastHurtByPlayer != null) {
                lootparams$builder = lootparams$builder.withParameter(LootContextParams.LAST_DAMAGE_PLAYER, this.lastHurtByPlayer).withLuck(this.lastHurtByPlayer.getLuck());
            }
            LootParams lootparams = lootparams$builder.create(LootContextParamSets.ENTITY);
            loottable.getRandomItems(lootparams, this.getLootTableSeed(), knockoutItems::add);
        }
        this.collectedLoot = true;
    }

    private static final class TyrannosaurusIdleShakeGoal extends Goal {

        private final Tyrannosaurus tyrannosaurus;
        private int duration;
        private int nextShakeTick;

        private TyrannosaurusIdleShakeGoal(Tyrannosaurus tyrannosaurus) {
            this.tyrannosaurus = tyrannosaurus;
            this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
            this.nextShakeTick = tyrannosaurus.tickCount + 200 + tyrannosaurus.getRandom().nextInt(200);
        }

        @Override
        public boolean canUse() {
            return this.tyrannosaurus.tickCount >= this.nextShakeTick
                    && this.canStartShaking()
                    && this.tyrannosaurus.getRandom().nextInt(80) == 0;
        }

        @Override
        public void start() {
            this.duration = 105;
            this.nextShakeTick = this.tyrannosaurus.tickCount + 400 + this.tyrannosaurus.getRandom().nextInt(400);
            this.tyrannosaurus.setShakingOff(true);
            this.tyrannosaurus.getNavigation().stop();
        }

        @Override
        public boolean canContinueToUse() {
            return this.duration > 0 && this.tyrannosaurus.isShakingOff() && this.canContinueShaking();
        }

        @Override
        public void tick() {
            this.duration--;
            this.tyrannosaurus.getNavigation().stop();
        }

        @Override
        public void stop() {
            this.tyrannosaurus.setShakingOff(false);
        }

        private boolean canStartShaking() {
            return this.canContinueShaking()
                    && !this.tyrannosaurus.isRunning()
                    && !this.tyrannosaurus.isSprinting()
                    && this.tyrannosaurus.getNavigation().isDone()
                    && !this.tyrannosaurus.isShakingOff();
        }

        private boolean canContinueShaking() {
            return this.tyrannosaurus.isAlive()
                    && !this.tyrannosaurus.isBaby()
                    && !this.tyrannosaurus.isKnockedOut()
                    && this.tyrannosaurus.getPose() == Pose.STANDING
                    && this.tyrannosaurus.getTarget() == null
                    && this.tyrannosaurus.getAttackState() == 0
                    && !this.tyrannosaurus.isMaulCharging()
                    && !this.tyrannosaurus.isSitting()
                    && !this.tyrannosaurus.isOrderedToSit()
                    && !this.tyrannosaurus.isEepy()
                    && !this.tyrannosaurus.isInWaterOrBubble()
                    && !this.tyrannosaurus.isVehicle()
                    && !this.tyrannosaurus.isPassenger();
        }
    }

    private static class TyrannosaurusLookControl extends LookControl {

        private final Tyrannosaurus tyrannosaurus;

        public TyrannosaurusLookControl(Tyrannosaurus tyrannosaurus) {
            super(tyrannosaurus);
            this.tyrannosaurus = tyrannosaurus;
        }

        @Override
        public void tick() {
            if (!this.tyrannosaurus.isKnockedOut() ) super.tick();
        }
    }

    private static class TyrannosaurusBodyRotationControl extends BodyRotationControl {

        private static final int HISTORY_SIZE = 10;
        private static final double MOVE_THRESHOLD = 2.5E-7D;
        private final double[] historyX = new double[HISTORY_SIZE];
        private final double[] historyZ = new double[HISTORY_SIZE];
        private final Tyrannosaurus tyrannosaurus;
        private final float movingLag = 0.3F;
        private final float headLag = 0.2F;
        private final float stillLag = 0.05F;
        private final float bodyMax = 45.0F;
        private final float headMax = 22.5F;

        public TyrannosaurusBodyRotationControl(Tyrannosaurus tyrannosaurus) {
            super(tyrannosaurus);
            this.tyrannosaurus = tyrannosaurus;
        }

        @Override
        public void clientTick() {
            if (this.tyrannosaurus.isKnockedOut()) {
                return;
            }

            for (int i = HISTORY_SIZE - 1; i > 0; i--) {
                this.historyX[i] = this.historyX[i - 1];
                this.historyZ[i] = this.historyZ[i - 1];
            }
            this.historyX[0] = this.tyrannosaurus.getX();
            this.historyZ[0] = this.tyrannosaurus.getZ();

            double dx = mean(this.historyX, 0) - mean(this.historyX, HISTORY_SIZE / 2);
            double dz = mean(this.historyZ, 0) - mean(this.historyZ, HISTORY_SIZE / 2);
            double distanceSquared = dx * dx + dz * dz;

            if (this.tyrannosaurus.getTarget() != null) {
                double tx = this.tyrannosaurus.getTarget().getX() - this.tyrannosaurus.getX();
                double tz = this.tyrannosaurus.getTarget().getZ() - this.tyrannosaurus.getZ();
                float angle = (float) (Mth.atan2(tz, tx) * (180.0F / Math.PI)) - 90.0F;
                this.tyrannosaurus.yBodyRot = approach(this.tyrannosaurus.yBodyRot, angle, this.movingLag, this.bodyMax);
                this.tyrannosaurus.yHeadRot = approach(this.tyrannosaurus.yHeadRot, angle, this.headLag, this.headMax);
            } else if (distanceSquared > MOVE_THRESHOLD) {
                float angle = (float) (Math.toDegrees(Math.atan2(dz, dx)) - 90.0D);
                this.tyrannosaurus.yBodyRot = approach(this.tyrannosaurus.yBodyRot, angle, this.movingLag, this.bodyMax);
                this.tyrannosaurus.yHeadRot = approach(this.tyrannosaurus.yHeadRot, this.tyrannosaurus.yBodyRot, this.headLag, this.headMax);
            } else {
                this.tyrannosaurus.yBodyRot = approach(this.tyrannosaurus.yBodyRot, this.tyrannosaurus.yHeadRot, this.stillLag, this.bodyMax);
            }

            float difference = Mth.wrapDegrees(this.tyrannosaurus.yHeadRot - this.tyrannosaurus.yBodyRot);
            this.tyrannosaurus.yHeadRot = this.tyrannosaurus.yBodyRot + Mth.clamp(difference, -this.headMax, this.headMax);
        }

        private static double mean(double[] values, int start) {
            double total = 0.0D;
            for (int i = 0; i < HISTORY_SIZE / 2; i++) {
                total += values[start + i];
            }
            return total / (HISTORY_SIZE / 2);
        }

        private static float approach(float current, float target, float factor, float limit) {
            float difference = Mth.clamp(Mth.wrapDegrees(target - current), -limit, limit);
            return current + difference * factor;
        }
    }
}
