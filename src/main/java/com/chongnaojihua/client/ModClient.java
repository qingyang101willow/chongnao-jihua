package com.chongnaojihua.client;

import com.chongnaojihua.entity.ModEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.PigEntityModel;

public final class ModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(ModEntities.BROOD_MOTHER, context ->
                new MobEntityRenderer<>(context, new PigEntityModel<>(context.getPart(EntityModelLayers.PIG)), 0.8f));
        EntityRendererRegistry.register(ModEntities.BROOD_MASTER, context ->
                new MobEntityRenderer<>(context, new PigEntityModel<>(context.getPart(EntityModelLayers.PIG)), 0.6f));
        EntityRendererRegistry.register(ModEntities.HUNTER_BEE, context ->
                new MobEntityRenderer<>(context, new PigEntityModel<>(context.getPart(EntityModelLayers.PIG)), 0.5f));
        EntityRendererRegistry.register(ModEntities.CARRIER_BEE, context ->
                new MobEntityRenderer<>(context, new PigEntityModel<>(context.getPart(EntityModelLayers.PIG)), 0.5f));
        EntityRendererRegistry.register(ModEntities.COMMON_WORM, context ->
                new MobEntityRenderer<>(context, new PigEntityModel<>(context.getPart(EntityModelLayers.PIG)), 0.35f));
        EntityRendererRegistry.register(ModEntities.COCOON, context ->
                new MobEntityRenderer<>(context, new PigEntityModel<>(context.getPart(EntityModelLayers.PIG)), 0.45f));
    }
}
