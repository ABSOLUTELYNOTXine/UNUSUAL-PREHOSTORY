# Triceratops per-tick diagnostic trace

The temporary UP3 diagnostic instrumentation is limited to Triceratops and does not alter attack mechanics, movement values, targeting rules, damage, or cooldowns. The attack timer itself is based on elapsed entity ticks, not the number of Goal.tick callbacks, because the trace showed the goal callback cadence can be every two entity ticks.

## Where to read it

Search the Minecraft instance `logs/latest.log` for:

```
[UP3-TRIKE-TRACE]
```

The trace is server-side. It starts when Triceratops has a living target or a non-idle attack state, writes throughout combat, and continues for 200 ticks (10 seconds) after the target/attack state ends. This captures the recovery interval even if the target is removed.

## Trace channels

- `TRACE_SESSION_START`: begins a combat trace session.
- `ENTITY_TICK`: once per server tick after the entity's normal tick processing; includes actual position displacement.
- `MOVE_CONTROL_BEFORE` / `MOVE_CONTROL_AFTER`: snapshots the operation, wanted position, speed modifier, and strafe values around the move controller. `refuseToMove` identifies the inherited sleep/sitting movement guard.
- `GOAL_READY`, `GOAL_START`, `GOAL_TICK`, `GOAL_END_REQUEST`, `GOAL_STOP_BEFORE`, `GOAL_STOP_AFTER`: identifies which Triceratops goal is eligible, active, ticking, or stopping, including its priority and MOVE/LOOK flags.
- `ATTACK_GOAL_START`, `ATTACK_GOAL_TICK`, `CHARGE_PHASE`, `CHARGE_ESCAPE`, `CHARGE_FINISH`, `ATTACK_GOAL_STOP`: records attack state, target distance, elapsed warning/ram timer, previous timer value, cooldown, charge direction, escape-range decision, and impact-sound state. `CHARGE_ESCAPE` is emitted at warning tick 80 when the retained target is beyond the Triceratops's current `FOLLOW_RANGE`.

## Snapshot fields

Every record includes attack state, charging/windup/running flags, target identity and distance, world position, per-tick displacement, velocity, movement speed and attribute, MoveControl operation/target, navigation/path state, sitting/ordered-sit/sleep flags, no-AI/vehicle/passenger/leash state, water/ground/collision flags, and block position.

## Diagnostic interpretation

- A nonzero `wanted` target with `refuseToMove=true` means the inherited movement guard prevented MoveControl from processing the command. The entity snapshot shows whether sitting or sleeping was active.
- A `GOAL_TICK` for another goal with `MOVE` in its flags during the ram window identifies goal-selector contention.
- A `MOVE_CONTROL_AFTER` line with `operation=WAIT`, zero movement speed/input, and a nonzero wanted-distance points to MoveControl execution or command replacement.
- Nonzero velocity with zero actual displacement plus horizontal collision indicates a collision/path obstruction rather than absent AI command.
- A nonzero actual displacement confirms that movement occurred; compare the per-tick values across the 80-tick warning boundary.

The trace is intentionally verbose while Triceratops is in combat. It is a debugging build aid, not a permanent gameplay feature. Remove it after the root cause has been identified and corrected.


## Timing note

`CHARGE_PHASE` includes both `animTime` and `previousAnimTime`. `animTime` is elapsed Triceratops entity ticks since the warning began, so 80 means four seconds at 20 TPS. The transition uses a crossed-threshold check rather than `animTime == 80`; this is required because the goal callback may skip directly from 79 to 81. The first callback at or beyond 80 performs the escape check, locks the charge direction once, and begins `CHARGE` without a second wait.
