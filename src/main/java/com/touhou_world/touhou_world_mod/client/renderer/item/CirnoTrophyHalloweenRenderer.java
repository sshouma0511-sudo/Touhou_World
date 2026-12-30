package com.touhou_world.touhou_world_mod.client.renderer.item;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.touhou_world.touhou_world_mod.client.model.Cirno.CirnoModel;
import com.touhou_world.touhou_world_mod.client.model.Cirno.CirnoModelHalloween;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

public class CirnoTrophyHalloweenRenderer extends BlockEntityWithoutLevelRenderer {

    private final CirnoModelHalloween model;

    public CirnoTrophyHalloweenRenderer() {
        super(Minecraft.getInstance().getBlockEntityRenderDispatcher(),
                Minecraft.getInstance().getEntityModels());
        this.model = new CirnoModelHalloween(Minecraft.getInstance().getEntityModels().bakeLayer(CirnoModelHalloween.LAYER_LOCATION));
    }

    @Override
    public void renderByItem(ItemStack stack, ItemDisplayContext context,
                             PoseStack poseStack, MultiBufferSource buffer,
                             int light, int overlay) {

        float t = (Minecraft.getInstance().level.getGameTime() % 360) / 10.0F;

        model.right_arm.xRot  = (float)Math.toRadians(70.0F) + (float)Math.toRadians(3.0F) * Mth.sin(t);
        model.right_arm.yRot  = (float)Math.toRadians(-25.0F);
        model.left_arm.xRot  = (float)Math.toRadians(-25.0F) + (float)Math.toRadians(-3.0F) * Mth.sin(t);
        model.left_arm.zRot  = (float)Math.toRadians(-15.0F);

        model.bone3.zRot  = (float)Math.toRadians(45.0F) + (float)Math.toRadians(5.0F) * Mth.sin(t);
        model.bone5.zRot  = (float)Math.toRadians(-45.0F) + (float)Math.toRadians(-5.0F) * Mth.sin(t);
        model.bone7.zRot  = (float)Math.toRadians(5.0F) * Mth.sin(t);
        model.bone9.zRot  = (float)Math.toRadians(-5.0F) * Mth.sin(t);
        model.bone11.zRot  = (float)Math.toRadians(-2.0F) + (float)Math.toRadians(-5.0F) * Mth.sin(t);
        model.bone13.zRot  = (float)Math.toRadians(2.0F) + (float)Math.toRadians(5.0F) * Mth.sin(t);

        model.right_leg.xRot  = (float)Math.toRadians(10.0F) * Mth.sin(t);
        model.right_leg.zRot  = (float)Math.toRadians(5.0F) + (float)Math.toRadians(5.0F) * Mth.sin(t);
        model.left_leg.xRot  = (float)Math.toRadians(-10.0F) * Mth.sin(t);
        model.left_leg.zRot  = (float)Math.toRadians(-5.0F) + (float)Math.toRadians(-5.0F) * Mth.sin(t);

        poseStack.pushPose();

        poseStack.scale(-1.0F, -1.0F, 1.0F);
        // ✅ 1人称視点
        if (context == ItemDisplayContext.FIRST_PERSON_RIGHT_HAND || context == ItemDisplayContext.FIRST_PERSON_LEFT_HAND) {
            poseStack.scale(0.3F, 0.3F, 0.3F);
            poseStack.translate(-1.5F, -2.0F, 0.0F);
            poseStack.mulPose(Axis.YP.rotationDegrees(180));
        }
        // ✅ 3人称視点
        else if (context == ItemDisplayContext.THIRD_PERSON_RIGHT_HAND || context == ItemDisplayContext.THIRD_PERSON_LEFT_HAND) {
            poseStack.scale(0.5F, 0.5F, 0.5F);
            poseStack.translate(-1.0F, -1.0F, 1.0F);
        }
        // ✅ GUI（インベントリ）
        else if (context == ItemDisplayContext.GUI) {
            poseStack.scale(0.4F, 0.4F, 0.4F);
            poseStack.translate(-1.25F, -1.5F, 0.0F);
            poseStack.mulPose(Axis.YP.rotationDegrees(210));
        }
        // ✅ 地面に落ちてる
        else if (context == ItemDisplayContext.GROUND) {
            poseStack.scale(0.5F, 0.5F, 0.5F);
            poseStack.translate(-1.0F, -2.0F, 0.0F);
        }
        // ✅ 額縁
        else if (context == ItemDisplayContext.FIXED) {
            poseStack.scale(1.5F, 1.5F, 1.5F);
            poseStack.translate(-0.325F, -0.325F, -1.5F - 0.25f * Mth.sin(t));
            poseStack.mulPose(Axis.XP.rotationDegrees(90));
        }

        VertexConsumer vc = buffer.getBuffer(RenderType.entityCutoutNoCull(new ResourceLocation("touhou_world", "textures/entity/cirno_halloween.png")));
        model.renderToBuffer(poseStack, vc, light, overlay, 1, 1, 1, 1);

        poseStack.popPose();
    }
}