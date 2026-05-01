package com.touhou_world.touhou_world_mod.client.renderer.fairy;

import com.mojang.blaze3d.vertex.PoseStack;
import com.touhou_world.touhou_world_mod.client.model.FairyModel;
import com.touhou_world.touhou_world_mod.entity.fairy.FairyBlue;
import com.touhou_world.touhou_world_mod.entity.fairy.FairyYellow;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class FairyYellowRenderer extends MobRenderer<FairyYellow, FairyModel<FairyYellow>> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation("touhou_world", "textures/entity/fairy/fairy_yellow.png");

    public FairyYellowRenderer(EntityRendererProvider.Context context) {
        super(context, new FairyModel<>(context.bakeLayer(FairyModel.LAYER_LOCATION)), 0.5F);
    }

    @Override
    public ResourceLocation getTextureLocation(FairyYellow entity) {
        return TEXTURE;
    }

    @Override
    protected void scale(FairyYellow entity, PoseStack poseStack, float partialTickTime) {
        poseStack.scale(0.7F, 0.7F, 0.7F); // X, Y, Z方向に拡大、縮小
        super.scale(entity, poseStack, partialTickTime);
    }
}
