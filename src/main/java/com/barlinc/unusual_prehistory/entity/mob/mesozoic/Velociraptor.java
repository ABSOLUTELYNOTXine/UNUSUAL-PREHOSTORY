package com.barlinc.unusual_prehistory.entity.mob.mesozoic;

import com.barlinc.unusual_prehistory.entity.ai.goals.LargeBabyPanicGoal;
import com.barlinc.unusual_prehistory.entity.ai.goals.SleepingGoal;
import com.barlinc.unusual_prehistory.entity.ai.navigation.SmoothGroundNavigation;
import com.barlinc.unusual_prehistory.entity.mob.base.PrehistoricMob;
import com.barlinc.unusual_prehistory.entity.utils.ButtonPressingMob;
import com.barlinc.unusual_prehistory.registry.UP2Entities;
import com.barlinc.unusual_prehistory.registry.UP2Items;
import com.barlinc.unusual_prehistory.registry.UP2SoundEvents;
import com.barlinc.unusual_prehistory.registry.tags.UP2ItemTags;
import com.barlinc.unusual_prehistory.utils.SmoothAnimationState;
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
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.FollowParentGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MoveToBlockGoal;
import net.minecraft.world.entity.ai.goal.OpenDoorGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.util.LandRandomPos;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.ForgeMod;
import net.minecraftforge.event.ForgeEventFactory;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;

