package com.barlinc.unusual_prehistory.entity.ai.goals;

import com.barlinc.unusual_prehistory.entity.mob.mesozoic.Coelophysis;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.Rabbit;
import net.minecraft.world.entity.player.Player;

public class CoelophysisAttackGoal extends AttackGoal {

    private static final int ATTACK_LEFT = 1;
    private static final int ATTACK_RIGHT = 2;
    private static final int HIT_TICK = 3;
    private static final int ATTACK_LENGTH = 17;
    private static final int FIRST_RECOVERY = 9;
    private static final int SECOND_RECOVERY = 14;
    private static final double ATTACK_REACH = 3.5D;
    private static final double MAX_PLAYER_CHASE_DISTANCE_SQR = 32.0D * 32.0D;
    private static final double CHASE_SPEED = 1.25D;

    private final Coelophysis coelophysis;
    private LivingEntity attackTarget;
    private LivingEntity pathTarget;
    private BlockPos lastPathTarget;
    private int pathRecalculationDelay;
    private int attackCooldown;
    private int activeAttackState;
    private int attackTimer;
    private boolean hitApplied;

    public CoelophysisAttackGoal(Coelophysis coelophysis) {
        super(coelophysis);
        this.coelophysis = coelophysis;
    }

    @Override
    public boolean canUse() {
        return super.canUse()
                && !this.coelophysis.isTame()
                && !this.coelophysis.isPacified()
                && this.isValidTarget(this.coelophysis.getTarget());
    }

    @Override
    public boolean canContinueToUse() {
        if (this.coelophysis.isBaby()
                || this.coelophysis.isTame()
                || this.coelophysis.isPacified()
                || this.coelophysis.isEepy()
                || this.coelophysis.isVehicle()
                || this.coelophysis.isSitting()) {
            return false;
        }

        // Once a tail-whip starts, finish that exact clip even if target selection changes mid-swing.
        if (this.activeAttackState != 0) {
            return true;
        }

        LivingEntity target = this.coelophysis.getTarget();
        if (!this.isValidTarget(target) || !super.canContinueToUse()) {
            return false;
        }

        return this.isWithinPlayerChaseDistance(target);
    }

    private boolean isValidTarget(LivingEntity target) {
        return target instanceof Rabbit
                || target instanceof Player player && this.coelophysis.canRetaliateAgainst(player);
    }

    private boolean isWithinPlayerChaseDistance(LivingEntity target) {
        return !(target instanceof Player)
                || this.coelophysis.distanceToSqr(target) <= MAX_PLAYER_CHASE_DISTANCE_SQR;
    }

    @Override
    public void start() {
        super.start();
        this.attackTarget = null;
        this.pathTarget = null;
        this.lastPathTarget = null;
        this.pathRecalculationDelay = 0;
        this.attackCooldown = 0;
        this.activeAttackState = 0;
        this.attackTimer = 0;
        this.hitApplied = false;
    }

    @Override
    public void stop() {
        super.stop();
        this.attackTarget = null;
        this.pathTarget = null;
        this.lastPathTarget = null;
        this.pathRecalculationDelay = 0;
        this.attackCooldown = 0;
        this.activeAttackState = 0;
        this.attackTimer = 0;
        this.hitApplied = false;
    }

    @Override
    public void tick() {
        if (this.activeAttackState != 0) {
            this.tickTailWhip();
            return;
        }

        LivingEntity target = this.coelophysis.getTarget();
        if (!this.isValidTarget(target)) {
            return;
        }

        this.coelophysis.getLookControl().setLookAt(target, 30.0F, 30.0F);

        if (this.attackCooldown > 0) {
            this.attackCooldown--;
            this.coelophysis.setRunning(true);
            this.updatePathToTarget(target);
            return;
        }

        if (this.isInTailRange(target)) {
            this.beginTailWhip(target);
            return;
        }

        this.coelophysis.setRunning(true);
        this.updatePathToTarget(target);
    }

