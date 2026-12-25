package com.chongnaojihua.agent;

import java.util.UUID;

import com.chongnaojihua.brain.Intent;
import net.minecraft.util.math.BlockPos;

public final class Task {
    private final UUID taskId;
    private Intent intent;
    private int priority;
    private BlockPos targetPos;
    private UUID targetEntityUuid;
    private final long createdAtTick;
    private long lastUpdatedAtTick;
    private final long timeoutTicks;
    private TaskState state;

    public Task(
            Intent intent,
            int priority,
            BlockPos targetPos,
            UUID targetEntityUuid,
            long createdAtTick,
            long timeoutTicks
    ) {
        this.taskId = UUID.randomUUID();
        this.intent = intent;
        this.priority = priority;
        this.targetPos = targetPos;
        this.targetEntityUuid = targetEntityUuid;
        this.createdAtTick = createdAtTick;
        this.lastUpdatedAtTick = createdAtTick;
        this.timeoutTicks = timeoutTicks;
        this.state = TaskState.QUEUED;
    }

    public UUID getTaskId() {
        return taskId;
    }

    public Intent getIntent() {
        return intent;
    }

    public int getPriority() {
        return priority;
    }

    public BlockPos getTargetPos() {
        return targetPos;
    }

    public UUID getTargetEntityUuid() {
        return targetEntityUuid;
    }

    public long getCreatedAtTick() {
        return createdAtTick;
    }

    public long getTimeoutTicks() {
        return timeoutTicks;
    }

    public TaskState getState() {
        return state;
    }

    public void assign() {
        state = TaskState.ASSIGNED;
    }

    public void run() {
        state = TaskState.RUNNING;
    }

    public void succeed() {
        state = TaskState.SUCCEEDED;
    }

    public void fail() {
        state = TaskState.FAILED;
    }

    public void expire() {
        state = TaskState.EXPIRED;
    }

    public void updateIntent(Intent intent, int priority, long currentTick) {
        this.intent = intent;
        this.priority = priority;
        this.targetPos = intent.targetPos();
        this.targetEntityUuid = intent.targetEntity();
        this.lastUpdatedAtTick = currentTick;
    }

    public boolean isExpired(long currentTick) {
        return state != TaskState.SUCCEEDED
                && state != TaskState.FAILED
                && state != TaskState.EXPIRED
                && currentTick - lastUpdatedAtTick >= timeoutTicks;
    }
}
