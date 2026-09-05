
package com.touhou_world.touhou_world_mod.client.renderer.item;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.touhou_world.touhou_world_mod.client.model.RumiaModel;
import com.touhou_world.touhou_world_mod.client.model.item.LevateinModel;
import com.touhou_world.touhou_world_mod.client.model.item.SpearTheGungnirModel;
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

public class SpearTheGungnirRenderer extends BlockEntityWithoutLevelRenderer {

    private final SpearTheGungnirModel model;
    private long startUseTick = -1;

    public static final SpearTheGungnirRenderer INSTANCE = new SpearTheGungnirRenderer();

    public SpearTheGungnirRenderer() {
        super(Minecraft.getInstance().getBlockEntityRenderDispatcher(),
                Minecraft.getInstance().getEntityModels());
        this.model = new SpearTheGungnirModel(Minecraft.getInstance().getEntityModels().bakeLayer(SpearTheGungnirModel.LAYER_LOCATION));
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

        model.a1.xRot = (float) mc.level.getGameTime() /10;
        model.a2.xRot = (float) -mc.level.getGameTime() /20;
        model.b1.xRot = (float) mc.level.getGameTime() /20;
        model.b2.xRot = (float) -mc.level.getGameTime() /10;

        poseStack.scale(-1.0F, -1.0F, 1.0F);
        // ✅ 1人称視点
        if (context == ItemDisplayContext.FIRST_PERSON_RIGHT_HAND || context == ItemDisplayContext.FIRST_PERSON_LEFT_HAND) {
            poseStack.translate(-1.0F, 0.2F, 0.0F);
            poseStack.mulPose(Axis.YP.rotationDegrees(-90));
            if (anim < 20) {
                model.body.yScale = anim / 20;
                model.body.zScale = anim / 20;
            }else {
                model.body.yScale = 1;
                model.body.zScale = 1;
            }
            if (anim >= 15) {
                model.a.yScale = 1 - (anim-15)/5;
                model.a.zScale = 1 - (anim-15)/5;
                model.b.yScale = 1 - (anim-15)/5;
                model.b.zScale = 1 - (anim-15)/5;
            }else {
                model.a.yScale = 1;
                model.a.zScale = 1;
                model.b.yScale = 1;
                model.b.zScale = 1;
            }
        }
        // ✅ 3人称視点
        else if (context == ItemDisplayContext.THIRD_PERSON_RIGHT_HAND || context == ItemDisplayContext.THIRD_PERSON_LEFT_HAND) {
            poseStack.translate(-0.5F, 0.0F, 0.0F);
            poseStack.mulPose(Axis.XP.rotationDegrees(-90));
            poseStack.mulPose(Axis.YP.rotationDegrees(-90));
            model.a.yScale = 0;
            model.a.zScale = 0;
            model.b.yScale = 0;
            model.b.zScale = 0;
            model.body.yScale = 1;
            model.body.zScale = 1;
        }
        // ✅ GUI（インベントリ）
        else if (context == ItemDisplayContext.GUI) {
            poseStack.scale(0.2F, 0.2F, 0.2F);
            poseStack.translate(-2.0F, -2.0F, 0.0F);
            poseStack.mulPose(Axis.YP.rotationDegrees(40));
            poseStack.mulPose(Axis.XP.rotationDegrees(-40));
            model.a.yScale = 0;
            model.a.zScale = 0;
            model.b.yScale = 0;
            model.b.zScale = 0;
            model.body.yScale = 1;
            model.body.zScale = 1;
        }
        // ✅ 地面に落ちてる
        else if (context == ItemDisplayContext.GROUND) {
            poseStack.scale(0.2F, 0.2F, 0.2F);
        }
        // ✅ 額縁
        else if (context == ItemDisplayContext.FIXED) {
            poseStack.scale(1.0F, 1.0F, 1.0F);
            poseStack.mulPose(Axis.YP.rotationDegrees(0));
        }

        VertexConsumer vc = buffer.getBuffer(RenderType.entityCutoutNoCull(new ResourceLocation("touhou_world", "textures/entity/item/spear_the_gungnir.png")));
        model.renderToBuffer(poseStack, vc, light, overlay, 1, 1, 1, 1);

        poseStack.popPose();
    }
}
