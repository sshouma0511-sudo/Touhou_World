package com.touhou_world.touhou_world_mod.client.renderer.item;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.touhou_world.touhou_world_mod.client.model.item.LevateinModel;
import com.touhou_world.touhou_world_mod.client.model.item.MaroonModel;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

public class MaroonRenderer extends BlockEntityWithoutLevelRenderer {

    private final MaroonModel model;
    private long startUseTick = -1;

    public static final MaroonRenderer INSTANCE = new MaroonRenderer();

    public MaroonRenderer() {
        super(Minecraft.getInstance().getBlockEntityRenderDispatcher(),
                Minecraft.getInstance().getEntityModels());
        this.model = new MaroonModel(Minecraft.getInstance().getEntityModels().bakeLayer(MaroonModel.LAYER_LOCATION));
    }


    @Override
    public void renderByItem(ItemStack stack, ItemDisplayContext context,
                             PoseStack poseStack, MultiBufferSource buffer,
                             int light, int overlay) {
        Minecraft mc = Minecraft.getInstance();

        // ★ プレイヤーがこのアイテムを持っているか判定
        boolean isHolding = mc.player != null && mc.player.getMainHandItem() == stack;
        //System.out.println(mc.player.getMainHandItem() + " " + stack + " " + startUseTick + " " + mc.level.getGameTime() + " " + isHolding);

        if (isHolding && startUseTick == -1) {
            startUseTick = mc.level.getGameTime();
        }
        // ★ 手から離したらリセット
        if (!isHolding) {
            startUseTick = -1;
        }

        // ★ アニメーション経過時間（0〜20tick）
        float anim = 0;
        if (startUseTick != -1) {
            anim = mc.level.getGameTime() - startUseTick;
            if (anim > 20) anim = 20; // 1秒で止める
        }

        poseStack.pushPose();

        float t = (Minecraft.getInstance().level.getGameTime() % 360) / 10.0F;

        model.Maroon.xRot = (float)Math.toRadians(3.0F) + (float)Math.toRadians(3.0F) * Mth.sin(t);
        model.Maroon.yRot = (float)Math.toRadians(3.0F) + (float)Math.toRadians(3.0F) * Mth.cos(t);
        model.Maroon.zRot = (float)Math.toRadians(3.0F) + (float)Math.toRadians(3.0F) * Mth.sin(t);

        poseStack.scale(-1.0F, -1.0F, 1.0F);
        // ✅ 1人称視点
        if (context == ItemDisplayContext.FIRST_PERSON_RIGHT_HAND || context == ItemDisplayContext.FIRST_PERSON_LEFT_HAND) {
            poseStack.translate(-1.5F, 0.0F, -0.3F);
            poseStack.mulPose(Axis.YP.rotationDegrees(-20));
            if (anim < 20) {
                model.Maroon.xScale = (float) 1 /20*anim;
                model.Maroon.yScale = (float) 1 /20*anim;
                model.Maroon.zScale = (float) 1 /20*anim;
            }else {
                model.Maroon.xScale = 1.0F;
                model.Maroon.yScale = 1.0F;
                model.Maroon.zScale = 1.0F;
            }
        }
        // ✅ 3人称視点
        else if (context == ItemDisplayContext.THIRD_PERSON_RIGHT_HAND || context == ItemDisplayContext.THIRD_PERSON_LEFT_HAND) {
            poseStack.translate(-0.5F, -0.2F, 0.0F);
            poseStack.mulPose(Axis.XP.rotationDegrees(-90));
            model.Maroon.xScale = 1.0F;
            model.Maroon.yScale = 1.0F;
            model.Maroon.zScale = 1.0F;
        }
        // ✅ GUI（インベントリ）
        else if (context == ItemDisplayContext.GUI) {
            poseStack.scale(1.0F, 1.0F, 1.0F);
            poseStack.translate(-0.5F, -0.5F, 0.0F);
            poseStack.mulPose(Axis.YP.rotationDegrees(40));
            poseStack.mulPose(Axis.XP.rotationDegrees(-40));
            model.Maroon.xScale = 1.0F;
            model.Maroon.yScale = 1.0F;
            model.Maroon.zScale = 1.0F;
        }
        // ✅ 地面に落ちてる
        else if (context == ItemDisplayContext.GROUND) {
            poseStack.scale(0.2F, 0.2F, 0.2F);
            model.Maroon.xScale = 1.0F;
            model.Maroon.yScale = 1.0F;
            model.Maroon.zScale = 1.0F;
        }
        // ✅ 額縁
        else if (context == ItemDisplayContext.FIXED) {
            poseStack.scale(1.0F, 1.0F, 1.0F);
            poseStack.mulPose(Axis.YP.rotationDegrees(0));
            model.Maroon.xScale = 1.0F;
            model.Maroon.yScale = 1.0F;
            model.Maroon.zScale = 1.0F;
        }

        VertexConsumer vc = buffer.getBuffer(RenderType.entityCutoutNoCull(new ResourceLocation("touhou_world", "textures/entity/item/maroon.png")));
        model.renderToBuffer(poseStack, vc, light, overlay, 1, 1, 1, 1);

        poseStack.popPose();
    }
}