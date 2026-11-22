package com.barlinc.unusual_prehistory.entity.mob.base;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

public abstract class SchoolingAquaticMob extends PrehistoricSchoolingAquaticMob {

    protected SchoolingAquaticMob(EntityType<? extends SchoolingAquaticMob> entityType, Level level) {
        super(entityType, level);
    }
}
