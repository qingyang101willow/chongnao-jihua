package com.chongnaojihua.world;

import java.util.UUID;

import com.chongnaojihua.ModMain;
import com.chongnaojihua.entity.BroodMotherEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.PersistentState;

public final class MotherRegistry extends PersistentState {
    private UUID motherUuid;
    private String dimensionId;
    private BlockPos lastKnownPos;

    public static final PersistentState.Type<MotherRegistry> TYPE = new PersistentState.Type<>(
            MotherRegistry::new,
            MotherRegistry::fromNbt,
            null
    );

    public static MotherRegistry get(MinecraftServer server) {
        if (server == null) {
            return new MotherRegistry();
        }
        return server.getOverworld().getPersistentStateManager().getOrCreate(
                TYPE,
                ModMain.MOD_ID + "_mother_registry"
        );
    }

    public static MotherRegistry fromNbt(
            NbtCompound nbt,
            RegistryWrapper.WrapperLookup registryLookup
    ) {
        MotherRegistry registry = new MotherRegistry();
        if (nbt.containsUuid("MotherUuid")) {
            registry.motherUuid = nbt.getUuid("MotherUuid");
        }
        registry.dimensionId = nbt.getString("Dimension");
        if (nbt.contains("LastKnownPos")) {
            registry.lastKnownPos = BlockPos.fromLong(nbt.getLong("LastKnownPos"));
        }
        return registry;
    }

    public synchronized boolean isEmpty() {
        return motherUuid == null;
    }

    public synchronized boolean tryClaim(UUID uuid, ServerWorld world) {
        if (motherUuid != null && !motherUuid.equals(uuid)) {
            return false;
        }
        motherUuid = uuid;
        dimensionId = world.getRegistryKey().getValue().toString();
        lastKnownPos = null;
        markDirty();
        return true;
    }

    public synchronized void updateLocation(UUID uuid, ServerWorld world, BlockPos pos) {
        if (motherUuid != null && motherUuid.equals(uuid)) {
            String newDimension = world.getRegistryKey().getValue().toString();
            BlockPos newPos = pos.toImmutable();
            if (!newDimension.equals(dimensionId) || !newPos.equals(lastKnownPos)) {
                dimensionId = newDimension;
                lastKnownPos = newPos;
                markDirty();
            }
        }
    }

    public synchronized RepairResult repair(MinecraftServer server, boolean force) {
        if (motherUuid == null) {
            return new RepairResult(RepairStatus.EMPTY, "没有已登记的母虫。");
        }

        UUID registeredUuid = motherUuid;
        for (ServerWorld world : server.getWorlds()) {
            net.minecraft.entity.Entity entity = world.getEntity(registeredUuid);
            if (entity instanceof BroodMotherEntity mother && mother.isAlive()) {
                updateLocation(registeredUuid, world, mother.getBlockPos());
                return new RepairResult(RepairStatus.ACTIVE, "母虫仍然存活，已刷新登记位置。");
            }
            if (entity != null) {
                release(registeredUuid);
                return new RepairResult(RepairStatus.CLEARED_DEAD, "已清除指向已移除实体的登记。");
            }
        }

        if (force) {
            release(registeredUuid);
            return new RepairResult(RepairStatus.FORCED, "已强制清除未加载母虫的登记；其区块稍后加载时可能出现重复母虫。");
        }

        if (lastKnownPos == null) {
            return new RepairResult(
                    RepairStatus.LEGACY_UNKNOWN,
                    "旧存档没有母虫位置，无法区分区块卸载与实体死亡；未修改登记。"
            );
        }
        for (ServerWorld world : server.getWorlds()) {
            if (!world.getRegistryKey().getValue().toString().equals(dimensionId)) {
                continue;
            }
            if (!world.isChunkLoaded(lastKnownPos)) {
                return new RepairResult(RepairStatus.UNLOADED, "母虫所在区块未加载；为避免重复母虫，保留登记。");
            }
            release(registeredUuid);
            return new RepairResult(RepairStatus.CLEARED_MISSING, "母虫所在区块已加载但实体不存在，已清除过期登记。");
        }
        return new RepairResult(RepairStatus.DIMENSION_UNAVAILABLE, "母虫所在维度当前不可用；未修改登记。");
    }

    public enum RepairStatus {
        EMPTY,
        ACTIVE,
        CLEARED_DEAD,
        CLEARED_MISSING,
        FORCED,
        UNLOADED,
        LEGACY_UNKNOWN,
        DIMENSION_UNAVAILABLE
    }

    public record RepairResult(RepairStatus status, String message) {
    }

    public synchronized boolean isRegistered(UUID uuid) {
        return motherUuid != null && motherUuid.equals(uuid);
    }

    public synchronized UUID getMotherUuid() {
        return motherUuid;
    }

    public synchronized String getDimensionId() {
        return dimensionId;
    }

    public synchronized void release(UUID uuid) {
        if (motherUuid != null && motherUuid.equals(uuid)) {
            motherUuid = null;
            dimensionId = null;
            lastKnownPos = null;
            markDirty();
        }
    }

    @Override
    public NbtCompound writeNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
        if (motherUuid != null) {
            nbt.putUuid("MotherUuid", motherUuid);
            nbt.putString("Dimension", dimensionId == null ? "" : dimensionId);
            if (lastKnownPos != null) {
                nbt.putLong("LastKnownPos", lastKnownPos.asLong());
            }
        }
        return nbt;
    }
}
