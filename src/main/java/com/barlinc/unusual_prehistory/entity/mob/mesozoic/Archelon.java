package com.barlinc.unusual_prehistory.entity.mob.mesozoic;

import com.barlinc.unusual_prehistory.entity.ai.navigation.SmoothAmphibiousNavigation;
import com.barlinc.unusual_prehistory.entity.mob.base.PrehistoricAmphibiousMob;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.FollowOwnerGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MoveToBlockGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.SitWhenOrderedToGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtTargetGoal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraft.world.phys.Vec3;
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
    private static final EntityDataAccessor<Boolean> TRAVELLING =
            SynchedEntityData.defineId(Archelon.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<BlockPos> TRAVEL_POS =
            SynchedEntityData.defineId(Archelon.class, EntityDataSerializers.BLOCK_POS);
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
        this.moveControl = new ArchelonMoveControl(this);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 60.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.25D)
                .add(Attributes.ATTACK_DAMAGE, 1.0D)
                .add(Attributes.ARMOR, 10.0D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0D);
    }

    @Override
    protected PathNavigation createNavigation(Level level) {
        return new ArchelonPathNavigation(this, level);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new SitWhenOrderedToGoal(this));
        this.goalSelector.addGoal(2, new ArchelonFollowOwnerGoal(this, 1.2D, 5.0F, 2.0F, false));
        this.goalSelector.addGoal(3, new ArchelonGoToWaterGoal(this, 1.0D));
        this.goalSelector.addGoal(5, new RandomLookAroundGoal(this));
        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 6.0F));
        this.goalSelector.addGoal(7, new ArchelonTravelGoal(this, 1.0D));
        this.goalSelector.addGoal(8, new ArchelonLandStrollGoal(this, 1.0D, 100));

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
        this.entityData.define(TRAVELLING, false);
        this.entityData.define(TRAVEL_POS, BlockPos.ZERO);
        this.entityData.define(ANIMATION_ACTION, 0);
        this.entityData.define(ANIMATION_ACTION_TICKS, 0);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("ArchelonTravelling", this.isTravelling());
        tag.putInt("ArchelonTravelX", this.getTravelPos().getX());
        tag.putInt("ArchelonTravelY", this.getTravelPos().getY());
        tag.putInt("ArchelonTravelZ", this.getTravelPos().getZ());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.setTravelling(tag.getBoolean("ArchelonTravelling"));
        this.setTravelPos(new BlockPos(
                tag.getInt("ArchelonTravelX"),
                tag.getInt("ArchelonTravelY"),
                tag.getInt("ArchelonTravelZ")
        ));
    }

    @Override
    public void tick() {
        super.tick();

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
        if (this.isAlive() && this.isEffectiveAi() && this.isInWater()) {
            this.moveRelative(this.getSpeed(), travelVector);
            this.move(MoverType.SELF, this.getDeltaMovement());
            this.setDeltaMovement(this.getDeltaMovement().scale(0.9D));
            if (this.getTarget() == null) {
                this.setDeltaMovement(this.getDeltaMovement().add(0.0D, -0.005D, 0.0D));
            }
        } else {
            super.travel(travelVector);
        }
    }

    private boolean isStillEnough() {
        return this.getDeltaMovement().horizontalDistance() < 0.05D;
    }

    public boolean isTravelling() {
        return this.entityData.get(TRAVELLING);
    }

    public void setTravelling(boolean travelling) {
        this.entityData.set(TRAVELLING, travelling);
    }

    private BlockPos getTravelPos() {
        return this.entityData.get(TRAVEL_POS);
    }

    private void setTravelPos(BlockPos pos) {
        this.entityData.set(TRAVEL_POS, pos);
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
                    && !this.archelon.getNavigation().isDone()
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

    private static class ArchelonGoToWaterGoal extends MoveToBlockGoal {
        private final Archelon archelon;

        ArchelonGoToWaterGoal(Archelon archelon, double speed) {
            super(archelon, archelon.isBaby() ? 2.0D : speed, 24);
            this.archelon = archelon;
            this.verticalSearchStart = -1;
        }

        @Override
        public boolean canUse() {
            return !this.archelon.isInWaterOrBubble() && this.archelon.getCommand() != 2 && super.canUse();
        }

        @Override
        public boolean canContinueToUse() {
            return !this.archelon.isInWaterOrBubble() && this.tryTicks <= 1200
                    && this.isValidTarget(this.archelon.level(), this.blockPos);
        }

        @Override
        protected boolean isValidTarget(LevelReader level, BlockPos pos) {
            return level.getBlockState(pos).is(Blocks.WATER);
        }
    }

    private static class ArchelonLandStrollGoal extends RandomStrollGoal {
        private final Archelon archelon;

        ArchelonLandStrollGoal(Archelon archelon, double speed, int interval) {
            super(archelon, speed, interval);
            this.archelon = archelon;
        }

        @Override
        public boolean canUse() {
            return !this.archelon.isInWaterOrBubble() && this.archelon.getCommand() != 2 && super.canUse();
        }

        @Override
        public boolean canContinueToUse() {
            return !this.archelon.isInWaterOrBubble() && this.archelon.getCommand() != 2 && super.canContinueToUse();
        }
    }

    private static class ArchelonTravelGoal extends Goal {
        private final Archelon archelon;
        private final double speed;
        private boolean stuck;

        ArchelonTravelGoal(Archelon archelon, double speed) {
            this.archelon = archelon;
            this.speed = speed;
            this.setFlags(EnumSet.of(Goal.Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            return this.archelon.isInWaterOrBubble() && this.archelon.getCommand() != 2;
        }

        @Override
        public boolean canContinueToUse() {
            return this.archelon.isInWaterOrBubble() && this.archelon.getCommand() != 2 && !this.stuck;
        }

        @Override
        public void start() {
            int x = this.archelon.random.nextInt(1025) - 512;
            int y = this.archelon.random.nextInt(9) - 4;
            int z = this.archelon.random.nextInt(1025) - 512;
            if (this.archelon.getY() + y > this.archelon.level().getSeaLevel() - 1) {
                y = 0;
            }
            this.archelon.setTravelPos(BlockPos.containing(
                    this.archelon.getX() + x, this.archelon.getY() + y, this.archelon.getZ() + z
            ));
            this.archelon.setTravelling(true);
            this.stuck = false;
        }

        @Override
        public void tick() {
            if (this.archelon.getNavigation().isDone()) {
                Vec3 target = Vec3.atBottomCenterOf(this.archelon.getTravelPos());
                Vec3 next = DefaultRandomPos.getPosTowards(this.archelon, 16, 3, target, Math.PI / 10.0D);
                if (next == null) {
                    next = DefaultRandomPos.getPosTowards(this.archelon, 8, 7, target, Math.PI / 2.0D);
                }
                if (next == null) {
                    this.stuck = true;
                    return;
                }

                int x = Mth.floor(next.x);
                int z = Mth.floor(next.z);
                if (!this.archelon.level().hasChunksAt(x - 34, z - 34, x + 34, z + 34)) {
                    this.stuck = true;
                    return;
                }
                this.archelon.getNavigation().moveTo(next.x, next.y, next.z, this.speed);
            }
        }

        @Override
        public void stop() {
            this.archelon.setTravelling(false);
            this.archelon.getNavigation().stop();
        }
    }

    private static class ArchelonPathNavigation extends SmoothAmphibiousNavigation {
        private final Archelon archelon;

        ArchelonPathNavigation(Archelon archelon, Level level) {
            super(archelon, level);
            this.archelon = archelon;
        }

        @Override
        public boolean isStableDestination(BlockPos pos) {
            if (this.archelon.isTravelling() || this.archelon.isInWaterOrBubble()) {
                return this.level.getFluidState(pos).is(FluidTags.WATER);
            }
            return !this.level.getBlockState(pos.below()).isAir();
        }
    }

    private static class ArchelonMoveControl extends MoveControl {
        private final Archelon archelon;

        ArchelonMoveControl(Archelon archelon) {
            super(archelon);
            this.archelon = archelon;
        }

        @Override
        public void tick() {
            if (this.operation == MoveControl.Operation.MOVE_TO && this.archelon.isInWater()) {
                this.archelon.setDeltaMovement(this.archelon.getDeltaMovement().add(0.0D, 0.005D, 0.0D));
            }
            super.tick();
        }
    }
}
