package com.touhou_world.touhou_world_mod.client.renderer.boss;

import com.mojang.blaze3d.vertex.PoseStack;
import com.touhou_world.touhou_world_mod.SeasonManager;
import com.touhou_world.touhou_world_mod.client.model.Rumia.RumiaModel;
import com.touhou_world.touhou_world_mod.client.model.Rumia.RumiaModelHalloween;
import com.touhou_world.touhou_world_mod.client.model.Rumia.RumiaModelSummer;
import com.touhou_world.touhou_world_mod.client.model.Rumia.RumiaModelWinter;
import com.touhou_world.touhou_world_mod.entity.boss.Rumia;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class RumiaRenderer extends MobRenderer<Rumia, EntityModel<Rumia>> {

    private final EntityModel<Rumia> defaultModel;
    private final EntityModel<Rumia> summerModel;
    private final EntityModel<Rumia> halloweenModel;
    private final EntityModel<Rumia> winterModel;

    public RumiaRenderer(EntityRendererProvider.Context context) {
        super(context, new RumiaModel<>(context.bakeLayer(RumiaModel.LAYER_LOCATION)), 0.5F);

        this.defaultModel = new RumiaModel<>(context.bakeLayer(RumiaModel.LAYER_LOCATION));
        this.summerModel = new RumiaModelSummer<>(context.bakeLayer(RumiaModelSummer.LAYER_LOCATION));
        this.halloweenModel = new RumiaModelHalloween<>(context.bakeLayer(RumiaModelHalloween.LAYER_LOCATION));
        this.winterModel = new RumiaModelWinter<>(context.bakeLayer(RumiaModelWinter.LAYER_LOCATION));
    }

    @Override
    public void render(Rumia entity, float yaw, float partialTicks,
                       PoseStack poseStack, MultiBufferSource buffer, int light) {

        // ★ 季節でモデル切り替え
        if (SeasonManager.isSummer()) {
            this.model = summerModel;
        } else if (SeasonManager.isHalloween()) {
            this.model = halloweenModel;
        } if (SeasonManager.isWinter()) {
            this.model = winterModel;
        } else {
            this.model = defaultModel;
        }

        super.render(entity, yaw, partialTicks, poseStack, buffer, light);
    }

    @Override
    public ResourceLocation getTextureLocation(Rumia entity) {

        if (SeasonManager.isSummer()) {
            return new ResourceLocation("touhou_world", "textures/entity/rumia_summer.png");
        }
        if (SeasonManager.isHalloween()) {
            return new ResourceLocation("touhou_world", "textures/entity/rumia_halloween.png");
        }
        if (SeasonManager.isWinter()) {
            return new ResourceLocation("touhou_world", "textures/entity/rumia_winter.png");
        }

        return new ResourceLocation("touhou_world", "textures/entity/rumia.png");
    }

    @Override
    protected void scale(Rumia entity, PoseStack poseStack, float partialTickTime) {
        poseStack.scale(0.7F, 0.7F, 0.7F); // X, Y, Z方向に拡大、縮小
        super.scale(entity, poseStack, partialTickTime);
    }
}
