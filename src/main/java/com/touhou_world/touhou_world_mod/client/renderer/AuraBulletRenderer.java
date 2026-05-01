package com.touhou_world.touhou_world_mod.client.renderer;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.touhou_world.touhou_world_mod.entity.AuraBullet;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import org.joml.Matrix3f;
import org.joml.Matrix4f;

public class AuraBulletRenderer extends EntityRenderer<AuraBullet> {
    private static final ResourceLocation TEXTURE1 =
            new ResourceLocation("touhou_world", "textures/entity/aura_bullet.png");
    private static final ResourceLocation TEXTURE2 =
            new ResourceLocation("touhou_world", "textures/entity/normal_bullet.png");
    public static final RenderType AURA_LAYER =
            RenderType.entityCutoutNoCull(TEXTURE1);

    public static final RenderType BULLET_LAYER =
            RenderType.entityCutoutNoCull(TEXTURE2);

    public AuraBulletRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public void render(AuraBullet entity, float yaw, float partialTicks,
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

        VertexConsumer vertexconsumer1 = buffer.getBuffer(AURA_LAYER);


        Matrix4f matrix = poseStack.last().pose();
        Matrix3f normal = poseStack.last().normal();

        float size = 0.5F;
        vertexconsumer1.vertex(matrix, -size, -size + size, 0).color(r, g, b, 255)
                .uv(0, 1).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(normal, 0, 1, 0).endVertex();

        vertexconsumer1.vertex(matrix, size, -size + size, 0).color(r, g, b, 255)
                .uv(1, 1).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(normal, 0, 1, 0).endVertex();

        vertexconsumer1.vertex(matrix, size, size + size, 0).color(r, g, b, 255)
                .uv(1, 0).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(normal, 0, 1, 0).endVertex();

        vertexconsumer1.vertex(matrix, -size, size + size, 0).color(r, g, b, 255)
                .uv(0, 0).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(normal, 0, 1, 0).endVertex();
        VertexConsumer vertexconsumer2 = buffer.getBuffer(BULLET_LAYER);
        float innerSize = size * 0.65F;
        vertexconsumer2.vertex(matrix, -innerSize, -innerSize + size, 0).color(r, g, b, 255)
                .uv(0, 1).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(normal, 0, 1, 0).endVertex();

        vertexconsumer2.vertex(matrix, innerSize, -innerSize + size, 0).color(r, g, b, 255)
                .uv(1, 1).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(normal, 0, 1, 0).endVertex();

        vertexconsumer2.vertex(matrix, innerSize, innerSize + size, 0).color(r, g, b, 255)
                .uv(1, 0).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(normal, 0, 1, 0).endVertex();

        vertexconsumer2.vertex(matrix, -innerSize, innerSize + size, 0).color(r, g, b, 255)
                .uv(0, 0).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(normal, 0, 1, 0).endVertex();
        float midSize = innerSize * 0.8F;
        float zOffset = 0.001F;
        vertexconsumer2.vertex(matrix, -midSize, -midSize + size, zOffset).color(255, 255, 255, 255)
                .uv(0, 1).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(normal, 0, 1, 0).endVertex();

        vertexconsumer2.vertex(matrix, midSize, -midSize + size, zOffset).color(255, 255, 255, 255)
                .uv(1, 1).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(normal, 0, 1, 0).endVertex();

        vertexconsumer2.vertex(matrix, midSize, midSize + size, zOffset).color(255, 255, 255, 255)
                .uv(1, 0).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(normal, 0, 1, 0).endVertex();

        vertexconsumer2.vertex(matrix, -midSize, midSize + size, zOffset).color(255, 255, 255, 255)
                .uv(0, 0).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(normal, 0, 1, 0).endVertex();

        poseStack.popPose();
    }



    @Override
    public ResourceLocation getTextureLocation(AuraBullet entity) {
        return TEXTURE1;
    }
}
