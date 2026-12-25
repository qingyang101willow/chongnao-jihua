package com.chongnaojihua.client;

import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.Identifier;
import net.minecraft.client.util.math.MatrixStack;
import com.chongnaojihua.entity.BroodMotherEntity;

public final class InsectEntityRenderer<T extends MobEntity> extends MobEntityRenderer<T, InsectModel<T>> {
    public InsectEntityRenderer(EntityRendererFactory.Context context) {
        super(context, new InsectModel<>(context.getPart(InsectModel.LAYER)), 0.45f);
    }

    @Override
    public Identifier getTexture(T entity) {
        return InsectModel.TEXTURE;
    }

    @Override
    protected void scale(T entity, MatrixStack matrices, float tickDelta) {
        super.scale(entity, matrices, tickDelta);
        if (entity instanceof BroodMotherEntity) {
            matrices.scale(1.45f, 1.45f, 1.45f);
        }
    }
}
