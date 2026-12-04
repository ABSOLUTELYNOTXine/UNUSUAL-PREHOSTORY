package com.barlinc.unusual_prehistory.entity.mob.mesozoic;

import com.barlinc.unusual_prehistory.entity.ai.control.PrehistoricLookControl;
import com.barlinc.unusual_prehistory.entity.ai.control.PrehistoricMoveControl;
import com.barlinc.unusual_prehistory.entity.ai.control.PrehistoricSwimmingLookControl;
import com.barlinc.unusual_prehistory.entity.ai.control.PrehistoricSwimmingMoveControl;
import com.barlinc.unusual_prehistory.entity.ai.goals.AmphibiousPanicGoal;
import com.barlinc.unusual_prehistory.entity.ai.goals.AmphibiousWanderGoal;
import com.barlinc.unusual_prehistory.entity.ai.goals.EnterWaterGoal;
import com.barlinc.unusual_prehistory.entity.ai.goals.LeaveWaterGoal;
import com.barlinc.unusual_prehistory.entity.ai.goals.PrehistoricSwimGoal;
import com.barlinc.unusual_prehistory.registry.tags.UP2ItemTags;
import com.barlinc.unusual_prehistory.utils.UP2MobUtils;
import com.barlinc.unusual_prehistory.entity.mob.base.PrehistoricAmphibiousMob;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.SitWhenOrderedToGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.ForgeMod;
import net.minecraft.server.level.ServerLevel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.core.object.PlayState;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.EnumSet;

public class Archelon extends PrehistoricAmphibiousMob implements GeoEntity {
    private static final EntityDataAccessor<Integer> ANIMATION_ACTION =
            SynchedEntityData.defineId(Archelon.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> ANIMATION_ACTION_TICKS =
            SynchedEntityData.defineId(Archelon.class, EntityDataSerializers.INT);

    private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("animation.archelon.idle");
    private static final RawAnimation WALK = RawAnimation.begin().thenLoop("animation.archelon.walk");
    private static final RawAnimation SWIM = RawAnimation.begin().thenLoop("animation.archelon.swim");
    private static final RawAnimation SWIM_IDLE = RawAnimation.begin().thenLoop("animation.archelon.swim_idle");
    private static final RawAnimation SHAKE = RawAnimation.begin().thenLoop("animation.archelon.shake");
    private static final RawAnimation SPIN_1 = RawAnimation.begin().thenPlay("animation.archelon.spin1");
    private static final RawAnimation SPIN_2 = RawAnimation.begin().thenPlay("animation.archelon.spin2");

    private final AnimatableInstanceCache animatableCache = GeckoLibUtil.createInstanceCache(this);

    public float sitProgress;

    public Archelon(EntityType<? extends PrehistoricAmphibiousMob> entityType, Level level) {
        super(entityType, level);
        this.setPathfindingMalus(BlockPathTypes.WATER, 0.0F);
        this.setPathfindingMalus(BlockPathTypes.WATER_BORDER, 0.0F);
        this.switchNavigator(false);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 60.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.25D)
                .add(Attributes.ATTACK_DAMAGE, 1.0D)
                .add(Attributes.ARMOR, 10.0D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0D)
                .add(ForgeMod.STEP_HEIGHT_ADDITION.get(), 0.6D);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new AmphibiousPanicGoal(this, 1.5D, 14, 7, true));
        this.goalSelector.addGoal(1, new SitWhenOrderedToGoal(this));
        this.goalSelector.addGoal(1, new ArchelonTemptGoal(this));
        this.goalSelector.addGoal(2, new ArchelonFollowOwnerGoal(this, 1.2D, 5.0F, 2.0F, false));
        this.goalSelector.addGoal(2, new LeaveWaterGoal(this, 1.0D));
        this.goalSelector.addGoal(2, new EnterWaterGoal(this, 1.0D));
        this.goalSelector.addGoal(3, new PrehistoricSwimGoal(this, 1.0D, 120));
        this.goalSelector.addGoal(3, new ArchelonWanderGoal(this, 1.0D));
        this.goalSelector.addGoal(4, new LookAtPlayerGoal(this, Player.class, 6.0F));
        this.goalSelector.addGoal(4, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(1, new OwnerHurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new OwnerHurtTargetGoal(this));
    }

