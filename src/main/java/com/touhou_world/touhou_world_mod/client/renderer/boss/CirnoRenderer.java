package com.touhou_world.touhou_world_mod.client.renderer.boss;

import com.mojang.blaze3d.vertex.PoseStack;
import com.touhou_world.touhou_world_mod.SeasonManager;
import com.touhou_world.touhou_world_mod.client.model.Cirno.CirnoModel;
import com.touhou_world.touhou_world_mod.client.model.Cirno.CirnoModelHalloween;
import com.touhou_world.touhou_world_mod.client.model.Cirno.CirnoModelSummer;
import com.touhou_world.touhou_world_mod.client.model.Cirno.CirnoModelWinter;
import com.touhou_world.touhou_world_mod.entity.boss.Cirno;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class CirnoRenderer extends MobRenderer<Cirno, EntityModel<Cirno>> {

    private final EntityModel<Cirno> defaultModel;
    private final EntityModel<Cirno> summerModel;
    private final EntityModel<Cirno> halloweenModel;
    private final EntityModel<Cirno> winterModel;

    public CirnoRenderer(EntityRendererProvider.Context context) {
        super(context, new CirnoModel<>(context.bakeLayer(CirnoModel.LAYER_LOCATION)), 0.5F);

        this.defaultModel = new CirnoModel<>(context.bakeLayer(CirnoModel.LAYER_LOCATION));
        this.summerModel = new CirnoModelSummer<>(context.bakeLayer(CirnoModelSummer.LAYER_LOCATION));
        this.halloweenModel = new CirnoModelHalloween<>(context.bakeLayer(CirnoModelHalloween.LAYER_LOCATION));
        this.winterModel = new CirnoModelWinter<>(context.bakeLayer(CirnoModelWinter.LAYER_LOCATION));
    }

    @Override
    public void render(Cirno entity, float yaw, float partialTicks,
                       PoseStack poseStack, MultiBufferSource buffer, int light) {

        // ★ 季節でモデル切り替え
        if (SeasonManager.isSummer()) {
            this.model = summerModel;
        } else if (SeasonManager.isHalloween()) {
            this.model = halloweenModel;
        } else if (SeasonManager.isWinter()) {
            this.model = winterModel;
        } else {
            this.model = defaultModel;
        }

        super.render(entity, yaw, partialTicks, poseStack, buffer, light);
    }

    @Override
    public ResourceLocation getTextureLocation(Cirno entity) {

        if (SeasonManager.isSummer()) {
            return new ResourceLocation("touhou_world", "textures/entity/cirno_summer.png");
        }
        if (SeasonManager.isHalloween()) {
            return new ResourceLocation("touhou_world", "textures/entity/cirno_halloween.png");
        }
        if (SeasonManager.isWinter()) {
            return new ResourceLocation("touhou_world", "textures/entity/cirno_winter.png");
        }

        return new ResourceLocation("touhou_world", "textures/entity/cirno.png");
    }

    @Override
    protected void scale(Cirno entity, PoseStack poseStack, float partialTickTime) {
        poseStack.scale(0.7F, 0.7F, 0.7F); // X, Y, Z方向に拡大、縮小
        super.scale(entity, poseStack, partialTickTime);
    }
}
