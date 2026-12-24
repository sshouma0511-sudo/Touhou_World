package com.touhou_world.touhou_world_mod.client.model.Rumia;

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

public class RumiaModelWinter<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "rumiamodelwinter"), "main");
	private final ModelPart rumia;
	private final ModelPart left_leg;
	private final ModelPart right_leg;
	private final ModelPart body;
	private final ModelPart bone4;
	private final ModelPart bone2;
	private final ModelPart bone;
	private final ModelPart left_arm;
	private final ModelPart right_arm;
	private final ModelPart head;
	private final ModelPart hear;
	private final ModelPart bone3;
	private final ModelPart bone5;
	private final ModelPart bone6;

	public RumiaModelWinter(ModelPart root) {
		this.rumia = root.getChild("rumia");
		this.left_leg = this.rumia.getChild("left_leg");
		this.right_leg = this.rumia.getChild("right_leg");
		this.body = this.rumia.getChild("body");
		this.bone4 = this.body.getChild("bone4");
		this.bone2 = this.body.getChild("bone2");
		this.bone = this.body.getChild("bone");
		this.left_arm = this.rumia.getChild("left_arm");
		this.right_arm = this.rumia.getChild("right_arm");
		this.head = this.rumia.getChild("head");
		this.hear = this.head.getChild("hear");
		this.bone3 = this.head.getChild("bone3");
		this.bone5 = this.head.getChild("bone5");
		this.bone6 = this.head.getChild("bone6");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition rumia = partdefinition.addOrReplaceChild("rumia", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition left_leg = rumia.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(48, 45).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, -12.0F, 0.0F));

		PartDefinition right_leg = rumia.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(56, 29).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, -12.0F, 0.0F));

		PartDefinition body = rumia.addOrReplaceChild("body", CubeListBuilder.create().texOffs(32, 29).addBox(-4.0F, -12.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -12.0F, 0.0F));

		PartDefinition bone4 = body.addOrReplaceChild("bone4", CubeListBuilder.create().texOffs(54, 64).addBox(-4.5F, -8.5F, 0.5F, 9.0F, 8.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(0, 63).addBox(-4.5F, -10.5F, 5.5F, 9.0F, 10.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(60, 19).addBox(1.5F, -9.5F, 0.5F, 3.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(64, 60).addBox(-4.5F, -9.5F, 0.5F, 3.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(70, 60).addBox(-4.5F, -11.5F, 5.5F, 3.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(72, 13).addBox(1.5F, -11.5F, 5.5F, 3.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(18, 48).addBox(4.5F, -8.5F, 0.5F, 0.0F, 8.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(72, 0).addBox(-4.5F, -8.5F, 0.5F, 0.0F, 8.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(30, 43).addBox(-4.5F, -9.5F, 0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(28, 54).addBox(4.5F, -9.5F, 0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(28, 56).addBox(4.5F, -9.5F, 4.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(28, 52).addBox(-4.5F, -9.5F, 4.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(60, 77).addBox(2.5F, -12.5F, 0.5F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(64, 77).addBox(-4.5F, -12.5F, 0.5F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(72, 44).addBox(-4.5F, -12.5F, 5.5F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(76, 44).addBox(2.5F, -12.5F, 5.5F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(54, 72).addBox(2.5F, -12.5F, 0.5F, 2.0F, 0.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(72, 64).addBox(-4.5F, -12.5F, 0.5F, 2.0F, 0.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, -3.0F));

		PartDefinition bone2 = body.addOrReplaceChild("bone2", CubeListBuilder.create().texOffs(40, 7).addBox(-5.0F, 0.0F, -3.0F, 10.0F, 1.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(54, 61).addBox(-6.0F, 1.0F, -4.0F, 12.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(40, 14).addBox(-7.0F, 3.0F, -5.0F, 14.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 43).addBox(-7.0F, 3.0F, 4.0F, 14.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(64, 45).addBox(-6.0F, 1.0F, 3.0F, 12.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(72, 28).addBox(5.0F, 1.0F, -3.0F, 1.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(18, 61).addBox(6.0F, 3.0F, -4.0F, 1.0F, 4.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(36, 61).addBox(-7.0F, 3.0F, -4.0F, 1.0F, 4.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(72, 36).addBox(-6.0F, 1.0F, -3.0F, 1.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(0, 11).addBox(-6.0F, 5.5F, -4.0F, 12.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition bone = body.addOrReplaceChild("bone", CubeListBuilder.create().texOffs(46, 75).addBox(-1.0F, -11.0F, -3.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(68, 28).addBox(-1.0F, -9.0F, -2.75F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(52, 77).addBox(-0.6037F, -8.4163F, -2.75F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(56, 77).addBox(-1.3963F, -8.4163F, -2.75F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r1 = bone.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(40, 77).addBox(-1.0F, -2.0F, 0.25F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5195F, -6.8251F, -3.0F, 0.0F, 0.0F, -0.6981F));

		PartDefinition cube_r2 = bone.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(36, 76).addBox(-1.0F, -2.0F, 0.25F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5195F, -6.8251F, -3.0F, 0.0F, 0.0F, 0.6981F));

		PartDefinition left_arm = rumia.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(0, 36).addBox(-1.0F, -1.0F, -2.0F, 12.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(5.0F, -23.0F, 0.0F));

		PartDefinition right_arm = rumia.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(40, 0).addBox(-11.0F, -1.0F, -2.0F, 12.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-5.0F, -23.0F, 0.0F));

		PartDefinition head = rumia.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 20).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -24.0F, 0.0F));

		PartDefinition hear = head.addOrReplaceChild("hear", CubeListBuilder.create().texOffs(32, 20).addBox(-4.5F, -8.5F, -4.5F, 9.0F, 0.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(30, 45).addBox(4.5F, -8.5F, -4.5F, 0.0F, 7.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(0, 48).addBox(-4.5F, -8.5F, -4.5F, 0.0F, 6.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(68, 19).addBox(-4.5F, -2.5F, -3.5F, 0.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(68, 72).addBox(-4.5F, -1.5F, -1.5F, 0.0F, 1.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(40, 73).addBox(-4.5F, -0.5F, 1.5F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(10, 78).addBox(4.5F, -1.5F, -3.5F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(0, 73).addBox(4.5F, -1.5F, -0.5F, 0.0F, 1.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(10, 73).addBox(4.5F, -0.5F, 0.5F, 0.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(64, 48).addBox(-4.5F, -8.5F, 4.5F, 9.0F, 9.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(40, 19).addBox(-4.5F, 0.5F, 3.5F, 9.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(78, 13).addBox(-4.5F, 0.5F, 2.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(24, 76).addBox(3.5F, 0.5F, 1.5F, 1.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(70, 14).addBox(-4.5F, -8.5F, -4.5F, 9.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(78, 17).addBox(-0.5F, -5.5F, -4.5F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(24, 78).addBox(-4.5F, -5.5F, -4.5F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(32, 78).addBox(-2.5F, -5.5F, -4.5F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(28, 59).addBox(2.5F, -5.5F, -4.5F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(28, 48).addBox(3.5F, -5.5F, -4.5F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(28, 58).addBox(-4.5F, -3.5F, -4.5F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(76, 60).addBox(-1.0F, -3.5F, -4.5F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition bone3 = head.addOrReplaceChild("bone3", CubeListBuilder.create().texOffs(18, 73).addBox(4.2397F, -12.342F, 1.3084F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(30, 76).addBox(4.2397F, -12.342F, 1.2084F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(30, 76).addBox(4.2397F, -12.342F, 1.4084F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(32, 73).addBox(6.2397F, -9.342F, 1.3084F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(14, 78).addBox(8.2397F, -9.342F, 1.2084F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(14, 78).addBox(8.2397F, -9.342F, 1.4084F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(28, 78).addBox(6.2397F, -10.342F, 1.3084F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 0.0F, -1.0F, 0.0F, 0.2618F, 0.0F));

		PartDefinition cube_r3 = bone3.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(24, 73).addBox(-2.0F, -2.0F, 0.0F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(70, 17).addBox(-2.0F, -2.0F, 0.1F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(70, 17).addBox(-2.0F, -2.0F, -0.1F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.2397F, -9.5136F, 1.3084F, 0.0F, 0.0F, 0.7854F));

		PartDefinition cube_r4 = bone3.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(46, 73).addBox(-2.0F, -2.0F, 0.1F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(46, 73).addBox(-2.0F, -2.0F, -0.1F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(72, 69).addBox(-2.0F, -2.0F, 0.0F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.1184F, -8.6349F, 1.3084F, 0.0F, 0.0F, 0.7854F));

		PartDefinition bone5 = head.addOrReplaceChild("bone5", CubeListBuilder.create().texOffs(18, 73).addBox(4.0828F, -11.8392F, 0.2477F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(30, 76).addBox(4.0828F, -11.8392F, 0.1477F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(30, 76).addBox(4.0828F, -11.8392F, 0.3477F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(32, 73).addBox(6.0828F, -8.8392F, 0.2477F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(14, 78).addBox(8.0828F, -8.8392F, 0.1477F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(14, 78).addBox(8.0828F, -8.8392F, 0.3477F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(28, 78).addBox(6.0828F, -9.8392F, 0.2477F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -1.0F, -5.0F, -0.3491F, -0.48F, 0.0F));

		PartDefinition cube_r5 = bone5.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(24, 73).addBox(-2.0F, -2.0F, 0.0F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(70, 17).addBox(-2.0F, -2.0F, 0.1F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(70, 17).addBox(-2.0F, -2.0F, -0.1F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.0828F, -9.0108F, 0.2477F, 0.0F, 0.0F, 0.7854F));

		PartDefinition cube_r6 = bone5.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(46, 73).addBox(-2.0F, -2.0F, 0.1F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(46, 73).addBox(-2.0F, -2.0F, -0.1F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(72, 69).addBox(-2.0F, -2.0F, 0.0F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.9614F, -8.1321F, 0.2477F, 0.0F, 0.0F, 0.7854F));

		PartDefinition bone6 = head.addOrReplaceChild("bone6", CubeListBuilder.create().texOffs(88, 52).addBox(-5.0F, -11.0F, -5.0F, 10.0F, 2.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(91, 54).addBox(-5.0F, -13.0F, -3.0F, 8.0F, 2.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(92, 55).addBox(-6.0F, -14.0F, -1.0F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(93, 56).addBox(-6.0F, -15.0F, 0.0F, 6.0F, 1.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(94, 57).addBox(-7.0F, -16.0F, 2.0F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(112, 64).addBox(-8.0F, -19.0F, 4.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(106, 18).addBox(-5.0F, -9.0F, -6.0F, 10.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(106, 37).addBox(-5.0F, -9.0F, 5.0F, 10.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(106, 0).addBox(5.0F, -9.0F, -5.0F, 1.0F, 2.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(106, 0).addBox(-6.0F, -9.0F, -5.0F, 1.0F, 2.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		// --- 歩行アニメ（地面にいる時だけ） ---
		if (entity.onGround()) {
			// 足
			this.right_leg.xRot = Mth.cos(limbSwing * 0.6662F) * 0.5F * limbSwingAmount;
			this.left_leg.xRot  = Mth.cos(limbSwing * 0.6662F + (float)Math.PI) * 0.5F * limbSwingAmount;

			// 腕（足と逆のタイミングで振る）
			this.right_arm.xRot = Mth.cos(limbSwing * 0.6662F + (float)Math.PI) * 0.5F * limbSwingAmount;
			this.left_arm.xRot  = Mth.cos(limbSwing * 0.6662F) * 0.5F * limbSwingAmount;
		}

		// --- 待機アニメ（ゆらゆら） ---
		float idleSwing = 0.05F * Mth.sin(ageInTicks * 0.1F);
		this.right_arm.zRot = idleSwing;
		this.left_arm.zRot  = -idleSwing;

		this.head.yRot = netHeadYaw * ((float)Math.PI / 180F);
		this.head.xRot = headPitch * ((float)Math.PI / 180F);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		rumia.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}