    @Override
    public boolean isFood(ItemStack stack) {
        return stack.getItem().isEdible()
                && stack.getFoodProperties(this) != null
                && stack.getFoodProperties(this).isMeat();
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        if (hand != InteractionHand.MAIN_HAND) {
            return InteractionResult.PASS;
        }

        ItemStack stack = player.getItemInHand(hand);
        if (this.isFood(stack) && !this.isTame()) {
            if (!this.level().isClientSide) {
                this.tame(player);
                if (!player.getAbilities().instabuild) {
                    stack.shrink(stack.getCount());
                }
            }
            return InteractionResult.sidedSuccess(this.level().isClientSide);
        }

        if (this.isTame() && this.isOwnedBy(player)) {
            if (this.isFood(stack) && this.getHealth() < this.getMaxHealth()) {
                int nutrition = stack.getFoodProperties(this).getNutrition();
                if (!player.getAbilities().instabuild) {
                    stack.shrink(1);
                }
                if (!this.level().isClientSide) {
                    this.heal(nutrition);
                    this.gameEvent(GameEvent.EAT, this);
                }
                return InteractionResult.sidedSuccess(this.level().isClientSide);
            }

            if (!this.level().isClientSide) {
                this.setCommand((this.getCommand() + 1) % 3);
                this.setOrderedToSit(this.getCommand() == 2);
                player.displayClientMessage(
                        Component.translatable("entity.unusual_prehistory.all.command_" + this.getCommand(), this.getName()),
                        true
                );
            }
            return InteractionResult.sidedSuccess(this.level().isClientSide);
        }

        return super.mobInteract(player, hand);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(ANIMATION_ACTION, 0);
        this.entityData.define(ANIMATION_ACTION_TICKS, 0);
    }

    @Override
    public void tick() {
        super.tick();

        boolean onLand = !this.isInWaterOrBubble();
        if (onLand && !this.isLandNavigator) {
            this.switchNavigator(true);
        } else if (!onLand && this.isLandNavigator) {
            this.switchNavigator(false);
        }

        if (this.isOrderedToSit() && this.sitProgress < 5.0F) {
            this.sitProgress++;
        } else if (!this.isOrderedToSit() && this.sitProgress > 0.0F) {
            this.sitProgress--;
        }

        if (!this.level().isClientSide) {
            int actionTicks = this.getAnimationActionTicks();
            if (actionTicks > 0) {
                this.setAnimationActionTicks(actionTicks - 1);
                if (actionTicks == 1) {
                    this.setAnimationAction(0);
                }
            } else if (this.isInWater() && this.getDeltaMovement().horizontalDistanceSqr() > 1.0E-6D
                    && this.random.nextInt(100) == 0) {
                this.setAnimationAction(this.random.nextBoolean() ? 1 : 2);
                this.setAnimationActionTicks(100);
            } else if (this.isStillEnough() && !this.isSwimming() && this.random.nextInt(250) == 0) {
                this.setAnimationAction(3);
                this.setAnimationActionTicks(50);
            }
        }
    }

    @Override
    public void travel(Vec3 travelVector) {
        if (this.refuseToMove() && this.onGround()) {
            if (this.getNavigation().getPath() != null) {
                this.getNavigation().stop();
            }
            travelVector = travelVector.multiply(0.0D, 1.0D, 0.0D);
        }

        if (this.isEffectiveAi() && this.isInWater()) {
            UP2MobUtils.travelInWater(this, travelVector);
        } else {
            super.travel(travelVector);
        }
    }

    protected void switchNavigator(boolean onLand) {
        if (onLand) {
            this.moveControl = new PrehistoricMoveControl(this);
            this.lookControl = new PrehistoricLookControl(this);
            this.isLandNavigator = true;
        } else {
            this.moveControl = new PrehistoricSwimmingMoveControl(this, 85, 10, 0.25F);
            this.lookControl = new PrehistoricSwimmingLookControl(this, 10);
            this.isLandNavigator = false;
        }
    }

    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    public boolean canCollideWith(@NotNull Entity entity) {
        return super.canCollideWith(entity) && !(entity instanceof Archelon);
    }

    @Override
    public boolean canBeCollidedWith() {
        return this.isAlive() && !this.isInWaterOrBubble();
    }

    private boolean isStillEnough() {
        return this.getDeltaMovement().horizontalDistance() < 0.05D;
    }

