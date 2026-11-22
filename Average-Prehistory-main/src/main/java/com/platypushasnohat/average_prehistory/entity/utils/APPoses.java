package com.platypushasnohat.average_prehistory.entity.utils;

import net.minecraft.world.entity.Pose;

public enum APPoses {

    KNOCKOUT,
    REVIVE,
    STOMPING,
    TACKLING,
    MAUL_START,
    MAUL_CHARGE,
    MAULING,
    MAUL_FAIL,
    GRAB_START,
    GRAB,
    GRAB_END;

    public Pose get() {
        return Pose.valueOf(this.name());
    }
}
