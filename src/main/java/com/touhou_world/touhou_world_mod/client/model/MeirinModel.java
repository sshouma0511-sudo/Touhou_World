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

public class MeirinModel<T extends Entity> extends EntityModel<T> {
    // This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("textures", "meirin"), "main");
    private final ModelPart Meirin;
    private final ModelPart head;
    private final ModelPart bone3;
    private final ModelPart bone4;
    private final ModelPart body;
    private final ModelPart bone;
    private final ModelPart bone2;
    private final ModelPart right_arm;
    private final ModelPart bone6;
    private final ModelPart left_arm;
    private final ModelPart bone5;
    private final ModelPart right_leg;
    private final ModelPart left_leg;

    public MeirinModel(ModelPart root) {
        this.Meirin = root.getChild("Meirin");
        this.head = this.Meirin.getChild("head");
        this.bone3 = this.head.getChild("bone3");
        this.bone4 = this.head.getChild("bone4");
        this.body = this.Meirin.getChild("body");
        this.bone = this.body.getChild("bone");
        this.bone2 = this.body.getChild("bone2");
        this.right_arm = this.Meirin.getChild("right_arm");
        this.bone6 = this.right_arm.getChild("bone6");
        this.left_arm = this.Meirin.getChild("left_arm");
        this.bone5 = this.left_arm.getChild("bone5");
        this.right_leg = this.Meirin.getChild("right_leg");
        this.left_leg = this.Meirin.getChild("left_leg");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition Meirin = partdefinition.addOrReplaceChild("Meirin", CubeListBuilder.create(), PartPose.offset(0.0F, 12.0F, 0.0F));

        PartDefinition head = Meirin.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 10).addBox(-4.0F, -12.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -12.0F, 0.0F));

        PartDefinition bone3 = head.addOrReplaceChild("bone3", CubeListBuilder.create().texOffs(0, 26).addBox(-4.5F, -12.5F, -4.5F, 9.0F, 0.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(52, 5).addBox(-4.5F, -12.5F, 4.5F, 9.0F, 15.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(46, 88).addBox(-4.5F, 2.5F, 4.5F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(2, 89).addBox(-2.5F, 2.5F, 4.5F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(4, 89).addBox(-0.5F, 2.5F, 4.5F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(36, 33).addBox(0.5F, 2.5F, 4.5F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(2, 88).addBox(2.5F, 2.5F, 4.5F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(82, 29).addBox(-4.5F, -12.5F, -4.5F, 9.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(44, 68).addBox(0.5F, -10.5F, -4.5F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(84, 77).addBox(1.5F, -9.5F, -4.5F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(76, 68).addBox(-4.5F, -10.5F, -4.5F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(0, 86).addBox(-4.5F, -9.5F, -4.5F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(52, 88).addBox(-4.5F, -8.5F, -4.5F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(28, 88).addBox(-4.5F, -7.5F, -4.5F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(48, 88).addBox(3.5F, -7.5F, -4.5F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(40, 28).addBox(4.5F, -12.5F, -4.5F, 0.0F, 7.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(40, 44).addBox(-4.5F, -12.5F, -4.5F, 0.0F, 7.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(0, 66).addBox(4.5F, -5.5F, -3.5F, 0.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(16, 66).addBox(-4.5F, -5.5F, -3.5F, 0.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(82, 36).addBox(4.5F, -4.5F, -1.5F, 0.0F, 1.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(54, 83).addBox(-4.5F, -4.5F, -1.5F, 0.0F, 1.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(36, 28).addBox(-4.5F, -3.5F, 2.5F, 0.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(52, 20).addBox(4.5F, -3.5F, 2.5F, 0.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(30, 75).addBox(-4.5F, -0.5F, 3.5F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(44, 86).addBox(4.5F, -0.5F, 3.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition cube_r1 = bone3.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(86, 57).addBox(4.5F, 4.5F, -3.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.8628F, -0.3681F, 0.0F, 0.0F, 0.0F, -1.0472F));

        PartDefinition cube_r2 = bone3.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(50, 86).addBox(4.5F, 4.5F, -3.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1607F, -0.281F, 0.0F, 0.0F, 0.0F, -1.0472F));

        PartDefinition cube_r3 = bone3.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(18, 87).addBox(4.5F, 4.5F, -3.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.6224F, -7.3148F, 0.0F, 0.0F, 0.0F, 0.1745F));

        PartDefinition cube_r4 = bone3.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(86, 53).addBox(4.5F, 4.5F, -3.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0796F, -7.4019F, 0.0F, 0.0F, 0.0F, 0.1745F));

        PartDefinition cube_r5 = bone3.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(86, 59).addBox(4.5F, 4.5F, -3.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.4834F, -4.7048F, 0.0F, 0.0F, 0.0F, -0.3491F));

        PartDefinition cube_r6 = bone3.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(86, 51).addBox(4.5F, 4.5F, -3.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.7813F, -4.6176F, 0.0F, 0.0F, 0.0F, -0.3491F));

        PartDefinition cube_r7 = bone3.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(86, 55).addBox(4.5F, 4.5F, -3.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8403F, -8.9412F, 0.0F, 0.0F, 0.0F, 1.0472F));

        PartDefinition cube_r8 = bone3.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(46, 86).addBox(4.5F, 4.5F, -3.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.8618F, -9.0284F, 0.0F, 0.0F, 0.0F, 1.0472F));

        PartDefinition cube_r9 = bone3.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(32, 17).addBox(4.5F, 3.5F, -3.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2841F, -8.5073F, 0.0F, 0.0F, 0.0F, -0.0873F));

        PartDefinition cube_r10 = bone3.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(32, 10).addBox(4.5F, 3.5F, -3.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.6788F, -9.3789F, 0.0F, 0.0F, 0.0F, 0.0873F));

        PartDefinition bone4 = head.addOrReplaceChild("bone4", CubeListBuilder.create().texOffs(70, 5).addBox(-5.0F, -14.0F, 5.0F, 10.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(0, 53).addBox(5.0F, -14.0F, -5.0F, 0.0F, 3.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-5.0F, -14.0F, -5.0F, 10.0F, 0.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(20, 53).addBox(-5.0F, -14.0F, -5.0F, 0.0F, 3.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(70, 8).addBox(-5.0F, -14.0F, -5.0F, 10.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition body = Meirin.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 35).addBox(-4.0F, -4.0F, -2.0F, 8.0F, 14.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -12.0F, 0.0F));

        PartDefinition bone = body.addOrReplaceChild("bone", CubeListBuilder.create().texOffs(40, 0).addBox(-5.5F, -4.0F, 1.5F, 9.0F, 0.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(76, 62).addBox(-5.5F, -4.0F, 1.5F, 9.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(52, 26).addBox(0.5F, -6.5F, 1.5F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(40, 60).addBox(-5.5F, -14.5F, 1.5F, 9.0F, 8.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(72, 25).addBox(3.5F, -12.5F, 1.5F, 0.0F, 7.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(72, 37).addBox(-5.5F, -12.5F, 1.5F, 0.0F, 7.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(86, 0).addBox(3.5F, -5.5F, 1.5F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(10, 86).addBox(-5.5F, -5.5F, 1.5F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(6, 86).addBox(3.5F, -5.5F, 4.5F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(14, 86).addBox(-5.5F, -5.5F, 4.5F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(88, 13).addBox(3.5F, -13.5F, 1.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(24, 88).addBox(-5.5F, -13.5F, 1.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(26, 88).addBox(-5.5F, -13.5F, 5.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(22, 88).addBox(3.5F, -13.5F, 5.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(58, 56).addBox(-5.5F, -17.5F, 6.5F, 9.0F, 13.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(32, 66).addBox(-0.5F, -15.5F, 1.5F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(52, 68).addBox(0.5F, -16.5F, 1.5F, 3.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(82, 48).addBox(-5.5F, -16.5F, 1.5F, 3.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(52, 25).addBox(-5.5F, -17.5F, 1.5F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(82, 31).addBox(-5.5F, -17.5F, 1.5F, 2.0F, 0.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(86, 61).addBox(1.5F, -17.5F, 1.5F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(30, 80).addBox(1.5F, -17.5F, 1.5F, 2.0F, 0.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(22, 87).addBox(0.5F, -18.0F, 1.4F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(86, 3).addBox(0.5F, -18.0F, 1.4F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(26, 87).addBox(-4.5F, -18.0F, 1.4F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(86, 4).addBox(-4.5F, -18.0F, 1.4F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(66, 83).addBox(-0.5F, -17.0F, 1.4F, 3.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(84, 79).addBox(-4.5F, -17.0F, 1.4F, 3.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(32, 67).addBox(-5.5F, -15.5F, 1.5F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(88, 48).addBox(-2.5F, -6.5F, 1.5F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(50, 88).addBox(-0.5F, -6.5F, 1.5F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(84, 75).addBox(-5.5F, -6.5F, 1.5F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(54, 81).addBox(-5.5F, -4.0F, 6.5F, 9.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(76, 64).addBox(-5.5F, -2.0F, 0.5F, 8.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(88, 15).addBox(2.5F, -2.0F, 0.5F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(88, 11).addBox(3.5F, -2.0F, 0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(72, 21).addBox(-5.5F, -2.0F, 7.5F, 9.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(72, 50).addBox(-5.5F, -2.0F, 6.5F, 9.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(74, 80).addBox(-5.5F, 2.0F, 0.5F, 8.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(44, 69).addBox(-5.5F, 2.0F, 7.5F, 9.0F, 6.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(72, 49).addBox(-5.5F, -2.0F, 0.5F, 9.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(84, 73).addBox(-4.5F, 6.0F, 0.5F, 6.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(74, 69).addBox(-5.5F, -4.0F, 1.5F, 0.0F, 6.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(0, 75).addBox(3.5F, -4.0F, 1.5F, 0.0F, 6.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(50, 5).addBox(-5.5F, -2.0F, 0.5F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(72, 51).addBox(-5.5F, -2.0F, 6.5F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(74, 51).addBox(3.5F, -2.0F, 6.5F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(32, 68).addBox(-5.5F, 2.0F, 1.5F, 0.0F, 6.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(56, 20).addBox(-5.5F, 2.0F, 0.5F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(62, 69).addBox(3.5F, 2.0F, 1.5F, 0.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(1.0F, 14.0F, -4.0F));

        PartDefinition cube_r11 = bone.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(82, 43).addBox(-5.5F, -2.0F, 1.5F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5754F, -7.1616F, 0.5F, 0.0F, 0.0F, -0.8727F));

        PartDefinition cube_r12 = bone.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(40, 5).addBox(-5.5F, -2.0F, 1.5F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0032F, 0.4988F, 0.5F, 0.0F, 0.0F, 0.8727F));

        PartDefinition cube_r13 = bone.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(82, 27).addBox(-5.5F, -2.0F, 1.5F, 8.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -1.7993F, 5.9251F, 0.8727F, 0.0F, 0.0F));

        PartDefinition cube_r14 = bone.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(82, 25).addBox(-5.5F, -2.0F, 1.5F, 8.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -4.8635F, -0.4963F, -0.8727F, 0.0F, 0.0F));

        PartDefinition cube_r15 = bone.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(68, 0).addBox(-6.5F, -1.001F, 1.5F, 9.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -16.373F, 5.0919F, 0.0873F, 0.0F, 0.0F));

        PartDefinition bone2 = body.addOrReplaceChild("bone2", CubeListBuilder.create().texOffs(32, 24).addBox(-0.5F, -3.0F, -3.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition cube_r16 = bone2.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(40, 85).addBox(-0.5F, -2.0F, -0.75F, 1.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3397F, -0.1172F, -2.0F, 0.0F, 0.0F, 0.1745F));

        PartDefinition cube_r17 = bone2.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(38, 85).addBox(-0.5F, -2.0F, -1.0F, 1.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3397F, -0.1172F, -1.75F, 0.0F, 0.0F, -0.1745F));

        PartDefinition cube_r18 = bone2.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(42, 85).addBox(-0.5F, -2.0F, -1.25F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1703F, -1.1278F, -1.5F, 0.0F, 0.0F, -0.7854F));

        PartDefinition cube_r19 = bone2.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(70, 16).addBox(-0.5F, -2.0F, -1.25F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1703F, -1.1278F, -1.5F, 0.0F, 0.0F, 0.7854F));

        PartDefinition cube_r20 = bone2.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(0, 88).addBox(-0.5F, -1.0F, -1.25F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.9033F, -1.3088F, -1.5F, 0.0F, 0.0F, 0.0873F));

        PartDefinition cube_r21 = bone2.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(72, 81).addBox(-0.5F, -1.0F, -1.25F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.9033F, -1.3088F, -1.5F, 0.0F, 0.0F, -0.0873F));

        PartDefinition cube_r22 = bone2.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(24, 86).addBox(-0.5F, -1.0F, -1.25F, 3.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.9905F, -2.2179F, -1.5F, 0.0F, 0.0F, 0.0873F));

        PartDefinition cube_r23 = bone2.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(18, 86).addBox(-0.5F, -1.0F, -1.5F, 3.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9981F, -2.0436F, -1.25F, 0.0F, 0.0F, -0.0873F));

        PartDefinition right_arm = Meirin.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(58, 20).addBox(-2.0F, -1.0F, -2.0F, 3.0F, 14.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-5.0F, -15.0F, 0.0F));

        PartDefinition bone6 = right_arm.addOrReplaceChild("bone6", CubeListBuilder.create().texOffs(44, 75).addBox(3.5F, -24.5F, -2.5F, 0.0F, 6.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(72, 16).addBox(-0.5F, -24.5F, -2.5F, 4.0F, 0.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(84, 84).addBox(-0.5F, -24.5F, -2.5F, 4.0F, 6.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(30, 85).addBox(-0.5F, -24.5F, 2.5F, 4.0F, 6.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(76, 51).addBox(-0.5F, -24.5F, -2.5F, 0.0F, 6.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-0.5F, -24.5F, 2.5F, 4.0F, 0.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(66, 84).addBox(3.5F, -24.5F, -2.5F, 0.0F, 0.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-0.5F, -24.5F, -2.5F, 4.0F, 0.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(84, 68).addBox(-0.5F, -24.5F, -2.5F, 0.0F, 0.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, 23.0F, 0.0F));

        PartDefinition left_arm = Meirin.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(58, 38).addBox(-1.0F, -1.0F, -2.0F, 3.0F, 14.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(5.0F, -15.0F, 0.0F));

        PartDefinition bone5 = left_arm.addOrReplaceChild("bone5", CubeListBuilder.create().texOffs(10, 75).addBox(3.5F, -24.5F, -2.5F, 0.0F, 6.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(70, 11).addBox(-0.5F, -24.5F, -2.5F, 4.0F, 0.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(54, 75).addBox(-0.5F, -24.5F, -2.5F, 4.0F, 6.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(76, 84).addBox(-0.5F, -24.5F, 2.5F, 4.0F, 6.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(20, 75).addBox(-0.5F, -24.5F, -2.5F, 0.0F, 6.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.0F, 23.0F, 0.0F));

        PartDefinition right_leg = Meirin.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(24, 35).addBox(-2.1F, -2.0F, -2.0F, 4.0F, 14.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.9F, 0.0F, 0.0F));

        PartDefinition left_leg = Meirin.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(36, 10).addBox(-1.9F, -2.0F, -2.0F, 4.0F, 14.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(1.9F, 0.0F, 0.0F));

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
        Meirin.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}
