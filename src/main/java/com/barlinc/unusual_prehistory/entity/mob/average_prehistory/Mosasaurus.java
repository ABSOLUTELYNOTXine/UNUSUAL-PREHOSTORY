package com.barlinc.unusual_prehistory.entity.mob.average_prehistory;

import com.barlinc.unusual_prehistory.entity.ai.goals.*;
import com.barlinc.unusual_prehistory.entity.base.PrehistoricAquaticMob;
import com.barlinc.unusual_prehistory.entity.utils.GrabbingMob;
import com.barlinc.unusual_prehistory.entity.utils.LeapingMob;
import com.barlinc.unusual_prehistory.entity.utils.UP2Poses;
import com.barlinc.unusual_prehistory.registry.UP2SoundEvents;
import com.barlinc.unusual_prehistory.registry.tags.UP2EntityTags;
import com.barlinc.unusual_prehistory.registry.tags.UP2ItemTags;
import com.barlinc.unusual_prehistory.entity.ai.control.average_prehistory.MosasaurusMoveControl;
import com.barlinc.unusual_prehistory.entity.ai.goals.average_prehistory.MosasaurusAttackGoal;
import com.barlinc.unusual_prehistory.entity.utils.UP3Poses;
import com.barlinc.unusual_prehistory.registry.UP2Entities;
import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.SmoothSwimmingLookControl;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SuppressWarnings("deprecation")
public class Mosasaurus extends PrehistoricAquaticMob implements LeapingMob, GrabbingMob {

