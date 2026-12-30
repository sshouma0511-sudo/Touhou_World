package com.touhou_world.touhou_world_mod.client.renderer.item;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.touhou_world.touhou_world_mod.client.model.Rumia.RumiaModel;
import com.touhou_world.touhou_world_mod.client.model.Rumia.RumiaModelHalloween;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

public class RumiaTrophyHalloweenRenderer extends BlockEntityWithoutLevelRenderer {

    private final RumiaModelHalloween model;

    public RumiaTrophyHalloweenRenderer() {
        super(Minecraft.getInstance().getBlockEntityRenderDispatcher(),
                Minecraft.getInstance().getEntityModels());
        this.model = new RumiaModelHalloween(Minecraft.getInstance().getEntityModels().bakeLayer(RumiaModelHalloween.LAYER_LOCATION));
    }

    @Override
    public void renderByItem(ItemStack stack, ItemDisplayContext context,
                             PoseStack poseStack, MultiBufferSource buffer,
                             int light, int overlay) {

        float t = (Minecraft.getInstance().level.getGameTime() % 360) / 10.0F;

        model.right_arm.zRot = (float)Math.toRadians(3.0F) + (float)Math.toRadians(3.0F) * Mth.sin(t);
        model.left_arm.zRot  = (float)Math.toRadians(-3.0F) + (float)Math.toRadians(-3.0F) * Mth.sin(t);
        model.right_leg.zRot = (float)Math.toRadians(7.0F) + (float)Math.toRadians(7.0F) * Mth.sin(t);
        model.left_leg.zRot  = (float)Math.toRadians(-7.0F) + (float)Math.toRadians(-7.0F) * Mth.sin(t);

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

        VertexConsumer vc = buffer.getBuffer(RenderType.entityCutoutNoCull(new ResourceLocation("touhou_world", "textures/entity/rumia_halloween.png")));
        model.renderToBuffer(poseStack, vc, light, overlay, 1, 1, 1, 1);

        poseStack.popPose();
    }
}