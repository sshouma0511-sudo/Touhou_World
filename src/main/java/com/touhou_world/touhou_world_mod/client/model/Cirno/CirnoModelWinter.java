package com.touhou_world.touhou_world_mod.client.model.Cirno;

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

public class CirnoModelWinter<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "cirnomodelwinter"), "main");
	private final ModelPart Cirno;
	private final ModelPart left_leg;
	private final ModelPart right_leg;
	private final ModelPart left_arm;
	private final ModelPart right_arm;
	private final ModelPart body;
	private final ModelPart bone;
	private final ModelPart bone2;
	private final ModelPart ice;
	private final ModelPart bone3;
	private final ModelPart bone4;
	private final ModelPart bone5;
	private final ModelPart bone6;
	private final ModelPart bone7;
	private final ModelPart bone8;
	private final ModelPart bone9;
	private final ModelPart bone10;
	private final ModelPart bone11;
	private final ModelPart bone12;
	private final ModelPart bone13;
	private final ModelPart bone14;
	private final ModelPart bone16;
	private final ModelPart head;
	private final ModelPart hear;
	private final ModelPart bone17;
	private final ModelPart bone15;

	public CirnoModelWinter(ModelPart root) {
		this.Cirno = root.getChild("Cirno");
		this.left_leg = this.Cirno.getChild("left_leg");
		this.right_leg = this.Cirno.getChild("right_leg");
		this.left_arm = this.Cirno.getChild("left_arm");
		this.right_arm = this.Cirno.getChild("right_arm");
		this.body = this.Cirno.getChild("body");
		this.bone = this.body.getChild("bone");
		this.bone2 = this.body.getChild("bone2");
		this.ice = this.body.getChild("ice");
		this.bone3 = this.ice.getChild("bone3");
		this.bone4 = this.bone3.getChild("bone4");
		this.bone5 = this.ice.getChild("bone5");
		this.bone6 = this.bone5.getChild("bone6");
		this.bone7 = this.ice.getChild("bone7");
		this.bone8 = this.bone7.getChild("bone8");
		this.bone9 = this.ice.getChild("bone9");
		this.bone10 = this.bone9.getChild("bone10");
		this.bone11 = this.ice.getChild("bone11");
		this.bone12 = this.bone11.getChild("bone12");
		this.bone13 = this.ice.getChild("bone13");
		this.bone14 = this.bone13.getChild("bone14");
		this.bone16 = this.body.getChild("bone16");
		this.head = this.Cirno.getChild("head");
		this.hear = this.head.getChild("hear");
		this.bone17 = this.head.getChild("bone17");
		this.bone15 = this.head.getChild("bone15");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition Cirno = partdefinition.addOrReplaceChild("Cirno", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition left_leg = Cirno.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(18, 56).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, -12.0F, 0.0F));

		PartDefinition right_leg = Cirno.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(34, 59).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, -12.0F, 0.0F));

		PartDefinition left_arm = Cirno.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(64, 30).addBox(-1.0F, -1.0F, -2.0F, 3.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(5.0F, -23.0F, 0.0F));

		PartDefinition right_arm = Cirno.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(50, 66).addBox(-2.0F, -1.0F, -2.0F, 3.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-5.0F, -23.0F, 0.0F));

		PartDefinition body = Cirno.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 37).addBox(-4.0F, -12.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -12.0F, 0.0F));

		PartDefinition bone = body.addOrReplaceChild("bone", CubeListBuilder.create().texOffs(74, 52).addBox(-4.5F, -8.5F, -2.5F, 9.0F, 9.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(36, 75).addBox(4.5F, -8.5F, -2.5F, 0.0F, 9.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(78, 30).addBox(-4.5F, -8.5F, -2.5F, 0.0F, 9.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(70, 7).addBox(-4.5F, -9.5F, 2.5F, 9.0F, 10.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(10, 99).addBox(2.5F, -12.5F, -2.5F, 2.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(60, 85).addBox(2.5F, -12.5F, 2.5F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(34, 99).addBox(-4.5F, -12.5F, 2.5F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(82, 72).addBox(-4.5F, -12.5F, -2.5F, 2.0F, 0.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(16, 84).addBox(2.5F, -12.5F, -2.5F, 2.0F, 0.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(14, 99).addBox(-4.5F, -12.5F, -2.5F, 2.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition bone2 = body.addOrReplaceChild("bone2", CubeListBuilder.create().texOffs(40, 0).addBox(-5.0F, 0.0F, -3.0F, 10.0F, 1.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(0, 12).addBox(-6.0F, 4.5F, -4.0F, 12.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(64, 46).addBox(-6.0F, 1.0F, -4.0F, 12.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(64, 80).addBox(5.0F, 1.0F, -3.0F, 1.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(78, 80).addBox(-6.0F, 1.0F, -3.0F, 1.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(64, 49).addBox(-6.0F, 1.0F, 3.0F, 12.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(40, 15).addBox(-7.0F, 3.0F, -5.0F, 14.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(64, 66).addBox(-7.0F, 3.0F, -4.0F, 1.0F, 3.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(0, 68).addBox(6.0F, 3.0F, -4.0F, 1.0F, 3.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(24, 40).addBox(-7.0F, 3.0F, 4.0F, 14.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition ice = body.addOrReplaceChild("ice", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition bone3 = ice.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offsetAndRotation(-5.0F, -10.5F, 4.5F, 0.0F, 0.5236F, 0.7854F));

		PartDefinition cube_r1 = bone3.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(56, 90).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.629F, 1.5F, 0.9564F, 0.0F, -0.2618F, 0.0F));

		PartDefinition cube_r2 = bone3.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(90, 50).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8879F, 1.5F, -1.9223F, 0.0F, 0.2618F, 0.0F));

		PartDefinition cube_r3 = bone3.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(54, 19).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3702F, 0.0095F, -0.5F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r4 = bone3.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(92, 83).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.5F, -0.366F, 0.0F, 0.5236F, 0.0F));

		PartDefinition cube_r5 = bone3.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(82, 92).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, -0.5F, 0.0F, -0.5236F, 0.0F));

		PartDefinition cube_r6 = bone3.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(92, 81).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.366F, -0.5F, 0.0F, 0.0F, -0.5236F));

		PartDefinition cube_r7 = bone3.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(92, 79).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.2321F, -0.5F, 0.0F, 0.0F, 0.5236F));

		PartDefinition cube_r8 = bone3.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(40, 19).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1467F, 2.8883F, -0.5F, 0.0F, 0.0F, 0.2618F));

		PartDefinition bone4 = bone3.addOrReplaceChild("bone4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.7854F, 0.0F, 0.0F));

		PartDefinition cube_r9 = bone4.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(84, 90).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.629F, 1.5F, 0.9564F, 0.0F, -0.2618F, 0.0F));

		PartDefinition cube_r10 = bone4.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(70, 90).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8879F, 1.5F, -1.9223F, 0.0F, 0.2618F, 0.0F));

		PartDefinition cube_r11 = bone4.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(18, 72).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3702F, 0.0095F, -0.5F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r12 = bone4.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(8, 93).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.5F, -0.366F, 0.0F, 0.5236F, 0.0F));

		PartDefinition cube_r13 = bone4.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(0, 93).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, -0.5F, 0.0F, -0.5236F, 0.0F));

		PartDefinition cube_r14 = bone4.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(90, 92).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.366F, -0.5F, 0.0F, 0.0F, -0.5236F));

		PartDefinition cube_r15 = bone4.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(92, 85).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.2321F, -0.5F, 0.0F, 0.0F, 0.5236F));

		PartDefinition cube_r16 = bone4.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(70, 17).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1467F, 2.8883F, -0.5F, 0.0F, 0.0F, 0.2618F));

		PartDefinition bone5 = ice.addOrReplaceChild("bone5", CubeListBuilder.create(), PartPose.offsetAndRotation(5.0F, -10.5F, 4.5F, 0.0F, 2.618F, -0.7854F));

		PartDefinition cube_r17 = bone5.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(86, 19).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.629F, 1.5F, 0.9564F, 0.0F, -0.2618F, 0.0F));

		PartDefinition cube_r18 = bone5.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(46, 85).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8878F, 1.5F, -1.9223F, 0.0F, 0.2618F, 0.0F));

		PartDefinition cube_r19 = bone5.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(84, 17).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3702F, 0.0095F, -0.5F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r20 = bone5.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(40, 93).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.5F, -0.366F, 0.0F, 0.5236F, 0.0F));

		PartDefinition cube_r21 = bone5.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(32, 93).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, -0.5F, 0.0F, -0.5236F, 0.0F));

		PartDefinition cube_r22 = bone5.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(24, 93).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.366F, -0.5F, 0.0F, 0.0F, -0.5236F));

		PartDefinition cube_r23 = bone5.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(16, 93).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.2321F, -0.5F, 0.0F, 0.0F, 0.5236F));

		PartDefinition cube_r24 = bone5.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(78, 44).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1467F, 2.8883F, -0.5F, 0.0F, 0.0F, 0.2618F));

		PartDefinition bone6 = bone5.addOrReplaceChild("bone6", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.7854F, 0.0F, 0.0F));

		PartDefinition cube_r25 = bone6.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(86, 27).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.629F, 1.5F, 0.9564F, 0.0F, -0.2618F, 0.0F));

		PartDefinition cube_r26 = bone6.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(86, 25).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8878F, 1.5F, -1.9223F, 0.0F, 0.2618F, 0.0F));

		PartDefinition cube_r27 = bone6.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(86, 23).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3702F, 0.0095F, -0.5F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r28 = bone6.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(94, 68).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.5F, -0.366F, 0.0F, 0.5236F, 0.0F));

		PartDefinition cube_r29 = bone6.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(94, 66).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, -0.5F, 0.0F, -0.5236F, 0.0F));

		PartDefinition cube_r30 = bone6.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(94, 64).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.366F, -0.5F, 0.0F, 0.0F, -0.5236F));

		PartDefinition cube_r31 = bone6.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(48, 93).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.2321F, -0.5F, 0.0F, 0.0F, 0.5236F));

		PartDefinition cube_r32 = bone6.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(86, 21).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1467F, 2.8883F, -0.5F, 0.0F, 0.0F, 0.2618F));

		PartDefinition bone7 = ice.addOrReplaceChild("bone7", CubeListBuilder.create(), PartPose.offsetAndRotation(4.0F, -7.5F, 4.5F, 0.0F, 2.7925F, 0.0F));

		PartDefinition cube_r33 = bone7.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(88, 6).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.629F, 1.5F, 0.9564F, 0.0F, -0.2618F, 0.0F));

		PartDefinition cube_r34 = bone7.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(46, 87).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8879F, 1.5F, -1.9223F, 0.0F, 0.2618F, 0.0F));

		PartDefinition cube_r35 = bone7.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(0, 87).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3702F, 0.0095F, -0.5F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r36 = bone7.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(90, 94).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.5F, -0.366F, 0.0F, 0.5236F, 0.0F));

		PartDefinition cube_r37 = bone7.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(82, 94).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, -0.5F, 0.0F, -0.5236F, 0.0F));

		PartDefinition cube_r38 = bone7.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(74, 94).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.366F, -0.5F, 0.0F, 0.0F, -0.5236F));

		PartDefinition cube_r39 = bone7.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(94, 70).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.2321F, -0.5F, 0.0F, 0.0F, 0.5236F));

		PartDefinition cube_r40 = bone7.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(86, 77).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1467F, 2.8883F, -0.5F, 0.0F, 0.0F, 0.2618F));

		PartDefinition bone8 = bone7.addOrReplaceChild("bone8", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.7854F, 0.0F, 0.0F));

		PartDefinition cube_r41 = bone8.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(88, 14).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.629F, 1.5F, 0.9564F, 0.0F, -0.2618F, 0.0F));

		PartDefinition cube_r42 = bone8.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(88, 12).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8879F, 1.5F, -1.9223F, 0.0F, 0.2618F, 0.0F));

		PartDefinition cube_r43 = bone8.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(88, 10).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3702F, 0.0095F, -0.5F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r44 = bone8.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(24, 95).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.5F, -0.366F, 0.0F, 0.5236F, 0.0F));

		PartDefinition cube_r45 = bone8.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(16, 95).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, -0.5F, 0.0F, -0.5236F, 0.0F));

		PartDefinition cube_r46 = bone8.addOrReplaceChild("cube_r46", CubeListBuilder.create().texOffs(8, 95).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.366F, -0.5F, 0.0F, 0.0F, -0.5236F));

		PartDefinition cube_r47 = bone8.addOrReplaceChild("cube_r47", CubeListBuilder.create().texOffs(0, 95).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.2321F, -0.5F, 0.0F, 0.0F, 0.5236F));

		PartDefinition cube_r48 = bone8.addOrReplaceChild("cube_r48", CubeListBuilder.create().texOffs(88, 8).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1467F, 2.8883F, -0.5F, 0.0F, 0.0F, 0.2618F));

		PartDefinition bone9 = ice.addOrReplaceChild("bone9", CubeListBuilder.create(), PartPose.offsetAndRotation(-4.0F, -7.5F, 4.5F, 0.0F, 0.3491F, 0.0F));

		PartDefinition cube_r49 = bone9.addOrReplaceChild("cube_r49", CubeListBuilder.create().texOffs(14, 91).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.629F, 1.5F, 0.9564F, 0.0F, -0.2618F, 0.0F));

		PartDefinition cube_r50 = bone9.addOrReplaceChild("cube_r50", CubeListBuilder.create().texOffs(0, 91).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8879F, 1.5F, -1.9223F, 0.0F, 0.2618F, 0.0F));

		PartDefinition cube_r51 = bone9.addOrReplaceChild("cube_r51", CubeListBuilder.create().texOffs(88, 31).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3702F, 0.0095F, -0.5F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r52 = bone9.addOrReplaceChild("cube_r52", CubeListBuilder.create().texOffs(64, 95).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.5F, -0.366F, 0.0F, 0.5236F, 0.0F));

		PartDefinition cube_r53 = bone9.addOrReplaceChild("cube_r53", CubeListBuilder.create().texOffs(48, 95).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, -0.5F, 0.0F, -0.5236F, 0.0F));

		PartDefinition cube_r54 = bone9.addOrReplaceChild("cube_r54", CubeListBuilder.create().texOffs(40, 95).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.366F, -0.5F, 0.0F, 0.0F, -0.5236F));

		PartDefinition cube_r55 = bone9.addOrReplaceChild("cube_r55", CubeListBuilder.create().texOffs(32, 95).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.2321F, -0.5F, 0.0F, 0.0F, 0.5236F));

		PartDefinition cube_r56 = bone9.addOrReplaceChild("cube_r56", CubeListBuilder.create().texOffs(88, 29).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1467F, 2.8883F, -0.5F, 0.0F, 0.0F, 0.2618F));

		PartDefinition bone10 = bone9.addOrReplaceChild("bone10", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.7854F, 0.0F, 0.0F));

		PartDefinition cube_r57 = bone10.addOrReplaceChild("cube_r57", CubeListBuilder.create().texOffs(42, 91).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.629F, 1.5F, 0.9564F, 0.0F, -0.2618F, 0.0F));

		PartDefinition cube_r58 = bone10.addOrReplaceChild("cube_r58", CubeListBuilder.create().texOffs(28, 91).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8879F, 1.5F, -1.9223F, 0.0F, 0.2618F, 0.0F));

		PartDefinition cube_r59 = bone10.addOrReplaceChild("cube_r59", CubeListBuilder.create().texOffs(88, 35).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3702F, 0.0095F, -0.5F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r60 = bone10.addOrReplaceChild("cube_r60", CubeListBuilder.create().texOffs(96, 74).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.5F, -0.366F, 0.0F, 0.5236F, 0.0F));

		PartDefinition cube_r61 = bone10.addOrReplaceChild("cube_r61", CubeListBuilder.create().texOffs(96, 72).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, -0.5F, 0.0F, -0.5236F, 0.0F));

		PartDefinition cube_r62 = bone10.addOrReplaceChild("cube_r62", CubeListBuilder.create().texOffs(72, 96).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.366F, -0.5F, 0.0F, 0.0F, -0.5236F));

		PartDefinition cube_r63 = bone10.addOrReplaceChild("cube_r63", CubeListBuilder.create().texOffs(96, 61).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.2321F, -0.5F, 0.0F, 0.0F, 0.5236F));

		PartDefinition cube_r64 = bone10.addOrReplaceChild("cube_r64", CubeListBuilder.create().texOffs(88, 33).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1467F, 2.8883F, -0.5F, 0.0F, 0.0F, 0.2618F));

		PartDefinition bone11 = ice.addOrReplaceChild("bone11", CubeListBuilder.create(), PartPose.offsetAndRotation(-4.0F, -3.5F, 4.5F, 0.0F, 0.1745F, -0.3491F));

		PartDefinition cube_r65 = bone11.addOrReplaceChild("cube_r65", CubeListBuilder.create().texOffs(92, 2).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.629F, 1.5F, 0.9564F, 0.0F, -0.2618F, 0.0F));

		PartDefinition cube_r66 = bone11.addOrReplaceChild("cube_r66", CubeListBuilder.create().texOffs(92, 0).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8879F, 1.5F, -1.9223F, 0.0F, 0.2618F, 0.0F));

		PartDefinition cube_r67 = bone11.addOrReplaceChild("cube_r67", CubeListBuilder.create().texOffs(88, 39).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3702F, 0.0095F, -0.5F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r68 = bone11.addOrReplaceChild("cube_r68", CubeListBuilder.create().texOffs(88, 96).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.5F, -0.366F, 0.0F, 0.5236F, 0.0F));

		PartDefinition cube_r69 = bone11.addOrReplaceChild("cube_r69", CubeListBuilder.create().texOffs(80, 96).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, -0.5F, 0.0F, -0.5236F, 0.0F));

		PartDefinition cube_r70 = bone11.addOrReplaceChild("cube_r70", CubeListBuilder.create().texOffs(24, 37).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.366F, -0.5F, 0.0F, 0.0F, -0.5236F));

		PartDefinition cube_r71 = bone11.addOrReplaceChild("cube_r71", CubeListBuilder.create().texOffs(98, 16).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.232F, -0.5F, 0.0F, 0.0F, 0.5236F));

		PartDefinition cube_r72 = bone11.addOrReplaceChild("cube_r72", CubeListBuilder.create().texOffs(88, 37).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1467F, 2.8883F, -0.5F, 0.0F, 0.0F, 0.2618F));

		PartDefinition bone12 = bone11.addOrReplaceChild("bone12", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.7854F, 0.0F, 0.0F));

		PartDefinition cube_r73 = bone12.addOrReplaceChild("cube_r73", CubeListBuilder.create().texOffs(92, 43).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.629F, 1.5F, 0.9564F, 0.0F, -0.2618F, 0.0F));

		PartDefinition cube_r74 = bone12.addOrReplaceChild("cube_r74", CubeListBuilder.create().texOffs(92, 4).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8879F, 1.5F, -1.9223F, 0.0F, 0.2618F, 0.0F));

		PartDefinition cube_r75 = bone12.addOrReplaceChild("cube_r75", CubeListBuilder.create().texOffs(60, 88).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3702F, 0.0095F, -0.5F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r76 = bone12.addOrReplaceChild("cube_r76", CubeListBuilder.create().texOffs(0, 97).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.5F, -0.366F, 0.0F, 0.5236F, 0.0F));

		PartDefinition cube_r77 = bone12.addOrReplaceChild("cube_r77", CubeListBuilder.create().texOffs(96, 96).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, -0.5F, 0.0F, -0.5236F, 0.0F));

		PartDefinition cube_r78 = bone12.addOrReplaceChild("cube_r78", CubeListBuilder.create().texOffs(74, 64).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.366F, -0.5F, 0.0F, 0.0F, -0.5236F));

		PartDefinition cube_r79 = bone12.addOrReplaceChild("cube_r79", CubeListBuilder.create().texOffs(68, 98).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.232F, -0.5F, 0.0F, 0.0F, 0.5236F));

		PartDefinition cube_r80 = bone12.addOrReplaceChild("cube_r80", CubeListBuilder.create().texOffs(88, 41).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1467F, 2.8883F, -0.5F, 0.0F, 0.0F, 0.2618F));

		PartDefinition bone13 = ice.addOrReplaceChild("bone13", CubeListBuilder.create(), PartPose.offsetAndRotation(4.0F, -3.5F, 4.5F, 0.0F, 2.9671F, 0.3491F));

		PartDefinition cube_r81 = bone13.addOrReplaceChild("cube_r81", CubeListBuilder.create().texOffs(14, 89).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.629F, 1.5F, 0.9564F, 0.0F, -0.2618F, 0.0F));

		PartDefinition cube_r82 = bone13.addOrReplaceChild("cube_r82", CubeListBuilder.create().texOffs(0, 89).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8879F, 1.5F, -1.9223F, 0.0F, 0.2618F, 0.0F));

		PartDefinition cube_r83 = bone13.addOrReplaceChild("cube_r83", CubeListBuilder.create().texOffs(88, 88).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3702F, 0.0095F, -0.5F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r84 = bone13.addOrReplaceChild("cube_r84", CubeListBuilder.create().texOffs(16, 97).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.5F, -0.366F, 0.0F, 0.5236F, 0.0F));

		PartDefinition cube_r85 = bone13.addOrReplaceChild("cube_r85", CubeListBuilder.create().texOffs(8, 97).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, -0.5F, 0.0F, -0.5236F, 0.0F));

		PartDefinition cube_r86 = bone13.addOrReplaceChild("cube_r86", CubeListBuilder.create().texOffs(92, 59).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.366F, -0.5F, 0.0F, 0.0F, -0.5236F));

		PartDefinition cube_r87 = bone13.addOrReplaceChild("cube_r87", CubeListBuilder.create().texOffs(76, 98).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.232F, -0.5F, 0.0F, 0.0F, 0.5236F));

		PartDefinition cube_r88 = bone13.addOrReplaceChild("cube_r88", CubeListBuilder.create().texOffs(74, 88).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1467F, 2.8883F, -0.5F, 0.0F, 0.0F, 0.2618F));

		PartDefinition bone14 = bone13.addOrReplaceChild("bone14", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.7854F, 0.0F, 0.0F));

		PartDefinition cube_r89 = bone14.addOrReplaceChild("cube_r89", CubeListBuilder.create().texOffs(90, 48).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.629F, 1.5F, 0.9564F, 0.0F, -0.2618F, 0.0F));

		PartDefinition cube_r90 = bone14.addOrReplaceChild("cube_r90", CubeListBuilder.create().texOffs(90, 46).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8879F, 1.5F, -1.9223F, 0.0F, 0.2618F, 0.0F));

		PartDefinition cube_r91 = bone14.addOrReplaceChild("cube_r91", CubeListBuilder.create().texOffs(42, 89).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3702F, 0.0095F, -0.5F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r92 = bone14.addOrReplaceChild("cube_r92", CubeListBuilder.create().texOffs(32, 97).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.5F, -0.366F, 0.0F, 0.5236F, 0.0F));

		PartDefinition cube_r93 = bone14.addOrReplaceChild("cube_r93", CubeListBuilder.create().texOffs(24, 97).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, -0.5F, 0.0F, -0.5236F, 0.0F));

		PartDefinition cube_r94 = bone14.addOrReplaceChild("cube_r94", CubeListBuilder.create().texOffs(74, 92).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.366F, -0.5F, 0.0F, 0.0F, -0.5236F));

		PartDefinition cube_r95 = bone14.addOrReplaceChild("cube_r95", CubeListBuilder.create().texOffs(84, 98).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.232F, -0.5F, 0.0F, 0.0F, 0.5236F));

		PartDefinition cube_r96 = bone14.addOrReplaceChild("cube_r96", CubeListBuilder.create().texOffs(28, 89).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1467F, 2.8883F, -0.5F, 0.0F, 0.0F, 0.2618F));

		PartDefinition bone16 = body.addOrReplaceChild("bone16", CubeListBuilder.create().texOffs(4, 99).addBox(-1.0F, -11.0F, -3.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r97 = bone16.addOrReplaceChild("cube_r97", CubeListBuilder.create().texOffs(30, 99).addBox(-0.5F, -3.866F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.134F, -9.5F, -3.0F, 0.0F, 0.0F, -0.5236F));

		PartDefinition cube_r98 = bone16.addOrReplaceChild("cube_r98", CubeListBuilder.create().texOffs(26, 99).addBox(0.0F, -3.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.134F, -10.5F, -3.0F, 0.0F, 0.0F, 0.5236F));

		PartDefinition cube_r99 = bone16.addOrReplaceChild("cube_r99", CubeListBuilder.create().texOffs(62, 99).addBox(-1.0F, -2.0F, 0.25F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6237F, -7.4626F, -3.0F, 0.0F, 0.0F, -0.3491F));

		PartDefinition cube_r100 = bone16.addOrReplaceChild("cube_r100", CubeListBuilder.create().texOffs(16, 79).addBox(-1.0F, -2.0F, 0.25F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.684F, -7.1206F, -3.0F, 0.0F, 0.0F, 0.3491F));

		PartDefinition head = Cirno.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 21).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -24.0F, 0.0F));

		PartDefinition hear = head.addOrReplaceChild("hear", CubeListBuilder.create().texOffs(32, 21).addBox(-5.5F, -10.5F, -7.5F, 9.0F, 0.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(46, 82).addBox(-5.5F, -10.5F, -7.5F, 9.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(72, 6).addBox(-2.5F, -7.5F, -7.5F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(32, 72).addBox(-1.5F, -6.5F, -7.5F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(64, 58).addBox(-5.5F, -7.5F, -7.5F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(68, 58).addBox(1.5F, -7.5F, -7.5F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(68, 7).addBox(2.5F, -6.5F, -7.5F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(30, 39).addBox(1.5F, -3.5F, -7.5F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(68, 11).addBox(-5.5F, -6.5F, -7.5F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(18, 75).addBox(-5.5F, -10.5F, 1.5F, 9.0F, 9.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(54, 43).addBox(-2.5F, -1.5F, 1.5F, 5.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(24, 39).addBox(-1.5F, -0.5F, 1.5F, 3.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(46, 44).addBox(-5.5F, -10.5F, -7.5F, 0.0F, 6.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(68, 19).addBox(-5.5F, -4.5F, -7.5F, 0.0F, 2.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(64, 52).addBox(-5.5F, -2.5F, -3.5F, 0.0F, 1.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(0, 53).addBox(3.5F, -10.5F, -7.5F, 0.0F, 6.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(44, 56).addBox(3.5F, -4.5F, -7.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(82, 64).addBox(3.5F, -4.5F, -4.5F, 0.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(30, 84).addBox(3.5F, -2.5F, -1.5F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(1.0F, 2.0F, 3.0F));

		PartDefinition bone17 = head.addOrReplaceChild("bone17", CubeListBuilder.create().texOffs(0, 0).addBox(-5.0F, -11.0F, -5.0F, 10.0F, 2.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(32, 30).addBox(-5.0F, -13.0F, -3.0F, 8.0F, 2.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(40, 7).addBox(-6.0F, -14.0F, -1.0F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(50, 59).addBox(-6.0F, -15.0F, 0.0F, 6.0F, 1.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(72, 0).addBox(-7.0F, -16.0F, 2.0F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(0, 79).addBox(-8.0F, -19.0F, 4.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(74, 61).addBox(-5.0F, -9.0F, -6.0F, 10.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(64, 77).addBox(-5.0F, -9.0F, 5.0F, 10.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(24, 44).addBox(5.0F, -9.0F, -5.0F, 1.0F, 2.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(24, 44).addBox(-6.0F, -9.0F, -5.0F, 1.0F, 2.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition bone15 = head.addOrReplaceChild("bone15", CubeListBuilder.create().texOffs(1, 1).addBox(-1.0F, -1.0F, -4.3F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(2, 1).addBox(-2.0F, -1.0F, -4.3F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(2, 1).addBox(-3.0F, -1.0F, -4.3F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(2, 1).addBox(2.0F, -1.0F, -4.3F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(2, 1).addBox(1.0F, -1.0F, -4.3F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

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

		this.head.yRot = netHeadYaw * ((float)Math.PI / 180F);
		this.head.xRot = headPitch * ((float)Math.PI / 180F);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		Cirno.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}