    private void beginTailWhip(LivingEntity target) {
        this.activeAttackState = this.coelophysis.getRandom().nextBoolean() ? ATTACK_LEFT : ATTACK_RIGHT;
        this.attackTarget = target;
        this.attackTimer = 0;
        this.hitApplied = false;

        this.coelophysis.setRunning(true);
        this.updatePathToTarget(target);
        this.coelophysis.setAttackState(this.activeAttackState);
    }

    private void tickTailWhip() {
        LivingEntity target = this.attackTarget;
        if (target != null
                && target.isAlive()
                && this.isValidTarget(target)
                && target.level() == this.coelophysis.level()
                && this.isWithinPlayerChaseDistance(target)) {
            this.coelophysis.setRunning(true);
            this.updatePathToTarget(target);
            this.coelophysis.getLookControl().setLookAt(target, 30.0F, 30.0F);
        } else {
            this.holdPosition();
        }

        this.attackTimer++;
        if (this.attackTimer >= HIT_TICK && !this.hitApplied) {
            this.applyStrike();
        }

        if (this.attackTimer >= ATTACK_LENGTH) {
            int completedAttack = this.activeAttackState;
            this.coelophysis.setAttackState(0);
            this.activeAttackState = 0;
            this.attackTarget = null;
            this.attackTimer = 0;
            this.hitApplied = false;
            this.attackCooldown = completedAttack == ATTACK_LEFT
                    ? FIRST_RECOVERY + this.coelophysis.getRandom().nextInt(5)
                    : SECOND_RECOVERY + this.coelophysis.getRandom().nextInt(7);
        }
    }

    private void applyStrike() {
        this.hitApplied = true;
        LivingEntity target = this.attackTarget;
        if (target == null
                || !target.isAlive()
                || target.level() != this.coelophysis.level()
                || !this.isValidTarget(target)
                || !this.isInTailRange(target)) {
            return;
        }

        double damageMultiplier = this.activeAttackState == ATTACK_LEFT ? 0.5D : 0.625D;
        float damage = (float) (this.coelophysis.getAttributeValue(Attributes.ATTACK_DAMAGE) * damageMultiplier);
        if (target.hurt(this.coelophysis.damageSources().mobAttack(this.coelophysis), damage)) {
            double knockback = this.activeAttackState == ATTACK_LEFT ? 0.35D : 0.45D;
            target.knockback(knockback,
                    this.coelophysis.getX() - target.getX(),
                    this.coelophysis.getZ() - target.getZ());
        }
    }

    private boolean isInTailRange(LivingEntity target) {
        double reach = ATTACK_REACH + target.getBbWidth() * 0.5D;
        return this.coelophysis.hasLineOfSight(target)
                && this.coelophysis.distanceToSqr(target) <= reach * reach;
    }

    private void holdPosition() {
        this.coelophysis.getNavigation().stop();
        this.coelophysis.setRunning(false);
        this.coelophysis.setSpeed(0.0F);
        this.coelophysis.getMoveControl().setWantedPosition(
                this.coelophysis.getX(),
                this.coelophysis.getY(),
                this.coelophysis.getZ(),
                0.0D);
        this.coelophysis.setDeltaMovement(
                this.coelophysis.getDeltaMovement().multiply(0.0D, 1.0D, 0.0D));
    }

    private void updatePathToTarget(LivingEntity target) {
        if (this.pathTarget != target) {
            this.pathTarget = target;
            this.lastPathTarget = null;
            this.pathRecalculationDelay = 0;
        }

        BlockPos targetPos = target.blockPosition();
        if (this.pathRecalculationDelay > 0) {
            this.pathRecalculationDelay--;
        }

        boolean targetMoved = this.lastPathTarget == null
                || this.lastPathTarget.distSqr(targetPos) >= 4.0D;
        boolean pathNearlyFinished = this.coelophysis.getNavigation().isDone()
                && this.pathRecalculationDelay <= 2;

        if (targetMoved || pathNearlyFinished || this.pathRecalculationDelay <= 0) {
            boolean pathStarted = this.coelophysis.getNavigation().moveTo(target, CHASE_SPEED);
            this.lastPathTarget = targetPos;
            this.pathRecalculationDelay = pathStarted ? 8 : 4;
        }
    }
}
