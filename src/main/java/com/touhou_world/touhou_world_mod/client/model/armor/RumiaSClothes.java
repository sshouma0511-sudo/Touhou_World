package com.touhou_world.touhou_world_mod.client.model.armor;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

public class RumiaSClothes extends HumanoidModel<LivingEntity> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("touhou_world", "rumia_s_clothes"), "main");
	public final ModelPart head;
	public final ModelPart hat;
	public final ModelPart bone3;
	public final ModelPart bone5;
	public final ModelPart body;
	public final ModelPart upper_part;
	public final ModelPart bone4;
	public final ModelPart bone;
	public final ModelPart bottom;
	public final ModelPart right_arm;
	public final ModelPart left_arm;
	public final ModelPart left_leg;
	public final ModelPart left_shooe;
	public final ModelPart right_leg;
	public final ModelPart right_shooe;

	public RumiaSClothes(ModelPart root) {
		super(root);
		this.head = root.getChild("head");
		this.hat = root.getChild("hat");
		this.bone3 = this.hat.getChild("bone3");
		this.bone5 = this.hat.getChild("bone5");
		this.body = root.getChild("body");
		this.upper_part = this.body.getChild("upper_part");
		this.bone4 = this.upper_part.getChild("bone4");
		this.bone = this.upper_part.getChild("bone");
		this.bottom = this.body.getChild("bottom");
		this.right_arm = root.getChild("right_arm");
		this.left_arm = root.getChild("left_arm");
		this.left_leg = root.getChild("left_leg");
		this.left_shooe = this.left_leg.getChild("left_shooe");
		this.right_leg = root.getChild("right_leg");
		this.right_shooe = this.right_leg.getChild("right_shooe");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition hat = partdefinition.addOrReplaceChild("hat", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition bone3 = hat.addOrReplaceChild("bone3", CubeListBuilder.create().texOffs(26, 52).addBox(4.2397F, -12.342F, 1.3084F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(54, 21).addBox(4.2397F, -12.342F, 1.2084F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(54, 21).addBox(4.2397F, -12.342F, 1.4084F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(54, 3).addBox(6.2397F, -9.342F, 1.3084F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(12, 58).addBox(8.2397F, -9.342F, 1.2084F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(12, 58).addBox(8.2397F, -9.342F, 1.4084F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(56, 14).addBox(6.2397F, -10.342F, 1.3084F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 0.0F, -1.0F, 0.0F, 0.2618F, 0.0F));

		PartDefinition cube_r1 = bone3.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(52, 47).addBox(-2.0F, -2.0F, 0.0F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(54, 16).addBox(-2.0F, -2.0F, 0.1F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(54, 16).addBox(-2.0F, -2.0F, -0.1F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.2397F, -9.5136F, 1.3084F, 0.0F, 0.0F, 0.7854F));

		PartDefinition cube_r2 = bone3.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(54, 6).addBox(-2.0F, -2.0F, 0.1F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(54, 6).addBox(-2.0F, -2.0F, -0.1F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(42, 39).addBox(-2.0F, -2.0F, 0.0F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.1184F, -8.6349F, 1.3084F, 0.0F, 0.0F, 0.7854F));

		PartDefinition bone5 = hat.addOrReplaceChild("bone5", CubeListBuilder.create().texOffs(26, 52).addBox(4.0828F, -11.8392F, 0.2477F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(54, 21).addBox(4.0828F, -11.8392F, 0.1477F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(54, 21).addBox(4.0828F, -11.8392F, 0.3477F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(54, 3).addBox(6.0828F, -8.8392F, 0.2477F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(12, 58).addBox(8.0828F, -8.8392F, 0.1477F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(12, 58).addBox(8.0828F, -8.8392F, 0.3477F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(56, 14).addBox(6.0828F, -9.8392F, 0.2477F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -1.0F, -5.0F, -0.3491F, -0.48F, 0.0F));

		PartDefinition cube_r3 = bone5.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(52, 47).addBox(-2.0F, -2.0F, 0.0F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(54, 16).addBox(-2.0F, -2.0F, 0.1F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(54, 16).addBox(-2.0F, -2.0F, -0.1F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.0828F, -9.0108F, 0.2477F, 0.0F, 0.0F, 0.7854F));

		PartDefinition cube_r4 = bone5.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(54, 6).addBox(-2.0F, -2.0F, 0.1F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(54, 6).addBox(-2.0F, -2.0F, -0.1F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(42, 39).addBox(-2.0F, -2.0F, 0.0F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.9614F, -8.1321F, 0.2477F, 0.0F, 0.0F, 0.7854F));

		PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition upper_part = body.addOrReplaceChild("upper_part", CubeListBuilder.create().texOffs(0, 9).addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition bone4 = upper_part.addOrReplaceChild("bone4", CubeListBuilder.create().texOffs(34, 42).addBox(-4.5F, -8.5F, 0.5F, 9.0F, 8.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(16, 42).addBox(-4.5F, -10.5F, 5.5F, 9.0F, 10.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(18, 25).addBox(1.5F, -9.5F, 0.5F, 3.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(16, 38).addBox(-4.5F, -9.5F, 0.5F, 3.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(22, 38).addBox(-4.5F, -11.5F, 5.5F, 3.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(28, 38).addBox(1.5F, -11.5F, 5.5F, 3.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(50, 50).addBox(4.5F, -8.5F, 0.5F, 0.0F, 8.0F, 5.0F, new CubeDeformation(0.0F))
				.texOffs(16, 52).addBox(-4.5F, -8.5F, 0.5F, 0.0F, 8.0F, 5.0F, new CubeDeformation(0.0F))
				.texOffs(50, 39).addBox(-4.5F, -9.5F, 0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(32, 52).addBox(4.5F, -9.5F, 0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(32, 54).addBox(4.5F, -9.5F, 4.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(32, 56).addBox(-4.5F, -9.5F, 4.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(54, 23).addBox(2.5F, -12.5F, 0.5F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(56, 8).addBox(-4.5F, -12.5F, 0.5F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(40, 8).addBox(-4.5F, -12.5F, 5.5F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(44, 8).addBox(2.5F, -12.5F, 5.5F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(40, 3).addBox(2.5F, -12.5F, 0.5F, 2.0F, 0.0F, 5.0F, new CubeDeformation(0.0F))
				.texOffs(52, 42).addBox(-4.5F, -12.5F, 0.5F, 2.0F, 0.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 12.0F, -3.0F));

		PartDefinition bone = upper_part.addOrReplaceChild("bone", CubeListBuilder.create().texOffs(54, 18).addBox(-1.0F, -11.0F, -3.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(48, 8).addBox(-1.0F, -9.0F, -2.75F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(0, 58).addBox(-0.6037F, -8.4163F, -2.75F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(4, 58).addBox(-1.3963F, -8.4163F, -2.75F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 12.0F, 0.0F));

		PartDefinition cube_r5 = bone.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(8, 58).addBox(-1.0F, -2.0F, 0.25F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5195F, -6.8251F, -3.0F, 0.0F, 0.0F, -0.6981F));

		PartDefinition cube_r6 = bone.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(56, 11).addBox(-1.0F, -2.0F, 0.25F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5195F, -6.8251F, -3.0F, 0.0F, 0.0F, 0.6981F));

		PartDefinition bottom = body.addOrReplaceChild("bottom", CubeListBuilder.create().texOffs(24, 9).addBox(-5.0F, 12.0F, -3.0F, 10.0F, 1.0F, 6.0F, new CubeDeformation(0.0F))
				.texOffs(16, 39).addBox(-6.0F, 13.0F, -4.0F, 12.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(24, 16).addBox(-7.0F, 15.0F, -5.0F, 14.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(24, 21).addBox(-7.0F, 15.0F, 4.0F, 14.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(40, 0).addBox(-6.0F, 13.0F, 3.0F, 12.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(52, 26).addBox(5.0F, 13.0F, -3.0F, 1.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
				.texOffs(0, 25).addBox(6.0F, 15.0F, -4.0F, 1.0F, 4.0F, 8.0F, new CubeDeformation(0.0F))
				.texOffs(18, 26).addBox(-7.0F, 15.0F, -4.0F, 1.0F, 4.0F, 8.0F, new CubeDeformation(0.0F))
				.texOffs(52, 34).addBox(-6.0F, 13.0F, -3.0F, 1.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
				.texOffs(0, 0).addBox(-6.0F, 17.5F, -4.0F, 12.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition right_arm = partdefinition.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(36, 26).addBox(-3.0F, -2.0F, -2.0F, 4.0F, 9.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-5.0F, 2.0F, 0.0F));

		PartDefinition left_arm = partdefinition.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(0, 37).addBox(-1.0F, -2.0F, -2.0F, 4.0F, 9.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(5.0F, 2.0F, 0.0F));

		PartDefinition left_leg = partdefinition.addOrReplaceChild("left_leg", CubeListBuilder.create(), PartPose.offset(2.0F, 12.0F, 0.0F));

		PartDefinition left_shooe = left_leg.addOrReplaceChild("left_shooe", CubeListBuilder.create().texOffs(0, 50).addBox(-2.0F, 8.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition right_leg = partdefinition.addOrReplaceChild("right_leg", CubeListBuilder.create(), PartPose.offset(-2.0F, 12.0F, 0.0F));

		PartDefinition right_shooe = right_leg.addOrReplaceChild("right_shooe", CubeListBuilder.create().texOffs(34, 50).addBox(-2.0F, 8.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		hat.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		right_arm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		left_arm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		left_leg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		right_leg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}