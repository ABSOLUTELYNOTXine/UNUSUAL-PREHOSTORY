package com.barlinc.unusual_prehistory.entity.ai.goals;

import com.barlinc.unusual_prehistory.entity.mob.base.PrehistoricSchoolingAquaticMob;
import net.minecraft.world.entity.ai.goal.Goal;

import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;

public class FollowPrehistoricVariantLeaderGoal extends Goal {
    protected final PrehistoricSchoolingAquaticMob mob;
    private int timeToRecalcPath;
    private int nextStartTick;

    public FollowPrehistoricVariantLeaderGoal(PrehistoricSchoolingAquaticMob mob) {
        this.mob = mob;
        this.nextStartTick = this.nextStartTick(mob);
    }

    protected int nextStartTick(PrehistoricSchoolingAquaticMob mob) {
        return reducedTickDelay(200 + mob.getRandom().nextInt(200) % 20);
    }

    @Override
    public boolean canUse() {
        if (this.mob.isSitting() || this.mob.hasFollowers()) return false;
        if (this.mob.isFollower()) return true;
        if (this.nextStartTick > 0) {
            this.nextStartTick--;
            return false;
        }
        this.nextStartTick = this.nextStartTick(this.mob);
        Predicate<PrehistoricSchoolingAquaticMob> predicate = fish ->
                Objects.equals(this.mob.getVariantRawId(), fish.getVariantRawId())
                        && (fish.canBeFollowed() || (!fish.isFollower() && !fish.hasFollowers()));
        List<? extends PrehistoricSchoolingAquaticMob> nearby = this.mob.level().getEntitiesOfClass(this.mob.getClass(), this.mob.getBoundingBox().inflate(10.0D), predicate);
        PrehistoricSchoolingAquaticMob leader = nearby.stream()
                .map(entity -> (PrehistoricSchoolingAquaticMob) entity)
                .filter(PrehistoricSchoolingAquaticMob::canBeFollowed)
                .findAny()
                .orElse(this.mob);
        leader.addFollowers(nearby.stream().filter(fish -> fish != leader && !fish.isFollower() && !fish.hasFollowers()));
        return this.mob.isFollower();
    }

    @Override
    public boolean canContinueToUse() {
        return this.mob.isFollower() && this.mob.inRangeOfLeader();
    }

    @Override
    public void start() {
        this.timeToRecalcPath = 0;
    }

    @Override
    public void stop() {
        this.mob.stopFollowing();
    }

    @Override
    public void tick() {
        if (this.timeToRecalcPath-- <= 0) {
            this.timeToRecalcPath = this.adjustedTickDelay(10);
            this.mob.pathToLeader();
        }
    }
}
