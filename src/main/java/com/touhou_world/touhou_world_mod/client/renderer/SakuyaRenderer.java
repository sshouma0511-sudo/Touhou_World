package com.touhou_world.touhou_world_mod.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.touhou_world.touhou_world_mod.client.model.CirnoModel;
import com.touhou_world.touhou_world_mod.client.model.RumiaModel;
import com.touhou_world.touhou_world_mod.client.model.SakuyaModel;
import com.touhou_world.touhou_world_mod.entity.Cirno;
import com.touhou_world.touhou_world_mod.entity.Rumia;
import com.touhou_world.touhou_world_mod.entity.Sakuya;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class SakuyaRenderer extends MobRenderer<Sakuya, SakuyaModel<Sakuya>> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation("touhou_world", "textures/entity/sakuya.png");

    public SakuyaRenderer(EntityRendererProvider.Context context) {
        super(context, new SakuyaModel<>(context.bakeLayer(SakuyaModel.LAYER_LOCATION)), 0.5F);
    }

    @Override
    public ResourceLocation getTextureLocation(Sakuya entity) {
        return TEXTURE;
    }

    @Override
    protected void scale(Sakuya entity, PoseStack poseStack, float partialTickTime) {
        poseStack.scale(1F, 1F, 1F); // X, Y, Z方向に拡大、縮小
        super.scale(entity, poseStack, partialTickTime);
    }
}
