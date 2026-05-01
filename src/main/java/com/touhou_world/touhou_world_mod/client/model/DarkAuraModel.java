package com.touhou_world.touhou_world_mod.client.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;

public class DarkAuraModel<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("texture", "dark_aura"), "main");
	private final ModelPart DarkAura;

	public DarkAuraModel(ModelPart root) {
		this.DarkAura = root.getChild("DarkAura");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition DarkAura = partdefinition.addOrReplaceChild("DarkAura", CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, -2.0F, -1.0F, 4.0F, 4.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(0, 12).addBox(-2.0F, -6.0F, -0.5F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(12, 0).addBox(0.0F, 2.0F, -0.5F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 6).addBox(-6.0F, 0.0F, -0.5F, 4.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 9).addBox(2.0F, -2.0F, -0.5F, 4.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition cube_r1 = DarkAura.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(10, 9).addBox(-4.0F, 7.0F, -0.5F, 4.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.5637F, -4.7912F, 0.0F, 0.0F, 0.0F, 0.6981F));

		PartDefinition cube_r2 = DarkAura.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(10, 6).addBox(-4.0F, 7.0F, -0.5F, 4.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2149F, -4.8944F, 0.0F, 0.0F, 0.0F, 0.6981F));

		PartDefinition cube_r3 = DarkAura.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(6, 12).addBox(-2.0F, 5.0F, -0.5F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2139F, 2.1698F, 0.0F, 0.0F, 0.0F, 0.6981F));

		PartDefinition cube_r4 = DarkAura.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(12, 12).addBox(-2.0F, 5.0F, -0.5F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.3172F, -11.6088F, 0.0F, 0.0F, 0.0F, 0.6981F));

		return LayerDefinition.create(meshdefinition, 32, 32);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		DarkAura.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}