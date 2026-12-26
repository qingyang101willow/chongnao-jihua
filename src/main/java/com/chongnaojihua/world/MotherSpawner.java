package com.chongnaojihua.world;

import com.chongnaojihua.entity.BroodMotherEntity;
import com.chongnaojihua.entity.ModEntities;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;

public final class MotherSpawner {
    private MotherSpawner() {
    }

    public static SpawnResult trySpawn(ServerWorld world, BlockPos pos, float yaw) {
        MotherRegistry registry = MotherRegistry.get(world.getServer());
        if (!registry.isEmpty()) {
            return SpawnResult.rejected(
                    "Only one brood mother is allowed in the entire world."
                            + " Registered: " + registry.getMotherUuid()
            );
        }

        BroodMotherEntity mother = ModEntities.BROOD_MOTHER.create(world);
        if (mother == null) {
            return SpawnResult.failed("Could not create the brood mother entity.");
        }

        mother.refreshPositionAndAngles(
                pos.getX() + 0.5,
                pos.getY(),
                pos.getZ() + 0.5,
                yaw,
                0.0f
        );
        if (!registry.tryClaim(mother.getUuid(), world)) {
            return SpawnResult.rejected("A brood mother was registered while spawning.");
        }
        registry.updateLocation(mother.getUuid(), world, mother.getBlockPos());

        if (!world.spawnEntity(mother)) {
            registry.release(mother.getUuid());
            return SpawnResult.failed("The brood mother entity could not enter the world.");
        }
        return SpawnResult.success(mother);
    }

    public record SpawnResult(boolean spawned, String message, BroodMotherEntity mother) {
        public static SpawnResult success(BroodMotherEntity mother) {
            return new SpawnResult(true, "Spawned brood mother.", mother);
        }

        public static SpawnResult failed(String message) {
            return new SpawnResult(false, message, null);
        }

        public static SpawnResult rejected(String message) {
            return new SpawnResult(false, message, null);
        }
    }
}
