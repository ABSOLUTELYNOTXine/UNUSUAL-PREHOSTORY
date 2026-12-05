package com.barlinc.unusual_prehistory.entity.ai.control;

import com.barlinc.unusual_prehistory.entity.mob.mesozoic.Triceratops;
import com.barlinc.unusual_prehistory.entity.mob.mesozoic.TriceratopsTrace;

public class TriceratopsMoveControl extends PrehistoricMoveControl {
    private final Triceratops triceratops;

    public TriceratopsMoveControl(Triceratops triceratops) {
        super(triceratops);
        this.triceratops = triceratops;
    }

    @Override
    public void tick() {
        if (!this.triceratops.isTraceLoggingActive()) {
            super.tick();
            return;
        }

        boolean refusedToMove = this.triceratops.refuseToMove();
        TriceratopsTrace.log(this.triceratops, "MOVE_CONTROL_BEFORE",
                "refuseToMove=" + refusedToMove + " " + this.getTraceState());
        super.tick();
        TriceratopsTrace.log(this.triceratops, "MOVE_CONTROL_AFTER",
                "refuseToMove=" + refusedToMove + " " + this.getTraceState());
    }

    public String getTraceState() {
        return "operation=" + this.operation
                + ",wanted=(" + this.wantedX + "," + this.wantedY + "," + this.wantedZ + ")"
                + ",speedModifier=" + this.speedModifier
                + ",strafe=(" + this.strafeForwards + "," + this.strafeRight + ")";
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
