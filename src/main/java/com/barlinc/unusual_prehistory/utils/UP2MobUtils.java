package com.barlinc.unusual_prehistory.utils;

import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.phys.Vec3;

public final class UP2MobUtils {
    private UP2MobUtils() {
    }

    public static void travelInWater(Mob mob, Vec3 travelVector) {
        mob.moveRelative(mob.getSpeed(), travelVector);
        mob.move(MoverType.SELF, mob.getDeltaMovement());
        mob.setDeltaMovement(mob.getDeltaMovement().scale(0.9D));
        if (mob.horizontalCollision && mob.isEyeInFluid(FluidTags.WATER) && mob.getNavigation().getPath() != null) {
            mob.setDeltaMovement(mob.getDeltaMovement().add(0.0D, 0.005D, 0.0D));
        }
    }
}
