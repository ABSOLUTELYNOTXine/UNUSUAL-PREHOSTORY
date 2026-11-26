package com.barlinc.unusual_prehistory.entity.mob.base;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.stream.Stream;

public abstract class PrehistoricSchoolingAquaticMob extends PrehistoricAquaticMob {

    @Nullable
    private PrehistoricSchoolingAquaticMob leader;
    protected int schoolSize = 1;

    protected PrehistoricSchoolingAquaticMob(EntityType<? extends PrehistoricAquaticMob> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    public void tick() {
        super.tick();
        if (this.hasFollowers() && this.getRandom().nextInt(200) == 1) {
            List<? extends PrehistoricSchoolingAquaticMob> nearby = this.level().getEntitiesOfClass(this.getClass(), this.getBoundingBox().inflate(11.0D, 11.0D, 11.0D));
            int activeFollowers = (int) nearby.stream().filter(entity -> entity.isFollowing(this)
                    && entity.isAlive()
                    && entity.distanceToSqr(this) <= 121.0D).count();
            this.schoolSize = 1 + activeFollowers;
        }
    }

    @Override
    protected void playSwimSound(float volume) {
        float multiplier = 1.0F;
        if (this.leader != null) {
            multiplier = Math.max(1.0F - (this.leader.schoolSize - 1) * 0.1F, 0.4F);
        }
        this.playSound(this.getSwimSound(), volume * multiplier, 1.0F + (this.getRandom().nextFloat() - this.getRandom().nextFloat()) * 0.4F);
    }

    @Override
    public int getMaxSpawnClusterSize() {
        return this.getMaxSchoolSize();
    }

    public int getMaxSchoolSize() {
        return super.getMaxSpawnClusterSize();
    }

    public boolean isFollower() {
        return this.leader != null && this.leader.isAlive();
    }

    public boolean isFollowing(PrehistoricSchoolingAquaticMob entity) {
        return this.leader == entity;
    }

    public void startFollowing(PrehistoricSchoolingAquaticMob entity) {
        if (this.leader == entity) {
            return;
        }
        if (this.leader != null) {
            this.stopFollowing();
        }
        this.leader = entity;
        entity.addFollower();
    }

    public void stopFollowing() {
        if (this.leader != null) {
            this.leader.removeFollower();
            this.leader = null;
        }
    }

    protected void addFollower() {
        this.schoolSize++;
    }

    protected void removeFollower() {
        this.schoolSize = Math.max(1, this.schoolSize - 1);
    }

    public boolean canBeFollowed() {
        return this.hasFollowers() && this.schoolSize < this.getMaxSchoolSize();
    }

    public boolean hasFollowers() {
        return this.schoolSize > 1;
    }

    public boolean inRangeOfLeader() {
        return this.leader != null && this.distanceToSqr(this.leader) <= 121.0D;
    }

    public void addFollowers(Stream<? extends PrehistoricSchoolingAquaticMob> entities) {
        int availableSlots = this.getMaxSchoolSize() - this.schoolSize;
        if (this.isBaby() || availableSlots <= 0) {
            return;
        }
        entities.filter(entity -> entity != this && !entity.isFollower() && !entity.hasFollowers())
                .limit(availableSlots)
                .forEach(entity -> entity.startFollowing(this));
    }

    public void pathToLeader() {
        if (this.isFollower() && this.leader != null) {
            this.getNavigation().moveTo(this.leader, 1.0D);
        }
    }
}
