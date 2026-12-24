package com.chongnaojihua.brain;

import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;

public final class SensoryFrameEncoder {
    private static final int VISION_SIZE = 64;
    private static final int PROPRIOCEPTION_SIZE = 12;
    private static final int CHEMICAL_SIZE = 8;
    private static final int SPATIAL_SIZE = 6;

    private SensoryFrameEncoder() {
    }

    public static SensoryFrame encode(ServerWorld world, Entity mother) {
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
        return new SensoryFrame(
                tick,
                vision,
                proprioception,
                chemical,
                spatial,
                nearbyCount,
                threat,
                density,
                motherPos,
                motherPos
        );
    }

    private static float clamp(float value) {
        return Math.max(0.0f, Math.min(1.0f, value));
    }
}
