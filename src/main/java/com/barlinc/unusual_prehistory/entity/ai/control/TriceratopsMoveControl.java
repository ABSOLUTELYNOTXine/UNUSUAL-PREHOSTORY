package com.barlinc.unusual_prehistory.entity.ai.control;

import com.barlinc.unusual_prehistory.entity.mob.mesozoic.Triceratops;

public class TriceratopsMoveControl extends PrehistoricMoveControl {
    private final Triceratops triceratops;

    public TriceratopsMoveControl(Triceratops triceratops) {
        super(triceratops);
        this.triceratops = triceratops;
    }

    @Override
    public void rotateBody() {
        int attackState = this.triceratops.getAttackState();
        if (attackState >= 21 && attackState <= 23) {
            return;
        }
        super.rotateBody();
    }
}
