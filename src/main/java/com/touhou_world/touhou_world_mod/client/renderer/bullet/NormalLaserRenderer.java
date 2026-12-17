package com.touhou_world.touhou_world_mod.client.renderer.bullet;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.touhou_world.touhou_world_mod.client.model.LaserModel;
import com.touhou_world.touhou_world_mod.entity.bullet.NormalLaser;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;

public class NormalLaserRenderer extends EntityRenderer<NormalLaser> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation("touhou_world", "textures/entity/laser.png");

    // 自分でモデルをフィールドに持つ
    private final LaserModel<NormalLaser> model;

    public NormalLaserRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.model = new LaserModel<>(context.bakeLayer(LaserModel.LAYER_LOCATION));
    }


    @Override
    public ResourceLocation getTextureLocation(NormalLaser entity) {
        return TEXTURE;
    }

    @Override
    public void render(NormalLaser entity, float yaw, float partialTicks,
                       PoseStack poseStack, MultiBufferSource buffer, int packedLight) {

        VertexConsumer vertexConsumer = buffer.getBuffer(RenderType.entityCutoutNoCull(getTextureLocation(entity)));
        int packedOverlay = OverlayTexture.NO_OVERLAY;

        poseStack.pushPose();

        float size = entity.getSize();
        // エンティティの向きに合わせて回転
        poseStack.mulPose(Axis.YP.rotationDegrees(-entity.getYRot())); // 水平方向
        poseStack.mulPose(Axis.XP.rotationDegrees(entity.getXRot()));  // 垂直方向
        float time = (entity.tickCount + partialTicks); // 経過時間
        poseStack.mulPose(Axis.ZP.rotationDegrees(time * 37.0F));

        poseStack.translate(0.0F, -1.0F*size, 16.0F);
        poseStack.scale(size, size, 32.0F);

        // ★ ここで entity.getColor() を使って RGB を取り出す
        int rgb = entity.getColor();
        float r = 1.0F;
        float g = 1.0F;
        float b = 1.0F;
        r = ((rgb >> 16) & 0xFF) / 255.0F;
        g = ((rgb >> 8) & 0xFF) / 255.0F;
        b = (rgb & 0xFF) / 255.0F;
        packedLight = LightTexture.FULL_BRIGHT; // 常に最大光源

        model.renderToBuffer(poseStack, vertexConsumer, packedLight, packedOverlay, r, g, b, 1.0F);


        model.renderToBuffer(poseStack, vertexConsumer, packedLight, packedOverlay, r, g, b, 1.0F);

        poseStack.popPose();
    }

    @Override
    public boolean shouldRender(
            NormalLaser entity,
            Frustum frustum,
            double camX,
            double camY,
            double camZ
    ) {
        return true;
    }
}