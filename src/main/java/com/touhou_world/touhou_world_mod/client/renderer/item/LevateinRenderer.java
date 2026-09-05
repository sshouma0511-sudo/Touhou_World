package com.touhou_world.touhou_world_mod.client.renderer.item;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.touhou_world.touhou_world_mod.client.model.RumiaModel;
import com.touhou_world.touhou_world_mod.client.model.item.LevateinModel;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Debug;

import java.io.Console;

public class LevateinRenderer extends BlockEntityWithoutLevelRenderer {

    private final LevateinModel model;
    private long startUseTick = -1;

    public static final LevateinRenderer INSTANCE = new LevateinRenderer();

    public LevateinRenderer() {
        super(Minecraft.getInstance().getBlockEntityRenderDispatcher(),
                Minecraft.getInstance().getEntityModels());
        this.model = new LevateinModel(Minecraft.getInstance().getEntityModels().bakeLayer(LevateinModel.LAYER_LOCATION));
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

        model.flont.yScale = 0.5F;
        model.Levatein.xScale = 0.75F;
        model.Levatein.yScale = 0.75F;
        model.Levatein.zScale = 0.75F;

        poseStack.scale(-1.0F, -1.0F, 1.0F);
        // ✅ 1人称視点
        if (context == ItemDisplayContext.FIRST_PERSON_RIGHT_HAND || context == ItemDisplayContext.FIRST_PERSON_LEFT_HAND) {
            poseStack.translate(-1.5F, 0.2F, 0.0F);
            poseStack.mulPose(Axis.YP.rotationDegrees(-20));
            if (anim < 20) {
                poseStack.mulPose(Axis.XP.rotationDegrees(anim*-30));
            }else {
                poseStack.mulPose(Axis.XP.rotationDegrees(-30));
            }
        }
        // ✅ 3人称視点
        else if (context == ItemDisplayContext.THIRD_PERSON_RIGHT_HAND || context == ItemDisplayContext.THIRD_PERSON_LEFT_HAND) {
            poseStack.translate(-0.5F, 0.0F, 0.0F);
            poseStack.mulPose(Axis.XP.rotationDegrees(-90));
        }
        // ✅ GUI（インベントリ）
        else if (context == ItemDisplayContext.GUI) {
            poseStack.scale(0.2F, 0.2F, 0.2F);
            poseStack.translate(-2.0F, -2.0F, 0.0F);
            poseStack.mulPose(Axis.YP.rotationDegrees(40));
            poseStack.mulPose(Axis.XP.rotationDegrees(-40));
        }
        // ✅ 地面に落ちてる
        else if (context == ItemDisplayContext.GROUND) {
            poseStack.scale(0.2F, 0.2F, 0.2F);
        }
        // ✅ 額縁
        else if (context == ItemDisplayContext.FIXED) {
            poseStack.scale(1.0F, 1.0F, 1.0F);
            poseStack.mulPose(Axis.YP.rotationDegrees(90));
        }

        VertexConsumer vc = buffer.getBuffer(RenderType.entityCutoutNoCull(new ResourceLocation("touhou_world", "textures/entity/item/levatein.png")));
        model.renderToBuffer(poseStack, vc, light, overlay, 1, 1, 1, 1);

        poseStack.popPose();
    }
}