public class Velociraptor extends PrehistoricMob implements ButtonPressingMob {
    private static final EntityDataAccessor<Integer> POKE_VARIANT =
            SynchedEntityData.defineId(Velociraptor.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> POKE_TICKS =
            SynchedEntityData.defineId(Velociraptor.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> SIT_TRANSITION =
            SynchedEntityData.defineId(Velociraptor.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> SIT_TRANSITION_START =
            SynchedEntityData.defineId(Velociraptor.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> APPEARANCE_VARIANT =
            SynchedEntityData.defineId(Velociraptor.class, EntityDataSerializers.INT);

    public final SmoothAnimationState walkAnimationState = new SmoothAnimationState(0.45F);
    public final SmoothAnimationState runAnimationState = new SmoothAnimationState(0.45F);
    public final SmoothAnimationState jumpAnimationState = new SmoothAnimationState(0.5F);
    public final SmoothAnimationState biteAnimationState = new SmoothAnimationState(1.0F);
    public final SmoothAnimationState kickAnimationState = new SmoothAnimationState(1.0F);

    public final SmoothAnimationState lookout1AnimationState = new SmoothAnimationState();
    public final SmoothAnimationState lookout2AnimationState = new SmoothAnimationState();
    public final SmoothAnimationState chatterAnimationState = new SmoothAnimationState();
    public final SmoothAnimationState scratch1AnimationState = new SmoothAnimationState();
    public final SmoothAnimationState scratch2AnimationState = new SmoothAnimationState();
    public final SmoothAnimationState preen1AnimationState = new SmoothAnimationState();
    public final SmoothAnimationState preen2AnimationState = new SmoothAnimationState();

    public final SmoothAnimationState sitStartAnimationState = new SmoothAnimationState(1.0F);
    public final SmoothAnimationState sitEndAnimationState = new SmoothAnimationState(1.0F);
    public final SmoothAnimationState pokeAnimationState = new SmoothAnimationState(1.0F);

    private int pushButtonCooldown;

    public Velociraptor(EntityType<? extends PrehistoricMob> entityType, Level level) {
        super(entityType, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 16.0D)
                .add(Attributes.ATTACK_DAMAGE, 5.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.22D)
                .add(Attributes.FOLLOW_RANGE, 32.0D)
                .add(ForgeMod.STEP_HEIGHT_ADDITION.get(), 0.0D);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new LargeBabyPanicGoal(this, 2.0D, 10, 4));
        this.goalSelector.addGoal(2, new VelociraptorIdleGoal(this));
        this.goalSelector.addGoal(3, new VelociraptorAttackGoal(this));
        this.goalSelector.addGoal(4, new VelociraptorFleeGoal(this));
        this.goalSelector.addGoal(5, new VelociraptorButtonGoal(this, 0.5D, 5, 2));
        this.goalSelector.addGoal(6, new TemptGoal(this, 1.0D, Ingredient.of(UP2ItemTags.DROMAEOSAURUS_FOOD), false));
        this.goalSelector.addGoal(7, new WaterAvoidingRandomStrollGoal(this, 1.0D, 30));
        this.goalSelector.addGoal(8, new FollowParentGoal(this, 1.1D));
        this.goalSelector.addGoal(9, new OpenDoorGoal(this, true));
        this.goalSelector.addGoal(10, new LookAtPlayerGoal(this, Player.class, 10.0F));
        this.goalSelector.addGoal(10, new RandomLookAroundGoal(this));
        this.goalSelector.addGoal(11, new SleepingGoal(this));

        this.targetSelector.addGoal(0, new HurtByTargetGoal(this, Velociraptor.class).setAlertOthers());
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
    }

    @Override
    protected @NotNull PathNavigation createNavigation(@NotNull Level level) {
        SmoothGroundNavigation navigation = new SmoothGroundNavigation(this, level);
        navigation.setCanOpenDoors(true);
        navigation.setCanPassDoors(true);
        return navigation;
    }

    @Override
    public boolean isFood(ItemStack stack) {
        return stack.is(UP2ItemTags.DROMAEOSAURUS_FOOD);
    }

    @Override
    public void setupAnimationStates() {
        boolean inWater = this.isInWaterOrBubble();
        boolean onGround = this.onGround() && !inWater;
        boolean moving = this.getDeltaMovement().horizontalDistanceSqr() > 1.0E-6D;
        boolean inAttack = this.getAttackState() == 21 || this.getAttackState() == 22;
        boolean idle = onGround && !moving && !this.isRunning() && !this.isEepy()
                && !this.isSitting() && this.getIdleState() == 0 && !inAttack && this.getPokeTicks() == 0;

        this.idleAnimationState.animateWhen(idle, this.tickCount);
        this.walkAnimationState.animateWhen(onGround && moving && !this.isRunning() && !inAttack, this.tickCount);
        this.runAnimationState.animateWhen(onGround && moving && this.isRunning() && !inAttack, this.tickCount);
        this.swimAnimationState.animateWhen(inWater && !this.isEepy() && !inAttack, this.tickCount);
        this.jumpAnimationState.animateWhen(!this.onGround() && !inWater && !this.isEepy() && !inAttack, this.tickCount);
        this.eepyAnimationState.animateWhen(this.isEepy(), this.tickCount);
        this.sitAnimationState.animateWhen(this.isSitting() && this.getSitTransition() != 1, this.tickCount);

        int idleState = this.getIdleState();
        this.lookout1AnimationState.animateWhen(idleState == 1, this.tickCount);
        this.lookout2AnimationState.animateWhen(idleState == 2, this.tickCount);
        this.chatterAnimationState.animateWhen(idleState == 3, this.tickCount);
        this.scratch1AnimationState.animateWhen(idleState == 4, this.tickCount);
        this.scratch2AnimationState.animateWhen(idleState == 5, this.tickCount);
        this.preen1AnimationState.animateWhen(idleState == 6, this.tickCount);
        this.preen2AnimationState.animateWhen(idleState == 7, this.tickCount);

        this.biteAnimationState.animateWhen(this.getAttackState() == 21, this.tickCount);
        this.kickAnimationState.animateWhen(this.getAttackState() == 22, this.tickCount);
        this.sitStartAnimationState.animateWhen(this.getSitTransition() == 1
                && this.tickCount - this.getSitTransitionStart() < 20, this.tickCount);
        this.sitEndAnimationState.animateWhen(this.getSitTransition() == 2
                && this.tickCount - this.getSitTransitionStart() < 20, this.tickCount);
        this.pokeAnimationState.animateWhen(this.getPokeTicks() > 0, this.tickCount);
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

            var stepHeight = this.getAttribute(ForgeMod.STEP_HEIGHT_ADDITION.get());
            double desiredStepHeight = this.isRunning() ? 0.65D : 0.0D;
            if (stepHeight != null && Math.abs(stepHeight.getBaseValue() - desiredStepHeight) > 1.0E-5D) {
                stepHeight.setBaseValue(desiredStepHeight);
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
        return super.refuseToMove() || idle == 1 || idle == 2 || idle == 6 || idle == 7 || this.getPokeTicks() > 0;
    }

    @Override
    protected float getStandingEyeHeight(@NotNull Pose pose, net.minecraft.world.entity.EntityDimensions dimensions) {
        return dimensions.height * 0.9F;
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
    public int getAmbientSoundInterval() {
        return 160;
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

    @Override
    public Vec3 getEepyParticleVec() {
        return new Vec3(0.0D, 0.0D, -this.getBbWidth() * 1.1F)
                .yRot((float) Math.toRadians(180.0F - this.getYHeadRot()));
    }

    @Override
    public void pressButton() {
        if (!this.level().isClientSide) {
            this.entityData.set(POKE_VARIANT, this.getRandom().nextInt(3) + 1);
            this.entityData.set(POKE_TICKS, 10);
        }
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

    public int getAppearanceVariant() {
        return this.entityData.get(APPEARANCE_VARIANT);
    }

    public void setAppearanceVariant(int variant) {
        this.entityData.set(APPEARANCE_VARIANT, Math.floorMod(variant, 3));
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
        this.entityData.define(POKE_VARIANT, 1);
        this.entityData.define(POKE_TICKS, 0);
        this.entityData.define(SIT_TRANSITION, 0);
        this.entityData.define(SIT_TRANSITION_START, 0);
        this.entityData.define(APPEARANCE_VARIANT, 0);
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
            int roll = this.getRandom().nextInt(100) + 1;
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
        private int remainingTicks;

        private VelociraptorIdleGoal(Velociraptor mob) {
            this.mob = mob;
            this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
        }

        @Override
        public boolean canUse() {
            return this.mob.getIdleState() == 0 && this.mob.getTarget() == null
                    && !this.mob.isRunning() && !this.mob.isSitting() && !this.mob.isEepy()
                    && this.mob.onGround() && !this.mob.isInWaterOrBubble()
                    && this.mob.getIdleAnimationCooldown() == 0
                    && this.mob.getRandom().nextInt(200) == 0;
        }

        @Override
        public void start() {
            int roll = this.mob.getRandom().nextInt(72);
            if (roll < 10) this.mob.setIdleState(1);
            else if (roll < 20) this.mob.setIdleState(2);
            else if (roll < 32) this.mob.setIdleState(3);
            else if (roll < 43) this.mob.setIdleState(4);
            else if (roll < 54) this.mob.setIdleState(5);
            else if (roll < 63) this.mob.setIdleState(6);
            else this.mob.setIdleState(7);

            this.remainingTicks = switch (this.mob.getIdleState()) {
                case 1, 2, 3 -> 60;
                case 4, 5 -> 40;
                default -> 80;
            };
        }

        @Override
        public void tick() {
            if (this.remainingTicks > 0) {
                this.remainingTicks--;
            }
            if (this.remainingTicks <= 0) {
                this.mob.setIdleState(0);
            }
        }

        @Override
        public boolean canContinueToUse() {
            return this.remainingTicks > 0 && this.mob.getTarget() == null && !this.mob.isRunning();
        }

        @Override
        public void stop() {
            this.mob.setIdleState(0);
            this.mob.setIdleAnimationCooldown(200 + this.mob.getRandom().nextInt(300));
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
            var target = this.mob.getTarget();
            return target != null && target.isAlive() && this.mob.getHealth() > this.mob.getMaxHealth() * 0.25F;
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
            var target = this.mob.getTarget();
            if (target == null || !target.isAlive()) {
                return;
            }

            this.mob.lookAt(EntityAnchorArgument.Anchor.EYES, target.getEyePosition());
            double distance = this.mob.distanceToSqr(target);

            if (this.mob.getAttackState() == 21) {
                this.tickBite(target);
                return;
            }
            if (this.mob.getAttackState() == 22) {
                this.tickKick(target);
                return;
            }

            this.pounceCooldown = Math.max(this.pounceCooldown - 1, 0);
            this.mob.getLookControl().setLookAt(target, 30.0F, 30.0F);
            this.mob.getNavigation().moveTo(target, 1.0D);

            if (distance <= 10.0D) {
                this.animationTicks = 0;
                this.mob.setAttackState(this.mob.getRandom().nextInt(100) < 75 ? 21 : 22);
                if (this.mob.getAttackState() == 22) {
                    this.mob.getNavigation().stop();
                }
            } else if (this.pounceCooldown <= 0) {
                this.pounce(target);
            }
        }

        private void tickBite(net.minecraft.world.entity.LivingEntity target) {
            this.animationTicks++;
            if (this.animationTicks == 1) {
                this.mob.playSound(UP2SoundEvents.VELOCIRAPTOR_ATTACK.get(), 1.0F,
                        0.9F + this.mob.getRandom().nextFloat() * 0.2F);
            }
            if (this.animationTicks == 9 && this.mob.distanceToSqr(target) <= 2.25D) {
                this.mob.doHurtTarget(target);
                this.mob.swing(InteractionHand.MAIN_HAND);
            }
            if (this.animationTicks >= 10) {
                this.animationTicks = 0;
                this.mob.setAttackState(0);
            }
        }

        private void tickKick(net.minecraft.world.entity.LivingEntity target) {
            this.animationTicks++;
            this.mob.getNavigation().stop();
            if (this.animationTicks == 12) {
                this.mob.playSound(UP2SoundEvents.VELOCIRAPTOR_ATTACK.get(), 1.0F,
                        0.9F + this.mob.getRandom().nextFloat() * 0.2F);
            }
            if (this.animationTicks == 15 && this.mob.distanceToSqr(target) <= 4.0D) {
                float damage = (float) (this.mob.getAttributeValue(Attributes.ATTACK_DAMAGE) * 1.25D);
                target.hurt(this.mob.damageSources().mobAttack(this.mob), damage);
                target.knockback(1.5D, this.mob.getX() - target.getX(), this.mob.getZ() - target.getZ());
                this.mob.swing(InteractionHand.MAIN_HAND);
            }
            if (this.animationTicks >= 16) {
                this.animationTicks = 0;
                this.mob.setAttackState(0);
            }
        }

        private void pounce(net.minecraft.world.entity.LivingEntity target) {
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
            this.destination = LandRandomPos.getPosAway(this.mob, 24, 8, this.mob.getLastHurtByMob().position());
            return this.destination != null;
        }

        @Override
        public void start() {
            this.mob.setRunning(true);
            this.mob.getNavigation().moveTo(this.destination.x, this.destination.y, this.destination.z, 1.0D);
        }

        @Override
        public void tick() {
            if (this.mob.getNavigation().isDone() && this.mob.getLastHurtByMob() != null) {
                Vec3 next = LandRandomPos.getPosAway(this.mob, 24, 8, this.mob.getLastHurtByMob().position());
                if (next != null) {
                    this.destination = next;
                    this.mob.getNavigation().moveTo(next.x, next.y, next.z, 1.0D);
                }
            }
        }

        @Override
        public boolean canContinueToUse() {
            return this.mob.getHealth() <= this.mob.getMaxHealth() * 0.25F && !this.mob.getNavigation().isDone();
        }

        @Override
        public void stop() {
            this.mob.setRunning(false);
            this.destination = null;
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

        @Override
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
