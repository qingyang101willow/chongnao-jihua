package com.chongnaojihua.brain;

import net.minecraft.util.math.Vec3d;

public record MotorCommand(
        Vec3d velocity,
        float yawDelta,
        float pitchDelta,
        boolean jump,
        boolean sprint,
        ActionType action,
        float actionStrength
) {
    public static MotorCommand idle() {
        return new MotorCommand(Vec3d.ZERO, 0.0f, 0.0f, false, false, ActionType.IDLE, 0.0f);
    }
}
