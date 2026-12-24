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

public class CirnoModelHalloween<T extends Entity> extends EntityModel<T> {
    // This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "cirno_halloween"), "main");
    private final ModelPart Cirno;
    private final ModelPart left_leg;
    private final ModelPart right_leg;
    private final ModelPart left_arm;
    private final ModelPart bone18;
    private final ModelPart right_arm;
    private final ModelPart bone17;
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
    private final ModelPart bone15;

    public CirnoModelHalloween(ModelPart root) {
        this.Cirno = root.getChild("Cirno");
        this.left_leg = this.Cirno.getChild("left_leg");
        this.right_leg = this.Cirno.getChild("right_leg");
        this.left_arm = this.Cirno.getChild("left_arm");
        this.bone18 = this.left_arm.getChild("bone18");
        this.right_arm = this.Cirno.getChild("right_arm");
        this.bone17 = this.right_arm.getChild("bone17");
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

        PartDefinition left_leg = Cirno.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(54, 33).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, -12.0F, 0.0F));

        PartDefinition right_leg = Cirno.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(54, 49).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, -12.0F, 0.0F));

        PartDefinition left_arm = Cirno.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(56, 0).addBox(-1.0F, -1.0F, -2.0F, 3.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(5.0F, -23.0F, 0.0F));

        PartDefinition bone18 = left_arm.addOrReplaceChild("bone18", CubeListBuilder.create().texOffs(70, 33).addBox(0.5F, -3.5F, -0.5F, 0.0F, 9.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(40, 0).addBox(-0.5F, 5.5F, -1.5F, 1.0F, 0.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(70, 47).addBox(-0.5F, 5.5F, -1.5F, 0.0F, 3.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(70, 47).addBox(5.5F, 5.5F, -1.5F, 0.0F, 3.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(88, 0).addBox(-0.5F, 5.5F, -1.5F, 6.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(88, 0).addBox(-0.5F, 5.5F, 5.5F, 6.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(40, 0).addBox(4.5F, 5.5F, -1.5F, 1.0F, 0.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(0, 83).addBox(0.5F, 5.5F, -1.5F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(0, 83).addBox(0.5F, 5.5F, 4.5F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(70, 33).addBox(4.5F, -3.5F, -0.5F, 0.0F, 9.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(80, 0).addBox(0.5F, -3.5F, 4.5F, 4.0F, 9.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(80, 0).addBox(0.5F, -3.5F, -0.5F, 4.0F, 9.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(70, 57).addBox(0.5F, -3.5F, -0.5F, 4.0F, 0.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, 2.0F, -2.0F));

        PartDefinition right_arm = Cirno.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(18, 56).addBox(-2.0F, -1.0F, -2.0F, 3.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-5.0F, -23.0F, 0.0F));

        PartDefinition bone17 = right_arm.addOrReplaceChild("bone17", CubeListBuilder.create().texOffs(70, 33).addBox(0.5F, -3.5F, -0.5F, 0.0F, 9.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(40, 0).addBox(-0.5F, 5.5F, -1.5F, 1.0F, 0.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(70, 47).addBox(-0.5F, 5.5F, -1.5F, 0.0F, 3.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(70, 47).addBox(5.5F, 5.5F, -1.5F, 0.0F, 3.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(88, 0).addBox(-0.5F, 5.5F, -1.5F, 6.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(88, 0).addBox(-0.5F, 5.5F, 5.5F, 6.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(40, 0).addBox(4.5F, 5.5F, -1.5F, 1.0F, 0.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(0, 83).addBox(0.5F, 5.5F, -1.5F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(0, 83).addBox(0.5F, 5.5F, 4.5F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(70, 33).addBox(4.5F, -3.5F, -0.5F, 0.0F, 9.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(80, 0).addBox(0.5F, -3.5F, 4.5F, 4.0F, 9.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(80, 0).addBox(0.5F, -3.5F, -0.5F, 4.0F, 9.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(70, 57).addBox(0.5F, -3.5F, -0.5F, 4.0F, 0.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(-3.0F, 2.0F, -2.0F));

        PartDefinition body = Cirno.addOrReplaceChild("body", CubeListBuilder.create().texOffs(32, 9).addBox(-4.0F, -12.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -12.0F, 0.0F));

        PartDefinition bone = body.addOrReplaceChild("bone", CubeListBuilder.create().texOffs(32, 56).addBox(-4.5F, -10.5F, -2.5F, 9.0F, 11.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(0, 69).addBox(4.5F, -8.5F, -2.5F, 0.0F, 9.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(70, 0).addBox(-4.5F, -8.5F, -2.5F, 0.0F, 9.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(32, 67).addBox(-4.5F, -9.5F, 2.5F, 9.0F, 10.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(50, 39).addBox(2.5F, -12.5F, -2.5F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(50, 62).addBox(2.5F, -12.5F, 2.5F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(70, 62).addBox(-4.5F, -12.5F, 2.5F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(50, 76).addBox(-4.5F, -12.5F, -2.5F, 2.0F, 0.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(24, 77).addBox(2.5F, -12.5F, -2.5F, 2.0F, 0.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(78, 95).addBox(-4.5F, -12.5F, -2.5F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition bone2 = body.addOrReplaceChild("bone2", CubeListBuilder.create().texOffs(18, 34).addBox(-5.0F, 0.0F, -3.0F, 10.0F, 1.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-6.0F, 4.5F, -4.0F, 12.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(56, 16).addBox(-6.0F, 1.0F, -4.0F, 12.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(10, 72).addBox(5.0F, 1.0F, -3.0F, 1.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(74, 62).addBox(-6.0F, 1.0F, -3.0F, 1.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(56, 19).addBox(-6.0F, 1.0F, 3.0F, 12.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(36, 25).addBox(-7.0F, 3.0F, -5.0F, 14.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(0, 58).addBox(-7.0F, 3.0F, -4.0F, 1.0F, 3.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(50, 65).addBox(6.0F, 3.0F, -4.0F, 1.0F, 3.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(36, 29).addBox(-7.0F, 3.0F, 4.0F, 14.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition ice = body.addOrReplaceChild("ice", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition bone3 = ice.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offsetAndRotation(-5.0F, -10.5F, 4.5F, 0.0F, 0.5236F, 0.7854F));

        PartDefinition cube_r1 = bone3.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(82, 85).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.629F, 1.5F, 0.9564F, 0.0F, -0.2618F, 0.0F));

        PartDefinition cube_r2 = bone3.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(68, 85).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8879F, 1.5F, -1.9223F, 0.0F, 0.2618F, 0.0F));

        PartDefinition cube_r3 = bone3.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(70, 14).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3702F, 0.0095F, -0.5F, 0.0F, 0.0F, -0.2618F));

        PartDefinition cube_r4 = bone3.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(88, 63).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.5F, -0.366F, 0.0F, 0.5236F, 0.0F));

        PartDefinition cube_r5 = bone3.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(88, 61).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, -0.5F, 0.0F, -0.5236F, 0.0F));

        PartDefinition cube_r6 = bone3.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(88, 59).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.366F, -0.5F, 0.0F, 0.0F, -0.5236F));

        PartDefinition cube_r7 = bone3.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(88, 57).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.2321F, -0.5F, 0.0F, 0.0F, 0.5236F));

        PartDefinition cube_r8 = bone3.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(40, 7).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1467F, 2.8883F, -0.5F, 0.0F, 0.0F, 0.2618F));

        PartDefinition bone4 = bone3.addOrReplaceChild("bone4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.7854F, 0.0F, 0.0F));

        PartDefinition cube_r9 = bone4.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(14, 86).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.629F, 1.5F, 0.9564F, 0.0F, -0.2618F, 0.0F));

        PartDefinition cube_r10 = bone4.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(0, 86).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8879F, 1.5F, -1.9223F, 0.0F, 0.2618F, 0.0F));

        PartDefinition cube_r11 = bone4.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(10, 80).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3702F, 0.0095F, -0.5F, 0.0F, 0.0F, -0.2618F));

        PartDefinition cube_r12 = bone4.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(88, 83).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.5F, -0.366F, 0.0F, 0.5236F, 0.0F));

        PartDefinition cube_r13 = bone4.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(88, 81).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, -0.5F, 0.0F, -0.5236F, 0.0F));

        PartDefinition cube_r14 = bone4.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(88, 67).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.366F, -0.5F, 0.0F, 0.0F, -0.5236F));

        PartDefinition cube_r15 = bone4.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(88, 65).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.2321F, -0.5F, 0.0F, 0.0F, 0.5236F));

        PartDefinition cube_r16 = bone4.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(80, 9).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1467F, 2.8883F, -0.5F, 0.0F, 0.0F, 0.2618F));

        PartDefinition bone5 = ice.addOrReplaceChild("bone5", CubeListBuilder.create(), PartPose.offsetAndRotation(5.0F, -10.5F, 4.5F, 0.0F, 2.618F, -0.7854F));

        PartDefinition cube_r17 = bone5.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(80, 37).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.629F, 1.5F, 0.9564F, 0.0F, -0.2618F, 0.0F));

        PartDefinition cube_r18 = bone5.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(80, 35).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8878F, 1.5F, -1.9223F, 0.0F, 0.2618F, 0.0F));

        PartDefinition cube_r19 = bone5.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(80, 33).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3702F, 0.0095F, -0.5F, 0.0F, 0.0F, -0.2618F));

        PartDefinition cube_r20 = bone5.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(48, 89).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.5F, -0.366F, 0.0F, 0.5236F, 0.0F));

        PartDefinition cube_r21 = bone5.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(40, 89).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, -0.5F, 0.0F, -0.5236F, 0.0F));

        PartDefinition cube_r22 = bone5.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(32, 89).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.366F, -0.5F, 0.0F, 0.0F, -0.5236F));

        PartDefinition cube_r23 = bone5.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(24, 89).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.2321F, -0.5F, 0.0F, 0.0F, 0.5236F));

        PartDefinition cube_r24 = bone5.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(80, 11).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1467F, 2.8883F, -0.5F, 0.0F, 0.0F, 0.2618F));

        PartDefinition bone6 = bone5.addOrReplaceChild("bone6", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.7854F, 0.0F, 0.0F));

        PartDefinition cube_r25 = bone6.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(80, 45).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.629F, 1.5F, 0.9564F, 0.0F, -0.2618F, 0.0F));

        PartDefinition cube_r26 = bone6.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(80, 43).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8878F, 1.5F, -1.9223F, 0.0F, 0.2618F, 0.0F));

        PartDefinition cube_r27 = bone6.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(80, 41).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3702F, 0.0095F, -0.5F, 0.0F, 0.0F, -0.2618F));

        PartDefinition cube_r28 = bone6.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(16, 90).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.5F, -0.366F, 0.0F, 0.5236F, 0.0F));

        PartDefinition cube_r29 = bone6.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(84, 89).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, -0.5F, 0.0F, -0.5236F, 0.0F));

        PartDefinition cube_r30 = bone6.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(76, 89).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.366F, -0.5F, 0.0F, 0.0F, -0.5236F));

        PartDefinition cube_r31 = bone6.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(68, 89).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.2321F, -0.5F, 0.0F, 0.0F, 0.5236F));

        PartDefinition cube_r32 = bone6.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(80, 39).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1467F, 2.8883F, -0.5F, 0.0F, 0.0F, 0.2618F));

        PartDefinition bone7 = ice.addOrReplaceChild("bone7", CubeListBuilder.create(), PartPose.offsetAndRotation(4.0F, -7.5F, 4.5F, 0.0F, 2.7925F, 0.0F));

        PartDefinition cube_r33 = bone7.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(82, 16).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.629F, 1.5F, 0.9564F, 0.0F, -0.2618F, 0.0F));

        PartDefinition cube_r34 = bone7.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(10, 82).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8879F, 1.5F, -1.9223F, 0.0F, 0.2618F, 0.0F));

        PartDefinition cube_r35 = bone7.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(74, 81).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3702F, 0.0095F, -0.5F, 0.0F, 0.0F, -0.2618F));

        PartDefinition cube_r36 = bone7.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(48, 91).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.5F, -0.366F, 0.0F, 0.5236F, 0.0F));

        PartDefinition cube_r37 = bone7.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(40, 91).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, -0.5F, 0.0F, -0.5236F, 0.0F));

        PartDefinition cube_r38 = bone7.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(32, 91).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.366F, -0.5F, 0.0F, 0.0F, -0.5236F));

        PartDefinition cube_r39 = bone7.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(24, 91).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.2321F, -0.5F, 0.0F, 0.0F, 0.5236F));

        PartDefinition cube_r40 = bone7.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(48, 81).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1467F, 2.8883F, -0.5F, 0.0F, 0.0F, 0.2618F));

        PartDefinition bone8 = bone7.addOrReplaceChild("bone8", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.7854F, 0.0F, 0.0F));

        PartDefinition cube_r41 = bone8.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(48, 83).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.629F, 1.5F, 0.9564F, 0.0F, -0.2618F, 0.0F));

        PartDefinition cube_r42 = bone8.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(24, 82).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8879F, 1.5F, -1.9223F, 0.0F, 0.2618F, 0.0F));

        PartDefinition cube_r43 = bone8.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(82, 20).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3702F, 0.0095F, -0.5F, 0.0F, 0.0F, -0.2618F));

        PartDefinition cube_r44 = bone8.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(88, 91).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.5F, -0.366F, 0.0F, 0.5236F, 0.0F));

        PartDefinition cube_r45 = bone8.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(80, 91).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, -0.5F, 0.0F, -0.5236F, 0.0F));

        PartDefinition cube_r46 = bone8.addOrReplaceChild("cube_r46", CubeListBuilder.create().texOffs(72, 91).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.366F, -0.5F, 0.0F, 0.0F, -0.5236F));

        PartDefinition cube_r47 = bone8.addOrReplaceChild("cube_r47", CubeListBuilder.create().texOffs(64, 91).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.2321F, -0.5F, 0.0F, 0.0F, 0.5236F));

        PartDefinition cube_r48 = bone8.addOrReplaceChild("cube_r48", CubeListBuilder.create().texOffs(82, 18).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1467F, 2.8883F, -0.5F, 0.0F, 0.0F, 0.2618F));

        PartDefinition bone9 = ice.addOrReplaceChild("bone9", CubeListBuilder.create(), PartPose.offsetAndRotation(-4.0F, -7.5F, 4.5F, 0.0F, 0.3491F, 0.0F));

        PartDefinition cube_r49 = bone9.addOrReplaceChild("cube_r49", CubeListBuilder.create().texOffs(86, 75).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.629F, 1.5F, 0.9564F, 0.0F, -0.2618F, 0.0F));

        PartDefinition cube_r50 = bone9.addOrReplaceChild("cube_r50", CubeListBuilder.create().texOffs(86, 73).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8879F, 1.5F, -1.9223F, 0.0F, 0.2618F, 0.0F));

        PartDefinition cube_r51 = bone9.addOrReplaceChild("cube_r51", CubeListBuilder.create().texOffs(0, 84).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3702F, 0.0095F, -0.5F, 0.0F, 0.0F, -0.2618F));

        PartDefinition cube_r52 = bone9.addOrReplaceChild("cube_r52", CubeListBuilder.create().texOffs(92, 89).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.5F, -0.366F, 0.0F, 0.5236F, 0.0F));

        PartDefinition cube_r53 = bone9.addOrReplaceChild("cube_r53", CubeListBuilder.create().texOffs(92, 71).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, -0.5F, 0.0F, -0.5236F, 0.0F));

        PartDefinition cube_r54 = bone9.addOrReplaceChild("cube_r54", CubeListBuilder.create().texOffs(92, 69).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.366F, -0.5F, 0.0F, 0.0F, -0.5236F));

        PartDefinition cube_r55 = bone9.addOrReplaceChild("cube_r55", CubeListBuilder.create().texOffs(16, 92).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.2321F, -0.5F, 0.0F, 0.0F, 0.5236F));

        PartDefinition cube_r56 = bone9.addOrReplaceChild("cube_r56", CubeListBuilder.create().texOffs(74, 83).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1467F, 2.8883F, -0.5F, 0.0F, 0.0F, 0.2618F));

        PartDefinition bone10 = bone9.addOrReplaceChild("bone10", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.7854F, 0.0F, 0.0F));

        PartDefinition cube_r57 = bone10.addOrReplaceChild("cube_r57", CubeListBuilder.create().texOffs(86, 79).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.629F, 1.5F, 0.9564F, 0.0F, -0.2618F, 0.0F));

        PartDefinition cube_r58 = bone10.addOrReplaceChild("cube_r58", CubeListBuilder.create().texOffs(86, 77).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8879F, 1.5F, -1.9223F, 0.0F, 0.2618F, 0.0F));

        PartDefinition cube_r59 = bone10.addOrReplaceChild("cube_r59", CubeListBuilder.create().texOffs(14, 84).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3702F, 0.0095F, -0.5F, 0.0F, 0.0F, -0.2618F));

        PartDefinition cube_r60 = bone10.addOrReplaceChild("cube_r60", CubeListBuilder.create().texOffs(48, 93).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.5F, -0.366F, 0.0F, 0.5236F, 0.0F));

        PartDefinition cube_r61 = bone10.addOrReplaceChild("cube_r61", CubeListBuilder.create().texOffs(40, 93).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, -0.5F, 0.0F, -0.5236F, 0.0F));

        PartDefinition cube_r62 = bone10.addOrReplaceChild("cube_r62", CubeListBuilder.create().texOffs(32, 93).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.366F, -0.5F, 0.0F, 0.0F, -0.5236F));

        PartDefinition cube_r63 = bone10.addOrReplaceChild("cube_r63", CubeListBuilder.create().texOffs(24, 93).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.2321F, -0.5F, 0.0F, 0.0F, 0.5236F));

        PartDefinition cube_r64 = bone10.addOrReplaceChild("cube_r64", CubeListBuilder.create().texOffs(84, 13).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1467F, 2.8883F, -0.5F, 0.0F, 0.0F, 0.2618F));

        PartDefinition bone11 = ice.addOrReplaceChild("bone11", CubeListBuilder.create(), PartPose.offsetAndRotation(-4.0F, -3.5F, 4.5F, 0.0F, 0.1745F, -0.3491F));

        PartDefinition cube_r65 = bone11.addOrReplaceChild("cube_r65", CubeListBuilder.create().texOffs(42, 87).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.629F, 1.5F, 0.9564F, 0.0F, -0.2618F, 0.0F));

        PartDefinition cube_r66 = bone11.addOrReplaceChild("cube_r66", CubeListBuilder.create().texOffs(28, 87).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8879F, 1.5F, -1.9223F, 0.0F, 0.2618F, 0.0F));

        PartDefinition cube_r67 = bone11.addOrReplaceChild("cube_r67", CubeListBuilder.create().texOffs(84, 24).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3702F, 0.0095F, -0.5F, 0.0F, 0.0F, -0.2618F));

        PartDefinition cube_r68 = bone11.addOrReplaceChild("cube_r68", CubeListBuilder.create().texOffs(72, 93).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.5F, -0.366F, 0.0F, 0.5236F, 0.0F));

        PartDefinition cube_r69 = bone11.addOrReplaceChild("cube_r69", CubeListBuilder.create().texOffs(64, 93).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, -0.5F, 0.0F, -0.5236F, 0.0F));

        PartDefinition cube_r70 = bone11.addOrReplaceChild("cube_r70", CubeListBuilder.create().texOffs(10, 69).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.366F, -0.5F, 0.0F, 0.0F, -0.5236F));

        PartDefinition cube_r71 = bone11.addOrReplaceChild("cube_r71", CubeListBuilder.create().texOffs(94, 38).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.232F, -0.5F, 0.0F, 0.0F, 0.5236F));

        PartDefinition cube_r72 = bone11.addOrReplaceChild("cube_r72", CubeListBuilder.create().texOffs(84, 22).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1467F, 2.8883F, -0.5F, 0.0F, 0.0F, 0.2618F));

        PartDefinition bone12 = bone11.addOrReplaceChild("bone12", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.7854F, 0.0F, 0.0F));

        PartDefinition cube_r73 = bone12.addOrReplaceChild("cube_r73", CubeListBuilder.create().texOffs(82, 87).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.629F, 1.5F, 0.9564F, 0.0F, -0.2618F, 0.0F));

        PartDefinition cube_r74 = bone12.addOrReplaceChild("cube_r74", CubeListBuilder.create().texOffs(68, 87).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8879F, 1.5F, -1.9223F, 0.0F, 0.2618F, 0.0F));

        PartDefinition cube_r75 = bone12.addOrReplaceChild("cube_r75", CubeListBuilder.create().texOffs(84, 28).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3702F, 0.0095F, -0.5F, 0.0F, 0.0F, -0.2618F));

        PartDefinition cube_r76 = bone12.addOrReplaceChild("cube_r76", CubeListBuilder.create().texOffs(88, 93).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.5F, -0.366F, 0.0F, 0.5236F, 0.0F));

        PartDefinition cube_r77 = bone12.addOrReplaceChild("cube_r77", CubeListBuilder.create().texOffs(80, 93).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, -0.5F, 0.0F, -0.5236F, 0.0F));

        PartDefinition cube_r78 = bone12.addOrReplaceChild("cube_r78", CubeListBuilder.create().texOffs(24, 72).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.366F, -0.5F, 0.0F, 0.0F, -0.5236F));

        PartDefinition cube_r79 = bone12.addOrReplaceChild("cube_r79", CubeListBuilder.create().texOffs(94, 40).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.232F, -0.5F, 0.0F, 0.0F, 0.5236F));

        PartDefinition cube_r80 = bone12.addOrReplaceChild("cube_r80", CubeListBuilder.create().texOffs(84, 26).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1467F, 2.8883F, -0.5F, 0.0F, 0.0F, 0.2618F));

        PartDefinition bone13 = ice.addOrReplaceChild("bone13", CubeListBuilder.create(), PartPose.offsetAndRotation(4.0F, -3.5F, 4.5F, 0.0F, 2.9671F, 0.3491F));

        PartDefinition cube_r81 = bone13.addOrReplaceChild("cube_r81", CubeListBuilder.create().texOffs(84, 51).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.629F, 1.5F, 0.9564F, 0.0F, -0.2618F, 0.0F));

        PartDefinition cube_r82 = bone13.addOrReplaceChild("cube_r82", CubeListBuilder.create().texOffs(84, 49).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8879F, 1.5F, -1.9223F, 0.0F, 0.2618F, 0.0F));

        PartDefinition cube_r83 = bone13.addOrReplaceChild("cube_r83", CubeListBuilder.create().texOffs(84, 47).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3702F, 0.0095F, -0.5F, 0.0F, 0.0F, -0.2618F));

        PartDefinition cube_r84 = bone13.addOrReplaceChild("cube_r84", CubeListBuilder.create().texOffs(94, 11).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.5F, -0.366F, 0.0F, 0.5236F, 0.0F));

        PartDefinition cube_r85 = bone13.addOrReplaceChild("cube_r85", CubeListBuilder.create().texOffs(94, 9).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, -0.5F, 0.0F, -0.5236F, 0.0F));

        PartDefinition cube_r86 = bone13.addOrReplaceChild("cube_r86", CubeListBuilder.create().texOffs(24, 74).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.366F, -0.5F, 0.0F, 0.0F, -0.5236F));

        PartDefinition cube_r87 = bone13.addOrReplaceChild("cube_r87", CubeListBuilder.create().texOffs(94, 42).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.232F, -0.5F, 0.0F, 0.0F, 0.5236F));

        PartDefinition cube_r88 = bone13.addOrReplaceChild("cube_r88", CubeListBuilder.create().texOffs(84, 30).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1467F, 2.8883F, -0.5F, 0.0F, 0.0F, 0.2618F));

        PartDefinition bone14 = bone13.addOrReplaceChild("bone14", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.7854F, 0.0F, 0.0F));

        PartDefinition cube_r89 = bone14.addOrReplaceChild("cube_r89", CubeListBuilder.create().texOffs(42, 85).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.629F, 1.5F, 0.9564F, 0.0F, -0.2618F, 0.0F));

        PartDefinition cube_r90 = bone14.addOrReplaceChild("cube_r90", CubeListBuilder.create().texOffs(28, 85).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8879F, 1.5F, -1.9223F, 0.0F, 0.2618F, 0.0F));

        PartDefinition cube_r91 = bone14.addOrReplaceChild("cube_r91", CubeListBuilder.create().texOffs(84, 55).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3702F, 0.0095F, -0.5F, 0.0F, 0.0F, -0.2618F));

        PartDefinition cube_r92 = bone14.addOrReplaceChild("cube_r92", CubeListBuilder.create().texOffs(94, 32).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.5F, -0.366F, 0.0F, 0.5236F, 0.0F));

        PartDefinition cube_r93 = bone14.addOrReplaceChild("cube_r93", CubeListBuilder.create().texOffs(16, 94).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, -0.5F, 0.0F, -0.5236F, 0.0F));

        PartDefinition cube_r94 = bone14.addOrReplaceChild("cube_r94", CubeListBuilder.create().texOffs(16, 88).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.366F, -0.5F, 0.0F, 0.0F, -0.5236F));

        PartDefinition cube_r95 = bone14.addOrReplaceChild("cube_r95", CubeListBuilder.create().texOffs(94, 44).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.232F, -0.5F, 0.0F, 0.0F, 0.5236F));

        PartDefinition cube_r96 = bone14.addOrReplaceChild("cube_r96", CubeListBuilder.create().texOffs(84, 53).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1467F, 2.8883F, -0.5F, 0.0F, 0.0F, 0.2618F));

        PartDefinition bone16 = body.addOrReplaceChild("bone16", CubeListBuilder.create().texOffs(24, 95).addBox(-1.0F, -11.0F, -3.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition cube_r97 = bone16.addOrReplaceChild("cube_r97", CubeListBuilder.create().texOffs(42, 95).addBox(-0.5F, -3.866F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.134F, -9.5F, -3.0F, 0.0F, 0.0F, -0.5236F));

        PartDefinition cube_r98 = bone16.addOrReplaceChild("cube_r98", CubeListBuilder.create().texOffs(38, 95).addBox(0.0F, -3.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.134F, -10.5F, -3.0F, 0.0F, 0.0F, 0.5236F));

        PartDefinition cube_r99 = bone16.addOrReplaceChild("cube_r99", CubeListBuilder.create().texOffs(86, 95).addBox(-1.0F, -2.0F, 0.25F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6237F, -7.4626F, -3.0F, 0.0F, 0.0F, -0.3491F));

        PartDefinition cube_r100 = bone16.addOrReplaceChild("cube_r100", CubeListBuilder.create().texOffs(54, 95).addBox(-1.0F, -2.0F, 0.25F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.684F, -7.1206F, -3.0F, 0.0F, 0.0F, 0.3491F));

        PartDefinition head = Cirno.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 9).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -24.0F, 0.0F));

        PartDefinition hear = head.addOrReplaceChild("hear", CubeListBuilder.create().texOffs(0, 25).addBox(-5.5F, -10.5F, -7.5F, 9.0F, 0.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(74, 70).addBox(-5.5F, -10.5F, -7.5F, 9.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(14, 71).addBox(-2.5F, -7.5F, -7.5F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(54, 8).addBox(-1.5F, -6.5F, -7.5F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(46, 33).addBox(-5.5F, -7.5F, -7.5F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(10, 71).addBox(1.5F, -7.5F, -7.5F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(48, 77).addBox(2.5F, -6.5F, -7.5F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(54, 7).addBox(1.5F, -3.5F, -7.5F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(14, 95).addBox(-5.5F, -6.5F, -7.5F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(0, 34).addBox(-5.5F, -10.5F, 1.5F, 9.0F, 24.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(36, 33).addBox(-2.5F, 13.5F, 1.5F, 5.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(18, 41).addBox(-5.5F, -10.5F, -7.5F, 0.0F, 6.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(66, 22).addBox(-5.5F, -4.5F, -7.5F, 0.0F, 2.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(38, 77).addBox(-5.5F, -2.5F, -3.5F, 0.0F, 3.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(64, 76).addBox(-5.5F, 0.5F, -0.5F, 0.0F, 13.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(36, 41).addBox(3.5F, -10.5F, -7.5F, 0.0F, 6.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(88, 95).addBox(3.5F, -4.5F, -7.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(74, 73).addBox(3.5F, -4.5F, -4.5F, 0.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(68, 65).addBox(3.5F, -2.5F, -1.5F, 0.0F, 16.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(62, 81).addBox(3.5F, -2.5F, -2.5F, 0.0F, 13.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(56, 85).addBox(-5.5F, 0.5F, -1.5F, 0.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(1.0F, 2.0F, 3.0F));

        PartDefinition bone15 = head.addOrReplaceChild("bone15", CubeListBuilder.create().texOffs(88, 3).addBox(-2.0F, -34.0F, 2.0F, 4.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition cube_r101 = bone15.addOrReplaceChild("cube_r101", CubeListBuilder.create().texOffs(82, 95).addBox(-1.0F, -6.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.3037F, -37.0264F, 3.0F, 0.0F, 0.0F, -1.3963F));

        PartDefinition cube_r102 = bone15.addOrReplaceChild("cube_r102", CubeListBuilder.create().texOffs(62, 95).addBox(-1.0F, -7.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.3037F, -36.0264F, 3.0F, 0.0F, 0.0F, -1.3963F));

        PartDefinition cube_r103 = bone15.addOrReplaceChild("cube_r103", CubeListBuilder.create().texOffs(30, 95).addBox(-1.0F, -8.0F, -1.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.3037F, -35.0264F, 3.0F, 0.0F, 0.0F, -1.3963F));

        PartDefinition cube_r104 = bone15.addOrReplaceChild("cube_r104", CubeListBuilder.create().texOffs(58, 90).addBox(-1.0F, -9.0F, -1.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.3037F, -34.0264F, 3.0F, 0.0F, 0.0F, -1.3963F));

        PartDefinition cube_r105 = bone15.addOrReplaceChild("cube_r105", CubeListBuilder.create().texOffs(58, 85).addBox(-1.0F, -9.0F, -1.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.1301F, -33.0416F, 3.0F, 0.0F, 0.0F, -1.3963F));

        PartDefinition cube_r106 = bone15.addOrReplaceChild("cube_r106", CubeListBuilder.create().texOffs(74, 95).addBox(-1.0F, -7.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.7828F, -35.0719F, 3.0F, 0.0F, 0.0F, 1.3963F));

        PartDefinition cube_r107 = bone15.addOrReplaceChild("cube_r107", CubeListBuilder.create().texOffs(34, 95).addBox(-1.0F, -8.0F, -1.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.3037F, -34.0264F, 3.0F, 0.0F, 0.0F, 1.3963F));

        PartDefinition cube_r108 = bone15.addOrReplaceChild("cube_r108", CubeListBuilder.create().texOffs(10, 95).addBox(-1.0F, -9.0F, -1.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.1301F, -33.0416F, 3.0F, 0.0F, 0.0F, 1.3963F));

        PartDefinition cube_r109 = bone15.addOrReplaceChild("cube_r109", CubeListBuilder.create().texOffs(6, 95).addBox(-1.0F, -9.0F, -1.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.9564F, -32.0568F, 3.0F, 0.0F, 0.0F, 1.3963F));

        PartDefinition cube_r110 = bone15.addOrReplaceChild("cube_r110", CubeListBuilder.create().texOffs(50, 33).addBox(-1.0F, -10.0F, -1.0F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.7828F, -31.0719F, 3.0F, 0.0F, 0.0F, 1.3963F));

        PartDefinition cube_r111 = bone15.addOrReplaceChild("cube_r111", CubeListBuilder.create().texOffs(50, 56).addBox(-1.0F, -10.0F, -1.0F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.9564F, -32.0568F, 3.0F, 0.0F, 0.0F, -1.3963F));

        PartDefinition cube_r112 = bone15.addOrReplaceChild("cube_r112", CubeListBuilder.create().texOffs(8, 88).addBox(-3.0F, -10.0F, -1.0F, 3.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.1602F, -26.4019F, 4.0F, 0.0F, 0.0F, 1.0472F));

        PartDefinition cube_r113 = bone15.addOrReplaceChild("cube_r113", CubeListBuilder.create().texOffs(0, 88).addBox(-3.0F, -10.0F, -1.0F, 3.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.6602F, -29.0F, 4.0F, 0.0F, 0.0F, -1.0472F));

        PartDefinition cube_r114 = bone15.addOrReplaceChild("cube_r114", CubeListBuilder.create().texOffs(70, 95).addBox(-1.0F, -7.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.2945F, -26.9592F, 3.0F, 0.0F, 0.0F, 0.0873F));

        PartDefinition cube_r115 = bone15.addOrReplaceChild("cube_r115", CubeListBuilder.create().texOffs(58, 95).addBox(-1.0F, -7.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.2907F, -27.0464F, 3.0F, 0.0F, 0.0F, -0.0873F));

        PartDefinition cube_r116 = bone15.addOrReplaceChild("cube_r116", CubeListBuilder.create().texOffs(66, 95).addBox(-1.0F, -7.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.8162F, -29.0085F, 3.0F, 0.0F, 0.0F, -0.1745F));

        PartDefinition cube_r117 = bone15.addOrReplaceChild("cube_r117", CubeListBuilder.create().texOffs(50, 95).addBox(-1.0F, -7.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.801F, -28.8349F, 3.0F, 0.0F, 0.0F, 0.1745F));

        PartDefinition cube_r118 = bone15.addOrReplaceChild("cube_r118", CubeListBuilder.create().texOffs(0, 95).addBox(-1.0F, -7.0F, -1.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.9F, -30.6308F, 3.0F, 0.0F, 0.0F, 0.1745F));

        PartDefinition cube_r119 = bone15.addOrReplaceChild("cube_r119", CubeListBuilder.create().texOffs(46, 95).addBox(-1.0F, -7.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.8848F, -30.8045F, 3.0F, 0.0F, 0.0F, -0.1745F));

        PartDefinition cube_r120 = bone15.addOrReplaceChild("cube_r120", CubeListBuilder.create().texOffs(94, 36).addBox(-1.0F, -5.0F, -1.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.8032F, -33.7341F, 3.0F, 0.0F, 0.0F, 0.5236F));

        PartDefinition cube_r121 = bone15.addOrReplaceChild("cube_r121", CubeListBuilder.create().texOffs(94, 34).addBox(-1.0F, -5.0F, -1.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.9372F, -33.2341F, 3.0F, 0.0F, 0.0F, -0.5236F));

        PartDefinition cube_r122 = bone15.addOrReplaceChild("cube_r122", CubeListBuilder.create().texOffs(88, 6).addBox(-1.0F, -5.0F, -1.0F, 4.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.7586F, -33.0842F, 3.0F, 0.0F, 0.0F, 0.8727F));

        PartDefinition cube_r123 = bone15.addOrReplaceChild("cube_r123", CubeListBuilder.create().texOffs(56, 22).addBox(-1.0F, -5.0F, -1.0F, 4.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.473F, -31.5521F, 3.0F, 0.0F, 0.0F, -0.8727F));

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