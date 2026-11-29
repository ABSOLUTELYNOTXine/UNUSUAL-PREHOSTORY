package com.barlinc.unusual_prehistory.entity.ai.goals;

import com.barlinc.unusual_prehistory.entity.mob.base.PrehistoricMob;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import org.jetbrains.annotations.Nullable;

import java.util.function.Predicate;

public class IdleAnimationGoal extends Goal {

    // todo: add canUse predicate?

    protected final PrehistoricMob prehistoricMob;
    protected int timer;
    protected final int animationTime;
    protected final int idleState;
    protected final boolean stopMoving;
    protected final boolean stopIfHurt;
    protected final boolean stopInWater;
    @Nullable
    private final Predicate<Mob> startPredicate;
    private final float chance;

    public IdleAnimationGoal(PrehistoricMob prehistoricMob, int animationTime, int idleState) {
        this(prehistoricMob, animationTime, idleState, true, true, true);
    }

    public IdleAnimationGoal(PrehistoricMob prehistoricMob, int animationTime, int idleState, boolean stopMoving) {
        this(prehistoricMob, animationTime, idleState, stopMoving, true, true);
    }

    public IdleAnimationGoal(PrehistoricMob prehistoricMob, int animationTime, int idleState, boolean stopMoving, boolean stopInWater) {
        this(prehistoricMob, animationTime, idleState, stopMoving, true, stopInWater);
    }

    public IdleAnimationGoal(PrehistoricMob prehistoricMob, int animationTime, int idleState, boolean stopMoving, boolean stopIfHurt, boolean stopInWater) {
        this(prehistoricMob, animationTime, idleState, stopMoving, stopIfHurt, stopInWater, null, 1.0F);
    }

    public IdleAnimationGoal(PrehistoricMob prehistoricMob, int animationTime, int idleState, boolean stopMoving, float chance, Predicate<Mob> canUse) {
        this(prehistoricMob, animationTime, idleState, stopMoving, false, false, canUse, chance);
    }

    private IdleAnimationGoal(PrehistoricMob prehistoricMob, int animationTime, int idleState, boolean stopMoving, boolean stopIfHurt, boolean stopInWater, @Nullable Predicate<Mob> startPredicate, float chance) {
        this.prehistoricMob = prehistoricMob;
        this.animationTime = animationTime;
        this.idleState = idleState;
        this.stopMoving = stopMoving;
        this.stopIfHurt = stopIfHurt;
        this.stopInWater = stopInWater;
        this.startPredicate = startPredicate;
        this.chance = chance;
    }

    @Override
    public boolean canUse() {
        if (this.startPredicate != null) {
            if (this.isInCombat()) {
                return false;
            } else if (this.stopMoving && !this.prehistoricMob.getNavigation().isDone()) {
                return false;
            }
            return this.startPredicate.test(this.prehistoricMob)
                    && this.prehistoricMob.getIdleAnimationCooldown() == 0
                    && this.prehistoricMob.getRandom().nextFloat() < this.chance
                    && this.prehistoricMob.isAlive()
                    && this.prehistoricMob.getIdleState() == 0
                    && !this.prehistoricMob.isEepy();
        }

        if (this.stopIfHurt && this.prehistoricMob.getLastHurtByMob() != null) return false;
        else if (this.stopMoving && !this.prehistoricMob.getNavigation().isDone()) return false;
        else if (this.stopInWater && this.prehistoricMob.isInWater()) return false;
        return this.prehistoricMob.isAlive() && this.prehistoricMob.getIdleState() == 0 && !this.prehistoricMob.isEepy() && !this.prehistoricMob.isDancing();
    }

    @Override
    public void start() {
        this.prehistoricMob.setIdleState(this.idleState);
        if (this.startPredicate != null) {
            this.prehistoricMob.setIdleAnimationCooldown(this.prehistoricMob.getIdleAnimationCooldown(this.idleState));
        }
        this.timer = this.animationTime;
        if (this.stopMoving) this.prehistoricMob.getNavigation().stop();
    }

    @Override
    public boolean canContinueToUse() {
        if (this.startPredicate != null) {
            return !this.isInCombat()
                    && this.startPredicate.test(this.prehistoricMob)
                    && this.timer > 0
                    && this.prehistoricMob.getIdleState() == this.idleState
                    && this.prehistoricMob.isAlive()
                    && !this.prehistoricMob.isEepy();
        }

        if (this.stopIfHurt && this.prehistoricMob.getLastHurtByMob() != null) return false;
        else if (this.stopInWater && this.prehistoricMob.isInWater()) return false;
        return !this.prehistoricMob.isDancing() && !this.prehistoricMob.isEepy() && this.prehistoricMob.getTarget() == null && this.timer > 0 && this.prehistoricMob.isAlive() && this.prehistoricMob.getIdleState() == this.idleState;
    }

    @Override
    public void tick() {
        this.timer--;
        if (this.stopMoving) this.prehistoricMob.getNavigation().stop();
    }

    @Override
    public void stop() {
        this.prehistoricMob.setIdleState(0);
        if (this.startPredicate != null && this.stopMoving) {
            this.prehistoricMob.getNavigation().stop();
        }
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }

    private boolean isInCombat() {
        return this.prehistoricMob.getLastHurtByMob() != null || this.prehistoricMob.getTarget() != null;
    }
}
