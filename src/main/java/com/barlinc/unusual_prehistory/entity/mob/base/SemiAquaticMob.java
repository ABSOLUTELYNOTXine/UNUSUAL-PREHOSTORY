package com.barlinc.unusual_prehistory.entity.mob.base;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

public abstract class SemiAquaticMob extends PrehistoricAmphibiousMob {

    protected SemiAquaticMob(EntityType<? extends SemiAquaticMob> entityType, Level level) {
        super(entityType, level);
    }
}
