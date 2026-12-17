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

public class MaidDeliveryModel<T extends Entity> extends EntityModel<T> {
    // This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("textures", "maid_delivery"), "main");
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
    private final ModelPart bone3;

    public MaidDeliveryModel(ModelPart root) {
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
        this.bone3 = root.getChild("bone3");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition Fairy = partdefinition.addOrReplaceChild("Fairy", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition left_leg = Fairy.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(16, 59).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, -12.0F, 0.0F));

        PartDefinition right_leg = Fairy.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(0, 51).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, -12.0F, 0.0F));

        PartDefinition left_arm = Fairy.addOrReplaceChild("left_arm", CubeListBuilder.create(), PartPose.offset(5.5F, -23.0F, 0.0F));

        PartDefinition cube_r1 = left_arm.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(60, 37).addBox(-1.0F, -1.0F, -2.0F, 3.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 0.0F, 0.0F, 0.0F, 0.0F, -0.4363F));

        PartDefinition right_arm = Fairy.addOrReplaceChild("right_arm", CubeListBuilder.create(), PartPose.offset(-10.5F, -23.0F, 0.0F));

        PartDefinition cube_r2 = right_arm.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 67).addBox(-2.0F, -1.0F, -2.0F, 3.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.5F, 0.0F, 0.0F, 0.0F, 0.0F, 0.4363F));

        PartDefinition body = Fairy.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 35).addBox(-4.0F, -24.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition bone = body.addOrReplaceChild("bone", CubeListBuilder.create().texOffs(68, 57).addBox(-4.5F, -21.5F, -2.5F, 9.0F, 7.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(16, 56).addBox(2.5F, -24.5F, -2.5F, 3.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(76, 73).addBox(-5.5F, -24.5F, -2.5F, 3.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition cube_r3 = bone.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(14, 75).addBox(-2.0F, -3.5F, 0.0F, 3.0F, 5.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(74, 44).addBox(6.0F, -3.5F, 0.0F, 3.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5F, -24.5F, -1.0F, -1.5708F, 0.0F, 0.0F));

        PartDefinition cube_r4 = bone.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(74, 42).addBox(-3.5F, -0.5F, -0.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -15.0F, 3.0F, 3.0641F, -0.0403F, -0.4784F));

        PartDefinition cube_r5 = bone.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(68, 26).addBox(-5.5F, -0.5F, -0.5F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -15.0F, 3.0F, 3.1416F, 0.2618F, -1.309F));

        PartDefinition cube_r6 = bone.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(68, 26).addBox(-5.5F, -0.5F, -0.5F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -15.0F, 3.0F, 3.1416F, 0.2618F, -1.8326F));

        PartDefinition cube_r7 = bone.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(74, 40).addBox(-0.5F, -0.5F, -0.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -15.0F, 3.0F, 3.1416F, 0.0F, 0.5236F));

        PartDefinition cube_r8 = bone.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(64, 34).addBox(-3.5F, -0.5F, -0.5F, 7.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -15.0F, 3.0F, 3.0573F, 0.0226F, 0.2608F));

        PartDefinition cube_r9 = bone.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(64, 34).addBox(-3.5F, -0.5F, -0.5F, 7.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -15.0F, 3.0F, 3.0564F, -0.0189F, -0.2174F));

        PartDefinition cube_r10 = bone.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(64, 34).addBox(-3.5F, -0.5F, -0.5F, 7.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -15.0F, 3.0F, 3.0543F, 0.0F, 0.0F));

        PartDefinition cube_r11 = bone.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(74, 38).addBox(-2.5F, -1.0F, 0.0F, 5.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -15.5F, 2.5F, 3.1416F, 0.0F, 0.0F));

        PartDefinition cube_r12 = bone.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(20, 75).addBox(-5.0F, -8.5F, 0.0F, 2.0F, 7.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(20, 75).addBox(-12.0F, -8.5F, 0.0F, 2.0F, 7.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(16, 56).addBox(-13.0F, -1.5F, 0.0F, 3.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(16, 56).addBox(-5.0F, -1.5F, 0.0F, 3.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.5F, -23.0F, 2.5F, 3.1416F, 0.0F, 0.0F));

        PartDefinition cube_r13 = bone.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(74, 36).addBox(-0.5F, 0.5F, 0.5F, 5.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0F, -17.0F, -2.0F, 0.0F, -1.5708F, 0.0F));

        PartDefinition cube_r14 = bone.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(74, 36).addBox(-0.5F, 0.5F, 0.5F, 5.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0F, -17.0F, -2.0F, 0.0F, -1.5708F, 0.0F));

        PartDefinition bone2 = body.addOrReplaceChild("bone2", CubeListBuilder.create().texOffs(32, 28).addBox(-5.0F, -15.0F, -3.0F, 10.0F, 3.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(0, 10).addBox(-6.0F, -6.5F, -4.0F, 12.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(40, 14).addBox(-6.0F, -12.0F, -4.0F, 12.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(24, 37).addBox(-7.0F, -9.0F, -5.0F, 14.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(32, 59).addBox(6.0F, -9.0F, -4.0F, 1.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(50, 59).addBox(-7.0F, -9.0F, -4.0F, 1.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(40, 0).addBox(-7.0F, -9.0F, 4.0F, 14.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(60, 53).addBox(-6.0F, -12.0F, 3.0F, 12.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(68, 64).addBox(-6.0F, -12.0F, -3.0F, 1.0F, 3.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(32, 72).addBox(5.0F, -12.0F, -3.0F, 1.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition left_wing = body.addOrReplaceChild("left_wing", CubeListBuilder.create().texOffs(66, 57).addBox(0.0F, -1.0F, 0.0F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(74, 49).addBox(1.0F, -2.0F, 0.0F, 3.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(24, 75).addBox(4.0F, -3.0F, 0.0F, 3.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(50, 18).addBox(4.0F, 1.0F, 0.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(16, 51).addBox(7.0F, -4.0F, 0.0F, 3.0F, 5.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(66, 14).addBox(10.0F, -3.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -20.0F, 2.0F, 0.0F, -0.48F, -0.1745F));

        PartDefinition right_wing = body.addOrReplaceChild("right_wing", CubeListBuilder.create().texOffs(14, 70).addBox(-1.0F, -1.0F, 0.0F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(14, 67).addBox(-11.0F, -3.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(60, 75).addBox(-4.0F, -2.0F, 0.0F, 3.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(66, 75).addBox(-7.0F, -3.0F, 0.0F, 3.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(54, 18).addBox(-6.0F, 1.0F, 0.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(54, 37).addBox(-10.0F, -4.0F, 0.0F, 3.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, -20.0F, 2.0F, 0.0F, 0.48F, 0.1745F));

        PartDefinition head = Fairy.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 19).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -24.0F, 0.0F));

        PartDefinition hear = head.addOrReplaceChild("hear", CubeListBuilder.create().texOffs(32, 19).addBox(-4.5F, -8.5F, -4.5F, 9.0F, 0.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(64, 32).addBox(-4.5F, -8.5F, -4.5F, 9.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(28, 79).addBox(-4.5F, -6.5F, -4.5F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(46, 18).addBox(-2.5F, -6.5F, -4.5F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(54, 42).addBox(-2.5F, -5.5F, -4.5F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(56, 42).addBox(-4.5F, -3.5F, -4.5F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(66, 17).addBox(1.5F, -6.5F, -4.5F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(22, 55).addBox(2.5F, -6.5F, -4.5F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(22, 51).addBox(3.5F, -6.5F, -4.5F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(24, 43).addBox(4.5F, -8.5F, -4.5F, 0.0F, 7.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(42, 43).addBox(-4.5F, -8.5F, -4.5F, 0.0F, 7.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(46, 72).addBox(4.5F, -1.5F, -2.5F, 0.0F, 1.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(24, 79).addBox(4.5F, -1.5F, 2.5F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(76, 76).addBox(-4.5F, -1.5F, 2.5F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(70, 0).addBox(-4.5F, -1.5F, -2.5F, 0.0F, 1.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(68, 6).addBox(-4.5F, -8.5F, 4.5F, 9.0F, 10.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(40, 18).addBox(-2.5F, 1.5F, 4.5F, 3.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(64, 28).addBox(-5.0F, -7.5F, -8.0F, 10.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(64, 79).addBox(-0.5F, -9.0F, -6.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition cube_r15 = hear.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(40, 6).addBox(-4.5F, 0.0F, -2.0F, 10.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -8.5F, -5.0F, -1.5708F, 0.0F, 3.1416F));

        PartDefinition cube_r16 = hear.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(40, 10).addBox(-5.5F, 0.0F, -1.0F, 10.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0F, -7.5F, 0.5F, 0.0F, -1.5708F, 1.5708F));

        PartDefinition cube_r17 = hear.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(40, 6).addBox(-4.5F, 0.0F, -1.0F, 10.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, -7.5F, -0.5F, 0.0F, -1.5708F, 1.5708F));

        PartDefinition cube_r18 = hear.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(0, 0).addBox(-7.5F, 0.0F, -1.0F, 10.0F, 0.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, -10.5F, 2.5F, 0.0F, -1.5708F, 0.0F));

        PartDefinition cube_r19 = hear.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(40, 10).addBox(-5.5F, 0.0F, -2.0F, 10.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -8.5F, 5.0F, -1.5708F, 0.0F, 3.1416F));

        PartDefinition bone3 = partdefinition.addOrReplaceChild("bone3", CubeListBuilder.create().texOffs(72, 73).addBox(-4.0F, -23.0F, -4.0F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(60, 79).addBox(-4.0F, -24.0F, -3.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(60, 79).addBox(3.0F, -24.0F, -3.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(72, 73).addBox(3.0F, -23.0F, -4.0F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition cube_r20 = bone3.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(72, 73).addBox(-4.0F, -8.0F, 0.0F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, -27.0F, 2.0F, 0.0F, 0.0F, -1.5708F));

        PartDefinition cube_r21 = bone3.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(60, 57).addBox(-2.0F, -3.0F, -1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(24, 35).addBox(-6.0F, -3.0F, -1.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, -12.0F, -5.5F, -0.2618F, 0.0F, 0.0F));

        PartDefinition cube_r22 = bone3.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(68, 23).addBox(-3.0F, -3.0F, -1.0F, 6.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -10.75F, -6.0F, -0.2618F, 0.0F, 0.0F));

        PartDefinition cube_r23 = bone3.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(60, 73).addBox(-2.0F, -5.0F, 0.0F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -11.75F, -5.5F, -0.2618F, 0.0F, 0.0F));

        PartDefinition cube_r24 = bone3.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(68, 16).addBox(-4.0F, -5.0F, -1.0F, 8.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -11.0F, -5.0F, -0.2618F, 0.0F, 0.0F));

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
        bone3.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}