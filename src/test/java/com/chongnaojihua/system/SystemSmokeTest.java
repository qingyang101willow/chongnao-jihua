package com.chongnaojihua.system;

import com.chongnaojihua.agent.Task;
import com.chongnaojihua.agent.TaskManager;
import com.chongnaojihua.brain.ReproductionPolicy;
import com.chongnaojihua.brain.SensoryFrame;
import com.chongnaojihua.brain.Intent;
import com.chongnaojihua.brain.IntentType;
import net.minecraft.util.math.BlockPos;

public final class SystemSmokeTest {
    private SystemSmokeTest() {
    }

    public static void main(String[] args) {
        testEggCosts();
        testSaturationConsumption();
        testSaturationFeedingBoundaries();
        testRelationAndCustomFactors();
        testRelationModeEffects();
        testTaskDispatchDeduplication();
        testReproductionPolicy();
        System.out.println("System smoke tests passed");
    }

    private static void testTaskDispatchDeduplication() {
        TaskManager manager = new TaskManager();
        Task activeTask = manager.dispatch(
                new Intent(IntentType.EXPLORE, BlockPos.ORIGIN, null, 0.25f, java.util.Map.of()),
                1L
        ).orElseThrow();

        for (int tick = 2; tick < 1000; tick++) {
            activeTask = manager.dispatch(
                    new Intent(
                            IntentType.EXPLORE,
                            new BlockPos(tick, 64, -tick),
                            null,
                            0.8f,
                            java.util.Map.of()
                    ),
                    tick
            ).orElseThrow();
            manager.expireTasks(tick);
            assertEquals(1.0f, manager.size(), "repeated intent must reuse active task");
        }

        assertEquals(new BlockPos(999, 64, -999), activeTask.getTargetPos(), "active task target should refresh");
        assertEquals(80.0f, activeTask.getPriority(), "active task priority should refresh");
        assertEquals(1.0f, manager.size(), "refreshed task should remain active");
        manager.expireTasks(1598L);
        assertEquals(1.0f, manager.size(), "task should remain active before refreshed timeout");
        manager.expireTasks(1599L);
        assertEquals(0.0f, manager.size(), "task should expire after refreshed timeout");

        activeTask = manager.dispatch(
                new Intent(IntentType.EXPLORE, BlockPos.ORIGIN, null, 0.8f, java.util.Map.of()),
                1600L
        ).orElseThrow();
        manager.complete(activeTask, true);
        manager.expireTasks(1601L);
        assertEquals(0.0f, manager.size(), "completed task must be removed");
    }

    private static void testReproductionPolicy() {
        SensoryFrame initialColony = new SensoryFrame(
                1L, null, new float[64], new float[12], new float[8], new float[6],
                0, 0.0f, 0.0f, 0.95f, 0, 0, 0, 0, true, BlockPos.ORIGIN, BlockPos.ORIGIN
        );
        assertEquals(EggType.WORKER, ReproductionPolicy.decide(initialColony).orElseThrow(),
                "new colony should deterministically prioritize workers");

        SensoryFrame threatened = new SensoryFrame(
                1L, null, new float[64], new float[12], new float[8], new float[6],
                0, 0.5f, 0.0f, 1.0f, 0, 0, 0, 8, true, BlockPos.ORIGIN, BlockPos.ORIGIN
        );
        assertTrue(ReproductionPolicy.decide(threatened).isEmpty(),
                "mother should defer reproduction under threat");

        SensoryFrame wellStockedColony = new SensoryFrame(
                1L, null, new float[64], new float[12], new float[8], new float[6],
                0, 0.0f, 0.0f, 0.8f, 8, 0, 0, 8, true, BlockPos.ORIGIN, BlockPos.ORIGIN
        );
        assertEquals(EggType.COMMAND, ReproductionPolicy.decide(wellStockedColony).orElseThrow(),
                "colony composition should deterministically select a command egg");

        SensoryFrame noHiveSpace = new SensoryFrame(
                1L, null, new float[64], new float[12], new float[8], new float[6],
                0, 0.0f, 0.0f, 1.0f, 0, 0, 0, 8, false, BlockPos.ORIGIN, BlockPos.ORIGIN
        );
        assertTrue(ReproductionPolicy.decide(noHiveSpace).isEmpty(),
                "mother should defer reproduction without room");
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

    private static void testSaturationFeedingBoundaries() {
        SaturationSystem saturation = new SaturationSystem();
        assertEquals(0.0f, saturation.feed(4.0f), "full insect should not gain saturation");
        assertEquals(100.0f, saturation.getSaturation(), "feeding at capacity should not exceed capacity");

        saturation.setSaturation(98.0f);
        assertEquals(2.0f, saturation.feed(8.0f), "feeding should report only actual saturation gained");
        assertEquals(100.0f, saturation.getSaturation(), "feeding should clamp at capacity");
        assertEquals(0.0f, saturation.feed(Float.NaN), "invalid nutrition should not alter saturation");
        assertEquals(100.0f, saturation.getSaturation(), "invalid nutrition should preserve saturation");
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
