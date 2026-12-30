package com.touhou_world.touhou_world_mod.client.renderer.friendly;

import com.mojang.blaze3d.vertex.PoseStack;
import com.touhou_world.touhou_world_mod.client.model.MeirinModel;
import com.touhou_world.touhou_world_mod.entity.friendly.MeirinFriendly;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class MeirinFriendlyRenderer extends MobRenderer<MeirinFriendly, MeirinModel<MeirinFriendly>> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation("touhou_world", "textures/entity/meirin.png");

    public MeirinFriendlyRenderer(EntityRendererProvider.Context context) {
        super(context, new MeirinModel<>(context.bakeLayer(MeirinModel.LAYER_LOCATION)), 0.5F);
    }

    @Override
    public ResourceLocation getTextureLocation(MeirinFriendly entity) {
        return TEXTURE;
    }

    @Override
    protected void scale(MeirinFriendly entity, PoseStack poseStack, float partialTickTime) {
        poseStack.scale(1.0F, 1.0F, 1.0F); // X, Y, Z方向に拡大、縮小
        super.scale(entity, poseStack, partialTickTime);
    }
}