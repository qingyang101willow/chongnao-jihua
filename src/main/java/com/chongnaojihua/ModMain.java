package com.chongnaojihua;

import com.chongnaojihua.block.ModBlocks;
import com.chongnaojihua.entity.ModEntities;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerWorldEvents;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.math.Box;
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
                            var mother = new com.chongnaojihua.entity.BroodMotherEntity(
                                    ModEntities.BROOD_MOTHER, world);
                            mother.refreshPositionAndAngles(
                                    player.getX(), player.getY(), player.getZ(),
                                    player.getYaw(), 0.0f);
                            world.spawnEntity(mother);
                            source.sendFeedback(() -> Text.literal("Spawned brood mother."), false);
                            return 1;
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

                                    Box range = player.getBoundingBox().expand(512.0);
                                    var motherEntities = world.getEntitiesByType(
                                            ModEntities.BROOD_MOTHER,
                                            range,
                                            entity -> true
                                    );
                                    int mothers = motherEntities.size();
                                    int masters = world.getEntitiesByType(ModEntities.BROOD_MASTER, range, entity -> true).size();
                                    int hunters = world.getEntitiesByType(ModEntities.HUNTER_BEE, range, entity -> true).size();
                                    int carriers = world.getEntitiesByType(ModEntities.CARRIER_BEE, range, entity -> true).size();
                                    int cocoons = world.getEntitiesByType(ModEntities.COCOON, range, entity -> true).size();
                                    float totalSaturation = 0.0f;
                                    int totalTasks = 0;
                                    for (var mother : motherEntities) {
                                        totalSaturation += mother.getSaturationSystem().getSaturation();
                                        totalTasks += mother.getTaskManager().size();
                                    }
                                    final float finalTotalSaturation = totalSaturation;
                                    final int finalTotalTasks = totalTasks;
                                    source.sendFeedback(() -> Text.literal(
                                            "虫族生态状态: 母虫=" + mothers
                                                    + " 指挥虫=" + masters
                                                    + "/4 狩猎虫=" + hunters
                                                    + " 工虫=" + carriers
                                                    + " 虫卵=" + cocoons
                                                    + " 饱食度=" + String.format(java.util.Locale.ROOT, "%.1f", finalTotalSaturation)
                                                    + " 活跃任务=" + finalTotalTasks),
                                            false);
                                    return 1;
                                }))));

        ServerWorldEvents.LOAD.register((server, world) ->
                LOGGER.info("虫族生态世界已加载: {}", world.getRegistryKey().getValue()));

        LOGGER.info("虫族设想模组 1.1.0.1 已加载");
    }
}
