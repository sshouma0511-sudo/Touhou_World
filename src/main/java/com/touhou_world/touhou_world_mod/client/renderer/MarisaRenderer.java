package com.touhou_world.touhou_world_mod.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.touhou_world.touhou_world_mod.SeasonManager;
import com.touhou_world.touhou_world_mod.client.model.CirnoModel;
import com.touhou_world.touhou_world_mod.client.model.CirnoModelSummer;
import com.touhou_world.touhou_world_mod.client.model.MarisaModel;
import com.touhou_world.touhou_world_mod.entity.boss.Cirno;
import com.touhou_world.touhou_world_mod.entity.boss.Marisa;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class MarisaRenderer extends MobRenderer<Marisa, EntityModel<Marisa>> {

    private final EntityModel<Marisa> defaultModel;

    public MarisaRenderer(EntityRendererProvider.Context context) {
        super(context, new MarisaModel<>(context.bakeLayer(MarisaModel.LAYER_LOCATION)), 0.5F);

        this.defaultModel = new MarisaModel<>(context.bakeLayer(MarisaModel.LAYER_LOCATION));
    }

    @Override
    public void render(Marisa entity, float yaw, float partialTicks,
                       PoseStack poseStack, MultiBufferSource buffer, int light) {

        super.render(entity, yaw, partialTicks, poseStack, buffer, light);
    }

    @Override
    public ResourceLocation getTextureLocation(Marisa entity) {
        return new ResourceLocation("touhou_world", "textures/entity/marisa.png");
    }

    @Override
    protected void scale(Marisa entity, PoseStack poseStack, float partialTickTime) {
        super.scale(entity, poseStack, partialTickTime);
    }
}
