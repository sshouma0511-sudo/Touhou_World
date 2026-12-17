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

public class FairyModel<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("textures", "fairy"), "main");
	private final ModelPart Fairy;
	private final ModelPart left_leg;
	private final ModelPart right_leg;
	private final ModelPart left_arm;
	private final ModelPart right_arm;
	private final ModelPart body;
	private final ModelPart bone;
	private final ModelPart bone2;
	private final ModelPart left_wing;
	private final ModelPart right_wing;
	private final ModelPart head;
	private final ModelPart hear;

	public FairyModel(ModelPart root) {
		this.Fairy = root.getChild("Fairy");
		this.left_leg = this.Fairy.getChild("left_leg");
		this.right_leg = this.Fairy.getChild("right_leg");
		this.left_arm = this.Fairy.getChild("left_arm");
		this.right_arm = this.Fairy.getChild("right_arm");
		this.body = this.Fairy.getChild("body");
		this.bone = this.body.getChild("bone");
		this.bone2 = this.body.getChild("bone2");
		this.left_wing = this.body.getChild("left_wing");
		this.right_wing = this.body.getChild("right_wing");
		this.head = this.Fairy.getChild("head");
		this.hear = this.head.getChild("hear");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition Fairy = partdefinition.addOrReplaceChild("Fairy", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition left_leg = Fairy.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(18, 55).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, -12.0F, 0.0F));

		PartDefinition right_leg = Fairy.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(50, 39).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, -12.0F, 0.0F));

		PartDefinition left_arm = Fairy.addOrReplaceChild("left_arm", CubeListBuilder.create(), PartPose.offset(5.5F, -23.0F, 0.0F));

		PartDefinition cube_r1 = left_arm.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(34, 55).addBox(-1.0F, -1.0F, -2.0F, 3.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 0.0F, 0.0F, 0.0F, 0.0F, -0.4363F));

		PartDefinition right_arm = Fairy.addOrReplaceChild("right_arm", CubeListBuilder.create(), PartPose.offset(-5.5F, -23.0F, 0.0F));

		PartDefinition cube_r2 = right_arm.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(48, 55).addBox(-2.0F, -1.0F, -2.0F, 3.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.0F, 0.0F, 0.0F, 0.0F, 0.4363F));

		PartDefinition body = Fairy.addOrReplaceChild("body", CubeListBuilder.create().texOffs(32, 9).addBox(-4.0F, -24.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition bone = body.addOrReplaceChild("bone", CubeListBuilder.create().texOffs(50, 33).addBox(-2.5F, -13.5F, -2.5F, 5.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(36, 33).addBox(-3.5F, -14.5F, -2.5F, 7.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(62, 33).addBox(-4.5F, -16.5F, -2.5F, 9.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(62, 37).addBox(-3.5F, -18.5F, -2.5F, 7.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(66, 39).addBox(-2.5F, -21.5F, -2.5F, 5.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(62, 24).addBox(1.5F, -22.5F, -2.5F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(6, 71).addBox(2.5F, -24.5F, -2.5F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(18, 50).addBox(2.5F, -24.5F, -2.5F, 2.0F, 0.0F, 5.0F, new CubeDeformation(0.0F))
				.texOffs(70, 54).addBox(-3.5F, -22.5F, -2.5F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(70, 52).addBox(-4.5F, -24.5F, -2.5F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(66, 24).addBox(-4.5F, -24.5F, -2.5F, 2.0F, 0.0F, 5.0F, new CubeDeformation(0.0F))
				.texOffs(10, 71).addBox(-4.5F, -24.5F, 2.5F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(14, 71).addBox(2.5F, -24.5F, 2.5F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(66, 29).addBox(-3.5F, -23.5F, 2.5F, 7.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition bone2 = body.addOrReplaceChild("bone2", CubeListBuilder.create().texOffs(0, 34).addBox(-5.0F, -12.0F, -3.0F, 10.0F, 1.0F, 6.0F, new CubeDeformation(0.0F))
				.texOffs(0, 0).addBox(-6.0F, -6.5F, -4.0F, 12.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
				.texOffs(36, 30).addBox(-6.0F, -11.0F, -4.0F, 12.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(32, 34).addBox(-7.0F, -9.0F, -5.0F, 14.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(56, 0).addBox(6.0F, -9.0F, -4.0F, 1.0F, 4.0F, 8.0F, new CubeDeformation(0.0F))
				.texOffs(56, 12).addBox(-7.0F, -9.0F, -4.0F, 1.0F, 4.0F, 8.0F, new CubeDeformation(0.0F))
				.texOffs(36, 25).addBox(-7.0F, -9.0F, 4.0F, 14.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(62, 30).addBox(-6.0F, -11.0F, 3.0F, 12.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(62, 55).addBox(-6.0F, -11.0F, -3.0F, 1.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
				.texOffs(62, 63).addBox(5.0F, -11.0F, -3.0F, 1.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition left_wing = body.addOrReplaceChild("left_wing", CubeListBuilder.create().texOffs(34, 71).addBox(0.0F, -1.0F, 0.0F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(0, 67).addBox(1.0F, -2.0F, 0.0F, 3.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(6, 67).addBox(4.0F, -3.0F, 0.0F, 3.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(24, 71).addBox(4.0F, 1.0F, 0.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(66, 42).addBox(7.0F, -4.0F, 0.0F, 3.0F, 5.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(22, 71).addBox(10.0F, -3.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -20.0F, 2.0F, 0.0F, -0.48F, -0.1745F));

		PartDefinition right_wing = body.addOrReplaceChild("right_wing", CubeListBuilder.create().texOffs(36, 71).addBox(-1.0F, -1.0F, 0.0F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(28, 71).addBox(-11.0F, -3.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(12, 67).addBox(-4.0F, -2.0F, 0.0F, 3.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(0, 71).addBox(-7.0F, -3.0F, 0.0F, 3.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(30, 71).addBox(-6.0F, 1.0F, 0.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(66, 47).addBox(-10.0F, -4.0F, 0.0F, 3.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, -20.0F, 2.0F, 0.0F, 0.48F, 0.1745F));

		PartDefinition head = Fairy.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 9).addBox(-4.0F, -32.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition hear = head.addOrReplaceChild("hear", CubeListBuilder.create().texOffs(0, 25).addBox(-4.5F, -8.5F, -4.5F, 9.0F, 0.0F, 9.0F, new CubeDeformation(0.0F))
				.texOffs(62, 35).addBox(-4.5F, -8.5F, -4.5F, 9.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(66, 52).addBox(-4.5F, -6.5F, -4.5F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(18, 71).addBox(-2.5F, -6.5F, -4.5F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(60, 33).addBox(-2.5F, -5.5F, -4.5F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(38, 71).addBox(-4.5F, -3.5F, -4.5F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(54, 7).addBox(1.5F, -6.5F, -4.5F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(54, 4).addBox(2.5F, -6.5F, -4.5F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(54, 0).addBox(3.5F, -6.5F, -4.5F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(32, 39).addBox(4.5F, -8.5F, -4.5F, 0.0F, 7.0F, 9.0F, new CubeDeformation(0.0F))
				.texOffs(0, 41).addBox(-4.5F, -8.5F, -4.5F, 0.0F, 7.0F, 9.0F, new CubeDeformation(0.0F))
				.texOffs(40, 0).addBox(4.5F, -1.5F, -2.5F, 0.0F, 2.0F, 7.0F, new CubeDeformation(0.0F))
				.texOffs(18, 41).addBox(-4.5F, -1.5F, -2.5F, 0.0F, 2.0F, 7.0F, new CubeDeformation(0.0F))
				.texOffs(0, 57).addBox(-4.5F, -8.5F, 4.5F, 9.0F, 10.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(56, 24).addBox(-2.5F, 1.5F, 4.5F, 3.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -24.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		if (entity.onGround()) {
			this.right_leg.xRot = Mth.cos(limbSwing * 0.6662F) * 0.5F * limbSwingAmount;
			this.left_leg.xRot = Mth.cos(limbSwing * 0.6662F + (float) Math.PI) * 0.5F * limbSwingAmount;
		}
		// 待機モーション：ageInTicksでゆらゆら (Z軸回転)
		float idleSwing = 0.05F * Mth.sin(ageInTicks * 0.1F); // 振れ幅と速度を調整
		this.right_arm.zRot = idleSwing;
		this.left_arm.zRot  = -idleSwing;
		// ✅ 飛行中の羽ばたき（onGround ではない時）
		if (!entity.onGround()) {
			float flap = Mth.sin(ageInTicks * 1.5F) * 0.1F; // 振れ幅と速度

			// 左右逆方向に羽ばたく
			this.left_wing.yRot  = -flap;
			this.right_wing.yRot = flap;

			// 上下にも少し動きをつけると自然
			this.left_wing.zRot  = -flap * 0.3F;
			this.right_wing.zRot = flap * 0.3F;
		} else {
			// ✅ 地上では羽を閉じる（自然なポーズ）
			this.left_wing.yRot  = -0.4F;
			this.right_wing.yRot = 0.4F;
			this.left_wing.zRot  = 0F;
			this.right_wing.zRot = 0F;
		}

		this.head.yRot = netHeadYaw * ((float)Math.PI / 180F);
		this.head.xRot = headPitch * ((float)Math.PI / 180F);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		Fairy.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}