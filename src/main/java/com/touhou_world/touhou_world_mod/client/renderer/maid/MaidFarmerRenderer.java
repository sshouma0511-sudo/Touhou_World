package com.touhou_world.touhou_world_mod.client.renderer.maid;

import com.mojang.blaze3d.vertex.PoseStack;
import com.touhou_world.touhou_world_mod.client.model.FairyModel;
import com.touhou_world.touhou_world_mod.client.model.MaidFarmerModel;
import com.touhou_world.touhou_world_mod.entity.fairy.FairyBlue;
import com.touhou_world.touhou_world_mod.entity.maid.MaidFarmer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class MaidFarmerRenderer extends MobRenderer<MaidFarmer, MaidFarmerModel<MaidFarmer>> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation("touhou_world", "textures/entity/maid/maid_farmer.png");

    public MaidFarmerRenderer(EntityRendererProvider.Context context) {
        super(context, new MaidFarmerModel<>(context.bakeLayer(MaidFarmerModel.LAYER_LOCATION)), 0.5F);
    }

    @Override
    public ResourceLocation getTextureLocation(MaidFarmer entity) {
        return TEXTURE;
    }

    @Override
    protected void scale(MaidFarmer entity, PoseStack poseStack, float partialTickTime) {
        poseStack.scale(0.7F, 0.7F, 0.7F); // X, Y, Z方向に拡大、縮小
        super.scale(entity, poseStack, partialTickTime);
    }
}