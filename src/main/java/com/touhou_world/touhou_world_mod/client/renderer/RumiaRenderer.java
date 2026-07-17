package com.touhou_world.touhou_world_mod.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.touhou_world.touhou_world_mod.client.model.RumiaModel;
import com.touhou_world.touhou_world_mod.entity.Rumia;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class RumiaRenderer extends MobRenderer<Rumia, EntityModel<Rumia>> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation("touhou_world", "textures/entity/rumia.png");

    public RumiaRenderer(EntityRendererProvider.Context context) {
        super(context, new RumiaModel<>(context.bakeLayer(RumiaModel.LAYER_LOCATION)), 0.5F);
    }

    @Override
    public ResourceLocation getTextureLocation(Rumia entity) {
        return TEXTURE;
    }

    @Override
    protected void scale(Rumia entity, PoseStack poseStack, float partialTickTime) {
        poseStack.scale(0.7F, 0.7F, 0.7F); // X, Y, Z方向に拡大、縮小
        super.scale(entity, poseStack, partialTickTime);
    }
}
