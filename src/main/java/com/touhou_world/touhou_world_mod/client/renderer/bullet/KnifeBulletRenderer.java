package com.touhou_world.touhou_world_mod.client.renderer.bullet;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.touhou_world.touhou_world_mod.entity.bullet.KnifeBullet;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import org.joml.Matrix3f;
import org.joml.Matrix4f;

public class KnifeBulletRenderer extends EntityRenderer<KnifeBullet> {

    private static final ResourceLocation TEXTURE =
            new ResourceLocation("touhou_world", "textures/entity/knife.png");
    private static final ResourceLocation TEXTURE_B =
            new ResourceLocation("touhou_world", "textures/entity/knife_blade.png");

    public KnifeBulletRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public ResourceLocation getTextureLocation(KnifeBullet entity) {
        return TEXTURE;
    }

    @Override
    public void render(KnifeBullet entity, float yaw, float partialTicks,
                       PoseStack poseStack, MultiBufferSource buffer, int packedLight) {

        poseStack.pushPose();

        poseStack.scale(1F, 1F, 1F);

        // ★ RiceBullet と同じ回転処理（矢と同じ）
        poseStack.mulPose(Axis.YP.rotationDegrees(Mth.lerp(partialTicks, entity.yRotO, entity.getYRot()) - 90));
        poseStack.mulPose(Axis.ZP.rotationDegrees(Mth.lerp(partialTicks, entity.xRotO, entity.getXRot())));

        int rgb = entity.getColor();
        int r = (rgb >> 16) & 0xFF;
        int g = (rgb >> 8) & 0xFF;
        int b = rgb & 0xFF;

        packedLight = LightTexture.FULL_BRIGHT;

        VertexConsumer vertexconsumer = buffer.getBuffer(RenderType.entityCutoutNoCull(TEXTURE));
        Matrix4f matrix = poseStack.last().pose();
        Matrix3f normal = poseStack.last().normal();

        float size = 0.5f;
        float com = 0.9f;
        float offset = 0.01f;

        // ★ スピン（RiceBullet と同じ）
        poseStack.translate(0, size, 0);
        poseStack.mulPose(Axis.XP.rotationDegrees(entity.tickCount * 20));
        poseStack.translate(0, -size, 0);

        // ===== 外側（カラー） =====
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
        VertexConsumer vertexconsumerB = buffer.getBuffer(RenderType.entityCutoutNoCull(TEXTURE_B));
        // ===== 内側（白） =====
        vertexconsumerB.vertex(matrix, -size*com, -size*com + size, offset).color(255, 255, 255, 255)
                .uv(0, 1).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(normal, 0, 1, 0).endVertex();

        vertexconsumerB.vertex(matrix, size*com, -size*com + size, offset).color(255, 255, 255, 255)
                .uv(1, 1).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(normal, 0, 1, 0).endVertex();

        vertexconsumerB.vertex(matrix, size*com, size*com + size, offset).color(255, 255, 255, 255)
                .uv(1, 0).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(normal, 0, 1, 0).endVertex();

        vertexconsumerB.vertex(matrix, -size*com, size*com + size, offset).color(255, 255, 255, 255)
                .uv(0, 0).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(normal, 0, 1, 0).endVertex();

        // ===== 裏側（白） =====
        vertexconsumerB.vertex(matrix, -size*com, -size*com + size, -offset).color(255, 255, 255, 255)
                .uv(0, 1).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(normal, 0, 1, 0).endVertex();

        vertexconsumerB.vertex(matrix, size*com, -size*com + size, -offset).color(255, 255, 255, 255)
                .uv(1, 1).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(normal, 0, 1, 0).endVertex();

        vertexconsumerB.vertex(matrix, size*com, size*com + size, -offset).color(255, 255, 255, 255)
                .uv(1, 0).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(normal, 0, 1, 0).endVertex();

        vertexconsumerB.vertex(matrix, -size*com, size*com + size, -offset).color(255, 255, 255, 255)
                .uv(0, 0).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(normal, 0, 1, 0).endVertex();

        // ===== 90度回転した板ポリ =====
        vertexconsumer.vertex(matrix, -size, size, -size).color(r, g, b, 255)
                .uv(0, 1).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(normal, 0, 1, 0).endVertex();

        vertexconsumer.vertex(matrix, size, size, -size).color(r, g, b, 255)
                .uv(1, 1).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(normal, 0, 1, 0).endVertex();

        vertexconsumer.vertex(matrix, size, size, size).color(r, g, b, 255)
                .uv(1, 0).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(normal, 0, 1, 0).endVertex();

        vertexconsumer.vertex(matrix, -size, size, size).color(r, g, b, 255)
                .uv(0, 0).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(normal, 0, 1, 0).endVertex();

        // 内側白
        vertexconsumerB.vertex(matrix, -size*com, size+offset, -size*com).color(255, 255, 255, 255)
                .uv(0, 1).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(normal, 0, 1, 0).endVertex();

        vertexconsumerB.vertex(matrix, size*com, size+offset, -size*com).color(255, 255, 255, 255)
                .uv(1, 1).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(normal, 0, 1, 0).endVertex();

        vertexconsumerB.vertex(matrix, size*com, size+offset, size*com).color(255, 255, 255, 255)
                .uv(1, 0).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(normal, 0, 1, 0).endVertex();

        vertexconsumerB.vertex(matrix, -size*com, size+offset, size*com).color(255, 255, 255, 255)
                .uv(0, 0).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(normal, 0, 1, 0).endVertex();

        // ===== 裏側（白） =====
        vertexconsumerB.vertex(matrix, -size*com, size-offset, -size*com).color(255, 255, 255, 255)
                .uv(0, 1).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(normal, 0, 1, 0).endVertex();

        vertexconsumerB.vertex(matrix, size*com, size-offset, -size*com).color(255, 255, 255, 255)
                .uv(1, 1).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(normal, 0, 1, 0).endVertex();

        vertexconsumerB.vertex(matrix, size*com, size-offset, size*com).color(255, 255, 255, 255)
                .uv(1, 0).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(normal, 0, 1, 0).endVertex();

        vertexconsumerB.vertex(matrix, -size*com, size-offset, size*com).color(255, 255, 255, 255)
                .uv(0, 0).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(normal, 0, 1, 0).endVertex();

        poseStack.popPose();

        super.render(entity, yaw, partialTicks, poseStack, buffer, packedLight);
    }
}
