package com.barlinc.unusual_prehistory.entity.mob.mesozoic;

import com.barlinc.unusual_prehistory.entity.ai.control.TriceratopsMoveControl;
import com.mojang.logging.LogUtils;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.pathfinder.Path;
import org.slf4j.Logger;

public final class TriceratopsTrace {
    private static final Logger LOGGER = LogUtils.getLogger();

    private TriceratopsTrace() {
    }

    public static void log(Triceratops trike, String source, String detail) {
        if (!trike.isTraceLoggingActive()) {
            return;
        }

        LivingEntity target = trike.getTarget();
        String targetInfo = target == null
                ? "none"
                : target.getType() + "#"
                + target.getId()
                + " alive=" + target.isAlive()
                + " distanceSqr=" + trike.distanceToSqr(target)
                + " uuid=" + target.getUUID();

        Path path = trike.getNavigation().getPath();
        String pathInfo = path == null
                ? "none"
                : "done=" + path.isDone()
                + ",index=" + path.getNextNodeIndex()
                + ",nodes=" + path.getNodeCount();

        String moveInfo = trike.getMoveControl() instanceof TriceratopsMoveControl moveControl
                ? moveControl.getTraceState()
                : trike.getMoveControl().getClass().getSimpleName();

        LOGGER.info(
                "[UP3-TRIKE-TRACE] source={} tick={} state={} charging={} windup={} running={} "
                        + "target={} pos={} displacement={} velocity={} speed={} moveAttribute={} "
                        + "moveControl={} navDone={} path={} sitting={} orderedSit={} eepy={} "
                        + "noAi={} vehicle={} passenger={} leashed={} inWater={} onGround={} "
                        + "horizontalCollision={} verticalCollision={} block={} detail={}",
                source,
                trike.tickCount,
                trike.getAttackState(),
                trike.isCharging(),
                trike.isChargeWindup(),
                trike.isRunning(),
                targetInfo,
                trike.position(),
                trike.getTracePositionDelta(),
                trike.getDeltaMovement(),
                trike.getSpeed(),
                trike.getAttributeValue(Attributes.MOVEMENT_SPEED),
                moveInfo,
                trike.getNavigation().isDone(),
                pathInfo,
                trike.isSitting(),
                trike.isOrderedToSit(),
                trike.isEepy(),
                trike.isNoAi(),
                trike.isVehicle(),
                trike.isPassenger(),
                trike.isLeashed(),
                trike.isInWater(),
                trike.onGround(),
                trike.horizontalCollision,
                trike.verticalCollision,
                trike.blockPosition(),
                detail
        );
    }
}
