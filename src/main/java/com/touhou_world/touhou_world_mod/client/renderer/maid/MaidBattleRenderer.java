package com.touhou_world.touhou_world_mod.client.renderer.maid;

import com.touhou_world.touhou_world_mod.client.model.MaidBattleModel;
import com.touhou_world.touhou_world_mod.entity.maid.MaidBattle;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class MaidBattleRenderer extends MobRenderer<MaidBattle, MaidBattleModel<MaidBattle>> {

    private static final ResourceLocation TEXTURE =
            new ResourceLocation("touhou_world", "textures/entity/maid/maid_battle.png");

    public MaidBattleRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new MaidBattleModel<>(ctx.bakeLayer(MaidBattleModel.LAYER_LOCATION)), 0.5f);
    }

    @Override
    public ResourceLocation getTextureLocation(MaidBattle entity) {
        return TEXTURE;
    }
}
