package com.barlinc.unusual_prehistory.entity.mob.mesozoic;

import com.barlinc.unusual_prehistory.entity.ai.goals.LargeBabyPanicGoal;
import com.barlinc.unusual_prehistory.entity.ai.navigation.SmoothGroundNavigation;
import com.barlinc.unusual_prehistory.entity.mob.base.PrehistoricMob;
import com.barlinc.unusual_prehistory.entity.utils.ButtonPressingMob;
import com.barlinc.unusual_prehistory.registry.UP2Entities;
import com.barlinc.unusual_prehistory.registry.UP2Items;
import com.barlinc.unusual_prehistory.registry.UP2SoundEvents;
import com.barlinc.unusual_prehistory.registry.tags.UP2ItemTags;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.core.object.PlayState;
import software.bernie.geckolib.util.GeckoLibUtil;
import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.FollowParentGoal;
import net.minecraft.world.entity.ai.goal.MoveToBlockGoal;
import net.minecraft.world.entity.ai.goal.OpenDoorGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.util.LandRandomPos;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.ForgeEventFactory;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;

public class Velociraptor extends PrehistoricMob implements ButtonPressingMob, GeoEntity {
    private static final EntityDataAccessor<Integer> APPEARANCE_VARIANT =
            SynchedEntityData.defineId(Velociraptor.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> POKE_VARIANT =
            SynchedEntityData.defineId(Velociraptor.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> POKE_TICKS =
            SynchedEntityData.defineId(Velociraptor.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> SIT_TRANSITION =
            SynchedEntityData.defineId(Velociraptor.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> SIT_TRANSITION_START =
            SynchedEntityData.defineId(Velociraptor.class, EntityDataSerializers.INT);

    private int pushButtonCooldown;
    private final AnimatableInstanceCache animatableCache = GeckoLibUtil.createInstanceCache(this);

    public Velociraptor(EntityType<? extends PrehistoricMob> entityType, Level level) {
        super(entityType, level);
        this.setMaxUpStep(1.25F);
        this.refreshDimensions();
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 16.0D)
                .add(Attributes.ATTACK_DAMAGE, 5.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.22D)
                .add(Attributes.FOLLOW_RANGE, 32.0D);
    }


    private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("animation.velociraptor.idle");
    private static final RawAnimation WALK = RawAnimation.begin().thenLoop("animation.velociraptor.walk");
    private static final RawAnimation RUN = RawAnimation.begin().thenLoop("animation.velociraptor.run");
    private static final RawAnimation SWIM = RawAnimation.begin().thenLoop("animation.velociraptor.swim");
    private static final RawAnimation JUMP = RawAnimation.begin().thenLoop("animation.velociraptor.jump");
    private static final RawAnimation SLEEP = RawAnimation.begin().thenLoop("animation.velociraptor.sleep");
    private static final RawAnimation SIT = RawAnimation.begin().thenLoop("animation.velociraptor.sit");

    private static final RawAnimation LOOKOUT_1 = RawAnimation.begin().thenPlay("animation.velociraptor.lookout_blend1");
    private static final RawAnimation LOOKOUT_2 = RawAnimation.begin().thenPlay("animation.velociraptor.lookout_blend2");
    private static final RawAnimation CHATTER = RawAnimation.begin().thenPlay("animation.velociraptor.chatter_blend");
    private static final RawAnimation SCRATCH_1 = RawAnimation.begin().thenPlay("animation.velociraptor.scratch_blend1");
    private static final RawAnimation SCRATCH_2 = RawAnimation.begin().thenPlay("animation.velociraptor.scratch_blend2");
    private static final RawAnimation PREEN_1 = RawAnimation.begin().thenPlay("animation.velociraptor.preen1");
    private static final RawAnimation PREEN_2 = RawAnimation.begin().thenPlay("animation.velociraptor.preen2");

    private static final RawAnimation POKE_1 = RawAnimation.begin().thenPlay("animation.velociraptor.poke_blend1");
    private static final RawAnimation POKE_2 = RawAnimation.begin().thenPlay("animation.velociraptor.poke_blend2");
    private static final RawAnimation POKE_3 = RawAnimation.begin().thenPlay("animation.velociraptor.poke_blend3");
    private static final RawAnimation BITE = RawAnimation.begin().thenPlay("animation.velociraptor.bite_blend");
    private static final RawAnimation KICK = RawAnimation.begin().thenPlay("animation.velociraptor.kick");
    private static final RawAnimation SIT_START = RawAnimation.begin().thenPlayAndHold("animation.velociraptor.sit_start");
    private static final RawAnimation SIT_END = RawAnimation.begin().thenPlayAndHold("animation.velociraptor.sit_end");

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "movement", 4, state -> {
            if (this.isEepy()) {
                return state.setAndContinue(SLEEP);
            }
            if (this.getSitTransition() == 1) {
                return state.setAndContinue(SIT_START);
            }
            if (this.getSitTransition() == 2) {
                return state.setAndContinue(SIT_END);
            }
            if (this.isSitting()) {
                return state.setAndContinue(SIT);
            }
            if (this.isInWater()) {
                return state.setAndContinue(SWIM);
            }
            if (!this.onGround()) {
                return state.setAndContinue(JUMP);
            }
            if (state.isMoving()) {
                if (this.isRunning() || this.isSprinting()) {
                    return state.setAndContinue(RUN);
                }
                return state.setAndContinue(WALK);
            }
            return state.setAndContinue(IDLE);
        }));

        controllers.add(new AnimationController<>(this, "idle_actions", 3, state -> {
            if (this.isRunning() && this.onGround()) {
                return PlayState.STOP;
            }
            return switch (this.getIdleState()) {
                case 1 -> state.setAndContinue(LOOKOUT_1);
                case 2 -> state.setAndContinue(LOOKOUT_2);
                case 3 -> state.setAndContinue(CHATTER);
                case 4 -> state.setAndContinue(SCRATCH_1);
                case 5 -> state.setAndContinue(SCRATCH_2);
                case 6 -> state.setAndContinue(PREEN_1);
                case 7 -> state.setAndContinue(PREEN_2);
                default -> PlayState.STOP;
            };
        }));

        AnimationController<Velociraptor> actions = new AnimationController<>(this, "actions", 0,
                state -> state.getController().isPlayingTriggeredAnimation() ? PlayState.CONTINUE : PlayState.STOP)
                .triggerableAnim("poke_1", POKE_1)
                .triggerableAnim("poke_2", POKE_2)
                .triggerableAnim("poke_3", POKE_3)
                .triggerableAnim("bite", BITE)
                .triggerableAnim("kick", KICK)
                .receiveTriggeredAnimations()
                .setSoundKeyframeHandler(event -> {
                    String soundName = event.getKeyframeData().getSound();
                    SoundEvent sound = switch (soundName) {
                        case "velociraptor_bite" -> UP2SoundEvents.VELOCIRAPTOR_ATTACK.get();
                        case "velociraptor_kick" -> UP2SoundEvents.VELOCIRAPTOR_KICK.get();
                        default -> null;
                    };
                    if (sound != null) {
                        Velociraptor entity = event.getAnimatable();
                        entity.level().playLocalSound(entity.getX(), entity.getY(), entity.getZ(),
                                sound, entity.getSoundSource(), 0.4F, entity.getVoicePitch(), false);
                    }
                });
        controllers.add(actions);
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.animatableCache;
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new VelociraptorAttackGoal(this));
        this.goalSelector.addGoal(2, new VelociraptorIdleGoal(this));
        this.goalSelector.addGoal(3, new LargeBabyPanicGoal(this, 2.0D, 10, 4));
        this.goalSelector.addGoal(3, new VelociraptorOpenDoorGoal(this));
        this.goalSelector.addGoal(4, new VelociraptorButtonGoal(this, 0.5D, 5, 2));
        this.goalSelector.addGoal(4, new WaterAvoidingRandomStrollGoal(this, 1.0D, 30));
        this.goalSelector.addGoal(5, new FollowParentGoal(this, 1.1D));
        this.goalSelector.addGoal(6, new VelociraptorFleeGoal(this));

