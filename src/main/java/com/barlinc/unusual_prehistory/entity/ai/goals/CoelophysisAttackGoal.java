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
    private static final int PRE_ATTACK_PAUSE_TICKS = 5;
    private static final int ATTACK_LENGTH = 17;
    private static final int FIRST_RECOVERY = 9;
    private static final int SECOND_RECOVERY = 14;
    private static final double ATTACK_REACH = 3.5D;
    private static final double MAX_PLAYER_CHASE_DISTANCE_SQR = 32.0D * 32.0D;
    private static final double CHASE_SPEED = 1.25D;

    private final Coelophysis coelophysis;
    private LivingEntity attackTarget;
    private BlockPos lastPathTarget;
    private int pathRecalculationDelay;
    private int attackCooldown;
    private int pendingAttackState;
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
        LivingEntity target = this.coelophysis.getTarget();
        if (this.coelophysis.isBaby()
                || this.coelophysis.isTame()
                || this.coelophysis.isPacified()
                || this.coelophysis.isEepy()
                || !this.isValidTarget(target)
                || !super.canContinueToUse()) {
            return false;
        }
        return !(target instanceof Player)
                || this.coelophysis.distanceToSqr(target) <= MAX_PLAYER_CHASE_DISTANCE_SQR;
    }

    private boolean isValidTarget(LivingEntity target) {
        return target instanceof Rabbit
                || target instanceof Player player && this.coelophysis.canRetaliateAgainst(player);
    }

    @Override
    public void start() {
        super.start();
        this.attackTarget = null;
        this.lastPathTarget = null;
        this.pathRecalculationDelay = 0;
        this.attackCooldown = 0;
        this.pendingAttackState = 0;
        this.hitApplied = false;
    }

    @Override
    public void stop() {
        super.stop();
        this.attackTarget = null;
        this.lastPathTarget = null;
        this.pathRecalculationDelay = 0;
        this.attackCooldown = 0;
        this.pendingAttackState = 0;
        this.hitApplied = false;
        this.timer = 0;
    }

    @Override
    public void tick() {
        LivingEntity target = this.coelophysis.getTarget();
        if (target == null) {
            return;
        }

        this.coelophysis.getLookControl().setLookAt(target, 30.0F, 30.0F);

        int attackState = this.coelophysis.getAttackState();
        if (attackState == ATTACK_LEFT || attackState == ATTACK_RIGHT) {
            this.stopHorizontalMovement();
            this.timer++;

            if (this.timer == HIT_TICK && !this.hitApplied) {
                this.applyStrike(attackState);
            }

            if (this.timer >= ATTACK_LENGTH) {
                this.attackCooldown = attackState == ATTACK_LEFT
                        ? FIRST_RECOVERY + this.coelophysis.getRandom().nextInt(5)
                        : SECOND_RECOVERY + this.coelophysis.getRandom().nextInt(7);
                this.coelophysis.setAttackState(0);
                this.timer = 0;
                this.attackTarget = null;
                this.pendingAttackState = 0;
                this.hitApplied = false;
            }
            return;
        }

        if (this.attackTarget != null) {
            if (this.attackTarget != target
                    || !this.isValidTarget(target)
                    || !target.isAlive()
                    || target.level() != this.coelophysis.level()
                    || !this.isInTailRange(target)) {
                this.attackTarget = null;
                this.pendingAttackState = 0;
                this.timer = 0;
                this.hitApplied = false;
                this.coelophysis.setRunning(true);
                this.updatePathToTarget(target);
                return;
            }

            this.stopHorizontalMovement();
            this.timer++;
            if (this.timer >= PRE_ATTACK_PAUSE_TICKS) {
                this.timer = 0;
                this.coelophysis.setAttackState(this.pendingAttackState);
                this.pendingAttackState = 0;
            }
            return;
        }

        if (this.attackCooldown > 0) {
            this.attackCooldown--;
        }

        if (this.isInTailRange(target)) {
            if (this.attackCooldown == 0) {
                this.beginRandomAttack(target);
            } else {
                this.stopHorizontalMovement();
            }
            return;
        }

        this.coelophysis.setRunning(true);
        this.updatePathToTarget(target);
    }

    private void beginRandomAttack(LivingEntity target) {
        this.pendingAttackState = this.coelophysis.getRandom().nextBoolean() ? ATTACK_LEFT : ATTACK_RIGHT;
        this.attackTarget = target;
        this.timer = 0;
        this.hitApplied = false;
        this.lastPathTarget = null;
        this.pathRecalculationDelay = 0;
        this.stopHorizontalMovement();
    }

    private void stopHorizontalMovement() {
        this.coelophysis.getNavigation().stop();
        this.coelophysis.setRunning(false);
        this.coelophysis.setSpeed(0.0F);
        this.coelophysis.getMoveControl().setWantedPosition(
                this.coelophysis.getX(), this.coelophysis.getY(), this.coelophysis.getZ(), 0.0D);
        this.coelophysis.setDeltaMovement(
                this.coelophysis.getDeltaMovement().multiply(0.0D, 1.0D, 0.0D));
    }

    private void applyStrike(int attackState) {
        this.hitApplied = true;
        LivingEntity target = this.attackTarget;
        if (target == null || target != this.coelophysis.getTarget()
                || !target.isAlive() || target.level() != this.coelophysis.level()
                || !this.isInTailRange(target)) {
            return;
        }

        double damageMultiplier = attackState == ATTACK_LEFT ? 0.5D : 0.625D;
        float damage = (float) (this.coelophysis.getAttributeValue(Attributes.ATTACK_DAMAGE) * damageMultiplier);
        if (target.hurt(this.coelophysis.damageSources().mobAttack(this.coelophysis), damage)) {
            double knockback = attackState == ATTACK_LEFT ? 0.35D : 0.45D;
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

    private void updatePathToTarget(LivingEntity target) {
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
