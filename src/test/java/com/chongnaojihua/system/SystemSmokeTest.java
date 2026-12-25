package com.chongnaojihua.system;

public final class SystemSmokeTest {
    private SystemSmokeTest() {
    }

    public static void main(String[] args) {
        testEggCosts();
        testSaturationConsumption();
        testRelationAndCustomFactors();
        testRelationModeEffects();
        System.out.println("System smoke tests passed");
    }

    private static void testRelationModeEffects() {
        SaturationSystem symbiotic = new SaturationSystem();
        symbiotic.feed(10.0f);
        assertEquals(100.0f, symbiotic.getSaturation(), "symbiotic feeding at capacity");

        SaturationSystem competitive = new SaturationSystem();
        competitive.setRelationMode(RelationMode.COMPETITIVE);
        competitive.feed(10.0f);
        assertEquals(100.0f, competitive.getSaturation(), "competitive feeding at capacity");

        SaturationSystem observer = new SaturationSystem();
        observer.setSaturation(20.0f);
        observer.setRelationMode(RelationMode.OBSERVER);
        observer.feed(10.0f);
        assertEquals(23.75f, observer.getSaturation(), "observer feeding should use mode factors");
    }

    private static void testEggCosts() {
        assertEquals(1.0f, EggCost.forType(EggType.WORKER), "worker egg cost");
        assertEquals(1.5f, EggCost.forType(EggType.HUNTER), "hunter egg cost");
        assertEquals(2.5f, EggCost.forType(EggType.COMMAND), "command egg cost");
        assertEquals(5.0f, EggCost.forType(EggType.MOTHER), "mother egg cost");
    }

    private static void testSaturationConsumption() {
        SaturationSystem saturation = new SaturationSystem();
        assertTrue(saturation.consumeEgg(EggType.WORKER), "worker egg should be affordable");
        assertEquals(90.0f, saturation.getSaturation(), "worker egg should cost 10 saturation");

        saturation.setSaturation(15.0f);
        assertTrue(!saturation.consumeEgg(EggType.HUNTER), "hunter egg should require reproduction threshold");
        assertTrue(!saturation.consumeEgg(EggType.COMMAND), "command egg should require 25 saturation");

        saturation.setSaturation(25.0f);
        assertTrue(saturation.consumeEgg(EggType.HUNTER), "hunter egg should be affordable at 25 saturation");
        assertEquals(10.0f, saturation.getSaturation(), "hunter egg should consume 15 saturation");
    }

    private static void testRelationAndCustomFactors() {
        SaturationSystem saturation = new SaturationSystem();
        saturation.setRelationMode(RelationMode.CUSTOM);
        saturation.setCustomFactors(4.0f, -1.0f);

        assertEquals(RelationMode.CUSTOM, saturation.getRelationMode(), "relation mode");
        assertEquals(3.0f, saturation.getFoodConversionRate(), "food conversion upper bound");
        assertEquals(0.0f, saturation.getInfluenceStrength(), "influence lower bound");

        saturation.feed(10.0f);
        assertEquals(100.0f, saturation.getSaturation(), "feeding should respect capacity");
    }

    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    private static void assertEquals(float expected, float actual, String message) {
        if (Math.abs(expected - actual) > 0.0001f) {
            throw new AssertionError(message + ": expected " + expected + ", got " + actual);
        }
    }

    private static void assertEquals(Object expected, Object actual, String message) {
        if (!expected.equals(actual)) {
            throw new AssertionError(message + ": expected " + expected + ", got " + actual);
        }
    }
}
