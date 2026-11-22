package com.barlinc.unusual_prehistory.entity.base;

import com.barlinc.unusual_prehistory.entity.utils.UP2Poses;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.level.Level;

public abstract class PrehistoricMob extends com.barlinc.unusual_prehistory.entity.mob.base.PrehistoricMob {

    private static final EntityDataAccessor<Long> SIT_POSE_TICKS = SynchedEntityData.defineId(PrehistoricMob.class, EntityDataSerializers.LONG);

    public final AnimationState sitStartAnimationState = new AnimationState();
    public final AnimationState sitEndAnimationState = new AnimationState();

    protected PrehistoricMob(EntityType<? extends PrehistoricMob> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(SIT_POSE_TICKS, 0L);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putLong("SitPoseTicks", this.getSitPoseTicks());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.setSitPoseTicks(tag.getLong("SitPoseTicks"));
        super.setSitting(this.isMobSitting());
    }

    @Override
    public void setSitting(boolean sitting) {
        boolean wasSitting = this.isMobSitting();
        if (sitting && !wasSitting) {
            this.setPose(UP2Poses.SITTING.get());
            this.setSitPoseTicks(-this.level().getGameTime());
            this.refreshDimensions();
        } else if (!sitting && wasSitting) {
            this.setPose(Pose.STANDING);
            this.setSitPoseTicks(this.level().getGameTime());
            this.refreshDimensions();
        }
        super.setSitting(sitting);
    }

    public void setPacified(boolean pacified) {
        this.setPacifiedTicks(pacified ? -1 : 0);
    }

    public long getSitPoseTicks() {
        return this.entityData.get(SIT_POSE_TICKS);
    }

    public void setSitPoseTicks(long ticks) {
        this.entityData.set(SIT_POSE_TICKS, ticks);
    }

    public long getSitPoseTime() {
        return this.level().getGameTime() - Math.abs(this.getSitPoseTicks());
    }

    public boolean isMobSitting() {
        return this.getSitPoseTicks() < 0L;
    }

    public boolean isMobVisuallySitting() {
        return (this.getSitPoseTime() < 0L) != this.isMobSitting();
    }

    public long getSitPoseTransitionTime() {
        return 20L;
    }

    public boolean isInSitPoseTransition() {
        return this.getSitPoseTime() < this.getSitPoseTransitionTime();
    }

    public boolean isVisuallySitting() {
        long sitPoseTime = this.getSitPoseTime();
        return this.isMobSitting() && sitPoseTime < this.getSitPoseTransitionTime() && sitPoseTime >= 0L;
    }

    public void startSitting() {
        if (this.isMobSitting()) return;
        this.setSitting(true);
    }

    public void stopSitting() {
        if (!this.isMobSitting()) return;
        this.setSitting(false);
    }

    public void stopSittingInstantly() {
        this.setPose(Pose.STANDING);
        this.setSitPoseTicks(Math.max(0L, this.level().getGameTime() - 53L));
        super.setSitting(false);
        this.refreshDimensions();
    }

    public void resetSitPoseTicks(long gameTime) {
        this.setSitPoseTicks(Math.max(0L, gameTime - 53L));
    }
}