        this.targetSelector.addGoal(4, new HurtByTargetGoal(this, Velociraptor.class).setAlertOthers());
        this.targetSelector.addGoal(8, new HurtByTargetGoal(this));
    }

    @Override
    public boolean isFood(ItemStack stack) {
        return stack.is(UP2ItemTags.DROMAEOSAURUS_FOOD);
    }

    @Override
    protected @NotNull PathNavigation createNavigation(@NotNull Level level) {
        SmoothGroundNavigation navigation = new SmoothGroundNavigation(this, level);
        navigation.setCanOpenDoors(true);
        return navigation;
    }

    

    @Override
    public void tick() {
        super.tick();
        if (!this.level().isClientSide) {
            if (this.pushButtonCooldown > 0) {
                this.pushButtonCooldown--;
            }
            if (this.getPokeTicks() > 0) {
                this.entityData.set(POKE_TICKS, this.getPokeTicks() - 1);
            }
            if (this.getSitTransition() != 0 && this.tickCount - this.getSitTransitionStart() >= 20) {
                this.entityData.set(SIT_TRANSITION, 0);
            }

            double desiredSpeed = this.isRunning() ? 0.4D : 0.22D;
            var speed = this.getAttribute(Attributes.MOVEMENT_SPEED);
            if (speed != null && Math.abs(speed.getBaseValue() - desiredSpeed) > 1.0E-5D) {
                speed.setBaseValue(desiredSpeed);
            }

            LivingEntity target = this.getTarget();
            if (target != null && target.isAlive()
                    && !(target instanceof Player player && player.isCreative())
                    && this.getHealth() < this.getMaxHealth() * 0.25F
                    && target instanceof Mob mob) {
                mob.setTarget(null);
                mob.setLastHurtByMob(null);
                mob.setLastHurtMob(null);
            }
        }
    }

    @Override
    public void aiStep() {
        super.aiStep();
        Vec3 movement = this.getDeltaMovement();
        if (!this.onGround() && !this.isInWaterOrBubble() && movement.y < 0.0D) {
            this.setDeltaMovement(movement.multiply(1.0D, 0.75D, 1.0D));
            if (this.getMovementEmission().emitsEvents()) {
                this.gameEvent(GameEvent.FLAP);
            }
        }
    }

    @Override
    public void customServerAiStep() {
        if (this.getMoveControl().hasWanted()) {
            this.setSprinting(this.getMoveControl().getSpeedModifier() >= 1.25D);
        } else {
            this.setSprinting(false);
        }
        super.customServerAiStep();
    }

    @Override
    public void travel(@NotNull Vec3 travelVector) {
        if (this.refuseToMove() && this.onGround()) {
            if (this.getNavigation().getPath() != null) {
                this.getNavigation().stop();
            }
            travelVector = travelVector.multiply(0.0D, 1.0D, 0.0D);
        }
        super.travel(travelVector);
    }

    @Override
    public boolean refuseToMove() {
        int idle = this.getIdleState();
        return super.refuseToMove() || idle == 1 || idle == 2 || idle == 6 || idle == 7;
    }

    

    @Override
    public boolean causeFallDamage(float fallDistance, float multiplier, @NotNull net.minecraft.world.damagesource.DamageSource source) {
        return false;
    }

    @Override
    public float getSoundVolume() {
        return this.isBaby() ? 0.65F : 0.8F;
    }

    @Override
    protected void playStepSound(@NotNull BlockPos pos, @NotNull BlockState state) {
        this.playSound(SoundEvents.CHICKEN_STEP, 0.15F, 1.0F);
    }

    

    @Override
    protected @Nullable SoundEvent getAmbientSound() {
        return UP2SoundEvents.VELOCIRAPTOR_IDLE.get();
    }

    @Override
    protected @Nullable SoundEvent getHurtSound(@NotNull net.minecraft.world.damagesource.DamageSource source) {
        return UP2SoundEvents.VELOCIRAPTOR_HURT.get();
    }

    @Override
    protected @Nullable SoundEvent getDeathSound() {
        return UP2SoundEvents.VELOCIRAPTOR_DEATH.get();
    }

    

    public int getPokeVariant() {
        return this.entityData.get(POKE_VARIANT);
    }

    public int getPokeTicks() {
        return this.entityData.get(POKE_TICKS);
    }

    public int getSitTransition() {
        return this.entityData.get(SIT_TRANSITION);
    }

    public int getSitTransitionStart() {
        return this.entityData.get(SIT_TRANSITION_START);
    }

    private void playPawSwipe() {
        if (this.level().isClientSide) {
            return;
        }
        int variant = this.getRandom().nextInt(2) + 1;
        this.entityData.set(POKE_VARIANT, variant);
        this.entityData.set(POKE_TICKS, 10);
        this.triggerAnim("actions", "poke_" + variant);
    }

    @Override
    public void pressButton() {
        this.playPawSwipe();
    }

    @Override
    public void setSitting(boolean sitting) {
        boolean changed = this.isSitting() != sitting;
        super.setSitting(sitting);
        if (changed && !this.level().isClientSide) {
            this.entityData.set(SIT_TRANSITION, sitting ? 1 : 2);
            this.entityData.set(SIT_TRANSITION_START, this.tickCount);
        }
    }

    public int getAppearanceVariant() {
        return this.entityData.get(APPEARANCE_VARIANT);
    }

    public void setAppearanceVariant(int variant) {
        this.entityData.set(APPEARANCE_VARIANT, Math.floorMod(variant, 3));
    }

    @Override
    public boolean canPushButton() {
        return this.pushButtonCooldown <= 0;
    }

    public int getPushButtonCooldown() {
        return this.pushButtonCooldown;
    }

    @Override
    public void setPushButtonCooldown(int cooldown) {
        this.pushButtonCooldown = cooldown;
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("VelociraptorButtonCooldown", this.pushButtonCooldown);
        tag.putInt("VelociraptorVariant", this.getAppearanceVariant());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.pushButtonCooldown = tag.getInt("VelociraptorButtonCooldown");
        this.setAppearanceVariant(tag.getInt("VelociraptorVariant"));
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(APPEARANCE_VARIANT, 0);
        this.entityData.define(POKE_VARIANT, 1);
        this.entityData.define(POKE_TICKS, 0);
        this.entityData.define(SIT_TRANSITION, 0);
        this.entityData.define(SIT_TRANSITION_START, 0);
    }

    @Override
    public SpawnGroupData finalizeSpawn(@NotNull ServerLevelAccessor level, @NotNull DifficultyInstance difficulty,
                                        @NotNull MobSpawnType spawnType, @Nullable SpawnGroupData spawnData,
                                        @Nullable CompoundTag compoundTag) {
        SpawnGroupData data = super.finalizeSpawn(level, difficulty, spawnType, spawnData, compoundTag);
        boolean hasExplicitVariant = compoundTag != null && compoundTag.contains("VelociraptorVariant", Tag.TAG_INT);
        if (hasExplicitVariant) {
            this.setAppearanceVariant(compoundTag.getInt("VelociraptorVariant"));
        } else {
            int roll = this.getRandom().nextInt(100);
            this.setAppearanceVariant(roll <= 30 ? 1 : roll <= 60 ? 2 : 0);
        }
        return data;
    }

    @Override
    @Nullable
    public AgeableMob getBreedOffspring(@NotNull ServerLevel level, @NotNull AgeableMob partner) {
        Velociraptor child = UP2Entities.VELOCIRAPTOR.get().create(level);
        if (child != null) {
            child.setAppearanceVariant(this.getAppearanceVariant());
        }
        return child;
    }

    public static boolean canSpawn(EntityType<Velociraptor> entityType, LevelAccessor level,
                                   MobSpawnType spawnType, BlockPos pos, RandomSource random) {
        return Animal.checkAnimalSpawnRules(entityType, level, spawnType, pos, random);
    }

    private static final class VelociraptorIdleGoal extends net.minecraft.world.entity.ai.goal.Goal {
        private final Velociraptor mob;
        private int selectedState;
        private int playTicks;
        private int cooldownTicks;

        private VelociraptorIdleGoal(Velociraptor mob) {
            this.mob = mob;
        }

        @Override
        public boolean canUse() {
            boolean canStart = !this.mob.isRunning() && !this.mob.isSprinting()
                    && !this.mob.isInWater() && this.mob.onGround();
            if (this.playTicks >= 60) {
                return false;
            }
            boolean cooldownReady = this.cooldownTicks-- < 0;
            if (!cooldownReady || !canStart) {
                return false;
            }
            int roll = this.mob.getRandom().nextInt(72);
            this.selectedState = roll < 10 ? 1 : roll < 20 ? 2 : roll < 32 ? 3
                    : roll < 43 ? 4 : roll < 54 ? 5 : roll < 63 ? 6 : 7;
            boolean affectsAi = this.selectedState == 1 || this.selectedState == 2
                    || this.selectedState == 6 || this.selectedState == 7;
            this.setFlags(affectsAi ? EnumSet.of(Flag.MOVE, Flag.LOOK) : EnumSet.noneOf(Flag.class));
            return true;
        }

        @Override
        public void start() {
            this.mob.setIdleState(this.selectedState);
        }

        @Override
        public void tick() {
            this.playTicks++;
        }

        @Override
        public boolean canContinueToUse() {
            return this.playTicks < 60;
        }

        @Override
        public void stop() {
            this.mob.setIdleState(0);
            this.cooldownTicks = 150;
            this.playTicks = 0;
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }
    }

    private static final class VelociraptorAttackGoal extends net.minecraft.world.entity.ai.goal.Goal {
        private final Velociraptor mob;
        private int animationTicks;
        private int pounceCooldown;

        private VelociraptorAttackGoal(Velociraptor mob) {
            this.mob = mob;
            this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
        }

        @Override
        public boolean canUse() {
            return this.canAttackTarget();
        }

        @Override
        public boolean canContinueToUse() {
            return this.canAttackTarget();
        }

        private boolean canAttackTarget() {
            LivingEntity target = this.mob.getTarget();
            return target != null && target.isAlive()
                    && this.mob.getHealth() > this.mob.getMaxHealth() * 0.25F;
        }

        @Override
        public void start() {
            this.mob.setRunning(!this.mob.isVehicle());
            this.mob.setAttackState(0);
            this.animationTicks = 0;
            this.pounceCooldown = 0;
        }

        @Override
        public void stop() {
            this.mob.setRunning(false);
            this.mob.setAttackState(0);
            this.animationTicks = 0;
        }

        @Override
        public void tick() {
            LivingEntity target = this.mob.getTarget();
            if (target == null || !target.isAlive()) {
                return;
            }

            this.mob.lookAt(EntityAnchorArgument.Anchor.EYES, target.getEyePosition());
            double distance = this.mob.distanceToSqr(target);

            if (this.mob.getAttackState() == 21) {
                this.mob.getNavigation().moveTo(target, 1.0D);
                this.tickBite(target);
            } else if (this.mob.getAttackState() == 22) {
                this.tickKick(target);
            } else {
                this.pounceCooldown = Math.max(this.pounceCooldown - 1, 0);
                this.mob.getLookControl().setLookAt(target, 30.0F, 30.0F);
                this.mob.getNavigation().moveTo(target, 1.0D);

                if (distance <= 10.0D) {
                    boolean bite = this.mob.getRandom().nextInt(100) + 1 <= 75;
                    this.mob.setAttackState(bite ? 21 : 22);
                    this.mob.triggerAnim("actions", bite ? "bite" : "kick");
                    this.animationTicks = 0;
                } else if (this.pounceCooldown <= 0) {
                    this.pounce(target);
                }
            }
        }

        private void tickBite(LivingEntity target) {
            this.animationTicks++;
            if (this.animationTicks == 9) {
                this.applyPivotedHitbox(target, 0.25D, -0.15D, 0.2D, 1.0F, 0.1F);
            }
            if (this.animationTicks >= 15) {
                this.animationTicks = 0;
                this.mob.setAttackState(0);
            }
        }

        private void tickKick(LivingEntity target) {
            this.animationTicks++;
            if (this.animationTicks == 15) {
                this.applyPivotedHitbox(target, 0.3D, -0.15D, 0.2D, 1.25F, 0.15F);
            }
            if (this.animationTicks >= 40) {
                this.animationTicks = 0;
                this.mob.setAttackState(0);
            }
        }

        private void applyPivotedHitbox(LivingEntity target, double width, double height, double length,
                                        float damageMultiplier, float knockback) {
            double angle = Math.toRadians(this.mob.getYRot());
            double offsetX = 0.0D;
            double offsetZ = 1.15D;
            double rotatedX = offsetX * Math.cos(angle) - offsetZ * Math.sin(angle);
            double rotatedZ = offsetX * Math.sin(angle) + offsetZ * Math.cos(angle);
            BlockPos hitboxOrigin = BlockPos.containing(
                    this.mob.getX() + rotatedX,
                    this.mob.getY() + 0.5D,
                    this.mob.getZ() + rotatedZ);
            AABB hitbox = new AABB(hitboxOrigin).inflate(width, height, length);

            for (LivingEntity candidate : this.mob.level().getEntitiesOfClass(LivingEntity.class, hitbox)) {
                if (candidate != this.mob && candidate == target) {
                    float damage = (float) (this.mob.getAttributeValue(Attributes.ATTACK_DAMAGE) * damageMultiplier);
                    candidate.hurt(this.mob.damageSources().mobAttack(this.mob), damage);
                    candidate.setLastHurtByMob(this.mob);
                    candidate.knockback(knockback,
                            this.mob.getX() - candidate.getX(),
                            this.mob.getZ() - candidate.getZ());
                }
            }
        }

        private void pounce(LivingEntity target) {
            Vec3 difference = new Vec3(target.getX() - this.mob.getX(),
                    target.getY() - this.mob.getY() + 1.25D,
                    target.getZ() - this.mob.getZ());
            Vec3 velocity = difference.multiply(0.5D, 0.4D, 0.5D).add(0.0D, 0.45D, 0.0D).normalize();
            this.mob.setDeltaMovement(velocity);
            this.mob.hasImpulse = true;
            this.pounceCooldown = this.mob.getRandom().nextInt(25) + 50;
        }
    }

    private static final class VelociraptorFleeGoal extends net.minecraft.world.entity.ai.goal.Goal {
        private final Velociraptor mob;
        private Vec3 destination;

        private VelociraptorFleeGoal(Velociraptor mob) {
            this.mob = mob;
            this.setFlags(EnumSet.of(Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            if (this.mob.getLastHurtByMob() == null
                    || this.mob.getHealth() > this.mob.getMaxHealth() * 0.25F) {
                return false;
            }
            this.destination = LandRandomPos.getPos(this.mob, 24, 8);
            return this.destination != null;
        }

        @Override
        public void start() {
            this.mob.getNavigation().moveTo(this.destination.x, this.destination.y, this.destination.z, 1.0D);
            this.mob.setRunning(true);
        }

        @Override
        public boolean canContinueToUse() {
            return !this.mob.getNavigation().isDone();
        }

        @Override
        public void stop() {
            this.mob.setRunning(false);
            this.destination = null;
        }
    }

    private static final class VelociraptorOpenDoorGoal extends OpenDoorGoal {
        private final Velociraptor mob;

        private VelociraptorOpenDoorGoal(Velociraptor mob) {
            super(mob, true);
            this.mob = mob;
        }

        @Override
        public void start() {
            super.start();
            this.mob.playPawSwipe();
        }
    }

    private static final class VelociraptorButtonGoal extends MoveToBlockGoal {
        private final Velociraptor mob;
        private int ticksWaited;

        private VelociraptorButtonGoal(Velociraptor mob, double speedModifier, int searchRange, int verticalSearchRange) {
            super(mob, speedModifier, searchRange, verticalSearchRange);
            this.mob = mob;
        }

        @Override
        public boolean canUse() {
            return this.mob.canPushButton() && super.canUse();
        }

        @Override
        public boolean canContinueToUse() {
            return super.canContinueToUse() && this.mob.canPushButton();
        }

        @Override
        public void start() {
            super.start();
            this.ticksWaited = 0;
        }

        @Override
        public void stop() {
            super.stop();
            this.mob.setPushButtonCooldown(5000);
        }

        @Override
        public void tick() {
            this.ticksWaited++;
            float roll = this.mob.getRandom().nextFloat();
            if (this.isReachedTarget()) {
                if (this.ticksWaited >= 60) {
                    this.onReachedTarget();
                    if (roll <= 0.05F) {
                        this.mob.spawnAtLocation(UP2Items.VELOCIRAPTOR_FEATHER.get());
                    }
                }
            } else if (roll < 0.05F) {
                this.mob.playSound(UP2SoundEvents.VELOCIRAPTOR_SEARCH.get(), 0.15F, 1.0F);
            }
            super.tick();
        }

        @Override
        protected boolean isReachedTarget() {
            double x = this.mob.getX() - (this.blockPos.getX() + 0.5D);
            double y = this.mob.getEyeY() - (this.blockPos.getY() + 0.5D);
            double z = this.mob.getZ() - (this.blockPos.getZ() + 0.5D);
            return x * x + y * y + z * z < 1.5D;
        }

        protected void onReachedTarget() {
            if (ForgeEventFactory.getMobGriefingEvent(this.mob.level(), this.mob)) {
                BlockState state = this.mob.level().getBlockState(this.blockPos);
                if (state.getBlock() instanceof ButtonBlock && !state.getValue(ButtonBlock.POWERED)) {
                    this.mob.pressButton();
                    ((ButtonBlock) state.getBlock()).use(state, this.mob.level(), this.blockPos, null, null, null);
                    this.stop();
                }
            }
            this.ticksWaited = 0;
        }

        @Override
        protected @NotNull BlockPos getMoveToTarget() {
            return this.blockPos;
        }

        @Override
        protected boolean isValidTarget(LevelReader level, @NotNull BlockPos pos) {
            BlockState state = level.getBlockState(pos);
            return state.getBlock() instanceof ButtonBlock && !state.getValue(ButtonBlock.POWERED);
        }
    }
}
