package com.chongnaojihua.system;

public final class SaturationSystem {
    public static final float DEFAULT_CAPACITY = 100.0f;
    public static final float REPRODUCTION_THRESHOLD = 25.0f;

    private float capacity;
    private float saturation;
    private float decayPerTick;
    private RelationMode relationMode;
    private float foodConversionRate;
    private float influenceStrength;

    public SaturationSystem() {
        this(DEFAULT_CAPACITY, DEFAULT_CAPACITY, 0.02f, RelationMode.SYMBIOTIC);
    }

    public SaturationSystem(
            float capacity,
            float saturation,
            float decayPerTick,
            RelationMode relationMode
    ) {
        this.capacity = Math.max(1.0f, capacity);
        this.saturation = clamp(saturation);
        this.decayPerTick = Math.max(0.0f, decayPerTick);
        this.relationMode = relationMode == null ? RelationMode.SYMBIOTIC : relationMode;
        this.foodConversionRate = 1.0f;
        this.influenceStrength = 1.0f;
    }

    public void tick() {
        saturation = clamp(saturation - decayPerTick);
    }

    public void feed(float nutrition) {
        if (nutrition <= 0.0f) {
            return;
        }
        saturation = clamp(saturation + nutrition * foodConversionRate * influenceStrength);
    }

    public boolean canReproduce(EggType eggType) {
        return saturation >= REPRODUCTION_THRESHOLD
                && saturation >= EggCost.forType(eggType) * 10.0f;
    }

    public boolean consumeEgg(EggType eggType) {
        float cost = EggCost.forType(eggType) * 10.0f;
        if (!canReproduce(eggType)) {
            return false;
        }
        saturation = clamp(saturation - cost);
        return true;
    }

    public void refundEgg(EggType eggType) {
        float cost = EggCost.forType(eggType) * 10.0f;
        saturation = clamp(saturation + cost);
    }

    public float getSaturation() {
        return saturation;
    }

    public float getCapacity() {
        return capacity;
    }

    public float getDecayPerTick() {
        return decayPerTick;
    }

    public void setDecayPerTick(float decayPerTick) {
        this.decayPerTick = Math.max(0.0f, decayPerTick);
    }

    public RelationMode getRelationMode() {
        return relationMode;
    }

    public void setRelationMode(RelationMode relationMode) {
        this.relationMode = relationMode == null ? RelationMode.SYMBIOTIC : relationMode;
        if (this.relationMode == RelationMode.SYMBIOTIC) {
            foodConversionRate = 1.0f;
            influenceStrength = 1.0f;
        } else if (this.relationMode == RelationMode.COMPETITIVE) {
            foodConversionRate = 0.75f;
            influenceStrength = 1.25f;
        } else if (this.relationMode == RelationMode.OBSERVER) {
            foodConversionRate = 0.50f;
            influenceStrength = 0.75f;
        }
    }

    public void setCustomFactors(float foodConversionRate, float influenceStrength) {
        this.foodConversionRate = clampFactor(foodConversionRate);
        this.influenceStrength = clampFactor(influenceStrength);
    }

    public float getFoodConversionRate() {
        return foodConversionRate;
    }

    public float getInfluenceStrength() {
        return influenceStrength;
    }

    public void setSaturation(float saturation) {
        this.saturation = clamp(saturation);
    }

    private float clamp(float value) {
        return Math.max(0.0f, Math.min(capacity, value));
    }

    private static float clampFactor(float value) {
        return Math.max(0.0f, Math.min(3.0f, value));
    }
}
