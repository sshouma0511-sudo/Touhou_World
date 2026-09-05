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

public class SpearTheGungnirModel<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "spearthegungnirmodel"), "main");
	public final ModelPart SpearTheGungnir;
	public final ModelPart body;
	public final ModelPart effect;
	public final ModelPart a;
	public final ModelPart a1;
	public final ModelPart a2;
	public final ModelPart b;
	public final ModelPart b1;
	public final ModelPart b2;

	public SpearTheGungnirModel(ModelPart root) {
		this.SpearTheGungnir = root.getChild("SpearTheGungnir");
		this.body = this.SpearTheGungnir.getChild("body");
		this.effect = this.SpearTheGungnir.getChild("effect");
		this.a = this.effect.getChild("a");
		this.a1 = this.a.getChild("a1");
		this.a2 = this.a.getChild("a2");
		this.b = this.effect.getChild("b");
		this.b1 = this.b.getChild("b1");
		this.b2 = this.b.getChild("b2");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition SpearTheGungnir = partdefinition.addOrReplaceChild("SpearTheGungnir", CubeListBuilder.create(), PartPose.offset(0.0F, -8.0F, 0.0F));

		PartDefinition body = SpearTheGungnir.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-25.0F, -0.6F, -0.5F, 70.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(134, 132).addBox(-33.6569F, -2.6F, -0.5F, 4.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(100, 114).addBox(-50.1203F, -1.1313F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(58, 141).addBox(-35.7782F, 2.5213F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(52, 141).addBox(-35.7782F, -4.7213F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(76, 134).addBox(-33.6569F, 0.4F, -0.5F, 4.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r1 = body.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(46, 134).addBox(14.0F, -2.0F, -1.5F, 4.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-36.7279F, 13.1279F, 1.0F, 0.0F, 0.0F, -0.7854F));

		PartDefinition cube_r2 = body.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(66, 134).addBox(14.0F, -2.0F, -1.5F, 4.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-39.5563F, 9.2995F, 1.0F, 0.0F, 0.0F, -0.7854F));

		PartDefinition cube_r3 = body.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(134, 135).addBox(14.0F, -1.0F, -0.5F, 4.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-37.435F, -12.6208F, 0.0F, 0.0F, 0.0F, 0.7854F));

		PartDefinition cube_r4 = body.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(56, 134).addBox(14.0F, -1.0F, -0.5F, 4.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-40.2635F, -8.7924F, 0.0F, 0.0F, 0.0F, 0.7854F));

		PartDefinition cube_r5 = body.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(76, 137).addBox(15.0F, -1.0F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-45.6777F, -14.035F, 0.0F, 0.0F, 0.0F, 0.7854F));

		PartDefinition cube_r6 = body.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(134, 138).addBox(15.0F, -1.0F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-45.6777F, 13.835F, 0.0F, 0.0F, 0.0F, -0.7854F));

		PartDefinition cube_r7 = body.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(88, 114).addBox(15.0F, -1.0F, -0.5F, 5.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-45.6777F, 6.5924F, 0.0F, 0.0F, 0.0F, -0.7854F));

		PartDefinition cube_r8 = body.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(132, 125).addBox(2.0F, -1.0F, -0.5F, 18.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(132, 130).addBox(5.0F, 1.0F, -0.5F, 12.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-51.6777F, 0.5924F, 0.0F, 0.0F, 0.0F, -0.3491F));

		PartDefinition cube_r9 = body.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(88, 117).addBox(15.0F, -1.0F, -0.5F, 5.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-45.6777F, -6.7924F, 0.0F, 0.0F, 0.0F, 0.7854F));

		PartDefinition cube_r10 = body.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(132, 122).addBox(2.0F, -1.0F, -0.5F, 18.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(132, 128).addBox(4.0F, -2.0F, -0.5F, 13.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-51.6777F, -0.7924F, 0.0F, 0.0F, 0.0F, 0.3491F));

		PartDefinition cube_r11 = body.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(98, 120).addBox(15.0F, 0.0F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-42.1421F, 3.0569F, 0.0F, 0.0F, 0.0F, -0.7854F));

		PartDefinition cube_r12 = body.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(64, 141).addBox(15.0F, 0.0F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-41.435F, -3.964F, 0.0F, 0.0F, 0.0F, 0.7854F));

		PartDefinition cube_r13 = body.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(88, 110).addBox(15.0F, 0.0F, -0.5F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-46.338F, -3.1266F, 0.0F, 0.0F, 0.0F, -0.3491F));

		PartDefinition cube_r14 = body.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(88, 112).addBox(15.0F, 0.0F, -0.5F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-45.996F, 1.9869F, 0.0F, 0.0F, 0.0F, 0.3491F));

		PartDefinition cube_r15 = body.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(46, 139).addBox(-10.0F, -0.5F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.0F, -0.6F, 0.0F, -0.7854F, 0.0F, 0.0F));

		PartDefinition cube_r16 = body.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(68, 139).addBox(26.0F, -1.0F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(56, 137).addBox(26.0F, -2.0F, -0.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.9474F, -13.8679F, 0.0F, 0.0F, 0.0F, 0.5236F));

		PartDefinition cube_r17 = body.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(60, 139).addBox(26.0F, -3.0F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(66, 137).addBox(26.0F, -2.0F, -0.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(19.4474F, 16.266F, 0.0F, 0.0F, 0.0F, -0.5236F));

		PartDefinition cube_r18 = body.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(76, 140).addBox(27.0F, -1.0F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(46, 137).addBox(26.0F, -2.0F, -0.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.4833F, 14.1321F, 0.0F, 0.0F, 0.0F, -0.5236F));

		PartDefinition cube_r19 = body.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(52, 139).addBox(27.0F, -2.0F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(88, 120).addBox(26.0F, -1.0F, -0.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.4833F, -12.6F, 0.0F, 0.0F, 0.0F, 0.5236F));

		PartDefinition effect = SpearTheGungnir.addOrReplaceChild("effect", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition a = effect.addOrReplaceChild("a", CubeListBuilder.create(), PartPose.offset(-18.0F, 0.0F, 0.0F));

		PartDefinition a1 = a.addOrReplaceChild("a1", CubeListBuilder.create().texOffs(0, 29).addBox(1.0F, 12.0F, -13.0F, 0.0F, 1.0F, 26.0F, new CubeDeformation(0.0F))
		.texOffs(0, 2).addBox(1.0F, -13.0F, -13.0F, 0.0F, 1.0F, 26.0F, new CubeDeformation(0.0F))
		.texOffs(104, 2).addBox(1.0F, -11.0F, -11.0F, 0.0F, 2.0F, 22.0F, new CubeDeformation(0.0F))
		.texOffs(104, 26).addBox(1.0F, 9.0F, -11.0F, 0.0F, 2.0F, 22.0F, new CubeDeformation(0.0F))
		.texOffs(14, 134).addBox(1.0F, -9.0F, -11.0F, 0.0F, 18.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(18, 134).addBox(1.0F, -9.0F, 9.0F, 0.0F, 18.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(132, 132).addBox(1.0F, -12.0F, -13.0F, 0.0F, 24.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 134).addBox(1.0F, -12.0F, 12.0F, 0.0F, 24.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition a2 = a.addOrReplaceChild("a2", CubeListBuilder.create().texOffs(52, 2).addBox(1.0F, 12.0F, -13.0F, 0.0F, 1.0F, 26.0F, new CubeDeformation(0.0F))
		.texOffs(52, 29).addBox(1.0F, -13.0F, -13.0F, 0.0F, 1.0F, 26.0F, new CubeDeformation(0.0F))
		.texOffs(104, 50).addBox(1.0F, -11.0F, -11.0F, 0.0F, 2.0F, 22.0F, new CubeDeformation(0.0F))
		.texOffs(104, 74).addBox(1.0F, 9.0F, -11.0F, 0.0F, 2.0F, 22.0F, new CubeDeformation(0.0F))
		.texOffs(22, 134).addBox(1.0F, -9.0F, -11.0F, 0.0F, 18.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(26, 134).addBox(1.0F, -9.0F, 9.0F, 0.0F, 18.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(2, 134).addBox(1.0F, -12.0F, -13.0F, 0.0F, 24.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(4, 134).addBox(1.0F, -12.0F, 12.0F, 0.0F, 24.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.7854F, 0.0F, 0.0F));

		PartDefinition b = effect.addOrReplaceChild("b", CubeListBuilder.create(), PartPose.offset(34.0F, 0.0F, 0.0F));

		PartDefinition b1 = b.addOrReplaceChild("b1", CubeListBuilder.create().texOffs(0, 56).addBox(1.0F, 12.0F, -13.0F, 0.0F, 1.0F, 26.0F, new CubeDeformation(0.0F))
		.texOffs(52, 56).addBox(1.0F, -13.0F, -13.0F, 0.0F, 1.0F, 26.0F, new CubeDeformation(0.0F))
		.texOffs(104, 98).addBox(1.0F, -11.0F, -11.0F, 0.0F, 2.0F, 22.0F, new CubeDeformation(0.0F))
		.texOffs(0, 110).addBox(1.0F, 9.0F, -11.0F, 0.0F, 2.0F, 22.0F, new CubeDeformation(0.0F))
		.texOffs(30, 134).addBox(1.0F, -9.0F, -11.0F, 0.0F, 18.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(34, 134).addBox(1.0F, -9.0F, 9.0F, 0.0F, 18.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(6, 134).addBox(1.0F, -12.0F, -13.0F, 0.0F, 24.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(8, 134).addBox(1.0F, -12.0F, 12.0F, 0.0F, 24.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition b2 = b.addOrReplaceChild("b2", CubeListBuilder.create().texOffs(0, 83).addBox(1.0F, 12.0F, -13.0F, 0.0F, 1.0F, 26.0F, new CubeDeformation(0.0F))
		.texOffs(52, 83).addBox(1.0F, -13.0F, -13.0F, 0.0F, 1.0F, 26.0F, new CubeDeformation(0.0F))
		.texOffs(44, 110).addBox(1.0F, -11.0F, -11.0F, 0.0F, 2.0F, 22.0F, new CubeDeformation(0.0F))
		.texOffs(88, 122).addBox(1.0F, 9.0F, -11.0F, 0.0F, 2.0F, 22.0F, new CubeDeformation(0.0F))
		.texOffs(38, 134).addBox(1.0F, -9.0F, -11.0F, 0.0F, 18.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(42, 134).addBox(1.0F, -9.0F, 9.0F, 0.0F, 18.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(10, 134).addBox(1.0F, -12.0F, -13.0F, 0.0F, 24.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(12, 134).addBox(1.0F, -12.0F, 12.0F, 0.0F, 24.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.7854F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 256, 256);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		SpearTheGungnir.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}