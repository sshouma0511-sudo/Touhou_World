package com.touhou_world.touhou_world_mod.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.touhou_world.touhou_world_mod.client.model.RumiaModel;
import com.touhou_world.touhou_world_mod.entity.Rumia;
import com.touhou_world.touhou_world_mod.entity.RumiaFriendly;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class RumiaFriendlyRenderer extends MobRenderer<RumiaFriendly, RumiaModel<RumiaFriendly>> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation("touhou_world", "textures/entity/rumia.png");

    public RumiaFriendlyRenderer(EntityRendererProvider.Context context) {
        super(context, new RumiaModel<>(context.bakeLayer(RumiaModel.LAYER_LOCATION)), 0.5F);
    }

    @Override
    public ResourceLocation getTextureLocation(RumiaFriendly entity) {
        return TEXTURE;
    }

    @Override
    protected void scale(RumiaFriendly entity, PoseStack poseStack, float partialTickTime) {
        poseStack.scale(0.7F, 0.7F, 0.7F); // X, Y, Z方向に拡大、縮小
        super.scale(entity, poseStack, partialTickTime);
    }
}