    private static final EntityDataAccessor<Integer> HELD_MOB_ID = SynchedEntityData.defineId(Mosasaurus.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> LEAPING = SynchedEntityData.defineId(Mosasaurus.class, EntityDataSerializers.BOOLEAN);

    public int biteCooldown = 0;
    public int grabCooldown = 0;
    private int grabTicks;

    private int yawnCooldown = 500 + this.getRandom().nextInt(50 * 50);
    private int tongueCooldown = 150 + this.getRandom().nextInt(30 * 30);
    private int nipCooldown = 600 + this.getRandom().nextInt(60 * 60);

    public final AnimationState leapAnimationState = new AnimationState();
    public final AnimationState attack1AnimationState = new AnimationState();
    public final AnimationState attack2AnimationState = new AnimationState();
    public final AnimationState grabStartAnimationState = new AnimationState();
    public final AnimationState grabAnimationState = new AnimationState();
    public final AnimationState grabEndAnimationState = new AnimationState();
    public final AnimationState yawnAnimationState = new AnimationState();
    public final AnimationState tongueAnimationState = new AnimationState();
    public final AnimationState nip1AnimationState = new AnimationState();
    public final AnimationState nip2AnimationState = new AnimationState();
    public final AnimationState sleepStartAnimationState = new AnimationState();
    public final AnimationState sleepAnimationState = new AnimationState();
    public final AnimationState sleepEndAnimationState = new AnimationState();

    private int biteTicks;
    private int grabStartTicks;
    private int grabEndTicks;

    public Mosasaurus(EntityType<? extends PrehistoricAquaticMob> entityType, Level level) {
        super(entityType, level);
        this.moveControl = new MosasaurusMoveControl(this, 20, 0.02F, 0.1F);
        this.lookControl = new SmoothSwimmingLookControl(this, 10);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 240.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.8F)
                .add(Attributes.ATTACK_DAMAGE, 18.0F)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0D);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new LargeBabyPanicGoal(this, 2.0D, 10, 4));
        this.goalSelector.addGoal(1, new AquaticLeapGoal(this, 10, 1.0D, 1.3D));
        this.goalSelector.addGoal(2, new MosasaurusAttackGoal(this));
        this.goalSelector.addGoal(3, new TemptGoal(this, 1.2D, Ingredient.of(UP2ItemTags.METRIORHYNCHUS_FOOD), false));
        this.goalSelector.addGoal(4, new CustomizableRandomSwimGoal(this, 1.0D, 50));
        this.goalSelector.addGoal(5, new MosasaurusYawnGoal(this));
        this.goalSelector.addGoal(5, new MosasaurusTongueGoal(this));
        this.goalSelector.addGoal(5, new MosasaurusNipGoal(this));
        this.targetSelector.addGoal(0, new HurtByTargetGoal(this));
    }

    @Override
    protected float getStandingEyeHeight(@NotNull Pose pose, EntityDimensions size) {
        return size.height * 0.6F;
    }

    @Override
    public void travel(@NotNull Vec3 travelVector) {
        if (this.isEffectiveAi() && this.isInWater()) {
            this.moveRelative(this.getSpeed(), travelVector);
            this.move(MoverType.SELF, this.getDeltaMovement());
            this.setDeltaMovement(this.getDeltaMovement().scale(0.9D));
            if (this.horizontalCollision && this.isEyeInFluid(FluidTags.WATER) && this.isPathFinding()) {
                this.setDeltaMovement(this.getDeltaMovement().add(0.0, 0.005, 0.0));
            }
        } else {
            super.travel(travelVector);
        }
    }

    @Override
    public boolean shouldFlop() {
        return false;
    }

    @Override
    public void tick() {
        super.tick();
        if (biteCooldown > 0 && this.getHeldMobId() == -1) biteCooldown--;
        if (grabCooldown > 0) grabCooldown--;
        if (grabTicks > 0) grabTicks--;

        if ((this.getPose() == UP2Poses.GRAB_START.get() || this.getPose() == UP2Poses.GRAB.get()) && this.getHeldMobId() != -1) {
            this.positionHeldMob();
        }

        if (this.getTarget() != null && !this.isLeaping()) {
            this.getNavigation().moveTo(this.getTarget(), this.getHeldMobId() != -1 ? 3.0D : 2.4D);
            this.lookAt(EntityAnchorArgument.Anchor.EYES, this.getTarget().getEyePosition());
        }
    }

    @Override
    public void setupAnimationStates() {
        this.swimIdleAnimationState.animateWhen(this.isInWaterOrBubble(), this.tickCount);
        this.flopAnimationState.animateWhen(!this.isInWaterOrBubble(), this.tickCount);
        this.leapAnimationState.animateWhen(this.isLeaping(), this.tickCount);
    }

    @Override
    public void setupAnimationCooldowns() {
        if (biteTicks > 0) biteTicks--;
        if (grabStartTicks > 0) grabStartTicks--;
        if (grabEndTicks > 0) grabEndTicks--;
        if (biteTicks == 0 && this.getPose() == UP2Poses.ATTACKING.get()) this.setPose(Pose.STANDING);
        if (grabStartTicks == 0 && this.getPose() == UP2Poses.GRAB_START.get()) {
            if (this.getHeldMobId() != -1) this.setPose(UP2Poses.GRAB.get());
            else this.setPose(Pose.STANDING);
        }
        if (grabEndTicks == 0 && this.getPose() == UP3Poses.GRAB_END.get()) this.setPose(Pose.STANDING);
        if (yawnCooldown > 0) yawnCooldown--;
        if (tongueCooldown > 0) tongueCooldown--;
        if (nipCooldown > 0) nipCooldown--;
    }

    @Override
    public void onSyncedDataUpdated(@NotNull EntityDataAccessor<?> accessor) {
        if (DATA_POSE.equals(accessor)) {
            if (this.getPose() == UP2Poses.ATTACKING.get()) {
                if (this.getRandom().nextBoolean()) this.attack1AnimationState.start(this.tickCount);
                else this.attack2AnimationState.start(this.tickCount);
                this.biteTicks = 20;
            }
            else if (this.getPose() == UP2Poses.GRAB_START.get()) {
                this.grabStartAnimationState.start(this.tickCount);
                this.grabStartTicks = 20;
            }
            else if (this.getPose() == UP2Poses.GRAB.get()) {
                this.grabAnimationState.start(this.tickCount);
                this.grabTicks = 60;
            }
            else if (this.getPose() == UP3Poses.GRAB_END.get()) {
                this.grabAnimationState.stop();
                this.grabEndAnimationState.start(this.tickCount);
                this.grabEndTicks = 10;
            }
            else {
                this.attack1AnimationState.stop();
                this.attack2AnimationState.stop();
                this.grabStartAnimationState.stop();
                this.grabAnimationState.stop();
                this.grabEndAnimationState.stop();
            }
        }
        super.onSyncedDataUpdated(accessor);
    }

    public void handleEntityEvent(byte id) {
        switch (id) {
            case 67 -> this.yawnAnimationState.start(this.tickCount);
            case 68 -> this.yawnAnimationState.stop();

            case 69 -> this.tongueAnimationState.start(this.tickCount);
            case 70 -> this.tongueAnimationState.stop();

            case 71 -> {
                if (this.getRandom().nextBoolean()) this.nip1AnimationState.start(this.tickCount);
                else this.nip2AnimationState.start(this.tickCount);
            }
            case 72 -> {
                this.nip1AnimationState.stop();
                this.nip2AnimationState.stop();
            }
            default -> super.handleEntityEvent(id);
        }
    }

    protected void yawnCooldown() {
        this.yawnCooldown = 500 + this.getRandom().nextInt(50 * 50);
    }

    protected void tongueCooldown() {
        this.tongueCooldown = 150 + this.getRandom().nextInt(30 * 30);
    }

    protected void nipCooldown() {
        this.nipCooldown = 600 + this.getRandom().nextInt(60 * 60);
    }

    private void positionHeldMob() {
        Entity entity = level().getEntity(this.getHeldMobId());
        if (entity == null || entity instanceof Player player && (player.isSpectator() || player.isCreative())
                || entity instanceof LivingEntity livingEntity && !livingEntity.isAlive()) {
            this.setHeldMobId(-1);
            return;
        }

        if (grabTicks < 60) {
            Vec3 heldPos = this.getEyePosition().add(new Vec3(0.0F, 0.0F, 4.5F).yRot(-yBodyRot * ((float) Math.PI / 180F)));
            Vec3 minus = new Vec3(heldPos.x - entity.getX(), heldPos.y - entity.getY(), heldPos.z - entity.getZ());
            entity.setDeltaMovement(minus);
            entity.fallDistance = 0.0F;
            entity.setYRot(0.0F);
            entity.setYBodyRot(0.0F);
            entity.setYHeadRot(0.0F);
            entity.setXRot(0.0F);
            entity.setDeltaMovement(minus);
            if (grabTicks % 20 == 0) {
                entity.hurt(damageSources().mobAttack(this), (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE) * 0.5F);
            }
        } else {
            entity.setDeltaMovement(entity.getDeltaMovement().scale(0.6F));
        }
    }

    public boolean canGrabTarget(LivingEntity target) {
        if (target == null) {
            return false;
        }
        if (target.getType().is(UP2EntityTags.METRIORHYNCHUS_CANT_GRAB)) {
            return false;
        }
        return (target.getBbWidth() < 3.1F && target.getBbHeight() < 2.7F) || target.getType().is(UP2EntityTags.METRIORHYNCHUS_CAN_GRAB);
    }

    @Override
    public boolean isFood(ItemStack stack) {
        return stack.is(UP2ItemTags.METRIORHYNCHUS_FOOD);
    }

    @Override
    public boolean isPacifyItem(ItemStack itemStack) {
        return itemStack.is(UP2ItemTags.PACIFIES_METRIORHYNCHUS);
    }

    @Override
    public boolean canPacify() {
        return true;
    }

    @Nullable
    @Override
    public AgeableMob getBreedOffspring(@NotNull ServerLevel level, @NotNull AgeableMob ageableMob) {
        return UP2Entities.MOSASAURUS.get().create(level);
    }

    @Override
    public @NotNull ItemStack getBucketItemStack() {
        return ItemStack.EMPTY;
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(HELD_MOB_ID, -1);
        this.entityData.define(LEAPING, false);
    }

    @Override
    public void setHeldMobId(int id) {
        this.entityData.set(HELD_MOB_ID, id);
    }

    @Override
    public int getHeldMobId() {
        return this.entityData.get(HELD_MOB_ID);
    }

    @Override
    public void setLeaping(boolean leaping) {
        this.entityData.set(LEAPING, leaping);
    }

    @Override
    public boolean isLeaping() {
        return this.entityData.get(LEAPING);
    }

    @Override
    @Nullable
    protected SoundEvent getAmbientSound() {
        return UP2SoundEvents.METRIORHYNCHUS_IDLE.get();
    }

    @Override
    @Nullable
    protected SoundEvent getHurtSound(@NotNull DamageSource damageSource) {
        return UP2SoundEvents.METRIORHYNCHUS_HURT.get();
    }

    @Override
    @Nullable
    protected SoundEvent getDeathSound() {
        return UP2SoundEvents.METRIORHYNCHUS_DEATH.get();
    }

    @Override
    public int getAmbientSoundInterval() {
        return 280;
    }

    private static class MosasaurusYawnGoal extends AnimationGoal {

        private final Mosasaurus mosasaurus;

        public MosasaurusYawnGoal(Mosasaurus mosasaurus) {
            super(mosasaurus, 60, 1, (byte) 67, (byte) 68, false, false);
            this.mosasaurus = mosasaurus;
        }

        @Override
        public boolean canUse() {
            return super.canUse() && mosasaurus.yawnCooldown == 0;
        }

        @Override
        public void stop() {
            super.stop();
            this.mosasaurus.yawnCooldown();
        }
    }

    private static class MosasaurusTongueGoal extends AnimationGoal {

        private final Mosasaurus mosasaurus;

        public MosasaurusTongueGoal(Mosasaurus mosasaurus) {
            super(mosasaurus, 40, 2, (byte) 69, (byte) 70, false, false);
            this.mosasaurus = mosasaurus;
        }

        @Override
        public boolean canUse() {
            return super.canUse() && mosasaurus.tongueCooldown == 0;
        }

        @Override
        public void stop() {
            super.stop();
            this.mosasaurus.tongueCooldown();
        }
    }

    private static class MosasaurusNipGoal extends AnimationGoal {

        private final Mosasaurus mosasaurus;

        public MosasaurusNipGoal(Mosasaurus mosasaurus) {
            super(mosasaurus, 20, 3, (byte) 71, (byte) 72, false, false);
            this.mosasaurus = mosasaurus;
        }

        @Override
        public boolean canUse() {
            return super.canUse() && mosasaurus.nipCooldown == 0;
        }

        @Override
        public void stop() {
            super.stop();
            this.mosasaurus.nipCooldown();
        }
    }
}
