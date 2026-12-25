package com.chongnaojihua.client;

import com.chongnaojihua.ModMain;
import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.entity.Entity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.util.math.MatrixStack;
import com.chongnaojihua.entity.BroodMotherEntity;
import com.chongnaojihua.entity.CocoonEntity;

public final class InsectModel<T extends Entity> extends EntityModel<T> {
    public static final EntityModelLayer LAYER = new EntityModelLayer(
            Identifier.of(ModMain.MOD_ID, "insect"),
            "main"
    );
    public static final Identifier TEXTURE = Identifier.of(
            ModMain.MOD_ID,
            "textures/entity/insect.png"
    );

    private final ModelPart root;
    private final ModelPart thorax;
    private final ModelPart abdomen;
    private final ModelPart head;
    private final ModelPart leftLeg;
    private final ModelPart rightLeg;
    private final ModelPart queenCrown;
    private final ModelPart cocoonShell;

    public InsectModel(ModelPart root) {
        super(RenderLayer::getEntityCutoutNoCull);
        this.root = root;
        thorax = root.getChild("thorax");
        abdomen = root.getChild("abdomen");
        head = root.getChild("head");
        leftLeg = root.getChild("left_leg");
        rightLeg = root.getChild("right_leg");
        queenCrown = root.getChild("queen_crown");
        cocoonShell = root.getChild("cocoon_shell");
    }

    @Override
    public void render(
            MatrixStack matrices,
            VertexConsumer vertices,
            int light,
            int overlay,
            int color
    ) {
        root.render(matrices, vertices, light, overlay, color);
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData root = modelData.getRoot();

        root.addChild("thorax", ModelPartBuilder.create()
                        .uv(0, 0).cuboid(-3.0f, -2.0f, -3.0f, 6.0f, 5.0f, 6.0f),
                ModelTransform.NONE);
        root.addChild("abdomen", ModelPartBuilder.create()
                        .uv(0, 12).cuboid(-3.5f, -2.5f, -1.0f, 7.0f, 6.0f, 8.0f),
                ModelTransform.NONE);
        root.addChild("head", ModelPartBuilder.create()
                        .uv(28, 0).cuboid(-2.5f, -2.0f, -5.0f, 5.0f, 4.0f, 4.0f)
                        .uv(28, 9).cuboid(-4.0f, -5.0f, -4.0f, 1.0f, 4.0f, 1.0f)
                        .cuboid(3.0f, -5.0f, -4.0f, 1.0f, 4.0f, 1.0f),
                ModelTransform.NONE);
        root.addChild("left_leg", ModelPartBuilder.create()
                        .uv(40, 0).cuboid(-7.0f, 0.0f, -1.0f, 4.0f, 1.0f, 2.0f)
                        .cuboid(-7.0f, 0.0f, 2.0f, 4.0f, 1.0f, 2.0f),
                ModelTransform.NONE);
        root.addChild("right_leg", ModelPartBuilder.create()
                        .uv(40, 6).cuboid(3.0f, 0.0f, -1.0f, 4.0f, 1.0f, 2.0f)
                        .cuboid(3.0f, 0.0f, 2.0f, 4.0f, 1.0f, 2.0f),
                ModelTransform.NONE);
        root.addChild("queen_crown", ModelPartBuilder.create()
                        .uv(48, 0).cuboid(-1.0f, -8.0f, -4.0f, 2.0f, 4.0f, 2.0f)
                        .uv(48, 0).cuboid(-4.0f, -6.0f, -4.0f, 2.0f, 3.0f, 2.0f)
                        .uv(48, 0).cuboid(2.0f, -6.0f, -4.0f, 2.0f, 3.0f, 2.0f),
                ModelTransform.NONE);
        root.addChild("cocoon_shell", ModelPartBuilder.create()
                        .uv(0, 0).cuboid(-4.0f, -5.0f, -3.0f, 8.0f, 10.0f, 6.0f),
                ModelTransform.NONE);
        return TexturedModelData.of(modelData, 64, 32);
    }

    @Override
    public void setAngles(
            T entity,
            float limbAngle,
            float limbDistance,
            float animationProgress,
            float headYaw,
            float headPitch
    ) {
        boolean isMother = entity instanceof BroodMotherEntity;
        boolean isCocoon = entity instanceof CocoonEntity;
        queenCrown.visible = isMother;
        cocoonShell.visible = isCocoon;
        thorax.visible = !isCocoon;
        head.visible = !isCocoon;
        leftLeg.visible = !isCocoon;
        rightLeg.visible = !isCocoon;
        abdomen.visible = !isCocoon;
        head.yaw = headYaw * ((float) Math.PI / 180.0f);
        head.pitch = headPitch * ((float) Math.PI / 180.0f);
        float legSwing = MathHelper.cos(limbAngle * 0.6662f) * 0.45f * limbDistance;
        leftLeg.roll = legSwing;
        rightLeg.roll = -legSwing;
        abdomen.pitch = MathHelper.sin(animationProgress * 0.08f) * 0.04f;
    }
}
