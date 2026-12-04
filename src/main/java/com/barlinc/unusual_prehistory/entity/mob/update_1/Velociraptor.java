package com.barlinc.unusual_prehistory.entity.mob.update_1;

import com.barlinc.unusual_prehistory.entity.ai.goals.PressButtonGoal;
import com.barlinc.unusual_prehistory.entity.ai.navigation.SmoothGroundPathNavigation;
import com.barlinc.unusual_prehistory.entity.mob.base.PrehistoricMob;
import com.barlinc.unusual_prehistory.entity.utils.ButtonPressingMob;
import com.barlinc.unusual_prehistory.entity.utils.UP2Poses;
import com.barlinc.unusual_prehistory.registry.UP2Entities;
import com.barlinc.unusual_prehistory.registry.UP2Items;
import com.barlinc.unusual_prehistory.registry.tags.UP2ItemTags;
import com.barlinc.unusual_prehistory.utils.SmoothAnimationState;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.util.LandRandomPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.ForgeMod;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;

public class Velociraptor extends PrehistoricMob implements ButtonPressingMob {
    private int buttonCooldown;
    private int pounceCooldown;
    private int attackTicks;

    public final SmoothAnimationState attackAnimationState = new SmoothAnimationState();
    public final SmoothAnimationState fallAnimationState = new SmoothAnimationState();
    public final SmoothAnimationState sleepAnimationState = new SmoothAnimationState(0.25F);
    public final SmoothAnimationState gestureAnimationState = new SmoothAnimationState();
    public final SmoothAnimationState buttonAnimationState = new SmoothAnimationState();

