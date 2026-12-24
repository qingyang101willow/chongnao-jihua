package com.chongnaojihua.brain;

public record BrainSnapshot(
        long tick,
        MotorCommand motorCommand,
        Intent intent,
        float confidence,
        long timestampMs
) {
    public static BrainSnapshot empty(long tick) {
        return new BrainSnapshot(
                tick,
                MotorCommand.idle(),
                Intent.idle(tick),
                0.0f,
                System.currentTimeMillis()
        );
    }
}
