import unittest
from pathlib import Path


ROOT = Path(__file__).resolve().parents[2]
ENTITY = ROOT / "src/main/java/com/barlinc/unusual_prehistory/entity/mob/mesozoic/Coelophysis.java"
GOAL = ROOT / "src/main/java/com/barlinc/unusual_prehistory/entity/ai/goals/CoelophysisAttackGoal.java"
MODEL = ROOT / "src/main/java/com/barlinc/unusual_prehistory/client/models/entity/mob/mesozoic/CoelophysisModel.java"


class CoelophysisCombatTest(unittest.TestCase):
    def test_only_rabbits_are_passive_prey_and_shared_dromaeosaur_tag_is_not_used(self):
        source = ENTITY.read_text(encoding="utf-8")
        self.assertIn("Rabbit.class", source)
        self.assertIn("new HurtByTargetGoal(this)", source)
        self.assertIn("getLastHurtByMob()", source)
        self.assertNotIn("DROMAEOSAURUS_TARGETS", source)

    def test_player_retaliation_rejects_creative_spectator_baby_tame_and_pacified(self):
        source = ENTITY.read_text(encoding="utf-8")
        predicate = source.split("public boolean canRetaliateAgainst", 1)[1].split(
            "public static AttributeSupplier.Builder createAttributes", 1
        )[0]
        for requirement in (
            "!player.isCreative()",
            "!player.isSpectator()",
            "!this.isBaby()",
            "!this.isTame()",
            "!this.isPacified()",
        ):
            self.assertIn(requirement, predicate)

    def test_player_hit_bypasses_panic_only_for_current_attacker_and_not_environmental_panic(self):
        source = ENTITY.read_text(encoding="utf-8")
        self.assertIn("Coelophysis.this.getLastHurtByMob()", source)
        self.assertIn("Coelophysis.this.getTarget() == player", source)
        self.assertIn("!Coelophysis.this.isOnFire()", source)
        self.assertIn("!Coelophysis.this.isFreezing()", source)
        self.assertIn("this.goalSelector.addGoal(3, new CoelophysisAttackGoal(this))", source)
        self.assertIn("return super.canUse();", source)

    def test_two_tail_attacks_are_random_and_each_strike_hits_only_once(self):
        source = GOAL.read_text(encoding="utf-8")
        self.assertIn("nextBoolean() ? ATTACK_LEFT : ATTACK_RIGHT", source)
        self.assertIn("private boolean hitApplied;", source)
        self.assertIn("this.attackTimer >= HIT_TICK && !this.hitApplied", source)
        self.assertIn("target.hurt(this.coelophysis.damageSources().mobAttack(this.coelophysis), damage)", source)
        self.assertIn("ATTACK_LENGTH = 17", source)
        self.assertIn("MAX_PLAYER_CHASE_DISTANCE_SQR", source)

    def test_tail_whip_keeps_the_original_chase_while_target_remains_valid(self):
        source = GOAL.read_text(encoding="utf-8")
        self.assertNotIn("PRE_ATTACK_PAUSE_TICKS", source)
        self.assertNotIn("pendingAttackState", source)
        self.assertIn("private int activeAttackState;", source)

        start = source.split("private void beginTailWhip", 1)[1].split(
            "private void tickTailWhip", 1
        )[0]
        self.assertIn("this.coelophysis.setRunning(true);", start)
        self.assertIn("this.updatePathToTarget(target);", start)
        self.assertIn("this.coelophysis.setAttackState(this.activeAttackState)", start)
        self.assertLess(start.index("setRunning(true)"), start.index("setAttackState("))
        self.assertLess(start.index("updatePathToTarget(target)"), start.index("setAttackState("))
        self.assertNotIn("holdPosition", start)

        active = source.split("private void tickTailWhip", 1)[1].split(
            "private void applyStrike", 1
        )[0]
        valid_target_branch = active.split("} else {", 1)[0]
        invalid_target_branch = active.split("} else {", 1)[1]
        self.assertIn("this.coelophysis.setRunning(true);", valid_target_branch)
        self.assertIn("this.updatePathToTarget(target);", valid_target_branch)
        self.assertIn("this.holdPosition();", invalid_target_branch)
        self.assertIn("this.attackTimer >= ATTACK_LENGTH", active)
        self.assertIn("this.attackTimer >= HIT_TICK && !this.hitApplied", active)
        self.assertNotIn("isInTailRange(", active)
        self.assertNotIn("setAttackState(0)", active.split("if (this.attackTimer >= ATTACK_LENGTH)", 1)[0])

    def test_invalid_target_falls_back_to_stationary_hold(self):
        source = GOAL.read_text(encoding="utf-8")
        active = source.split("private void tickTailWhip", 1)[1].split(
            "private void applyStrike", 1
        )[0]
        valid_target_branch, invalid_target_branch = active.split("} else {", 1)
        self.assertIn("this.coelophysis.setRunning(true);", valid_target_branch)
        self.assertIn("this.updatePathToTarget(target);", valid_target_branch)
        self.assertIn("this.holdPosition();", invalid_target_branch)

        hold = source.split("private void holdPosition", 1)[1].split(
            "private void updatePathToTarget", 1
        )[0]
        self.assertIn("this.coelophysis.getNavigation().stop()", hold)
        self.assertIn("this.coelophysis.setRunning(false)", hold)
        self.assertIn("this.coelophysis.setSpeed(0.0F)", hold)
        self.assertIn("this.coelophysis.getMoveControl().setWantedPosition(", hold)
        self.assertIn(
            "this.coelophysis.getDeltaMovement().multiply(0.0D, 1.0D, 0.0D)",
            hold,
        )

    def test_attack_states_drive_both_client_animation_clips(self):
        entity = ENTITY.read_text(encoding="utf-8")
        model = MODEL.read_text(encoding="utf-8")
        self.assertIn("attack1AnimationState.animateWhen(this.getAttackState() == 1, tickCount)", entity)
        self.assertIn("attack2AnimationState.animateWhen(this.getAttackState() == 2, tickCount)", entity)
        self.assertIn("CoelophysisAnimations.TAIL_WHIP_BLEND1", model)
        self.assertIn("CoelophysisAnimations.TAIL_WHIP_BLEND2", model)


if __name__ == "__main__":
    unittest.main()
