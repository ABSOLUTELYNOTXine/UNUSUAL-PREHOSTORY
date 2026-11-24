package com.barlinc.unusual_prehistory.entity.ai.goals;

import com.barlinc.unusual_prehistory.entity.mob.mesozoic.Anurognathus;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

import java.util.EnumSet;

public class AnurognathusRetaliationGoal extends Goal {

    private enum Phase {
        ASCEND,
        DIVE,
        FINISHED
    }

    private static final double ASCENT_HEIGHT = 15.0D;
    private static final double BITE_DISTANCE_SQR = 6.25D;
    private static final double ASCENT_SPEED = 1.35D;
    private static final double DIVE_SPEED = 1.85D;
    private static final int MAX_ASCENT_TICKS = 160;
    private static final int MAX_DIVE_TICKS = 240;

    private final Anurognathus mob;
    private LivingEntity attacker;
    private Phase phase = Phase.FINISHED;
    private Vec3 ascentTarget = Vec3.ZERO;
    private Vec3 lastDiveTarget;
    private int phaseTicks;
    private int pathUpdateDelay;

    public AnurognathusRetaliationGoal(Anurognathus mob) {
        this.mob = mob;
        this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        return this.mob.getPendingRetaliationTarget() != null
                && !this.mob.isRetaliationSequenceActive();
    }

    @Override
    public boolean canContinueToUse() {
        return this.phase != Phase.FINISHED && this.isValidAttacker();
    }

    @Override
    public void start() {
        this.attacker = this.mob.consumePendingRetaliationTarget();
        if (!this.isValidAttacker()) {
            this.mob.requestRetaliationFlee();
            this.phase = Phase.FINISHED;
            return;
        }

        this.mob.setRetaliationSequenceActive(true);
        this.mob.setRunning(false);
        this.mob.setEepy(false);
        this.mob.setFlying(true);
        if (this.mob.isLandNavigator) {
            this.mob.switchNavigator(false);
        }
        this.mob.getNavigation().stop();

        if (this.mob.onGround()) {
            this.mob.setDeltaMovement(this.mob.getDeltaMovement().add(0.0D, 0.3D, 0.0D));
        }

        Vec3 away = new Vec3(
                this.mob.getX() - this.attacker.getX(),
                0.0D,
                this.mob.getZ() - this.attacker.getZ()
        );
        if (away.horizontalDistanceSqr() < 1.0E-4D) {
            double angle = this.mob.getRandom().nextDouble() * Math.PI * 2.0D;
            away = new Vec3(Math.cos(angle), 0.0D, Math.sin(angle));
        }
        away = away.normalize().scale(3.0D);

        double targetY = Math.min(
                this.mob.getY() + ASCENT_HEIGHT,
                this.mob.level().getMaxBuildHeight() - 2.0D
        );
        this.ascentTarget = new Vec3(
                this.mob.getX() + away.x,
                targetY,
                this.mob.getZ() + away.z
        );

        this.phase = Phase.ASCEND;
        this.phaseTicks = 0;
        this.pathUpdateDelay = 0;
        this.moveToAscentTarget();
    }

    @Override
    public void tick() {
        if (!this.isValidAttacker()) {
            this.mob.requestRetaliationFlee();
            this.phase = Phase.FINISHED;
            return;
        }

        this.mob.getLookControl().setLookAt(this.attacker, 30.0F, 30.0F);
        if (this.phase == Phase.ASCEND) {
            this.tickAscent();
        } else if (this.phase == Phase.DIVE) {
            this.tickDive();
        }
    }

    private void tickAscent() {
        this.phaseTicks++;
        boolean reachedTarget = this.mob.position().distanceToSqr(this.ascentTarget) <= 4.0D;
        boolean reachedAltitude = this.mob.getY() >= this.ascentTarget.y - 1.0D
                && this.mob.getNavigation().isDone();

        if (reachedTarget || reachedAltitude || this.phaseTicks >= MAX_ASCENT_TICKS) {
            this.beginDive();
            return;
        }

        if (this.mob.getNavigation().isDone()) {
            this.mob.getMoveControl().setWantedPosition(
                    this.ascentTarget.x,
                    this.ascentTarget.y,
                    this.ascentTarget.z,
                    ASCENT_SPEED
            );
        }
    }

    private void beginDive() {
        this.phase = Phase.DIVE;
        this.phaseTicks = 0;
        this.pathUpdateDelay = 0;
        this.lastDiveTarget = null;
        this.mob.getNavigation().stop();
        this.mob.setDeltaMovement(this.mob.getDeltaMovement().add(0.0D, -0.1D, 0.0D));
        this.updateDivePath();
    }

    private void tickDive() {
        this.phaseTicks++;
        if (this.mob.distanceToSqr(this.attacker) <= BITE_DISTANCE_SQR) {
            this.mob.performDefensiveBite(this.attacker);
            this.mob.requestRetaliationFlee();
            this.phase = Phase.FINISHED;
            return;
        }

        if (this.phaseTicks >= MAX_DIVE_TICKS) {
            this.mob.requestRetaliationFlee();
            this.phase = Phase.FINISHED;
            return;
        }

        if (this.pathUpdateDelay > 0) {
            this.pathUpdateDelay--;
        }
        if (this.pathUpdateDelay <= 0
                || this.lastDiveTarget == null
                || this.attacker.position().distanceToSqr(this.lastDiveTarget) > 4.0D) {
            this.updateDivePath();
        }
    }

    private void moveToAscentTarget() {
        boolean pathStarted = this.mob.getNavigation().moveTo(
                this.ascentTarget.x,
                this.ascentTarget.y,
                this.ascentTarget.z,
                ASCENT_SPEED
        );
        if (!pathStarted) {
            this.mob.getMoveControl().setWantedPosition(
                    this.ascentTarget.x,
                    this.ascentTarget.y,
                    this.ascentTarget.z,
                    ASCENT_SPEED
            );
        }
    }

    private void updateDivePath() {
        Vec3 targetPosition = this.attacker.position().add(
                0.0D,
                this.attacker.getBbHeight() * 0.5D,
                0.0D
        );
        boolean pathStarted = this.mob.getNavigation().moveTo(this.attacker, DIVE_SPEED);
        if (!pathStarted) {
            this.mob.getNavigation().stop();
            this.mob.getMoveControl().setWantedPosition(
                    targetPosition.x,
                    targetPosition.y,
                    targetPosition.z,
                    DIVE_SPEED
            );
        }
        this.lastDiveTarget = this.attacker.position();
        this.pathUpdateDelay = 8;
    }

    private boolean isValidAttacker() {
        return this.attacker != null
                && this.attacker.isAlive()
                && this.attacker.level() == this.mob.level()
                && this.attacker != this.mob
                && this.attacker.getType() != this.mob.getType()
                && !this.mob.isAlliedTo(this.attacker);
    }

    @Override
    public void stop() {
        this.mob.getNavigation().stop();
        this.mob.setRetaliationSequenceActive(false);
        this.mob.clearPendingRetaliationTarget();
        this.attacker = null;
        this.phase = Phase.FINISHED;
    }
}