    private int getAnimationAction() {
        return this.entityData.get(ANIMATION_ACTION);
    }

    private void setAnimationAction(int action) {
        this.entityData.set(ANIMATION_ACTION, action);
    }

    private int getAnimationActionTicks() {
        return this.entityData.get(ANIMATION_ACTION_TICKS);
    }

    private void setAnimationActionTicks(int ticks) {
        this.entityData.set(ANIMATION_ACTION_TICKS, ticks);
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "movement", 5, state -> {
            if (this.getAnimationActionTicks() > 0) {
                return switch (this.getAnimationAction()) {
                    case 1 -> state.setAndContinue(SPIN_1);
                    case 2 -> state.setAndContinue(SPIN_2);
                    case 3 -> state.setAndContinue(SHAKE);
                    default -> PlayState.STOP;
                };
            }

            if (!this.isInWaterOrBubble() && this.getDeltaMovement().horizontalDistanceSqr() > 1.0E-6D) {
                return state.setAndContinue(WALK);
            }
            if (this.isInWaterOrBubble()) {
                return state.setAndContinue(state.isMoving() ? SWIM : SWIM_IDLE);
            }
            return state.setAndContinue(IDLE);
        }));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.animatableCache;
    }

    @Nullable
    @Override
    public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob otherParent) {
        return null;
    }

    private static class ArchelonFollowOwnerGoal extends Goal {
        private final Archelon archelon;
        private final double speed;
        private final float startDistance;
        private final float stopDistance;
        @Nullable
        private net.minecraft.world.entity.LivingEntity owner;
        private int timeToRecalcPath;

        ArchelonFollowOwnerGoal(Archelon archelon, double speed, float startDistance, float stopDistance, boolean leavesAllowed) {
            this.archelon = archelon;
            this.speed = speed;
            this.startDistance = startDistance;
            this.stopDistance = stopDistance;
            this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
        }

        @Override
        public boolean canUse() {
            if (!this.archelon.isTame() || this.archelon.getCommand() != 1) {
                return false;
            }

            net.minecraft.world.entity.LivingEntity owner = this.archelon.getOwner();
            if (owner == null || owner.isSpectator()) {
                return false;
            }

            if (this.archelon.distanceToSqr(owner) < this.startDistance * this.startDistance) {
                return false;
            }

            this.owner = owner;
            return true;
        }

        @Override
        public boolean canContinueToUse() {
            return this.archelon.isTame()
                    && this.archelon.getCommand() == 1
                    && this.owner != null
                    && this.owner.isAlive()
                    && !this.owner.isSpectator()
                    && this.archelon.distanceToSqr(this.owner) > this.stopDistance * this.stopDistance;
        }

        @Override
        public void start() {
            this.timeToRecalcPath = 0;
        }

        @Override
        public void stop() {
            this.owner = null;
            this.archelon.getNavigation().stop();
        }

        @Override
        public void tick() {
            if (this.owner == null) {
                return;
            }

            this.archelon.getLookControl().setLookAt(this.owner, 10.0F, this.archelon.getMaxHeadYRot());
            if (--this.timeToRecalcPath <= 0) {
                this.timeToRecalcPath = 10;
                this.archelon.getNavigation().moveTo(this.owner, this.speed);
            }
        }
    }

    private static class ArchelonTemptGoal extends TemptGoal {
        private final Archelon archelon;

        ArchelonTemptGoal(Archelon archelon) {
            super(archelon, 1.2D, Ingredient.of(UP2ItemTags.DIET_CARNIVORE), false);
            this.archelon = archelon;
        }

        @Override
        public boolean canUse() {
            return !this.archelon.isTame() && super.canUse();
        }

        @Override
        public boolean canContinueToUse() {
            return !this.archelon.isTame() && super.canContinueToUse();
        }
    }

    private static class ArchelonWanderGoal extends AmphibiousWanderGoal {
        private final Archelon archelon;

        ArchelonWanderGoal(Archelon archelon, double speed) {
            super(archelon, speed);
            this.archelon = archelon;
        }

        @Override
        public boolean canUse() {
            return this.archelon.getCommand() != 2 && super.canUse();
        }

        @Override
        public boolean canContinueToUse() {
            return this.archelon.getCommand() != 2 && super.canContinueToUse();
        }
    }

}
