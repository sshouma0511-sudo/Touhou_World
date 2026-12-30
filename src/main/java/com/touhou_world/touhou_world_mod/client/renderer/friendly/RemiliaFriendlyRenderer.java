package com.touhou_world.touhou_world_mod.client.renderer.friendly;

import com.mojang.blaze3d.vertex.PoseStack;
import com.touhou_world.touhou_world_mod.client.model.RemiliaModel;
import com.touhou_world.touhou_world_mod.entity.friendly.RemiliaFriendly;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class RemiliaFriendlyRenderer extends MobRenderer<RemiliaFriendly, RemiliaModel<RemiliaFriendly>> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation("touhou_world", "textures/entity/remilia.png");

    public RemiliaFriendlyRenderer(EntityRendererProvider.Context context) {
        super(context, new RemiliaModel<>(context.bakeLayer(RemiliaModel.LAYER_LOCATION)), 0.5F);
    }

    @Override
    public ResourceLocation getTextureLocation(RemiliaFriendly entity) {
        return TEXTURE;
    }

    @Override
    protected void scale(RemiliaFriendly entity, PoseStack poseStack, float partialTickTime) {
        poseStack.scale(0.8F, 0.8F, 0.8F); // X, Y, Z方向に拡大、縮小
        super.scale(entity, poseStack, partialTickTime);
    }
}
