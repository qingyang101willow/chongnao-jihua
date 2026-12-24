package com.chongnaojihua.brain;

import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.atomic.AtomicReference;

import com.chongnaojihua.ModMain;
import net.minecraft.util.math.Vec3d;

public final class MotherBrainThread implements AutoCloseable {
    private final ArrayBlockingQueue<SensoryFrame> inputQueue = new ArrayBlockingQueue<>(2);
    private final AtomicReference<BrainSnapshot> snapshot =
            new AtomicReference<>(BrainSnapshot.empty(0L));
    private final Thread worker;
    private volatile boolean running;

    public MotherBrainThread() {
        running = true;
        worker = new Thread(this::runWorker, "chongnaojihua-mother-brain");
        worker.setDaemon(true);
        worker.start();
    }

    public boolean offer(SensoryFrame frame) {
        if (!running) {
            return false;
        }
        if (!inputQueue.offer(frame)) {
            inputQueue.poll();
            return inputQueue.offer(frame);
        }
        return true;
    }

    public BrainSnapshot readSnapshot() {
        return snapshot.get();
    }

    private void runWorker() {
        while (running) {
            try {
                SensoryFrame frame = inputQueue.take();
                if (!running) {
                    break;
                }
                snapshot.set(createSnapshot(frame));
                Thread.sleep(50L);
            } catch (InterruptedException interrupted) {
                Thread.currentThread().interrupt();
                break;
            } catch (RuntimeException exception) {
                ModMain.LOGGER.error("Mother brain inference failed", exception);
            }
        }
    }

    private BrainSnapshot createSnapshot(SensoryFrame frame) {
        Intent intent;
        MotorCommand command;

        if (frame.threatLevel() >= 0.5f) {
            intent = new Intent(
                    IntentType.EMERGENCY_FLEE,
                    frame.motherPos(),
                    null,
                    frame.threatLevel(),
                    Map.of("threat", (double) frame.threatLevel())
            );
            command = new MotorCommand(
                    Vec3d.ZERO,
                    180.0f,
                    0.0f,
                    false,
                    true,
                    ActionType.FLEE,
                    frame.threatLevel()
            );
        } else if (frame.resourceDensity() >= 0.25f) {
            intent = new Intent(
                    IntentType.GATHER_RESOURCE,
                    frame.motherPos(),
                    null,
                    frame.resourceDensity(),
                    Map.of("density", (double) frame.resourceDensity())
            );
            command = new MotorCommand(
                    Vec3d.ZERO,
                    0.0f,
                    0.0f,
                    false,
                    false,
                    ActionType.GATHER,
                    frame.resourceDensity()
            );
        } else {
            intent = new Intent(
                    IntentType.EXPLORE,
                    frame.motherPos(),
                    null,
                    0.25f,
                    Map.of("tick", (double) frame.tick())
            );
            command = new MotorCommand(
                    Vec3d.ZERO,
                    45.0f,
                    0.0f,
                    false,
                    false,
                    ActionType.MOVE,
                    0.25f
            );
        }

        return new BrainSnapshot(
                frame.tick(),
                command,
                intent,
                intent.priority(),
                System.currentTimeMillis()
        );
    }

    @Override
    public void close() {
        running = false;
        worker.interrupt();
    }
}
