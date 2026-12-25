package com.chongnaojihua.brain;

import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import java.util.UUID;
import com.chongnaojihua.block.ModBlocks;

public final class SensoryFrameEncoder {
    private static final int VISION_SIZE = 64;
    private static final int PROPRIOCEPTION_SIZE = 12;
    private static final int CHEMICAL_SIZE = 8;
    private static final int SPATIAL_SIZE = 6;

    private SensoryFrameEncoder() {
    }

    public static SensoryFrame encode(ServerWorld world, Entity mother, UUID entityUuid) {
        long tick = world.getTime();
        float[] vision = new float[VISION_SIZE];
        float[] proprioception = new float[PROPRIOCEPTION_SIZE];
        float[] chemical = new float[CHEMICAL_SIZE];
        float[] spatial = new float[SPATIAL_SIZE];

        Box range = mother.getBoundingBox().expand(16.0);
        int nearbyCount = world.getOtherEntities(mother, range).size();
        int hostileCount = world.getEntitiesByClass(HostileEntity.class, range, entity -> true).size();

        float threat = clamp(hostileCount / 8.0f);
        float density = clamp(nearbyCount / 32.0f);

        vision[0] = threat;
        vision[1] = density;
        proprioception[0] = (float) mother.getVelocity().length();
        proprioception[1] = mother.isOnGround() ? 1.0f : 0.0f;
        chemical[0] = density;
        spatial[0] = clamp((float) mother.getX() / 30_000_000.0f);
        spatial[1] = clamp((float) mother.getZ() / 30_000_000.0f);

        BlockPos motherPos = mother.getBlockPos();
        BlockPos hivePos = motherPos;
        BlockPos nearestResourcePos = motherPos;
        float nearestHostileDistance = 16.0f;

        for (int dx = -8; dx <= 8 && hivePos.equals(motherPos); dx++) {
            for (int dy = -8; dy <= 8 && hivePos.equals(motherPos); dy++) {
                for (int dz = -8; dz <= 8 && hivePos.equals(motherPos); dz++) {
                    BlockPos candidate = motherPos.add(dx, dy, dz);
                    if (world.getBlockState(candidate).isOf(ModBlocks.HIVE_BLOCK)) {
                        hivePos = candidate;
                    }
                }
            }
        }

        Box extendedRange = mother.getBoundingBox().expand(32.0);
        for (HostileEntity hostile : world.getEntitiesByClass(HostileEntity.class, extendedRange, entity -> true)) {
            float distance = (float) hostile.squaredDistanceTo(mother);
            distance = (float) Math.sqrt(distance);
            nearestHostileDistance = Math.min(nearestHostileDistance, distance);
        }
        for (ItemEntity item : world.getEntitiesByClass(ItemEntity.class, extendedRange, entity -> true)) {
            float distance = (float) Math.sqrt(item.squaredDistanceTo(mother));
            if (distance < nearestHostileDistance) {
                nearestResourcePos = item.getBlockPos();
                nearestHostileDistance = distance;
            }
        }

        vision[2] = clamp(nearestHostileDistance / 32.0f);
        vision[3] = clamp(1.0f - (float) Math.sqrt(nearestResourcePos.getSquaredDistance(motherPos)) / 32.0f);
        proprioception[2] = mother instanceof LivingEntity living
                ? living.getHealth() / Math.max(1.0f, living.getMaxHealth())
                : 1.0f;
        proprioception[3] = (float) mother.getYaw() / 360.0f;
        chemical[1] = clamp((float) world.getEntitiesByClass(ItemEntity.class, range, entity -> true).size() / 16.0f);
        chemical[2] = threat;
        spatial[2] = clamp((float) (nearestResourcePos.getX() - motherPos.getX()) / 32.0f);
        spatial[3] = clamp((float) (nearestResourcePos.getZ() - motherPos.getZ()) / 32.0f);
        spatial[4] = clamp((float) (hivePos.getX() - motherPos.getX()) / 32.0f);
        spatial[5] = clamp((float) (hivePos.getZ() - motherPos.getZ()) / 32.0f);

        return new SensoryFrame(
                tick,
                entityUuid,
                vision,
                proprioception,
                chemical,
                spatial,
                nearbyCount,
                threat,
                density,
                motherPos,
                motherPos
        );
    }

    private static float clamp(float value) {
        return Math.max(0.0f, Math.min(1.0f, value));
    }
}
