package com.touhou_world.touhou_world_mod.client.renderer.friendly;

import com.mojang.blaze3d.vertex.PoseStack;
import com.touhou_world.touhou_world_mod.client.model.Cirno.CirnoModel;
import com.touhou_world.touhou_world_mod.entity.friendly.CirnoFriendly;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class CirnoFriendlyRenderer extends MobRenderer<CirnoFriendly, CirnoModel<CirnoFriendly>> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation("touhou_world", "textures/entity/cirno.png");

    public CirnoFriendlyRenderer(EntityRendererProvider.Context context) {
        super(context, new CirnoModel<>(context.bakeLayer(CirnoModel.LAYER_LOCATION)), 0.5F);
    }

    @Override
    public ResourceLocation getTextureLocation(CirnoFriendly entity) {
        return TEXTURE;
    }

    @Override
    protected void scale(CirnoFriendly entity, PoseStack poseStack, float partialTickTime) {
        poseStack.scale(0.7F, 0.7F, 0.7F); // X, Y, Z方向に拡大、縮小
        super.scale(entity, poseStack, partialTickTime);
    }
}