package com.chongnaojihua.world;

import java.util.UUID;

import com.chongnaojihua.ModMain;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.PersistentState;

public final class MotherRegistry extends PersistentState {
    private UUID motherUuid;
    private String dimensionId;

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
        markDirty();
        return true;
    }

    public synchronized void updateDimension(UUID uuid, ServerWorld world) {
        if (motherUuid != null && motherUuid.equals(uuid)) {
            String newDimension = world.getRegistryKey().getValue().toString();
            if (!newDimension.equals(dimensionId)) {
                dimensionId = newDimension;
                markDirty();
            }
        }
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
            markDirty();
        }
    }

    @Override
    public NbtCompound writeNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
        if (motherUuid != null) {
            nbt.putUuid("MotherUuid", motherUuid);
            nbt.putString("Dimension", dimensionId == null ? "" : dimensionId);
        }
        return nbt;
    }
}
