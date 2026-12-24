package com.chongnaojihua.client;

import com.chongnaojihua.ModMain;
import com.chongnaojihua.entity.ModEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;

public final class ModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityModelLayerRegistry.registerModelLayer(InsectModel.LAYER, InsectModel::getTexturedModelData);

        EntityRendererRegistry.register(ModEntities.COMMON_WORM, InsectEntityRenderer::new);
        EntityRendererRegistry.register(ModEntities.BROOD_MOTHER, InsectEntityRenderer::new);
        EntityRendererRegistry.register(ModEntities.BROOD_MASTER, InsectEntityRenderer::new);
        EntityRendererRegistry.register(ModEntities.HUNTER_BEE, InsectEntityRenderer::new);
        EntityRendererRegistry.register(ModEntities.CARRIER_BEE, InsectEntityRenderer::new);
        EntityRendererRegistry.register(ModEntities.COCOON, InsectEntityRenderer::new);

        ModMain.LOGGER.info("虫巢计划客户端实体渲染器已注册");
    }
}
