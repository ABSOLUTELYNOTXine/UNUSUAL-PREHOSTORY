package com.barlinc.unusual_prehistory.entity.ai.goals;

import com.barlinc.unusual_prehistory.entity.mob.mesozoic.Anurognathus;
import net.minecraft.world.entity.ai.util.HoverRandomPos;
import net.minecraft.world.phys.Vec3;

public class AnurognathusPanicGoal extends PrehistoricPanicGoal {

    private final Anurognathus anurognathus;

    public AnurognathusPanicGoal(Anurognathus mob, double speedModifier) {
        super(mob, speedModifier, 16, 10, false);
        this.anurognathus = mob;
    }

    @Override
    public boolean canUse() {
        return this.anurognathus.isRetaliationFleePending()
                ? this.findRandomPosition()
                : super.canUse();
    }

    @Override
    public void start() {
        super.start();
        this.anurognathus.clearRetaliationFleePending();
        this.anurognathus.setFlying(true);
        if (this.anurognathus.onGround()) {
            this.anurognathus.setDeltaMovement(this.anurognathus.getDeltaMovement().add(0.0D, 0.5D, 0.0D));
        }
    }

    @Override
    protected boolean findRandomPosition() {
        Vec3 pos;
        if (this.anurognathus.getLastHurtByMob() != null) {
            Vec3 away = this.anurognathus.position().subtract(this.anurognathus.getLastHurtByMob().position());
            if (away.horizontalDistanceSqr() < 1.0E-6D) {
                away = new Vec3(this.anurognathus.getRandom().nextGaussian(), 0.0D, this.anurognathus.getRandom().nextGaussian());
            }
            away = away.normalize().scale(1.5D);
            pos = HoverRandomPos.getPos(this.anurognathus, this.radius, this.height, away.x, away.z, (float) (Math.PI / 2.0D), this.height, Math.max(1, this.height / 2));
        } else {
            pos = HoverRandomPos.getPos(this.anurognathus, this.radius, this.height, 0.0D, 0.0D, (float) Math.PI, this.height, Math.max(1, this.height / 2));
        }

        if (pos == null) {
            return false;
        }
        this.posX = pos.x;
        this.posY = pos.y;
        this.posZ = pos.z;
        return true;
    }
}
