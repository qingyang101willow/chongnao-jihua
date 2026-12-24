package com.chongnaojihua.system;

public final class EggCost {
    private EggCost() {
    }

    public static float forType(EggType type) {
        return switch (type) {
            case WORKER -> 1.0f;
            case HUNTER -> 1.5f;
            case COMMAND -> 2.5f;
            case MOTHER -> 5.0f;
        };
    }
}
