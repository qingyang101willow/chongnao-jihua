package com.chongnaojihua;

import com.chongnaojihua.block.ModBlocks;
import com.chongnaojihua.brain.MotherBrainThread;
import com.chongnaojihua.brain.SensoryFrameEncoder;
import com.chongnaojihua.entity.ModEntities;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerWorldEvents;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import com.chongnaojihua.world.MotherRegistry;
import com.chongnaojihua.world.MotherSpawner;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class ModMain implements ModInitializer {
    public static final String MOD_ID = "chongnaojihua";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModEntities.register();
        ModBlocks.register();
        ModItems.register();

        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
                dispatcher.register(CommandManager.literal("spawnbrood")
                        .executes(context -> {
                            var source = context.getSource();
                            var player = source.getPlayer();
                            if (player == null) {
                                source.sendFeedback(() -> Text.literal("Only a player can use this command."), false);
                                return 0;
                            }
                            if (!(player.getWorld() instanceof ServerWorld world)) {
                                return 0;
                            }
                            var result = MotherSpawner.trySpawn(
                                    world,
                                    player.getBlockPos(),
                                    player.getYaw()
                            );
                            source.sendFeedback(() -> Text.literal(result.message()), false);
                            return result.spawned() ? 1 : 0;
                        })));

        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
                dispatcher.register(CommandManager.literal("brood")
                        .then(CommandManager.literal("status")
                                .executes(context -> {
                                    var source = context.getSource();
                                    var player = source.getPlayer();
                                    if (player == null || !(player.getWorld() instanceof ServerWorld world)) {
                                        source.sendFeedback(() -> Text.literal("This command requires a player in a server world."), false);
                                        return 0;
                                    }

                                    MotherRegistry registry = MotherRegistry.get(world.getServer());
                                    var range = player.getBoundingBox().expand(512.0);
                                    int masters = world.getEntitiesByType(ModEntities.BROOD_MASTER, range, entity -> true).size();
                                    int hunters = world.getEntitiesByType(ModEntities.HUNTER_BEE, range, entity -> true).size();
                                    int carriers = world.getEntitiesByType(ModEntities.CARRIER_BEE, range, entity -> true).size();
                                    int cocoons = world.getEntitiesByType(ModEntities.COCOON, range, entity -> true).size();
                                    float totalSaturation = 0.0f;
                                    int totalTasks = 0;
                                    var registeredUuid = registry.getMotherUuid();
                                    com.chongnaojihua.entity.BroodMotherEntity loadedMother = null;
                                    ServerWorld motherWorld = null;
                                    if (registeredUuid != null) {
                                        for (ServerWorld candidateWorld : world.getServer().getWorlds()) {
                                            var motherEntity = candidateWorld.getEntity(registeredUuid);
                                            if (motherEntity instanceof com.chongnaojihua.entity.BroodMotherEntity mother) {
                                                loadedMother = mother;
                                                motherWorld = candidateWorld;
                                                totalSaturation = mother.getSaturationSystem().getSaturation();
                                                totalTasks = mother.getTaskManager().size();
                                                break;
                                            }
                                        }
                                    }
                                    final float finalTotalSaturation = totalSaturation;
                                    final int finalTotalTasks = totalTasks;
                                    final String finalDimension = registry.getDimensionId();
                                    final String loadedState = loadedMother == null ? "未加载" : "已加载";
                                    final long brainAge = loadedMother == null
                                            ? -1L
                                            : Math.max(0L, motherWorld.getTime() - loadedMother.getBrainSnapshot().tick());
                                    final float motherDecay = loadedMother == null
                                            ? 0.0f
                                            : loadedMother.getSaturationSystem().getDecayPerTick();
                                    source.sendFeedback(() -> Text.literal(
                                            "虫族生态状态: 母虫=" + (registeredUuid == null ? 0 : 1)
                                                    + " UUID=" + (registeredUuid == null ? "-" : registeredUuid)
                                                    + " 维度=" + (finalDimension == null || finalDimension.isEmpty() ? "-" : finalDimension)
                                                    + " 状态=" + loadedState
                                                    + " 脑帧年龄=" + (brainAge < 0 ? "-" : brainAge + "t")
                                                    + " 脑线程=" + (MotherBrainThread.isWorkerRunning() ? "运行" : "停止")
                                                    + " 待处理帧=" + MotherBrainThread.pendingFrameCount()
                                                    + " 采样耗时="
                                                    + (SensoryFrameEncoder.getLastSampleNanos() / 1_000_000.0)
                                                    + "ms (max "
                                                    + (SensoryFrameEncoder.getMaxSampleNanos() / 1_000_000.0)
                                                    + "ms)"
                                                    + " 采样数=" + SensoryFrameEncoder.getSampleCount()
                                                    + " 指挥虫=" + masters
                                                    + "/4 狩猎虫=" + hunters
                                                    + " 工虫=" + carriers
                                                    + " 虫卵=" + cocoons
                                                    + " 饱食度=" + String.format(java.util.Locale.ROOT, "%.1f", finalTotalSaturation)
                                                    + " 衰减/t=" + String.format(
                                                    java.util.Locale.ROOT,
                                                    "%.3f",
                                                    motherDecay)
                                                    + " 活跃任务=" + finalTotalTasks),
                                            false);
                                    return 1;
                                }))
                        .then(CommandManager.literal("repair")
                                .requires(source -> source.hasPermissionLevel(2))
                                .executes(context -> repairMotherRegistration(context.getSource(), false))
                                .then(CommandManager.literal("force")
                                        .executes(context -> repairMotherRegistration(context.getSource(), true))))));

        ServerWorldEvents.LOAD.register((server, world) ->
                LOGGER.info("虫族生态世界已加载: {}", world.getRegistryKey().getValue()));

        LOGGER.info("虫巢计划模组 1.1.0.8 已加载");
    }

    private static int repairMotherRegistration(
            net.minecraft.server.command.ServerCommandSource source,
            boolean force
    ) {
        MotherRegistry.RepairResult result = MotherRegistry.get(source.getServer()).repair(
                source.getServer(),
                force
        );
        source.sendFeedback(() -> Text.literal(result.message()), false);
        return switch (result.status()) {
            case ACTIVE, CLEARED_DEAD, CLEARED_MISSING, FORCED -> 1;
            case EMPTY, UNLOADED, LEGACY_UNKNOWN, DIMENSION_UNAVAILABLE -> 0;
        };
    }
}
