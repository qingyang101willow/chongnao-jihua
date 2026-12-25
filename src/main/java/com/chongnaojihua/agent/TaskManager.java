package com.chongnaojihua.agent;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import com.chongnaojihua.brain.Intent;

public final class TaskManager {
    private final List<SubAgent> agents = new ArrayList<>();
    private final List<Task> tasks = new ArrayList<>();

    public TaskManager() {
        agents.add(new ScoutAgent());
        agents.add(new WarriorAgent());
    }

    public Optional<Task> dispatch(Intent intent, long currentTick) {
        Optional<Task> existing = tasks.stream()
                .filter(task -> task.getIntent().type() == intent.type())
                .filter(task -> task.getState() == TaskState.QUEUED
                        || task.getState() == TaskState.ASSIGNED
                        || task.getState() == TaskState.RUNNING)
                .findFirst();
        if (existing.isPresent()) {
            existing.get().updateIntent(intent, toPriority(intent.priority()), currentTick);
            tasks.sort(Comparator.comparingInt(Task::getPriority).reversed());
            return existing;
        }
        for (SubAgent agent : agents) {
            if (agent.canHandle(intent)) {
                Optional<Task> task = agent.createTask(intent, currentTick);
                if (task.isPresent()) {
                    tasks.add(task.get());
                    tasks.sort(Comparator.comparingInt(Task::getPriority).reversed());
                    return task;
                }
            }
        }
        return Optional.empty();
    }

    private int toPriority(float priority) {
        return (int) Math.max(0.0f, Math.min(100.0f, priority * 100.0f));
    }

    public void expireTasks(long currentTick) {
        for (Task task : tasks) {
            if (task.isExpired(currentTick)) {
                task.expire();
            }
        }
        tasks.removeIf(task ->
                task.getState() == TaskState.SUCCEEDED
                        || task.getState() == TaskState.FAILED
                        || task.getState() == TaskState.EXPIRED
        );
    }

    public void complete(Task task, boolean succeeded) {
        if (succeeded) {
            task.succeed();
        } else {
            task.fail();
        }
        for (SubAgent agent : agents) {
            if (agent.canHandle(task.getIntent())) {
                agent.onTaskComplete(task);
                break;
            }
        }
    }

    public List<Task> snapshotTasks() {
        return List.copyOf(tasks);
    }

    public int size() {
        return tasks.size();
    }
}
