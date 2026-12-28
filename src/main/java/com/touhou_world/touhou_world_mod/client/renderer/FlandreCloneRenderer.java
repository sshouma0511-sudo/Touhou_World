package com.touhou_world.touhou_world_mod.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.touhou_world.touhou_world_mod.client.model.FlandreModel;
import com.touhou_world.touhou_world_mod.entity.boss.Flandre;
import com.touhou_world.touhou_world_mod.entity.boss.FlandreClone;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class FlandreCloneRenderer extends MobRenderer<FlandreClone, FlandreModel<FlandreClone>> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation("touhou_world", "textures/entity/flandre.png");

    public FlandreCloneRenderer(EntityRendererProvider.Context context) {
        super(context, new FlandreModel<>(context.bakeLayer(FlandreModel.LAYER_LOCATION)), 0.5F);
    }

    @Override
    public ResourceLocation getTextureLocation(FlandreClone entity) {
        return TEXTURE;
    }

    @Override
    public void render(FlandreClone entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        if (entity.getSCloneID() == 4) {
            return; // 描画しない
        }

        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }

    @Override
    protected void scale(FlandreClone entity, PoseStack poseStack, float partialTickTime) {
        poseStack.scale(0.75F, 0.75F, 0.75F); // X, Y, Z方向に拡大、縮小
        super.scale(entity, poseStack, partialTickTime);
    }
}
