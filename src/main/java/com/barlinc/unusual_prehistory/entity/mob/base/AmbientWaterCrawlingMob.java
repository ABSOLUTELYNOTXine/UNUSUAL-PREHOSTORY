package com.barlinc.unusual_prehistory.entity.mob.base;

import com.barlinc.unusual_prehistory.entity.ai.navigation.SmoothAmphibiousNavigation;
import net.minecraft.core.BlockPos;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.ai.goal.MoveToBlockGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.RandomSwimmingGoal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.ForgeMod;
import net.minecraftforge.fluids.FluidType;
import org.jetbrains.annotations.NotNull;

public abstract class AmbientWaterCrawlingMob extends AmbientMob {

    private static final EntityDataAccessor<Boolean> CRAWLING = SynchedEntityData.defineId(AmbientWaterCrawlingMob.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> CRAWLING_COOLDOWN = SynchedEntityData.defineId(AmbientWaterCrawlingMob.class, EntityDataSerializers.INT);

    protected AmbientWaterCrawlingMob(EntityType<? extends AmbientMob> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    protected @NotNull PathNavigation createNavigation(@NotNull Level level) {
        return new SmoothAmphibiousNavigation(this, level);
    }

    @Override
    public boolean canDrownInFluidType(@NotNull FluidType fluidType) {
        return fluidType != ForgeMod.WATER_TYPE.get();
    }

    @Override
    public boolean isPushedByFluid() {
        return false;
    }

    @Override
    public void baseTick() {
        super.baseTick();
        this.setAirSupply(300);
    }

    @Override
    public void travel(@NotNull Vec3 travelVector) {
        if (this.isEffectiveAi() && this.isInWater()) {
            this.moveRelative(this.getSpeed(), travelVector);
            this.move(MoverType.SELF, this.getDeltaMovement());
            this.setDeltaMovement(this.getDeltaMovement().scale(this.isCrawling() ? 0.8F : 0.9F));
        } else {
            super.travel(travelVector);
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.level().isClientSide && this.isInWaterOrBubble()) {
            if (this.getCrawlingCooldown() > 0) {
                this.setCrawlingCooldown(this.getCrawlingCooldown() - 1);
            }
            if (this.getCrawlingCooldown() == 0 && this.getRandom().nextFloat() < 0.02F) {
                this.setCrawling(!this.isCrawling());
                this.setCrawlingCooldown(this.getRandom().nextInt(400) + 400);
                this.getNavigation().stop();
            }
            if (this.isCrawling() && this.getCrawlingCooldown() > 20) {
                this.addDeltaMovement(new Vec3(0.0F, -0.04D, 0.0D));
            } else {
                this.addDeltaMovement(new Vec3(0.0F, 0.0015D, 0.0D));
            }
        }
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(CRAWLING, false);
        this.entityData.define(CRAWLING_COOLDOWN, 400 + this.getRandom().nextInt(400));
    }

    public boolean isCrawling() {
        return this.entityData.get(CRAWLING);
    }

    public void setCrawling(boolean crawling) {
        this.entityData.set(CRAWLING, crawling);
    }

    public int getCrawlingCooldown() {
        return this.entityData.get(CRAWLING_COOLDOWN);
    }

    public void setCrawlingCooldown(int cooldown) {
        this.entityData.set(CRAWLING_COOLDOWN, cooldown);
    }

    public static class WaterCrawlerRandomSwimGoal extends RandomSwimmingGoal {

        protected final AmbientWaterCrawlingMob ambientMob;

        public WaterCrawlerRandomSwimGoal(AmbientWaterCrawlingMob ambientMob, double speedModifier, int interval) {
            super(ambientMob, speedModifier, interval);
            this.ambientMob = ambientMob;
        }

        @Override
        public boolean canUse() {
            return this.ambientMob.isInWaterOrBubble() && !this.ambientMob.onGround() && !this.ambientMob.isCrawling() && super.canUse();
        }

        @Override
        public boolean canContinueToUse() {
            return this.ambientMob.isInWaterOrBubble() && !this.ambientMob.onGround() && super.canContinueToUse();
        }
    }

    public static class WaterCrawlerRandomStrollGoal extends RandomStrollGoal {

        private final AmbientWaterCrawlingMob ambientMob;

        public WaterCrawlerRandomStrollGoal(AmbientWaterCrawlingMob ambientMob, double speedModifier) {
            super(ambientMob, speedModifier);
            this.ambientMob = ambientMob;
        }

        @Override
        public boolean canUse() {
            return this.ambientMob.isInWaterOrBubble() && this.ambientMob.onGround() && super.canUse();
        }

        @Override
        public boolean canContinueToUse() {
            return this.ambientMob.isInWaterOrBubble() && this.ambientMob.onGround() && super.canContinueToUse();
        }
    }

    public static class WaterCrawlerFindWaterGoal extends MoveToBlockGoal {

        protected final AmbientWaterCrawlingMob ambientMob;

        public WaterCrawlerFindWaterGoal(AmbientWaterCrawlingMob ambientMob, double speedModifier) {
            super(ambientMob, speedModifier, 16);
            this.ambientMob = ambientMob;
        }

        @Override
        public boolean canUse() {
            return !this.ambientMob.isInWater() && super.canUse();
        }

        @Override
        protected @NotNull BlockPos getMoveToTarget() {
            return this.blockPos;
        }

        @Override
        public boolean canContinueToUse() {
            return super.canContinueToUse() && !this.ambientMob.isInWater();
        }

        @Override
        protected boolean isValidTarget(LevelReader level, @NotNull BlockPos pos) {
            return level.getBlockState(pos).is(Blocks.WATER);
        }
    }
}
