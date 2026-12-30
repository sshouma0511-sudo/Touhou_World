package com.touhou_world.touhou_world_mod.client.renderer.friendly;

import com.mojang.blaze3d.vertex.PoseStack;
import com.touhou_world.touhou_world_mod.client.model.PatchouliModel;
import com.touhou_world.touhou_world_mod.entity.friendly.PatchouliFriendly;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class PatchouliFriendlyRenderer extends MobRenderer<PatchouliFriendly, PatchouliModel<PatchouliFriendly>> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation("touhou_world", "textures/entity/patchouli.png");

    public PatchouliFriendlyRenderer(EntityRendererProvider.Context context) {
        super(context, new PatchouliModel<>(context.bakeLayer(PatchouliModel.LAYER_LOCATION)), 0.5F);
    }

    @Override
    public ResourceLocation getTextureLocation(PatchouliFriendly entity) {
        return TEXTURE;
    }

    @Override
    protected void scale(PatchouliFriendly entity, PoseStack poseStack, float partialTickTime) {
        poseStack.scale(1.0F, 1.0F, 1.0F); // X, Y, Z方向に拡大、縮小
        super.scale(entity, poseStack, partialTickTime);
    }
}
