package com.touhou_world.touhou_world_mod.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.touhou_world.touhou_world_mod.client.model.MeirinModel;
import com.touhou_world.touhou_world_mod.client.model.PatchouliModel;
import com.touhou_world.touhou_world_mod.client.model.RumiaModel;
import com.touhou_world.touhou_world_mod.entity.Meirin;
import com.touhou_world.touhou_world_mod.entity.Patchouli;
import com.touhou_world.touhou_world_mod.entity.Rumia;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class PatchouliRenderer extends MobRenderer<Patchouli, PatchouliModel<Patchouli>> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation("touhou_world", "textures/entity/patchouli.png");

    public PatchouliRenderer(EntityRendererProvider.Context context) {
        super(context, new PatchouliModel<>(context.bakeLayer(PatchouliModel.LAYER_LOCATION)), 0.5F);
    }

    @Override
    public ResourceLocation getTextureLocation(Patchouli entity) {
        return TEXTURE;
    }

    @Override
    protected void scale(Patchouli entity, PoseStack poseStack, float partialTickTime) {
        poseStack.scale(1.0F, 1.0F, 1.0F); // X, Y, Z方向に拡大、縮小
        super.scale(entity, poseStack, partialTickTime);
    }
}
