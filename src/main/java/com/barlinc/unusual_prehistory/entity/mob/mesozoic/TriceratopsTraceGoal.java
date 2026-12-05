package com.barlinc.unusual_prehistory.entity.mob.mesozoic;

import net.minecraft.world.entity.ai.goal.Goal;

import java.util.EnumSet;

public final class TriceratopsTraceGoal extends Goal {
    private final Triceratops triceratops;
    private final Goal delegate;
    private final String label;
    private final int priority;

    public TriceratopsTraceGoal(Triceratops triceratops, String label, int priority, Goal delegate) {
        this.triceratops = triceratops;
        this.delegate = delegate;
        this.label = label;
        this.priority = priority;
        this.syncFlags();
    }

    private void syncFlags() {
        EnumSet<Flag> flags = EnumSet.noneOf(Flag.class);
        flags.addAll(this.delegate.getFlags());
        this.setFlags(flags);
    }

    @Override
    public boolean canUse() {
        boolean ready = this.delegate.canUse();
        this.syncFlags();
        if (ready) {
            TriceratopsTrace.log(this.triceratops, "GOAL_READY",
                    "goal=" + this.label + " priority=" + this.priority + " flags=" + this.getFlags());
        }
        return ready;
    }

    @Override
    public boolean canContinueToUse() {
        boolean keepRunning = this.delegate.canContinueToUse();
        this.syncFlags();
        if (!keepRunning) {
            TriceratopsTrace.log(this.triceratops, "GOAL_END_REQUEST",
                    "goal=" + this.label + " priority=" + this.priority + " flags=" + this.getFlags());
        }
        return keepRunning;
    }

    @Override
    public void start() {
        this.delegate.start();
        this.syncFlags();
        TriceratopsTrace.log(this.triceratops, "GOAL_START",
                "goal=" + this.label + " priority=" + this.priority + " flags=" + this.getFlags());
    }

    @Override
    public void stop() {
        TriceratopsTrace.log(this.triceratops, "GOAL_STOP_BEFORE",
                "goal=" + this.label + " priority=" + this.priority + " flags=" + this.getFlags());
        this.delegate.stop();
        this.syncFlags();
        TriceratopsTrace.log(this.triceratops, "GOAL_STOP_AFTER",
                "goal=" + this.label + " priority=" + this.priority + " flags=" + this.getFlags());
    }

    @Override
    public void tick() {
        this.delegate.tick();
        TriceratopsTrace.log(this.triceratops, "GOAL_TICK",
                "goal=" + this.label + " priority=" + this.priority + " flags=" + this.getFlags());
    }

    @Override
    public boolean isInterruptable() {
        return this.delegate.isInterruptable();
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return this.delegate.requiresUpdateEveryTick();
    }
}
