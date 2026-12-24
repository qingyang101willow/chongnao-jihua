package com.chongnaojihua.brain;

import java.util.UUID;

import net.minecraft.util.math.BlockPos;

public record Intent(
        IntentType type,
        BlockPos targetPos,
        UUID targetEntity,
        float priority,
        java.util.Map<String, Double> params
) {
    public static Intent idle(long tick) {
        return new Intent(IntentType.EXPLORE, BlockPos.ORIGIN, null, 0.0f,
                java.util.Map.of("tick", (double) tick));
    }
}
