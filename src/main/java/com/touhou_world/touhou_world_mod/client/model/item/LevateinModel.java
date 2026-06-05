package com.touhou_world.touhou_world_mod.client.model.item;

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

public class LevateinModel<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "levateinmodel"), "main");
	private final ModelPart Levatein;
	public final ModelPart flont;

	public LevateinModel(ModelPart root) {
		this.Levatein = root.getChild("Levatein");
		this.flont = this.Levatein.getChild("flont");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition Levatein = partdefinition.addOrReplaceChild("Levatein", CubeListBuilder.create().texOffs(0, 30).addBox(-0.5F, -0.5F, -52.0F, 1.0F, 1.0F, 28.0F, new CubeDeformation(0.0F))
		.texOffs(58, 51).addBox(-0.5332F, -0.5F, 22.6782F, 1.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(48, 66).addBox(4.5402F, -0.5F, 40.6172F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(36, 59).addBox(10.7233F, -0.5F, 41.6352F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(0, 0).addBox(4.8329F, -0.5F, -15.3481F, 1.0F, 1.0F, 29.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -13.0F, 0.0F, 0.0F, 0.0F, 1.5708F));

		PartDefinition cube_r1 = Levatein.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(58, 30).addBox(-0.5F, -0.5F, -3.0F, 1.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.8999F, 0.0F, 16.0F, 0.0F, -0.5236F, 0.0F));

		PartDefinition cube_r2 = Levatein.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(60, 6).addBox(-0.5F, -0.5F, -3.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.679F, 0.0F, -17.0564F, 0.0F, 0.3491F, 0.0F));

		PartDefinition cube_r3 = Levatein.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(22, 59).addBox(-0.5F, -0.5F, -3.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8114F, 0.0F, -22.0233F, 0.0F, 0.6981F, 0.0F));

		PartDefinition cube_r4 = Levatein.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(70, 68).addBox(-0.5F, -0.5F, -4.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.3871F, 0.0F, 48.1612F, 0.0F, -0.1745F, 0.0F));

		PartDefinition cube_r5 = Levatein.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(24, 68).addBox(-0.5F, -0.5F, -4.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.7413F, 0.0F, 43.4701F, 0.0F, -1.0472F, 0.0F));

		PartDefinition cube_r6 = Levatein.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(34, 71).addBox(-0.5F, -0.5F, -4.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.5224F, 0.0F, 44.7512F, 0.0F, 0.5236F, 0.0F));

		PartDefinition cube_r7 = Levatein.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(48, 69).addBox(-0.5F, -0.5F, -4.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.5224F, 0.0F, 45.2512F, 0.0F, -0.5236F, 0.0F));

		PartDefinition cube_r8 = Levatein.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(0, 69).addBox(-0.5F, -0.5F, -4.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.6563F, 0.0F, 45.2512F, 0.0F, 0.5236F, 0.0F));

		PartDefinition cube_r9 = Levatein.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(60, 0).addBox(-1.5F, -0.5F, -4.0F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.9931F, 0.0F, 42.1414F, 0.0F, 0.8727F, 0.0F));

		PartDefinition cube_r10 = Levatein.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(0, 63).addBox(-0.5F, -0.5F, -4.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.6359F, 0.0F, 41.3754F, 0.0F, 0.8727F, 0.0F));

		PartDefinition cube_r11 = Levatein.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(72, 6).addBox(-0.5F, -0.5F, -2.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.4742F, 0.0F, 40.7096F, 0.0F, 1.3963F, 0.0F));

		PartDefinition cube_r12 = Levatein.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(60, 68).addBox(-0.5F, -0.5F, -3.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.6478F, 0.0F, 39.7248F, 0.0F, 1.3963F, 0.0F));

		PartDefinition cube_r13 = Levatein.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(62, 62).addBox(-0.5F, -0.5F, -4.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.8215F, 0.0F, 38.74F, 0.0F, 1.3963F, 0.0F));

		PartDefinition cube_r14 = Levatein.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(12, 66).addBox(-0.5F, -0.5F, -4.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.7023F, 0.0F, 46.2049F, 0.0F, -0.3491F, 0.0F));

		PartDefinition cube_r15 = Levatein.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(38, 66).addBox(-0.5F, -0.5F, -4.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.1572F, 0.0F, 40.9385F, 0.0F, 0.6981F, 0.0F));

		PartDefinition cube_r16 = Levatein.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(58, 42).addBox(-0.5F, -0.5F, -4.0F, 1.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3048F, 0.0F, 34.266F, 0.0F, 0.3491F, 0.0F));

		PartDefinition flont = Levatein.addOrReplaceChild("flont", CubeListBuilder.create().texOffs(22, 73).addBox(1.4572F, -0.5F, -6.7444F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(28, 73).addBox(-3.4169F, -0.5F, -6.7444F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(72, 20).addBox(-0.9799F, -0.5F, 3.3603F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(72, 24).addBox(1.9094F, -0.5F, 4.4119F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(54, 73).addBox(1.9094F, -0.5F, 0.8407F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 59).addBox(-4.0906F, -0.5F, -1.1593F, 8.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(62, 60).addBox(-3.5906F, -0.5F, -2.1593F, 7.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(24, 66).addBox(-3.0906F, -0.5F, -3.1593F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(12, 63).addBox(-2.0906F, -0.5F, -4.1593F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(72, 12).addBox(-1.5906F, -0.5F, -5.1593F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(6, 74).addBox(-1.0906F, -0.5F, 1.8407F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(70, 72).addBox(-3.8692F, -0.5F, 4.4119F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(42, 71).addBox(4.4415F, -0.5F, 2.1263F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(74, 2).addBox(-3.8692F, -0.5F, 0.8407F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(16, 72).addBox(-1.3371F, -0.5F, 2.1263F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(72, 14).addBox(0.3773F, -0.5F, 2.1263F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(72, 17).addBox(-5.4013F, -0.5F, 2.1263F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-0.0201F, 0.0F, -40.3603F));

		PartDefinition cube_r17 = flont.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(50, 60).addBox(0.0F, -0.5F, -4.5F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.3698F, 0.0F, -2.9552F, 0.0F, -0.6981F, 0.0F));

		PartDefinition cube_r18 = flont.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(60, 18).addBox(0.0F, -0.5F, -4.5F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.644F, 0.0F, -2.3124F, 0.0F, 0.6981F, 0.0F));

		PartDefinition cube_r19 = flont.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(60, 24).addBox(0.0F, -0.5F, -4.5F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.2303F, 0.0F, 1.6565F, 0.0F, -0.3491F, 0.0F));

		PartDefinition cube_r20 = flont.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(60, 12).addBox(0.0F, -0.5F, -4.5F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.3308F, 0.0F, 1.9985F, 0.0F, 0.3491F, 0.0F));

		PartDefinition cube_r21 = flont.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(74, 4).addBox(-1.0F, -0.5F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4245F, 0.0F, 1.8666F, 0.0F, -0.6981F, 0.0F));

		PartDefinition cube_r22 = flont.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(74, 0).addBox(-1.0F, -0.5F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.3138F, 0.0F, 1.8666F, 0.0F, 0.6981F, 0.0F));

		PartDefinition cube_r23 = flont.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(72, 28).addBox(-1.0F, -0.5F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4245F, 0.0F, 4.3861F, 0.0F, 0.6981F, 0.0F));

		PartDefinition cube_r24 = flont.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(48, 73).addBox(-1.0F, -0.5F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4648F, 0.0F, 1.8666F, 0.0F, 0.6981F, 0.0F));

		PartDefinition cube_r25 = flont.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(72, 26).addBox(-1.0F, -0.5F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.3541F, 0.0F, 4.3861F, 0.0F, 0.6981F, 0.0F));

		PartDefinition cube_r26 = flont.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(0, 73).addBox(-1.0F, -0.5F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.3138F, 0.0F, 4.3861F, 0.0F, -0.6981F, 0.0F));

		PartDefinition cube_r27 = flont.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(60, 73).addBox(-1.0F, -0.5F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.3541F, 0.0F, 1.8666F, 0.0F, -0.6981F, 0.0F));

		PartDefinition cube_r28 = flont.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(72, 22).addBox(-1.0F, -0.5F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4648F, 0.0F, 4.3861F, 0.0F, -0.6981F, 0.0F));

		PartDefinition cube_r29 = flont.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(72, 10).addBox(-1.0F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.6276F, 0.0F, -5.0758F, 0.0F, 0.6981F, 0.0F));

		PartDefinition cube_r30 = flont.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(8, 72).addBox(-1.0F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.9018F, 0.0F, -5.7186F, 0.0F, -0.6981F, 0.0F));

		PartDefinition cube_r31 = flont.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(8, 69).addBox(-1.0F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6482F, 0.0F, -5.9325F, 0.0F, -0.3491F, 0.0F));

		PartDefinition cube_r32 = flont.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(34, 68).addBox(-1.0F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6282F, 0.0F, -6.2745F, 0.0F, 0.3491F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		Levatein.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}