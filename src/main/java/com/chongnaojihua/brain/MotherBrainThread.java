package com.chongnaojihua.brain;

import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.UUID;

import com.chongnaojihua.ModMain;
import net.minecraft.util.math.Vec3d;

public final class MotherBrainThread implements AutoCloseable {
    private static final ArrayBlockingQueue<SensoryJob> INPUT_QUEUE = new ArrayBlockingQueue<>(512);
    private static final ConcurrentHashMap<UUID, AtomicReference<BrainSnapshot>> SNAPSHOTS =
            new ConcurrentHashMap<>();
    private static final Thread WORKER;
    private final UUID ownerUuid;

    static {
        WORKER = new Thread(MotherBrainThread::runWorker, "chongnaojihua-mother-brain");
        WORKER.setDaemon(true);
        WORKER.start();
    }

    public MotherBrainThread(UUID ownerUuid) {
        this.ownerUuid = ownerUuid;
        SNAPSHOTS.put(ownerUuid, new AtomicReference<>(BrainSnapshot.empty(0L)));
    }

    public boolean offer(SensoryFrame frame) {
        return INPUT_QUEUE.offer(new SensoryJob(ownerUuid, frame));
    }

    public BrainSnapshot readSnapshot() {
        AtomicReference<BrainSnapshot> snapshot = SNAPSHOTS.get(ownerUuid);
        return snapshot == null ? BrainSnapshot.empty(0L) : snapshot.get();
    }

    private static void runWorker() {
        while (true) {
            try {
                SensoryJob job = INPUT_QUEUE.take();
                AtomicReference<BrainSnapshot> snapshot = SNAPSHOTS.get(job.ownerUuid());
                if (snapshot == null) {
                    continue;
                }
                snapshot.set(createSnapshot(job.frame()));
                Thread.sleep(50L);
            } catch (InterruptedException interrupted) {
                Thread.currentThread().interrupt();
                break;
            } catch (RuntimeException exception) {
                ModMain.LOGGER.error("Mother brain inference failed", exception);
            }
        }
    }

    private static BrainSnapshot createSnapshot(SensoryFrame frame) {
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
        SNAPSHOTS.remove(ownerUuid);
    }

    private record SensoryJob(UUID ownerUuid, SensoryFrame frame) {}
}
