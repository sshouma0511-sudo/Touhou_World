package com.touhou_world.touhou_world_mod.client.renderer.fairy;

import com.mojang.blaze3d.vertex.PoseStack;
import com.touhou_world.touhou_world_mod.client.model.FairyModel;
import com.touhou_world.touhou_world_mod.entity.fairy.FairyBlue;
import com.touhou_world.touhou_world_mod.entity.fairy.FairyGreen;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class FairyGreenRenderer extends MobRenderer<FairyGreen, FairyModel<FairyGreen>> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation("touhou_world", "textures/entity/fairy/fairy_green.png");

    public FairyGreenRenderer(EntityRendererProvider.Context context) {
        super(context, new FairyModel<>(context.bakeLayer(FairyModel.LAYER_LOCATION)), 0.5F);
    }

    @Override
    public ResourceLocation getTextureLocation(FairyGreen entity) {
        return TEXTURE;
    }

    @Override
    protected void scale(FairyGreen entity, PoseStack poseStack, float partialTickTime) {
        poseStack.scale(0.7F, 0.7F, 0.7F); // X, Y, Z方向に拡大、縮小
        super.scale(entity, poseStack, partialTickTime);
    }
}
