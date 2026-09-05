package com.touhou_world.touhou_world_mod.client.renderer.item;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.touhou_world.touhou_world_mod.client.model.item.KnifeModel;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

public class KnifeRenderer extends BlockEntityWithoutLevelRenderer {

    private final KnifeModel model;

    public static final KnifeRenderer INSTANCE = new KnifeRenderer();

    public KnifeRenderer() {
        super(Minecraft.getInstance().getBlockEntityRenderDispatcher(),
                Minecraft.getInstance().getEntityModels());
        this.model = new KnifeModel(
                Minecraft.getInstance().getEntityModels().bakeLayer(KnifeModel.LAYER_LOCATION)
        );
    }

    @Override
    public void renderByItem(ItemStack stack, ItemDisplayContext context,
                             PoseStack poseStack, MultiBufferSource buffer,
                             int light, int overlay) {

        poseStack.pushPose();

        // モデルのスケール調整（必要なら変更）
        model.group.xScale = 1.0F;
        model.group.yScale = 1.0F;
        model.group.zScale = 1.0F;


        poseStack.scale(-1.0F, -1.0F, 1.0F);

        // ★ 1人称視点
        if (context == ItemDisplayContext.FIRST_PERSON_RIGHT_HAND ||
                context == ItemDisplayContext.FIRST_PERSON_LEFT_HAND) {

            poseStack.translate(-1.0F, 0.2F, 0.0F);
            poseStack.mulPose(Axis.YP.rotationDegrees(-20));
            poseStack.mulPose(Axis.XP.rotationDegrees(-20));
        }

        // ★ 3人称視点
        else if (context == ItemDisplayContext.THIRD_PERSON_RIGHT_HAND ||
                context == ItemDisplayContext.THIRD_PERSON_LEFT_HAND) {

            poseStack.translate(-0.5F, 0.0F, 0.0F);
            poseStack.mulPose(Axis.XP.rotationDegrees(-90));
        }

        // ★ GUI（インベントリ）
        else if (context == ItemDisplayContext.GUI) {
            poseStack.scale(0.25F, 0.25F, 0.25F);
            poseStack.translate(-2.0F, -2.0F, 0.0F);
            poseStack.mulPose(Axis.YP.rotationDegrees(40));
            poseStack.mulPose(Axis.XP.rotationDegrees(-40));
        }

        // ★ 地面
        else if (context == ItemDisplayContext.GROUND) {
            poseStack.scale(0.25F, 0.25F, 0.25F);
        }

        // ★ 額縁
        else if (context == ItemDisplayContext.FIXED) {
            poseStack.scale(0.25F, 0.25F, 0.25F);
        }

        // テクスチャ
        VertexConsumer vc = buffer.getBuffer(
                RenderType.entityCutoutNoCull(
                        new ResourceLocation("touhou_world", "textures/entity/item/item_knife.png")
                )
        );

        model.renderToBuffer(poseStack, vc, light, overlay, 1, 1, 1, 1);

        poseStack.popPose();
    }
}
