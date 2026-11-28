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
        self.assertIn("this.timer == HIT_TICK && !this.hitApplied", source)
        self.assertIn("target.hurt(this.coelophysis.damageSources().mobAttack(this.coelophysis), damage)", source)
        self.assertIn("ATTACK_LENGTH = 17", source)
        self.assertIn("MAX_PLAYER_CHASE_DISTANCE_SQR", source)

    def test_coelophysis_stops_before_the_original_tail_whip_starts(self):
        source = GOAL.read_text(encoding="utf-8")
        self.assertIn("PRE_ATTACK_PAUSE_TICKS = 5", source)
        self.assertIn("private int pendingAttackState;", source)
        self.assertIn("this.timer >= PRE_ATTACK_PAUSE_TICKS", source)
        self.assertIn("this.coelophysis.setAttackState(this.pendingAttackState)", source)
        self.assertIn(
            "this.coelophysis.getDeltaMovement().multiply(0.0D, 1.0D, 0.0D)",
            source,
        )
        self.assertIn("this.coelophysis.getMoveControl().setWantedPosition(", source)
        preparation = source.split("private void beginRandomAttack", 1)[1].split(
            "private void stopHorizontalMovement", 1
        )[0]
        self.assertNotIn("setAttackState(", preparation)

    def test_attack_states_drive_both_client_animation_clips(self):
        entity = ENTITY.read_text(encoding="utf-8")
        model = MODEL.read_text(encoding="utf-8")
        self.assertIn("attack1AnimationState.animateWhen(this.getAttackState() == 1, tickCount)", entity)
        self.assertIn("attack2AnimationState.animateWhen(this.getAttackState() == 2, tickCount)", entity)
        self.assertIn("CoelophysisAnimations.TAIL_WHIP_BLEND1", model)
        self.assertIn("CoelophysisAnimations.TAIL_WHIP_BLEND2", model)


if __name__ == "__main__":
    unittest.main()