    public Velociraptor(EntityType<? extends Velociraptor> type, Level level) {
        super(type, level);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new VelociraptorFleeGoal(this));
        this.goalSelector.addGoal(2, new VelociraptorAttackGoal(this));
        this.goalSelector.addGoal(3, new PressButtonGoal(this, 0.5D, 5, 2));
        this.goalSelector.addGoal(4, new OpenDoorGoal(this, true));
        this.goalSelector.addGoal(5, new TemptGoal(this, 1.0D, net.minecraft.world.item.crafting.Ingredient.of(UP2ItemTags.DROMAEOSAURUS_FOOD), false));
        this.goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 1.0D, 30));
        this.goalSelector.addGoal(7, new FollowParentGoal(this, 1.1D));
        this.goalSelector.addGoal(8, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 16.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.22D)
                .add(Attributes.ATTACK_DAMAGE, 5.0D)
                .add(Attributes.FOLLOW_RANGE, 32.0D)
                .add(ForgeMod.STEP_HEIGHT_ADDITION.get(), 0.25D);
    }

    @Override
    protected @NotNull PathNavigation createNavigation(@NotNull Level level) {
        SmoothGroundPathNavigation navigation = new SmoothGroundPathNavigation(this, level);
        navigation.setCanOpenDoors(true);
        navigation.setCanPassDoors(true);
        return navigation;
    }

    @Override
    public boolean isFood(ItemStack stack) {
        return stack.is(UP2ItemTags.DROMAEOSAURUS_FOOD);
    }

    @Override
    public boolean isEepyTime() {
        return this.level().isNight() && this.getHealth() > this.getMaxHealth() * 0.25F
                && !this.isInWater() && this.onGround() && this.getLastHurtByMob() == null
                && this.getTarget() == null && !this.isLeashed();
    }

    @Override
    public void tick() {
        super.tick();
        if (this.buttonCooldown > 0) this.buttonCooldown--;
        if (this.pounceCooldown > 0) this.pounceCooldown--;
        if (this.isRunning() && !this.hasRunningAttributes) {
            this.hasRunningAttributes = true;
            this.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(0.4D);
        } else if (!this.isRunning() && this.hasRunningAttributes) {
            this.hasRunningAttributes = false;
            this.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(0.22D);
        }
    }

    @Override
    public void setupAnimationCooldowns() {
        super.setupAnimationCooldowns();
        if (this.getTarget() != null || this.isRunning() || !this.onGround() || this.isEepy()) {
            this.setIdleState(0);
            return;
        }
        if (this.getIdleAnimationCooldown() > 0) {
            this.setIdleAnimationCooldown(this.getIdleAnimationCooldown() - 1);
        } else if (this.getIdleState() == 0 && this.getRandom().nextInt(8) == 0) {
            this.setIdleState(this.getRandom().nextInt(1, 9));
            this.setIdleAnimationCooldown(70 + this.getRandom().nextInt(130));
        } else if (this.getIdleState() != 0) {
            this.setIdleState(0);
            this.setIdleAnimationCooldown(80 + this.getRandom().nextInt(120));
        }
    }

    @Override
    public void setupAnimationStates() {
        this.idleAnimationState.animateWhen(!this.isEepy() && this.getAttackState() == 0 && this.getIdleState() == 0, this.tickCount);
        this.attackAnimationState.animateWhen(this.getAttackState() != 0, this.tickCount);
        this.fallAnimationState.animateWhen(!this.onGround() && !this.isInWaterOrBubble() && !this.isPassenger(), this.tickCount);
        this.sleepAnimationState.animateWhen(this.isEepy(), this.tickCount);
        this.gestureAnimationState.animateWhen(this.getIdleState() > 0 && this.getIdleState() < 9, this.tickCount);
        this.buttonAnimationState.animateWhen(this.getIdleState() >= 10, this.tickCount);
    }

    @Nullable
    @Override
    public AgeableMob getBreedOffspring(@NotNull ServerLevel level, @NotNull AgeableMob partner) {
        Velociraptor child = UP2Entities.VELOCIRAPTOR.get().create(level);
        if (child != null) child.setVariant(this.getRandom().nextInt(3));
        return child;
    }

    @Override
    public boolean causeFallDamage(float distance, float multiplier, @NotNull DamageSource source) {
        return false;
    }

    public static boolean canSpawn(EntityType<Velociraptor> type, LevelAccessor level, MobSpawnType spawnType, BlockPos pos, net.minecraft.util.RandomSource random) {
        boolean ground = level.getBlockState(pos.below()).is(Blocks.SAND)
                || level.getBlockState(pos.below()).is(Blocks.RED_SAND)
                || level.getBlockState(pos.below()).is(Blocks.GRASS_BLOCK);
        return ground && Mob.checkMobSpawnRules(type, level, spawnType, pos, random);
    }

    @Override
    public int getPushButtonCooldown() {
        return this.buttonCooldown;
    }

    @Override
    public void setPushButtonCooldown(int cooldown) {
        this.buttonCooldown = Math.max(5000, cooldown);
    }

    @Override
    public void pressButton() {
        this.setIdleState(10 + this.getRandom().nextInt(3));
        if (!this.level().isClientSide && this.getRandom().nextFloat() < 0.05F) {
            this.spawnAtLocation(UP2Items.VELOCIRAPTOR_FEATHER.get());
        }
        this.playSound(SoundEvents.CHICKEN_AMBIENT, 0.25F, 1.55F + this.getRandom().nextFloat() * 0.2F);
    }

    @Nullable
    @Override
    protected SoundEvent getAmbientSound() {
        return this.isEepy() ? SoundEvents.FOX_SLEEP : SoundEvents.PARROT_AMBIENT;
    }

    @Nullable
    @Override
    protected SoundEvent getHurtSound(@NotNull DamageSource source) {
        return SoundEvents.FOX_HURT;
    }

    @Nullable
    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.FOX_DEATH;
    }

    private static final class VelociraptorFleeGoal extends Goal {
        private final Velociraptor mob;
        private Vec3 destination;

        private VelociraptorFleeGoal(Velociraptor mob) {
            this.mob = mob;
            this.setFlags(EnumSet.of(Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            if (this.mob.getLastHurtByMob() == null || this.mob.getHealth() > this.mob.getMaxHealth() * 0.25F) return false;
            this.destination = LandRandomPos.getPos(this.mob, 24, 8);
            return this.destination != null;
        }

        @Override
        public void start() {
            this.mob.getNavigation().moveTo(this.destination.x, this.destination.y, this.destination.z, 1.0D);
            this.mob.setRunning(true);
        }

        @Override
        public void stop() {
            this.mob.setRunning(false);
        }

        @Override
        public boolean canContinueToUse() {
            return this.mob.getHealth() <= this.mob.getMaxHealth() * 0.25F && !this.mob.getNavigation().isDone();
        }
    }

    private static final class VelociraptorAttackGoal extends Goal {
        private final Velociraptor mob;
        private int timer;

        private VelociraptorAttackGoal(Velociraptor mob) {
            this.mob = mob;
            this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
        }

        @Override
        public boolean canUse() {
            LivingEntity target = this.mob.getTarget();
            return target != null && target.isAlive() && this.mob.getHealth() > this.mob.getMaxHealth() * 0.25F;
        }

        @Override
        public void start() {
            this.mob.setRunning(true);
            this.mob.setAttackState(0);
            this.timer = 0;
        }

        @Override
        public void stop() {
            this.mob.setRunning(false);
            this.mob.setAttackState(0);
            this.mob.setPose(Pose.STANDING);
            this.timer = 0;
        }

        @Override
        public void tick() {
            LivingEntity target = this.mob.getTarget();
            if (target == null || !target.isAlive()) return;
            this.mob.getLookControl().setLookAt(target, 30.0F, 30.0F);
            double distance = this.mob.distanceToSqr(target);
            if (this.mob.getAttackState() == 0) {
                this.mob.getNavigation().moveTo(target, 1.0D);
                if (distance > 10.0D && this.mob.pounceCooldown == 0 && !this.mob.isPassenger()) {
                    Vec3 delta = new Vec3(target.getX() - this.mob.getX(), target.getY() - this.mob.getY() + 1.25D, target.getZ() - this.mob.getZ());
                    this.mob.setDeltaMovement(delta.multiply(0.5D, 0.4D, 0.5D).add(0.0D, 0.45D, 0.0D).normalize());
                    this.mob.hasImpulse = true;
                    this.mob.pounceCooldown = 50 + this.mob.getRandom().nextInt(25);
                } else if (distance <= 10.0D) {
                    this.mob.setAttackState(this.mob.getRandom().nextInt(100) < 75 ? 1 : 2);
                    this.mob.setPose(UP2Poses.ATTACKING.get());
                    this.timer = 0;
                }
                return;
            }
            this.timer++;
            if (this.mob.getAttackState() == 1 && this.timer == 9 && distance <= 10.0D) {
                this.mob.doHurtTarget(target);
            } else if (this.mob.getAttackState() == 2 && this.timer == 15 && distance <= 10.0D) {
                target.hurt(this.mob.damageSources().mobAttack(this.mob), (float) this.mob.getAttributeValue(Attributes.ATTACK_DAMAGE) * 1.25F);
                target.knockback(0.35D, this.mob.getX() - target.getX(), this.mob.getZ() - target.getZ());
            }
            if (this.timer >= (this.mob.getAttackState() == 1 ? 10 : 16)) {
                this.mob.setAttackState(0);
                this.mob.setPose(Pose.STANDING);
                this.timer = 0;
            }
        }
    }
}
