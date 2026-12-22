package com.chongnaojihua;

import com.chongnaojihua.entity.ModEntities;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerWorldEvents;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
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

        ServerWorldEvents.LOAD.register((server, world) ->
                LOGGER.info("虫族生态世界已加载: {}", world.getRegistryKey().getValue()));

        LOGGER.info("虫族设想模组 1.1.0.1 已加载");
    }
}
