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


public class CirnoModel<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("textures", "cirno"), "main");
	public final ModelPart Cirno;
	public final ModelPart left_leg;
	public final ModelPart right_leg;
	public final ModelPart left_arm;
	public final ModelPart right_arm;
	public final ModelPart body;
	private final ModelPart bone;
	private final ModelPart bone2;
	private final ModelPart ice;
	public final ModelPart bone3;
	private final ModelPart bone4;
	public final ModelPart bone5;
	private final ModelPart bone6;
	public final ModelPart bone7;
	private final ModelPart bone8;
	public final ModelPart bone9;
	private final ModelPart bone10;
	public final ModelPart bone11;
	private final ModelPart bone12;
	public final ModelPart bone13;
	private final ModelPart bone14;
	private final ModelPart bone16;
	private final ModelPart head;
	private final ModelPart hear;
	private final ModelPart bone15;

	public CirnoModel(ModelPart root) {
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
		this.bone15 = this.head.getChild("bone15");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition Cirno = partdefinition.addOrReplaceChild("Cirno", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition left_leg = Cirno.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(50, 38).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, -12.0F, 0.0F));

		PartDefinition right_leg = Cirno.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(18, 53).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, -12.0F, 0.0F));

		PartDefinition left_arm = Cirno.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(34, 53).addBox(-1.0F, -1.0F, -2.0F, 3.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(5.0F, -23.0F, 0.0F));

		PartDefinition right_arm = Cirno.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(48, 54).addBox(-2.0F, -1.0F, -2.0F, 3.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-5.0F, -23.0F, 0.0F));

		PartDefinition body = Cirno.addOrReplaceChild("body", CubeListBuilder.create().texOffs(32, 9).addBox(-4.0F, -12.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -12.0F, 0.0F));

		PartDefinition bone = body.addOrReplaceChild("bone", CubeListBuilder.create().texOffs(62, 29).addBox(-4.5F, -8.5F, -2.5F, 9.0F, 9.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(66, 38).addBox(4.5F, -8.5F, -2.5F, 0.0F, 9.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(0, 67).addBox(-4.5F, -8.5F, -2.5F, 0.0F, 9.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(62, 54).addBox(-4.5F, -9.5F, 2.5F, 9.0F, 10.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(18, 89).addBox(2.5F, -12.5F, -2.5F, 2.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(42, 89).addBox(2.5F, -12.5F, 2.5F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(46, 89).addBox(-4.5F, -12.5F, 2.5F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(40, 3).addBox(-4.5F, -12.5F, -2.5F, 2.0F, 0.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(36, 70).addBox(2.5F, -12.5F, -2.5F, 2.0F, 0.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(22, 89).addBox(-4.5F, -12.5F, -2.5F, 2.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition bone2 = body.addOrReplaceChild("bone2", CubeListBuilder.create().texOffs(0, 34).addBox(-5.0F, 0.0F, -3.0F, 10.0F, 1.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(0, 0).addBox(-6.0F, 4.5F, -4.0F, 12.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(36, 29).addBox(-6.0F, 1.0F, -4.0F, 12.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(18, 41).addBox(5.0F, 1.0F, -3.0F, 1.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(10, 69).addBox(-6.0F, 1.0F, -3.0F, 1.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(40, 0).addBox(-6.0F, 1.0F, 3.0F, 12.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(32, 34).addBox(-7.0F, 3.0F, -5.0F, 14.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 56).addBox(-7.0F, 3.0F, -4.0F, 1.0F, 3.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(56, 3).addBox(6.0F, 3.0F, -4.0F, 1.0F, 3.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(36, 25).addBox(-7.0F, 3.0F, 4.0F, 14.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition ice = body.addOrReplaceChild("ice", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition bone3 = ice.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offsetAndRotation(-5.0F, -10.5F, 4.5F, 0.0F, 0.5236F, 0.7854F));

		PartDefinition cube_r1 = bone3.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(34, 79).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.629F, 1.5F, 0.9564F, 0.0F, -0.2618F, 0.0F));

		PartDefinition cube_r2 = bone3.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(20, 79).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8879F, 1.5F, -1.9223F, 0.0F, 0.2618F, 0.0F));

		PartDefinition cube_r3 = bone3.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(18, 49).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3702F, 0.0095F, -0.5F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r4 = bone3.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(60, 81).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.5F, -0.366F, 0.0F, 0.5236F, 0.0F));

		PartDefinition cube_r5 = bone3.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(52, 81).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, -0.5F, 0.0F, -0.5236F, 0.0F));

		PartDefinition cube_r6 = bone3.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(44, 81).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.366F, -0.5F, 0.0F, 0.0F, -0.5236F));

		PartDefinition cube_r7 = bone3.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(36, 81).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.2321F, -0.5F, 0.0F, 0.0F, 0.5236F));

		PartDefinition cube_r8 = bone3.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(36, 32).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1467F, 2.8883F, -0.5F, 0.0F, 0.0F, 0.2618F));

		PartDefinition bone4 = bone3.addOrReplaceChild("bone4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.7854F, 0.0F, 0.0F));

		PartDefinition cube_r9 = bone4.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(62, 79).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.629F, 1.5F, 0.9564F, 0.0F, -0.2618F, 0.0F));

		PartDefinition cube_r10 = bone4.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(48, 79).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8879F, 1.5F, -1.9223F, 0.0F, 0.2618F, 0.0F));

		PartDefinition cube_r11 = bone4.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(66, 25).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3702F, 0.0095F, -0.5F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r12 = bone4.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(28, 83).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.5F, -0.366F, 0.0F, 0.5236F, 0.0F));

		PartDefinition cube_r13 = bone4.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(20, 83).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, -0.5F, 0.0F, -0.5236F, 0.0F));

		PartDefinition cube_r14 = bone4.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(76, 81).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.366F, -0.5F, 0.0F, 0.0F, -0.5236F));

		PartDefinition cube_r15 = bone4.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(68, 81).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.2321F, -0.5F, 0.0F, 0.0F, 0.5236F));

		PartDefinition cube_r16 = bone4.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(18, 51).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1467F, 2.8883F, -0.5F, 0.0F, 0.0F, 0.2618F));

		PartDefinition bone5 = ice.addOrReplaceChild("bone5", CubeListBuilder.create(), PartPose.offsetAndRotation(5.0F, -10.5F, 4.5F, 0.0F, 2.618F, -0.7854F));

		PartDefinition cube_r17 = bone5.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(64, 73).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.629F, 1.5F, 0.9564F, 0.0F, -0.2618F, 0.0F));

		PartDefinition cube_r18 = bone5.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(50, 73).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8878F, 1.5F, -1.9223F, 0.0F, 0.2618F, 0.0F));

		PartDefinition cube_r19 = bone5.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(66, 52).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3702F, 0.0095F, -0.5F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r20 = bone5.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(60, 83).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.5F, -0.366F, 0.0F, 0.5236F, 0.0F));

		PartDefinition cube_r21 = bone5.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(52, 83).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, -0.5F, 0.0F, -0.5236F, 0.0F));

		PartDefinition cube_r22 = bone5.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(44, 83).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.366F, -0.5F, 0.0F, 0.0F, -0.5236F));

		PartDefinition cube_r23 = bone5.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(36, 83).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.2321F, -0.5F, 0.0F, 0.0F, 0.5236F));

		PartDefinition cube_r24 = bone5.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(66, 27).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1467F, 2.8883F, -0.5F, 0.0F, 0.0F, 0.2618F));

		PartDefinition bone6 = bone5.addOrReplaceChild("bone6", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.7854F, 0.0F, 0.0F));

		PartDefinition cube_r25 = bone6.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(74, 9).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.629F, 1.5F, 0.9564F, 0.0F, -0.2618F, 0.0F));

		PartDefinition cube_r26 = bone6.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(74, 7).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8878F, 1.5F, -1.9223F, 0.0F, 0.2618F, 0.0F));

		PartDefinition cube_r27 = bone6.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(74, 5).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3702F, 0.0095F, -0.5F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r28 = bone6.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(84, 0).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.5F, -0.366F, 0.0F, 0.5236F, 0.0F));

		PartDefinition cube_r29 = bone6.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(0, 84).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, -0.5F, 0.0F, -0.5236F, 0.0F));

		PartDefinition cube_r30 = bone6.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(76, 83).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.366F, -0.5F, 0.0F, 0.0F, -0.5236F));

		PartDefinition cube_r31 = bone6.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(68, 83).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.2321F, -0.5F, 0.0F, 0.0F, 0.5236F));

		PartDefinition cube_r32 = bone6.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(74, 3).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1467F, 2.8883F, -0.5F, 0.0F, 0.0F, 0.2618F));

		PartDefinition bone7 = ice.addOrReplaceChild("bone7", CubeListBuilder.create(), PartPose.offsetAndRotation(4.0F, -7.5F, 4.5F, 0.0F, 2.7925F, 0.0F));

		PartDefinition cube_r33 = bone7.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(74, 17).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.629F, 1.5F, 0.9564F, 0.0F, -0.2618F, 0.0F));

		PartDefinition cube_r34 = bone7.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(74, 15).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8879F, 1.5F, -1.9223F, 0.0F, 0.2618F, 0.0F));

		PartDefinition cube_r35 = bone7.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(74, 13).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3702F, 0.0095F, -0.5F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r36 = bone7.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(16, 85).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.5F, -0.366F, 0.0F, 0.5236F, 0.0F));

		PartDefinition cube_r37 = bone7.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(8, 85).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, -0.5F, 0.0F, -0.5236F, 0.0F));

		PartDefinition cube_r38 = bone7.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(84, 83).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.366F, -0.5F, 0.0F, 0.0F, -0.5236F));

		PartDefinition cube_r39 = bone7.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(84, 81).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.2321F, -0.5F, 0.0F, 0.0F, 0.5236F));

		PartDefinition cube_r40 = bone7.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(74, 11).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1467F, 2.8883F, -0.5F, 0.0F, 0.0F, 0.2618F));

		PartDefinition bone8 = bone7.addOrReplaceChild("bone8", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.7854F, 0.0F, 0.0F));

		PartDefinition cube_r41 = bone8.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(36, 75).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.629F, 1.5F, 0.9564F, 0.0F, -0.2618F, 0.0F));

		PartDefinition cube_r42 = bone8.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(74, 23).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8879F, 1.5F, -1.9223F, 0.0F, 0.2618F, 0.0F));

		PartDefinition cube_r43 = bone8.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(74, 21).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3702F, 0.0095F, -0.5F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r44 = bone8.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(48, 85).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.5F, -0.366F, 0.0F, 0.5236F, 0.0F));

		PartDefinition cube_r45 = bone8.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(40, 85).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, -0.5F, 0.0F, -0.5236F, 0.0F));

		PartDefinition cube_r46 = bone8.addOrReplaceChild("cube_r46", CubeListBuilder.create().texOffs(32, 85).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.366F, -0.5F, 0.0F, 0.0F, -0.5236F));

		PartDefinition cube_r47 = bone8.addOrReplaceChild("cube_r47", CubeListBuilder.create().texOffs(24, 85).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.2321F, -0.5F, 0.0F, 0.0F, 0.5236F));

		PartDefinition cube_r48 = bone8.addOrReplaceChild("cube_r48", CubeListBuilder.create().texOffs(74, 19).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1467F, 2.8883F, -0.5F, 0.0F, 0.0F, 0.2618F));

		PartDefinition bone9 = ice.addOrReplaceChild("bone9", CubeListBuilder.create(), PartPose.offsetAndRotation(-4.0F, -7.5F, 4.5F, 0.0F, 0.3491F, 0.0F));

		PartDefinition cube_r49 = bone9.addOrReplaceChild("cube_r49", CubeListBuilder.create().texOffs(80, 25).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.629F, 1.5F, 0.9564F, 0.0F, -0.2618F, 0.0F));

		PartDefinition cube_r50 = bone9.addOrReplaceChild("cube_r50", CubeListBuilder.create().texOffs(76, 79).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8879F, 1.5F, -1.9223F, 0.0F, 0.2618F, 0.0F));

		PartDefinition cube_r51 = bone9.addOrReplaceChild("cube_r51", CubeListBuilder.create().texOffs(64, 75).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3702F, 0.0095F, -0.5F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r52 = bone9.addOrReplaceChild("cube_r52", CubeListBuilder.create().texOffs(80, 85).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.5F, -0.366F, 0.0F, 0.5236F, 0.0F));

		PartDefinition cube_r53 = bone9.addOrReplaceChild("cube_r53", CubeListBuilder.create().texOffs(72, 85).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, -0.5F, 0.0F, -0.5236F, 0.0F));

		PartDefinition cube_r54 = bone9.addOrReplaceChild("cube_r54", CubeListBuilder.create().texOffs(64, 85).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.366F, -0.5F, 0.0F, 0.0F, -0.5236F));

		PartDefinition cube_r55 = bone9.addOrReplaceChild("cube_r55", CubeListBuilder.create().texOffs(56, 85).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.2321F, -0.5F, 0.0F, 0.0F, 0.5236F));

		PartDefinition cube_r56 = bone9.addOrReplaceChild("cube_r56", CubeListBuilder.create().texOffs(50, 75).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1467F, 2.8883F, -0.5F, 0.0F, 0.0F, 0.2618F));

		PartDefinition bone10 = bone9.addOrReplaceChild("bone10", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.7854F, 0.0F, 0.0F));

		PartDefinition cube_r57 = bone10.addOrReplaceChild("cube_r57", CubeListBuilder.create().texOffs(80, 29).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.629F, 1.5F, 0.9564F, 0.0F, -0.2618F, 0.0F));

		PartDefinition cube_r58 = bone10.addOrReplaceChild("cube_r58", CubeListBuilder.create().texOffs(80, 27).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8879F, 1.5F, -1.9223F, 0.0F, 0.2618F, 0.0F));

		PartDefinition cube_r59 = bone10.addOrReplaceChild("cube_r59", CubeListBuilder.create().texOffs(76, 40).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3702F, 0.0095F, -0.5F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r60 = bone10.addOrReplaceChild("cube_r60", CubeListBuilder.create().texOffs(24, 87).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.5F, -0.366F, 0.0F, 0.5236F, 0.0F));

		PartDefinition cube_r61 = bone10.addOrReplaceChild("cube_r61", CubeListBuilder.create().texOffs(16, 87).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, -0.5F, 0.0F, -0.5236F, 0.0F));

		PartDefinition cube_r62 = bone10.addOrReplaceChild("cube_r62", CubeListBuilder.create().texOffs(8, 87).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.366F, -0.5F, 0.0F, 0.0F, -0.5236F));

		PartDefinition cube_r63 = bone10.addOrReplaceChild("cube_r63", CubeListBuilder.create().texOffs(0, 86).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.2321F, -0.5F, 0.0F, 0.0F, 0.5236F));

		PartDefinition cube_r64 = bone10.addOrReplaceChild("cube_r64", CubeListBuilder.create().texOffs(76, 38).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1467F, 2.8883F, -0.5F, 0.0F, 0.0F, 0.2618F));

		PartDefinition bone11 = ice.addOrReplaceChild("bone11", CubeListBuilder.create(), PartPose.offsetAndRotation(-4.0F, -3.5F, 4.5F, 0.0F, 0.1745F, -0.3491F));

		PartDefinition cube_r65 = bone11.addOrReplaceChild("cube_r65", CubeListBuilder.create().texOffs(80, 33).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.629F, 1.5F, 0.9564F, 0.0F, -0.2618F, 0.0F));

		PartDefinition cube_r66 = bone11.addOrReplaceChild("cube_r66", CubeListBuilder.create().texOffs(80, 31).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8879F, 1.5F, -1.9223F, 0.0F, 0.2618F, 0.0F));

		PartDefinition cube_r67 = bone11.addOrReplaceChild("cube_r67", CubeListBuilder.create().texOffs(76, 44).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3702F, 0.0095F, -0.5F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r68 = bone11.addOrReplaceChild("cube_r68", CubeListBuilder.create().texOffs(40, 87).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.5F, -0.366F, 0.0F, 0.5236F, 0.0F));

		PartDefinition cube_r69 = bone11.addOrReplaceChild("cube_r69", CubeListBuilder.create().texOffs(32, 87).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, -0.5F, 0.0F, -0.5236F, 0.0F));

		PartDefinition cube_r70 = bone11.addOrReplaceChild("cube_r70", CubeListBuilder.create().texOffs(10, 67).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.366F, -0.5F, 0.0F, 0.0F, -0.5236F));

		PartDefinition cube_r71 = bone11.addOrReplaceChild("cube_r71", CubeListBuilder.create().texOffs(88, 20).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.232F, -0.5F, 0.0F, 0.0F, 0.5236F));

		PartDefinition cube_r72 = bone11.addOrReplaceChild("cube_r72", CubeListBuilder.create().texOffs(76, 42).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1467F, 2.8883F, -0.5F, 0.0F, 0.0F, 0.2618F));

		PartDefinition bone12 = bone11.addOrReplaceChild("bone12", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.7854F, 0.0F, 0.0F));

		PartDefinition cube_r73 = bone12.addOrReplaceChild("cube_r73", CubeListBuilder.create().texOffs(80, 52).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.629F, 1.5F, 0.9564F, 0.0F, -0.2618F, 0.0F));

		PartDefinition cube_r74 = bone12.addOrReplaceChild("cube_r74", CubeListBuilder.create().texOffs(80, 35).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8879F, 1.5F, -1.9223F, 0.0F, 0.2618F, 0.0F));

		PartDefinition cube_r75 = bone12.addOrReplaceChild("cube_r75", CubeListBuilder.create().texOffs(76, 48).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3702F, 0.0095F, -0.5F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r76 = bone12.addOrReplaceChild("cube_r76", CubeListBuilder.create().texOffs(56, 87).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.5F, -0.366F, 0.0F, 0.5236F, 0.0F));

		PartDefinition cube_r77 = bone12.addOrReplaceChild("cube_r77", CubeListBuilder.create().texOffs(48, 87).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, -0.5F, 0.0F, -0.5236F, 0.0F));

		PartDefinition cube_r78 = bone12.addOrReplaceChild("cube_r78", CubeListBuilder.create().texOffs(80, 71).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.366F, -0.5F, 0.0F, 0.0F, -0.5236F));

		PartDefinition cube_r79 = bone12.addOrReplaceChild("cube_r79", CubeListBuilder.create().texOffs(88, 22).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.232F, -0.5F, 0.0F, 0.0F, 0.5236F));

		PartDefinition cube_r80 = bone12.addOrReplaceChild("cube_r80", CubeListBuilder.create().texOffs(76, 46).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1467F, 2.8883F, -0.5F, 0.0F, 0.0F, 0.2618F));

		PartDefinition bone13 = ice.addOrReplaceChild("bone13", CubeListBuilder.create(), PartPose.offsetAndRotation(4.0F, -3.5F, 4.5F, 0.0F, 2.9671F, 0.3491F));

		PartDefinition cube_r81 = bone13.addOrReplaceChild("cube_r81", CubeListBuilder.create().texOffs(38, 77).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.629F, 1.5F, 0.9564F, 0.0F, -0.2618F, 0.0F));

		PartDefinition cube_r82 = bone13.addOrReplaceChild("cube_r82", CubeListBuilder.create().texOffs(24, 77).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8879F, 1.5F, -1.9223F, 0.0F, 0.2618F, 0.0F));

		PartDefinition cube_r83 = bone13.addOrReplaceChild("cube_r83", CubeListBuilder.create().texOffs(10, 77).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3702F, 0.0095F, -0.5F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r84 = bone13.addOrReplaceChild("cube_r84", CubeListBuilder.create().texOffs(72, 87).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.5F, -0.366F, 0.0F, 0.5236F, 0.0F));

		PartDefinition cube_r85 = bone13.addOrReplaceChild("cube_r85", CubeListBuilder.create().texOffs(64, 87).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, -0.5F, 0.0F, -0.5236F, 0.0F));

		PartDefinition cube_r86 = bone13.addOrReplaceChild("cube_r86", CubeListBuilder.create().texOffs(80, 77).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.366F, -0.5F, 0.0F, 0.0F, -0.5236F));

		PartDefinition cube_r87 = bone13.addOrReplaceChild("cube_r87", CubeListBuilder.create().texOffs(88, 54).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.232F, -0.5F, 0.0F, 0.0F, 0.5236F));

		PartDefinition cube_r88 = bone13.addOrReplaceChild("cube_r88", CubeListBuilder.create().texOffs(76, 50).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1467F, 2.8883F, -0.5F, 0.0F, 0.0F, 0.2618F));

		PartDefinition bone14 = bone13.addOrReplaceChild("bone14", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.7854F, 0.0F, 0.0F));

		PartDefinition cube_r89 = bone14.addOrReplaceChild("cube_r89", CubeListBuilder.create().texOffs(78, 75).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.629F, 1.5F, 0.9564F, 0.0F, -0.2618F, 0.0F));

		PartDefinition cube_r90 = bone14.addOrReplaceChild("cube_r90", CubeListBuilder.create().texOffs(78, 73).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8879F, 1.5F, -1.9223F, 0.0F, 0.2618F, 0.0F));

		PartDefinition cube_r91 = bone14.addOrReplaceChild("cube_r91", CubeListBuilder.create().texOffs(66, 77).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3702F, 0.0095F, -0.5F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r92 = bone14.addOrReplaceChild("cube_r92", CubeListBuilder.create().texOffs(0, 88).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.5F, -0.366F, 0.0F, 0.5236F, 0.0F));

		PartDefinition cube_r93 = bone14.addOrReplaceChild("cube_r93", CubeListBuilder.create().texOffs(80, 87).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, -0.5F, 0.0F, -0.5236F, 0.0F));

		PartDefinition cube_r94 = bone14.addOrReplaceChild("cube_r94", CubeListBuilder.create().texOffs(20, 81).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.366F, -0.5F, 0.0F, 0.0F, -0.5236F));

		PartDefinition cube_r95 = bone14.addOrReplaceChild("cube_r95", CubeListBuilder.create().texOffs(88, 56).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.232F, -0.5F, 0.0F, 0.0F, 0.5236F));

		PartDefinition cube_r96 = bone14.addOrReplaceChild("cube_r96", CubeListBuilder.create().texOffs(52, 77).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1467F, 2.8883F, -0.5F, 0.0F, 0.0F, 0.2618F));

		PartDefinition bone16 = body.addOrReplaceChild("bone16", CubeListBuilder.create().texOffs(12, 89).addBox(-1.0F, -11.0F, -3.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r97 = bone16.addOrReplaceChild("cube_r97", CubeListBuilder.create().texOffs(38, 89).addBox(-0.5F, -3.866F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.134F, -9.5F, -3.0F, 0.0F, 0.0F, -0.5236F));

		PartDefinition cube_r98 = bone16.addOrReplaceChild("cube_r98", CubeListBuilder.create().texOffs(34, 89).addBox(0.0F, -3.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.134F, -10.5F, -3.0F, 0.0F, 0.0F, 0.5236F));

		PartDefinition cube_r99 = bone16.addOrReplaceChild("cube_r99", CubeListBuilder.create().texOffs(54, 3).addBox(-1.0F, -2.0F, 0.25F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6237F, -7.4626F, -3.0F, 0.0F, 0.0F, -0.3491F));

		PartDefinition cube_r100 = bone16.addOrReplaceChild("cube_r100", CubeListBuilder.create().texOffs(82, 89).addBox(-1.0F, -2.0F, 0.25F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.684F, -7.1206F, -3.0F, 0.0F, 0.0F, 0.3491F));

		PartDefinition head = Cirno.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 9).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -24.0F, 0.0F));

		PartDefinition hear = head.addOrReplaceChild("hear", CubeListBuilder.create().texOffs(0, 25).addBox(-5.5F, -10.5F, -7.5F, 9.0F, 0.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(66, 0).addBox(-5.5F, -10.5F, -7.5F, 9.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(58, 33).addBox(-2.5F, -7.5F, -7.5F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(54, 7).addBox(-1.5F, -6.5F, -7.5F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(50, 33).addBox(-5.5F, -7.5F, -7.5F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(54, 33).addBox(1.5F, -7.5F, -7.5F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(78, 89).addBox(2.5F, -6.5F, -7.5F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(48, 53).addBox(1.5F, -3.5F, -7.5F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(80, 89).addBox(-5.5F, -6.5F, -7.5F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(62, 64).addBox(-5.5F, -10.5F, 1.5F, 9.0F, 9.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(40, 8).addBox(-2.5F, -1.5F, 1.5F, 5.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(50, 8).addBox(-1.5F, -0.5F, 1.5F, 3.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(32, 38).addBox(-5.5F, -10.5F, -7.5F, 0.0F, 6.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(56, 14).addBox(-5.5F, -4.5F, -7.5F, 0.0F, 2.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(10, 79).addBox(-5.5F, -2.5F, -3.5F, 0.0F, 1.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(0, 41).addBox(3.5F, -10.5F, -7.5F, 0.0F, 6.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(60, 70).addBox(3.5F, -4.5F, -7.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(24, 69).addBox(3.5F, -4.5F, -4.5F, 0.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(88, 2).addBox(3.5F, -2.5F, -1.5F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(1.0F, 2.0F, 3.0F));

		PartDefinition bone15 = head.addOrReplaceChild("bone15", CubeListBuilder.create().texOffs(80, 68).addBox(-2.0F, -34.0F, 2.0F, 4.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition cube_r101 = bone15.addOrReplaceChild("cube_r101", CubeListBuilder.create().texOffs(88, 71).addBox(-1.0F, -6.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.3037F, -37.0264F, 3.0F, 0.0F, 0.0F, -1.3963F));

		PartDefinition cube_r102 = bone15.addOrReplaceChild("cube_r102", CubeListBuilder.create().texOffs(62, 89).addBox(-1.0F, -7.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.3037F, -36.0264F, 3.0F, 0.0F, 0.0F, -1.3963F));

		PartDefinition cube_r103 = bone15.addOrReplaceChild("cube_r103", CubeListBuilder.create().texOffs(26, 89).addBox(-1.0F, -8.0F, -1.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.3037F, -35.0264F, 3.0F, 0.0F, 0.0F, -1.3963F));

		PartDefinition cube_r104 = bone15.addOrReplaceChild("cube_r104", CubeListBuilder.create().texOffs(88, 63).addBox(-1.0F, -9.0F, -1.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.3037F, -34.0264F, 3.0F, 0.0F, 0.0F, -1.3963F));

		PartDefinition cube_r105 = bone15.addOrReplaceChild("cube_r105", CubeListBuilder.create().texOffs(88, 58).addBox(-1.0F, -9.0F, -1.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.1301F, -33.0416F, 3.0F, 0.0F, 0.0F, -1.3963F));

		PartDefinition cube_r106 = bone15.addOrReplaceChild("cube_r106", CubeListBuilder.create().texOffs(74, 89).addBox(-1.0F, -7.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.7828F, -35.0719F, 3.0F, 0.0F, 0.0F, 1.3963F));

		PartDefinition cube_r107 = bone15.addOrReplaceChild("cube_r107", CubeListBuilder.create().texOffs(30, 89).addBox(-1.0F, -8.0F, -1.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.3037F, -34.0264F, 3.0F, 0.0F, 0.0F, 1.3963F));

		PartDefinition cube_r108 = bone15.addOrReplaceChild("cube_r108", CubeListBuilder.create().texOffs(8, 89).addBox(-1.0F, -9.0F, -1.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.1301F, -33.0416F, 3.0F, 0.0F, 0.0F, 1.3963F));

		PartDefinition cube_r109 = bone15.addOrReplaceChild("cube_r109", CubeListBuilder.create().texOffs(88, 88).addBox(-1.0F, -9.0F, -1.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.9564F, -32.0567F, 3.0F, 0.0F, 0.0F, 1.3963F));

		PartDefinition cube_r110 = bone15.addOrReplaceChild("cube_r110", CubeListBuilder.create().texOffs(88, 8).addBox(-1.0F, -10.0F, -1.0F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.7828F, -31.0719F, 3.0F, 0.0F, 0.0F, 1.3963F));

		PartDefinition cube_r111 = bone15.addOrReplaceChild("cube_r111", CubeListBuilder.create().texOffs(88, 14).addBox(-1.0F, -10.0F, -1.0F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.9564F, -32.0567F, 3.0F, 0.0F, 0.0F, -1.3963F));

		PartDefinition cube_r112 = bone15.addOrReplaceChild("cube_r112", CubeListBuilder.create().texOffs(80, 61).addBox(-3.0F, -10.0F, -1.0F, 3.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.1603F, -26.4019F, 4.0F, 0.0F, 0.0F, 1.0472F));

		PartDefinition cube_r113 = bone15.addOrReplaceChild("cube_r113", CubeListBuilder.create().texOffs(80, 54).addBox(-3.0F, -10.0F, -1.0F, 3.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.6603F, -29.0F, 4.0F, 0.0F, 0.0F, -1.0472F));

		PartDefinition cube_r114 = bone15.addOrReplaceChild("cube_r114", CubeListBuilder.create().texOffs(70, 89).addBox(-1.0F, -7.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.2945F, -26.9592F, 3.0F, 0.0F, 0.0F, 0.0873F));

		PartDefinition cube_r115 = bone15.addOrReplaceChild("cube_r115", CubeListBuilder.create().texOffs(58, 89).addBox(-1.0F, -7.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.2907F, -27.0464F, 3.0F, 0.0F, 0.0F, -0.0873F));

		PartDefinition cube_r116 = bone15.addOrReplaceChild("cube_r116", CubeListBuilder.create().texOffs(66, 89).addBox(-1.0F, -7.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.8162F, -29.0085F, 3.0F, 0.0F, 0.0F, -0.1745F));

		PartDefinition cube_r117 = bone15.addOrReplaceChild("cube_r117", CubeListBuilder.create().texOffs(54, 89).addBox(-1.0F, -7.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.801F, -28.8349F, 3.0F, 0.0F, 0.0F, 0.1745F));

		PartDefinition cube_r118 = bone15.addOrReplaceChild("cube_r118", CubeListBuilder.create().texOffs(88, 85).addBox(-1.0F, -7.0F, -1.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.9F, -30.6308F, 3.0F, 0.0F, 0.0F, 0.1745F));

		PartDefinition cube_r119 = bone15.addOrReplaceChild("cube_r119", CubeListBuilder.create().texOffs(50, 89).addBox(-1.0F, -7.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.8848F, -30.8045F, 3.0F, 0.0F, 0.0F, -0.1745F));

		PartDefinition cube_r120 = bone15.addOrReplaceChild("cube_r120", CubeListBuilder.create().texOffs(28, 81).addBox(-1.0F, -5.0F, -1.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.8032F, -33.7341F, 3.0F, 0.0F, 0.0F, 0.5236F));

		PartDefinition cube_r121 = bone15.addOrReplaceChild("cube_r121", CubeListBuilder.create().texOffs(88, 6).addBox(-1.0F, -5.0F, -1.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.9372F, -33.2341F, 3.0F, 0.0F, 0.0F, -0.5236F));

		PartDefinition cube_r122 = bone15.addOrReplaceChild("cube_r122", CubeListBuilder.create().texOffs(0, 81).addBox(-1.0F, -5.0F, -1.0F, 4.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.7586F, -33.0842F, 3.0F, 0.0F, 0.0F, 0.8727F));

		PartDefinition cube_r123 = bone15.addOrReplaceChild("cube_r123", CubeListBuilder.create().texOffs(50, 70).addBox(-1.0F, -5.0F, -1.0F, 4.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.473F, -31.5521F, 3.0F, 0.0F, 0.0F, -0.8727F));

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