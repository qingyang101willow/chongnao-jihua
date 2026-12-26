package com.chongnaojihua.brain;

import java.util.Optional;

import com.chongnaojihua.system.EggType;

public final class ReproductionPolicy {
    private static final int MAX_NEARBY_COLONY_SIZE = 32;

    private ReproductionPolicy() {
    }

    public static Optional<EggType> decide(SensoryFrame frame) {
        if (!frame.hiveSpaceAvailable() || frame.threatLevel() >= 0.25f) {
            return Optional.empty();
        }
        float requiredSaturation = frame.foodReserve() >= 4 ? 0.70f : 0.90f;
        if (frame.saturationRatio() < requiredSaturation) {
            return Optional.empty();
        }
        int colonySize = frame.workerCount() + frame.hunterCount() + frame.masterCount();
        if (colonySize >= MAX_NEARBY_COLONY_SIZE) {
            return Optional.empty();
        }

        if (colonySize >= 6 && frame.masterCount() < 2) {
            return Optional.of(EggType.COMMAND);
        }
        if (frame.workerCount() < 4 || frame.workerCount() < 2 * frame.hunterCount()) {
            return Optional.of(EggType.WORKER);
        }
        int desiredHunters = Math.max(1, frame.workerCount() / 4);
        if (frame.hunterCount() < desiredHunters) {
            return Optional.of(EggType.HUNTER);
        }
        if (frame.workerCount() < 12) {
            return Optional.of(EggType.WORKER);
        }
        return Optional.empty();
    }
}
