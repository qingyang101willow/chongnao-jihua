package com.chongnaojihua.agent;

import java.util.Optional;

import com.chongnaojihua.brain.Intent;
import com.chongnaojihua.brain.IntentType;

public final class ScoutAgent implements SubAgent {
    @Override
    public boolean canHandle(Intent intent) {
        return intent.type() == IntentType.EXPLORE
                || intent.type() == IntentType.GATHER_RESOURCE
                || intent.type() == IntentType.RETURN_HOME;
    }

    @Override
    public Optional<Task> createTask(Intent intent, long currentTick) {
        if (!canHandle(intent)) {
            return Optional.empty();
        }
        int priority = (int) Math.max(0.0f, Math.min(100.0f, intent.priority() * 100.0f));
        return Optional.of(new Task(
                intent,
                priority,
                intent.targetPos(),
                intent.targetEntity(),
                currentTick,
                600L
        ));
    }

    @Override
    public void onTaskComplete(Task task) {
        if (task.getState() == TaskState.SUCCEEDED) {
            return;
        }
        task.fail();
    }
}
