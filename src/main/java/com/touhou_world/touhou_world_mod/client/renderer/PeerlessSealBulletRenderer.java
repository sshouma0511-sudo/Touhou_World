package com.touhou_world.touhou_world_mod.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.touhou_world.touhou_world_mod.entity.PeerlessSealBullet;
import com.touhou_world.touhou_world_mod.entity.SmallBullet;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import org.joml.Matrix3f;
import org.joml.Matrix4f;

public class PeerlessSealBulletRenderer extends EntityRenderer<PeerlessSealBullet> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation("touhou_world", "textures/entity/peerless_seal_bullet.png");

    public PeerlessSealBulletRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public void render(PeerlessSealBullet entity, float yaw, float partialTicks,
                       PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        poseStack.pushPose();

        // カメラの方向に合わせる（ビルボード）
        poseStack.mulPose(this.entityRenderDispatcher.cameraOrientation());

        // 必要なら上下反転を防ぐ
        poseStack.mulPose(Axis.YP.rotationDegrees(180.0F));

        poseStack.scale(0.5F, 0.5F, 0.5F);

        int rgb = entity.getColor();
        int r = (rgb >> 16) & 0xFF;
        int g = (rgb >> 8) & 0xFF;
        int b = rgb & 0xFF;
        packedLight = LightTexture.FULL_BRIGHT; // 常に最大光源

        VertexConsumer vertexconsumer = buffer.getBuffer(RenderType.entityCutoutNoCull(TEXTURE));
        Matrix4f matrix = poseStack.last().pose();
        Matrix3f normal = poseStack.last().normal();

        float size = 4.0F;

        vertexconsumer.vertex(matrix, -size, -size + size, 0).color(r, g, b, 255)
                .uv(0, 1).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(normal, 0, 1, 0).endVertex();

        vertexconsumer.vertex(matrix, size, -size + size, 0).color(r, g, b, 255)
                .uv(1, 1).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(normal, 0, 1, 0).endVertex();

        vertexconsumer.vertex(matrix, size, size + size, 0).color(r, g, b, 255)
                .uv(1, 0).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(normal, 0, 1, 0).endVertex();

        vertexconsumer.vertex(matrix, -size, size + size, 0).color(r, g, b, 255)
                .uv(0, 0).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(normal, 0, 1, 0).endVertex();

        float innerSize = size * 0.8F;
        float zOffset = 0.001F;
        vertexconsumer.vertex(matrix, -innerSize, -innerSize + size, zOffset).color(255, 255, 255, 255)
                .uv(0, 1).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(normal, 0, 1, 0).endVertex();

        vertexconsumer.vertex(matrix, innerSize, -innerSize + size, zOffset).color(255, 255, 255, 255)
                .uv(1, 1).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(normal, 0, 1, 0).endVertex();

        vertexconsumer.vertex(matrix, innerSize, innerSize + size, zOffset).color(255, 255, 255, 255)
                .uv(1, 0).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(normal, 0, 1, 0).endVertex();

        vertexconsumer.vertex(matrix, -innerSize, innerSize + size, zOffset).color(255, 255, 255, 255)
                .uv(0, 0).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(normal, 0, 1, 0).endVertex();

        poseStack.popPose();
    }



    @Override
    public ResourceLocation getTextureLocation(PeerlessSealBullet entity) {
        return TEXTURE;
    }
}