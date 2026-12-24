package com.chongnaojihua.agent;

import java.util.Optional;

import com.chongnaojihua.brain.Intent;

public interface SubAgent {
    boolean canHandle(Intent intent);

    Optional<Task> createTask(Intent intent, long currentTick);

    void onTaskComplete(Task task);
}
