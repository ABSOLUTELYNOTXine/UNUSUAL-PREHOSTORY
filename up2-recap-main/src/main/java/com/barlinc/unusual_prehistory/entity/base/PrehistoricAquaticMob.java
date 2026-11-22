package com.barlinc.unusual_prehistory.entity.base;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

public abstract class PrehistoricAquaticMob extends com.barlinc.unusual_prehistory.entity.mob.base.PrehistoricAquaticMob {

    protected PrehistoricAquaticMob(EntityType<? extends PrehistoricAquaticMob> entityType, Level level) {
        super(entityType, level);
    }
}
