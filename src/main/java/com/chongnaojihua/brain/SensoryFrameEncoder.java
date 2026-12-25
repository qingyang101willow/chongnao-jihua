package com.chongnaojihua.brain;

import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public final class SensoryFrameEncoder {
    private static final int VISION_SIZE = 64;
    private static final int PROPRIOCEPTION_SIZE = 12;
    private static final int CHEMICAL_SIZE = 8;
    private static final int SPATIAL_SIZE = 6;
    private static final AtomicLong LAST_SAMPLE_NANOS = new AtomicLong();
    private static final AtomicLong MAX_SAMPLE_NANOS = new AtomicLong();
    private static final AtomicLong SAMPLE_COUNT = new AtomicLong();

    private SensoryFrameEncoder() {
    }

    public static SensoryFrame encode(
            ServerWorld world,
            Entity mother,
            UUID entityUuid,
            BlockPos hivePos
    ) {
        long sampleStartedNanos = System.nanoTime();
        long tick = world.getTime();
        float[] vision = new float[VISION_SIZE];
        float[] proprioception = new float[PROPRIOCEPTION_SIZE];
        float[] chemical = new float[CHEMICAL_SIZE];
        float[] spatial = new float[SPATIAL_SIZE];

        Box range = mother.getBoundingBox().expand(16.0);
        int nearbyCount = world.getOtherEntities(mother, range).size();
        int hostileCount = world.getEntitiesByClass(HostileEntity.class, range, entity -> true).size();

        float threat = clamp(hostileCount / 8.0f);
        float density = clamp(nearbyCount / 32.0f);

        vision[0] = threat;
        vision[1] = density;
        proprioception[0] = (float) mother.getVelocity().length();
        proprioception[1] = mother.isOnGround() ? 1.0f : 0.0f;
        chemical[0] = density;
        spatial[0] = clamp((float) mother.getX() / 30_000_000.0f);
        spatial[1] = clamp((float) mother.getZ() / 30_000_000.0f);

        BlockPos motherPos = mother.getBlockPos();
        BlockPos nearestResourcePos = motherPos;
        float nearestHostileDistance = 32.0f;

        Box extendedRange = mother.getBoundingBox().expand(32.0);
        float nearestResourceDistance = 32.0f;
        for (HostileEntity hostile : world.getEntitiesByClass(HostileEntity.class, extendedRange, entity -> true)) {
            float distance = (float) hostile.squaredDistanceTo(mother);
            distance = (float) Math.sqrt(distance);
            nearestHostileDistance = Math.min(nearestHostileDistance, distance);
        }
        for (ItemEntity item : world.getEntitiesByClass(ItemEntity.class, extendedRange, entity -> true)) {
            float distance = (float) Math.sqrt(item.squaredDistanceTo(mother));
            if (distance < nearestResourceDistance) {
                nearestResourcePos = item.getBlockPos();
                nearestResourceDistance = distance;
            }
        }

        vision[2] = clamp(nearestHostileDistance / 32.0f);
        vision[3] = clamp(1.0f - (float) Math.sqrt(nearestResourcePos.getSquaredDistance(motherPos)) / 32.0f);
        proprioception[2] = mother instanceof LivingEntity living
                ? living.getHealth() / Math.max(1.0f, living.getMaxHealth())
                : 1.0f;
        proprioception[3] = (float) mother.getYaw() / 360.0f;
        chemical[1] = clamp((float) world.getEntitiesByClass(ItemEntity.class, range, entity -> true).size() / 16.0f);
        chemical[2] = threat;
        spatial[2] = clampSigned((float) (nearestResourcePos.getX() - motherPos.getX()) / 32.0f);
        spatial[3] = clampSigned((float) (nearestResourcePos.getZ() - motherPos.getZ()) / 32.0f);
        spatial[4] = clampSigned((float) (hivePos.getX() - motherPos.getX()) / 32.0f);
        spatial[5] = clampSigned((float) (hivePos.getZ() - motherPos.getZ()) / 32.0f);

        SensoryFrame frame = new SensoryFrame(
                tick,
                entityUuid,
                vision,
                proprioception,
                chemical,
                spatial,
                nearbyCount,
                threat,
                density,
                motherPos,
                hivePos
        );
        long elapsedNanos = System.nanoTime() - sampleStartedNanos;
        LAST_SAMPLE_NANOS.set(elapsedNanos);
        MAX_SAMPLE_NANOS.accumulateAndGet(elapsedNanos, Math::max);
        SAMPLE_COUNT.incrementAndGet();
        return frame;
    }

    public static long getLastSampleNanos() {
        return LAST_SAMPLE_NANOS.get();
    }

    public static long getMaxSampleNanos() {
        return MAX_SAMPLE_NANOS.get();
    }

    public static long getSampleCount() {
        return SAMPLE_COUNT.get();
    }

    private static float clamp(float value) {
        return Math.max(0.0f, Math.min(1.0f, value));
    }

    private static float clampSigned(float value) {
        return Math.max(-1.0f, Math.min(1.0f, value));
    }
}
