package com.chongnaojihua.brain;

import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.UUID;

import com.chongnaojihua.ModMain;
import com.chongnaojihua.system.EggType;
import net.minecraft.util.math.Vec3d;

public final class MotherBrainThread implements AutoCloseable {
    private static final LinkedBlockingQueue<UUID> INPUT_QUEUE = new LinkedBlockingQueue<>();
    private static final ConcurrentHashMap<UUID, SensoryFrame> LATEST_FRAMES = new ConcurrentHashMap<>();
    private static final java.util.Set<UUID> PENDING = ConcurrentHashMap.newKeySet();
    private static final ConcurrentHashMap<UUID, AtomicReference<BrainSnapshot>> SNAPSHOTS =
            new ConcurrentHashMap<>();
    private static volatile Thread worker;
    private final UUID ownerUuid;

    static {
        ensureWorkerRunning();
    }

    public MotherBrainThread(UUID ownerUuid) {
        this.ownerUuid = ownerUuid;
        SNAPSHOTS.put(ownerUuid, new AtomicReference<>(BrainSnapshot.empty(0L)));
        ensureWorkerRunning();
    }

    public boolean offer(SensoryFrame frame) {
        ensureWorkerRunning();
        LATEST_FRAMES.put(ownerUuid, frame);
        if (PENDING.add(ownerUuid)) {
            if (!INPUT_QUEUE.offer(ownerUuid)) {
                PENDING.remove(ownerUuid);
                return false;
            }
        }
        return true;
    }

    private static synchronized void ensureWorkerRunning() {
        if (worker == null || !worker.isAlive()) {
            Thread replacement = new Thread(MotherBrainThread::runWorker, "chongnaojihua-mother-brain");
            replacement.setDaemon(true);
            worker = replacement;
            replacement.start();
        }
    }

    public static boolean isWorkerRunning() {
        Thread current = worker;
        return current != null && current.isAlive();
    }

    public static int pendingFrameCount() {
        return LATEST_FRAMES.size();
    }

    public BrainSnapshot readSnapshot() {
        AtomicReference<BrainSnapshot> snapshot = SNAPSHOTS.get(ownerUuid);
        return snapshot == null ? BrainSnapshot.empty(0L) : snapshot.get();
    }

    private static void runWorker() {
        while (true) {
            try {
                UUID ownerUuid = INPUT_QUEUE.take();
                PENDING.remove(ownerUuid);
                SensoryFrame frame = LATEST_FRAMES.remove(ownerUuid);
                AtomicReference<BrainSnapshot> snapshot = SNAPSHOTS.get(ownerUuid);
                if (snapshot == null) {
                    continue;
                }
                if (frame != null) {
                    snapshot.set(createSnapshot(frame));
                }
            } catch (InterruptedException interrupted) {
                Thread.currentThread().interrupt();
                break;
            } catch (RuntimeException exception) {
                ModMain.LOGGER.error("Mother brain inference failed", exception);
            } finally {
                if (Thread.currentThread().isInterrupted()) {
                    synchronized (MotherBrainThread.class) {
                        if (worker == Thread.currentThread()) {
                            worker = null;
                        }
                    }
                }
            }
        }
    }

    private static BrainSnapshot createSnapshot(SensoryFrame frame) {
        Intent intent;
        MotorCommand command;
        java.util.Optional<EggType> reproductionDecision = ReproductionPolicy.decide(frame);

        if (frame.threatLevel() >= 0.5f) {
            float yaw = frame.proprioception()[3] * 360.0f + 180.0f;
            intent = new Intent(
                    IntentType.EMERGENCY_FLEE,
                    frame.motherPos(),
                    null,
                    frame.threatLevel(),
                    Map.of("threat", (double) frame.threatLevel())
            );
            command = new MotorCommand(
                    directionFromYaw(yaw).multiply(0.16),
                    0.0f,
                    0.0f,
                    false,
                    true,
                    ActionType.FLEE,
                    frame.threatLevel()
            );
        } else if (reproductionDecision.isPresent()) {
            EggType eggType = reproductionDecision.orElseThrow();
            intent = new Intent(
                    IntentType.REPRODUCE,
                    frame.motherPos(),
                    null,
                    frame.saturationRatio(),
                    Map.of(
                            "egg", (double) eggType.ordinal(),
                            "colonySize", (double) (
                                    frame.workerCount() + frame.hunterCount() + frame.masterCount()
                            )
                    )
            );
            command = MotorCommand.idle();
        } else if (frame.resourceDensity() >= 0.25f) {
            float[] spatial = frame.spatial();
            Vec3d resourceDirection = new Vec3d(spatial[2], 0.0, spatial[3]);
            if (resourceDirection.lengthSquared() < 1.0E-5) {
                resourceDirection = directionFromYaw(frame.proprioception()[3] * 360.0f);
            }
            intent = new Intent(
                    IntentType.GATHER_RESOURCE,
                    frame.motherPos(),
                    null,
                    frame.resourceDensity(),
                    Map.of("density", (double) frame.resourceDensity())
            );
            command = new MotorCommand(
                    resourceDirection.normalize().multiply(0.12),
                    0.0f,
                    0.0f,
                    false,
                    false,
                    ActionType.GATHER,
                    frame.resourceDensity()
            );
        } else {
            float yaw = frame.proprioception()[3] * 360.0f;
            intent = new Intent(
                    IntentType.EXPLORE,
                    frame.motherPos(),
                    null,
                    0.25f,
                    Map.of("tick", (double) frame.tick())
            );
            command = new MotorCommand(
                    directionFromYaw(yaw).multiply(0.12),
                    0.0f,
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

    private static Vec3d directionFromYaw(float yawDegrees) {
        double yawRadians = Math.toRadians(yawDegrees);
        return new Vec3d(-Math.sin(yawRadians), 0.0, Math.cos(yawRadians));
    }

    @Override
    public void close() {
        close(false);
    }

    public void close(boolean preserveSnapshot) {
        INPUT_QUEUE.remove(ownerUuid);
        LATEST_FRAMES.remove(ownerUuid);
        PENDING.remove(ownerUuid);
        if (!preserveSnapshot) {
            SNAPSHOTS.remove(ownerUuid);
        }
    }
}
