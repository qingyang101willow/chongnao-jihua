package com.chongnaojihua.brain;

import net.minecraft.util.math.BlockPos;

public record SensoryFrame(
        long tick,
        float[] vision,
        float[] proprioception,
        float[] chemical,
        float[] spatial,
        int nearbyEntityCount,
        float threatLevel,
        float resourceDensity,
        BlockPos motherPos,
        BlockPos hivePos
) {
    public static SensoryFrame empty(long tick) {
        return new SensoryFrame(
                tick,
                new float[64],
                new float[12],
                new float[8],
                new float[6],
                0,
                0.0f,
                0.0f,
                BlockPos.ORIGIN,
                BlockPos.ORIGIN
        );
    }
}
