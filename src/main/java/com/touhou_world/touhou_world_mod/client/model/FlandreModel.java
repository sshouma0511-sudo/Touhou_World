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

public class FlandreModel<T extends Entity> extends EntityModel<T> {
    // This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("textures", "flandre"), "main");
    private final ModelPart Flandre;
    private final ModelPart head;
    private final ModelPart hair;
    private final ModelPart hat;
    private final ModelPart bone3;
    private final ModelPart bone4;
    private final ModelPart body;
    private final ModelPart bone2;
    private final ModelPart bone;
    private final ModelPart left_wing;
    private final ModelPart crystal_c1;
    private final ModelPart crystal_b;
    private final ModelPart crystal_p;
    private final ModelPart crystal_r;
    private final ModelPart crystal_o;
    private final ModelPart crystal_y;
    private final ModelPart crystal_g;
    private final ModelPart crystal_c2;
    private final ModelPart right_wing;
    private final ModelPart crystal_c3;
    private final ModelPart crystal_b2;
    private final ModelPart crystal_p2;
    private final ModelPart crystal_r2;
    private final ModelPart crystal_o2;
    private final ModelPart crystal_y2;
    private final ModelPart crystal_g2;
    private final ModelPart crystal_c4;
    private final ModelPart left_arm;
    private final ModelPart right_arm;
    private final ModelPart Levatein;
    private final ModelPart flont;
    private final ModelPart left_leg;
    private final ModelPart right_leg;

    public FlandreModel(ModelPart root) {
        this.Flandre = root.getChild("Flandre");
        this.head = this.Flandre.getChild("head");
        this.hair = this.head.getChild("hair");
        this.hat = this.head.getChild("hat");
        this.bone3 = this.hat.getChild("bone3");
        this.bone4 = this.hat.getChild("bone4");
        this.body = this.Flandre.getChild("body");
        this.bone2 = this.body.getChild("bone2");
        this.bone = this.body.getChild("bone");
        this.left_wing = this.body.getChild("left_wing");
        this.crystal_c1 = this.left_wing.getChild("crystal_c1");
        this.crystal_b = this.left_wing.getChild("crystal_b");
        this.crystal_p = this.left_wing.getChild("crystal_p");
        this.crystal_r = this.left_wing.getChild("crystal_r");
        this.crystal_o = this.left_wing.getChild("crystal_o");
        this.crystal_y = this.left_wing.getChild("crystal_y");
        this.crystal_g = this.left_wing.getChild("crystal_g");
        this.crystal_c2 = this.left_wing.getChild("crystal_c2");
        this.right_wing = this.body.getChild("right_wing");
        this.crystal_c3 = this.right_wing.getChild("crystal_c3");
        this.crystal_b2 = this.right_wing.getChild("crystal_b2");
        this.crystal_p2 = this.right_wing.getChild("crystal_p2");
        this.crystal_r2 = this.right_wing.getChild("crystal_r2");
        this.crystal_o2 = this.right_wing.getChild("crystal_o2");
        this.crystal_y2 = this.right_wing.getChild("crystal_y2");
        this.crystal_g2 = this.right_wing.getChild("crystal_g2");
        this.crystal_c4 = this.right_wing.getChild("crystal_c4");
        this.left_arm = this.Flandre.getChild("left_arm");
        this.right_arm = this.Flandre.getChild("right_arm");
        this.Levatein = this.right_arm.getChild("Levatein");
        this.flont = this.Levatein.getChild("flont");
        this.left_leg = this.Flandre.getChild("left_leg");
        this.right_leg = this.Flandre.getChild("right_leg");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition Flandre = partdefinition.addOrReplaceChild("Flandre", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition head = Flandre.addOrReplaceChild("head", CubeListBuilder.create().texOffs(58, 30).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -24.0F, 0.0F));

        PartDefinition hair = head.addOrReplaceChild("hair", CubeListBuilder.create().texOffs(58, 54).addBox(-4.5F, -8.5F, -4.5F, 9.0F, 0.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(90, 37).addBox(-4.5F, -8.5F, 4.5F, 9.0F, 9.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(16, 81).addBox(2.5F, 0.5F, 4.5F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(54, 72).addBox(4.5F, 0.5F, 3.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(62, 78).addBox(-3.5F, 0.5F, 4.5F, 3.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(124, 73).addBox(-4.5F, 0.5F, 1.5F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(24, 67).addBox(4.5F, -8.5F, -4.5F, 0.0F, 6.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(14, 92).addBox(4.5F, -2.5F, -3.5F, 0.0F, 3.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(108, 44).addBox(-4.5F, -8.5F, -4.5F, 9.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(54, 74).addBox(-3.5F, -6.5F, -4.5F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(24, 114).addBox(-1.5F, -6.5F, -4.5F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(92, 117).addBox(2.5F, -6.5F, -4.5F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(54, 75).addBox(3.5F, -4.5F, -4.5F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(68, 78).addBox(-1.5F, -4.5F, -4.5F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(54, 70).addBox(-4.5F, -6.5F, -4.5F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(56, 63).addBox(-4.5F, -8.5F, -4.5F, 0.0F, 6.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(56, 59).addBox(-4.5F, -2.5F, -3.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(54, 67).addBox(-4.5F, -2.5F, -2.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(58, 107).addBox(-4.5F, -2.5F, -1.5F, 0.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition cube_r1 = hair.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(48, 101).addBox(3.5F, -0.5F, -1.5F, 2.0F, 11.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8296F, -7.0525F, 1.0F, 0.0F, 0.0F, -0.1745F));

        PartDefinition hat = head.addOrReplaceChild("hat", CubeListBuilder.create().texOffs(16, 79).addBox(3.0F, -7.0F, 5.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(116, 8).addBox(-1.0F, -7.0F, 5.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(84, 117).addBox(-5.0F, -7.0F, 5.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(118, 89).addBox(-7.0F, -7.0F, 3.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(118, 95).addBox(-7.0F, -8.0F, 5.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(132, 129).addBox(-7.0F, -8.0F, 5.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(120, 46).addBox(-7.0F, -8.0F, 1.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(120, 48).addBox(-7.0F, -8.0F, -3.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(120, 50).addBox(-7.0F, -8.0F, -7.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(92, 5).addBox(-7.0F, -8.0F, -5.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(30, 100).addBox(-7.0F, -8.0F, -3.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(34, 100).addBox(-7.0F, -8.0F, -1.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(44, 114).addBox(-7.0F, -8.0F, 1.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(18, 120).addBox(-7.0F, -8.0F, 3.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(76, 132).addBox(-5.0F, -8.0F, 5.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(132, 76).addBox(-3.0F, -8.0F, 5.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(132, 79).addBox(-1.0F, -8.0F, 5.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(80, 132).addBox(1.0F, -8.0F, 5.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(132, 82).addBox(3.0F, -8.0F, 5.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(84, 132).addBox(5.0F, -8.0F, 5.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(120, 84).addBox(5.0F, -8.0F, 5.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(122, 43).addBox(5.0F, -8.0F, 3.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(132, 85).addBox(5.0F, -8.0F, 1.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(132, 121).addBox(5.0F, -8.0F, -1.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(122, 132).addBox(5.0F, -8.0F, -3.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(132, 122).addBox(5.0F, -8.0F, -5.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(84, 119).addBox(-3.0F, -8.0F, 5.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(92, 119).addBox(1.0F, -8.0F, 5.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(10, 120).addBox(5.0F, -8.0F, 5.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(118, 91).addBox(-7.0F, -7.0F, -1.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(118, 93).addBox(-7.0F, -7.0F, -5.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(88, 132).addBox(-5.0F, -8.0F, -5.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(96, 9).addBox(-5.0F, -9.0F, 5.0F, 10.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(104, 88).addBox(-5.0F, -9.0F, -5.0F, 10.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(90, 26).addBox(-5.0F, -9.0F, -5.0F, 0.0F, 1.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(82, 89).addBox(5.0F, -9.0F, -5.0F, 0.0F, 1.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(96, 132).addBox(-5.0F, -8.0F, -1.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(132, 96).addBox(-5.0F, -8.0F, 3.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(132, 123).addBox(-5.0F, -8.0F, 5.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(132, 124).addBox(-1.0F, -8.0F, 5.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(132, 125).addBox(3.0F, -8.0F, 5.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(132, 99).addBox(5.0F, -8.0F, 3.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(100, 132).addBox(5.0F, -8.0F, -1.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(132, 114).addBox(5.0F, -8.0F, -5.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(132, 126).addBox(3.0F, -8.0F, -5.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(132, 127).addBox(-1.0F, -8.0F, -5.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(132, 128).addBox(-5.0F, -8.0F, -5.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(108, 20).addBox(-5.0F, -10.0F, -5.0F, 10.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(108, 21).addBox(-5.0F, -10.0F, 5.0F, 10.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(38, 90).addBox(-5.0F, -10.0F, -5.0F, 0.0F, 1.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(90, 63).addBox(5.0F, -10.0F, -5.0F, 0.0F, 1.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(16, 82).addBox(4.0F, -10.0F, -5.0F, 1.0F, 0.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(82, 79).addBox(-5.0F, -10.0F, -5.0F, 1.0F, 0.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(104, 76).addBox(-4.0F, -11.0F, -4.0F, 0.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(104, 98).addBox(4.0F, -11.0F, -4.0F, 0.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(110, 19).addBox(-4.0F, -10.0F, -5.0F, 8.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(84, 110).addBox(-4.0F, -10.0F, 4.0F, 8.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(112, 16).addBox(-4.0F, -11.0F, 4.0F, 8.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(112, 17).addBox(-4.0F, -11.0F, -4.0F, 8.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(24, 59).addBox(-4.0F, -11.0F, -4.0F, 8.0F, 0.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(120, 52).addBox(-5.0F, -7.0F, -7.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(120, 76).addBox(-3.0F, -8.0F, -7.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(120, 78).addBox(-1.0F, -7.0F, -7.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(120, 80).addBox(3.0F, -7.0F, -7.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(120, 99).addBox(5.0F, -7.0F, -5.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(120, 82).addBox(1.0F, -8.0F, -7.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(120, 97).addBox(5.0F, -8.0F, -7.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(132, 64).addBox(5.0F, -8.0F, -7.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(132, 67).addBox(3.0F, -8.0F, -7.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(68, 132).addBox(1.0F, -8.0F, -7.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(132, 70).addBox(-1.0F, -8.0F, -7.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(72, 132).addBox(-3.0F, -8.0F, -7.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(132, 73).addBox(-5.0F, -8.0F, -7.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(120, 101).addBox(5.0F, -7.0F, -1.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(120, 103).addBox(5.0F, -8.0F, -3.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(120, 105).addBox(5.0F, -8.0F, 1.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(108, 120).addBox(5.0F, -7.0F, 3.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 1.0F, 0.0F));

        PartDefinition bone3 = hat.addOrReplaceChild("bone3", CubeListBuilder.create().texOffs(112, 61).addBox(3.0F, -4.0F, 0.0F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(92, 0).addBox(3.0F, -8.0F, 0.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(116, 122).addBox(4.0F, -7.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(122, 24).addBox(5.0F, -5.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(124, 58).addBox(5.0F, -6.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, -5.0F, -2.0F, 0.0F, 0.1745F, 0.0F));

        PartDefinition cube_r2 = bone3.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(112, 122).addBox(5.0F, -3.0F, 4.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8787F, -1.636F, -4.0F, 0.0F, 0.0F, -0.7854F));

        PartDefinition cube_r3 = bone3.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(108, 122).addBox(5.0F, -3.0F, 4.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.7574F, 0.2426F, -4.0F, 0.0F, 0.0F, -0.7854F));

        PartDefinition bone4 = hat.addOrReplaceChild("bone4", CubeListBuilder.create().texOffs(114, 6).addBox(3.0F, -4.0F, 0.0F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(44, 109).addBox(3.0F, -8.0F, 0.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(120, 122).addBox(4.0F, -7.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(122, 41).addBox(5.0F, -5.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(132, 102).addBox(5.0F, -6.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, -5.0F, -3.0F, 0.0F, -0.5236F, 0.0F));

        PartDefinition cube_r4 = bone4.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(4, 123).addBox(5.0F, -3.0F, 4.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8787F, -1.636F, -4.0F, 0.0F, 0.0F, -0.7854F));

        PartDefinition cube_r5 = bone4.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(0, 123).addBox(5.0F, -3.0F, 4.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.7574F, 0.2426F, -4.0F, 0.0F, 0.0F, -0.7854F));

        PartDefinition body = Flandre.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 59).addBox(-4.0F, -12.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(8, 122).addBox(1.5F, -12.5F, -2.5F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(110, 32).addBox(2.5F, -12.5F, -2.5F, 2.0F, 0.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(110, 69).addBox(-4.5F, -12.5F, -2.5F, 2.0F, 0.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(112, 60).addBox(-3.5F, -11.5F, 2.5F, 7.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(110, 18).addBox(-4.5F, -12.5F, 2.5F, 9.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(122, 22).addBox(-4.5F, -12.5F, -2.5F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(20, 81).addBox(-4.5F, -10.5F, -2.5F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(58, 90).addBox(2.5F, -10.5F, -2.5F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -12.0F, 0.0F));

        PartDefinition bone2 = body.addOrReplaceChild("bone2", CubeListBuilder.create().texOffs(26, 121).addBox(-2.0F, -12.0F, -2.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(96, 121).addBox(-2.0F, -10.0F, -1.5F, 2.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(1.0F, 1.0F, -1.0F));

        PartDefinition cube_r6 = bone2.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(122, 37).addBox(-1.0F, -2.0F, 1.5F, 2.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.134F, -7.7679F, -3.0F, 0.0F, 0.0F, -0.5236F));

        PartDefinition cube_r7 = bone2.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(14, 122).addBox(-1.0F, -2.0F, 1.5F, 2.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.134F, -7.7679F, -3.0F, 0.0F, 0.0F, 0.5236F));

        PartDefinition bone = body.addOrReplaceChild("bone", CubeListBuilder.create().texOffs(60, 0).addBox(-5.0F, 0.0F, -3.0F, 10.0F, 0.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(104, 85).addBox(-5.0F, 0.0F, -3.0F, 10.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(84, 18).addBox(-6.0F, 3.0F, -4.0F, 12.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(84, 19).addBox(-6.0F, 3.0F, 3.0F, 12.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(84, 20).addBox(-6.0F, 3.0F, -4.0F, 12.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(60, 26).addBox(-7.0F, 5.0F, -5.0F, 14.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(60, 27).addBox(-7.0F, 5.0F, 4.0F, 14.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(60, 28).addBox(-7.0F, 5.0F, -5.0F, 14.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(84, 10).addBox(-6.5F, 6.0F, -4.5F, 13.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(84, 13).addBox(-6.5F, 6.0F, 3.5F, 13.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(58, 46).addBox(-6.0F, 4.0F, -4.0F, 12.0F, 0.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(102, 89).addBox(5.5F, 6.0F, -3.5F, 1.0F, 2.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(14, 103).addBox(-6.5F, 6.0F, -3.5F, 1.0F, 2.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(84, 16).addBox(-7.0F, 5.0F, 5.0F, 14.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(72, 100).addBox(6.0F, 3.0F, -4.0F, 0.0F, 2.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(98, 46).addBox(6.0F, 5.0F, -4.0F, 1.0F, 0.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(88, 100).addBox(-6.0F, 3.0F, -4.0F, 0.0F, 2.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(30, 101).addBox(-7.0F, 5.0F, -4.0F, 1.0F, 0.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(42, 78).addBox(-7.0F, 5.0F, -5.0F, 0.0F, 2.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(62, 79).addBox(7.0F, 5.0F, -5.0F, 0.0F, 2.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(90, 74).addBox(-6.0F, 3.0F, 4.0F, 12.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(104, 107).addBox(-5.0F, 0.0F, 3.0F, 10.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(42, 67).addBox(5.0F, 0.0F, -3.0F, 0.0F, 3.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(110, 26).addBox(5.0F, 3.0F, -3.0F, 1.0F, 0.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(110, 63).addBox(-6.0F, 3.0F, -3.0F, 1.0F, 0.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(0, 107).addBox(-5.0F, 0.0F, -3.0F, 0.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition left_wing = body.addOrReplaceChild("left_wing", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition cube_r8 = left_wing.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(60, 6).addBox(-0.5F, -0.5F, -0.5F, 17.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.9904F, -14.5F, 2.5F, 0.0F, 0.0F, 0.5236F));

        PartDefinition cube_r9 = left_wing.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(60, 22).addBox(-0.5F, -0.5F, -0.5F, 15.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, -7.5F, 2.5F, 0.0F, 0.0F, -0.5236F));

        PartDefinition crystal_c1 = left_wing.addOrReplaceChild("crystal_c1", CubeListBuilder.create().texOffs(56, 116).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.0F, -8.0F, 2.5F, 0.0F, -0.7854F, 0.0F));

        PartDefinition cube_r10 = crystal_c1.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(40, 128).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 4.5275F, 0.3722F, -0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r11 = crystal_c1.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(128, 38).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2255F, 2.3924F, 0.0F, 0.0F, 0.0F, -0.3491F));

        PartDefinition cube_r12 = crystal_c1.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(36, 128).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3119F, 4.8695F, 0.0F, 0.0F, 0.0F, -0.3491F));

        PartDefinition cube_r13 = crystal_c1.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(32, 128).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 2.0504F, -0.7142F, -0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r14 = crystal_c1.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(128, 28).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5675F, 4.1854F, 0.0F, 0.0F, 0.0F, 0.3491F));

        PartDefinition cube_r15 = crystal_c1.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(28, 128).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6539F, 1.7084F, 0.0F, 0.0F, 0.0F, 0.3491F));

        PartDefinition cube_r16 = crystal_c1.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(128, 24).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 4.5275F, -0.3722F, 0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r17 = crystal_c1.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(24, 128).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 2.0504F, 0.7142F, 0.3491F, 0.0F, 0.0F));

        PartDefinition crystal_b = left_wing.addOrReplaceChild("crystal_b", CubeListBuilder.create().texOffs(116, 46).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.0F, -10.0F, 2.5F, 0.0F, -0.7854F, 0.0F));

        PartDefinition cube_r18 = crystal_b.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(128, 20).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 4.5275F, 0.3722F, -0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r19 = crystal_b.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(128, 16).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2255F, 2.3924F, 0.0F, 0.0F, 0.0F, -0.3491F));

        PartDefinition cube_r20 = crystal_b.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(128, 12).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3119F, 4.8695F, 0.0F, 0.0F, 0.0F, -0.3491F));

        PartDefinition cube_r21 = crystal_b.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(128, 8).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 2.0504F, -0.7142F, -0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r22 = crystal_b.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(8, 128).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5675F, 4.1854F, 0.0F, 0.0F, 0.0F, 0.3491F));

        PartDefinition cube_r23 = crystal_b.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(20, 127).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6539F, 1.7084F, 0.0F, 0.0F, 0.0F, 0.3491F));

        PartDefinition cube_r24 = crystal_b.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(16, 127).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 4.5275F, -0.3722F, 0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r25 = crystal_b.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(4, 127).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 2.0504F, 0.7142F, 0.3491F, 0.0F, 0.0F));

        PartDefinition crystal_p = left_wing.addOrReplaceChild("crystal_p", CubeListBuilder.create().texOffs(38, 116).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.0F, -12.0F, 2.5F, 0.0F, -0.7854F, 0.0F));

        PartDefinition cube_r26 = crystal_p.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(0, 127).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 4.5275F, 0.3722F, -0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r27 = crystal_p.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(120, 126).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2255F, 2.3924F, 0.0F, 0.0F, 0.0F, -0.3491F));

        PartDefinition cube_r28 = crystal_p.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(116, 126).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3119F, 4.8695F, 0.0F, 0.0F, 0.0F, -0.3491F));

        PartDefinition cube_r29 = crystal_p.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(112, 126).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 2.0504F, -0.7142F, -0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r30 = crystal_p.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(126, 111).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5675F, 4.1854F, 0.0F, 0.0F, 0.0F, 0.3491F));

        PartDefinition cube_r31 = crystal_p.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(108, 126).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6539F, 1.7084F, 0.0F, 0.0F, 0.0F, 0.3491F));

        PartDefinition cube_r32 = crystal_p.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(126, 107).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 4.5275F, -0.3722F, 0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r33 = crystal_p.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(126, 92).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 2.0504F, 0.7142F, 0.3491F, 0.0F, 0.0F));

        PartDefinition crystal_r = left_wing.addOrReplaceChild("crystal_r", CubeListBuilder.create().texOffs(34, 116).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.0F, -13.0F, 2.5F, 0.0F, -0.7854F, 0.0F));

        PartDefinition cube_r34 = crystal_r.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(126, 88).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 4.5275F, 0.3722F, -0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r35 = crystal_r.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(126, 34).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2255F, 2.3924F, 0.0F, 0.0F, 0.0F, -0.3491F));

        PartDefinition cube_r36 = crystal_r.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(12, 126).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3119F, 4.8695F, 0.0F, 0.0F, 0.0F, -0.3491F));

        PartDefinition cube_r37 = crystal_r.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(126, 4).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 2.0504F, -0.7142F, -0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r38 = crystal_r.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(126, 0).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5675F, 4.1854F, 0.0F, 0.0F, 0.0F, 0.3491F));

        PartDefinition cube_r39 = crystal_r.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(94, 125).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6539F, 1.7084F, 0.0F, 0.0F, 0.0F, 0.3491F));

        PartDefinition cube_r40 = crystal_r.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(124, 124).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 4.5275F, -0.3722F, 0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r41 = crystal_r.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(124, 120).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 2.0504F, 0.7142F, 0.3491F, 0.0F, 0.0F));

        PartDefinition crystal_o = left_wing.addOrReplaceChild("crystal_o", CubeListBuilder.create().texOffs(96, 111).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.0F, -11.0F, 2.5F, 0.0F, -0.7854F, 0.0F));

        PartDefinition cube_r42 = crystal_o.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(124, 116).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 4.5275F, 0.3722F, -0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r43 = crystal_o.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(104, 124).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2255F, 2.3924F, 0.0F, 0.0F, 0.0F, -0.3491F));

        PartDefinition cube_r44 = crystal_o.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(100, 124).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3119F, 4.8695F, 0.0F, 0.0F, 0.0F, -0.3491F));

        PartDefinition cube_r45 = crystal_o.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(90, 124).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 2.0504F, -0.7142F, -0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r46 = crystal_o.addOrReplaceChild("cube_r46", CubeListBuilder.create().texOffs(86, 124).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5675F, 4.1854F, 0.0F, 0.0F, 0.0F, 0.3491F));

        PartDefinition cube_r47 = crystal_o.addOrReplaceChild("cube_r47", CubeListBuilder.create().texOffs(124, 84).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6539F, 1.7084F, 0.0F, 0.0F, 0.0F, 0.3491F));

        PartDefinition cube_r48 = crystal_o.addOrReplaceChild("cube_r48", CubeListBuilder.create().texOffs(82, 124).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 4.5275F, -0.3722F, 0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r49 = crystal_o.addOrReplaceChild("cube_r49", CubeListBuilder.create().texOffs(78, 124).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 2.0504F, 0.7142F, 0.3491F, 0.0F, 0.0F));

        PartDefinition crystal_y = left_wing.addOrReplaceChild("crystal_y", CubeListBuilder.create().texOffs(34, 92).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(21.0F, -9.0F, 2.5F, 0.0F, -0.7854F, 0.0F));

        PartDefinition cube_r50 = crystal_y.addOrReplaceChild("cube_r50", CubeListBuilder.create().texOffs(74, 124).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 4.5275F, 0.3722F, -0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r51 = crystal_y.addOrReplaceChild("cube_r51", CubeListBuilder.create().texOffs(70, 124).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2255F, 2.3924F, 0.0F, 0.0F, 0.0F, -0.3491F));

        PartDefinition cube_r52 = crystal_y.addOrReplaceChild("cube_r52", CubeListBuilder.create().texOffs(124, 69).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3119F, 4.8695F, 0.0F, 0.0F, 0.0F, -0.3491F));

        PartDefinition cube_r53 = crystal_y.addOrReplaceChild("cube_r53", CubeListBuilder.create().texOffs(66, 124).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 2.0504F, -0.7142F, -0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r54 = crystal_y.addOrReplaceChild("cube_r54", CubeListBuilder.create().texOffs(124, 65).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5675F, 4.1854F, 0.0F, 0.0F, 0.0F, 0.3491F));

        PartDefinition cube_r55 = crystal_y.addOrReplaceChild("cube_r55", CubeListBuilder.create().texOffs(62, 124).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6539F, 1.7084F, 0.0F, 0.0F, 0.0F, 0.3491F));

        PartDefinition cube_r56 = crystal_y.addOrReplaceChild("cube_r56", CubeListBuilder.create().texOffs(124, 61).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 4.5275F, -0.3722F, 0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r57 = crystal_y.addOrReplaceChild("cube_r57", CubeListBuilder.create().texOffs(58, 124).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 2.0504F, 0.7142F, 0.3491F, 0.0F, 0.0F));

        PartDefinition crystal_g = left_wing.addOrReplaceChild("crystal_g", CubeListBuilder.create().texOffs(30, 92).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(24.0F, -7.0F, 2.5F, 0.0F, -0.7854F, 0.0F));

        PartDefinition cube_r58 = crystal_g.addOrReplaceChild("cube_r58", CubeListBuilder.create().texOffs(124, 54).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 4.5275F, 0.3722F, -0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r59 = crystal_g.addOrReplaceChild("cube_r59", CubeListBuilder.create().texOffs(54, 124).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2255F, 2.3924F, 0.0F, 0.0F, 0.0F, -0.3491F));

        PartDefinition cube_r60 = crystal_g.addOrReplaceChild("cube_r60", CubeListBuilder.create().texOffs(50, 124).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3119F, 4.8695F, 0.0F, 0.0F, 0.0F, -0.3491F));

        PartDefinition cube_r61 = crystal_g.addOrReplaceChild("cube_r61", CubeListBuilder.create().texOffs(46, 124).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 2.0504F, -0.7142F, -0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r62 = crystal_g.addOrReplaceChild("cube_r62", CubeListBuilder.create().texOffs(42, 124).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5675F, 4.1854F, 0.0F, 0.0F, 0.0F, 0.3491F));

        PartDefinition cube_r63 = crystal_g.addOrReplaceChild("cube_r63", CubeListBuilder.create().texOffs(38, 124).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6539F, 1.7084F, 0.0F, 0.0F, 0.0F, 0.3491F));

        PartDefinition cube_r64 = crystal_g.addOrReplaceChild("cube_r64", CubeListBuilder.create().texOffs(34, 124).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 4.5275F, -0.3722F, 0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r65 = crystal_g.addOrReplaceChild("cube_r65", CubeListBuilder.create().texOffs(124, 30).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 2.0504F, 0.7142F, 0.3491F, 0.0F, 0.0F));

        PartDefinition crystal_c2 = left_wing.addOrReplaceChild("crystal_c2", CubeListBuilder.create().texOffs(38, 82).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(27.0F, -6.0F, 2.5F, 0.0F, -0.7854F, 0.0F));

        PartDefinition cube_r66 = crystal_c2.addOrReplaceChild("cube_r66", CubeListBuilder.create().texOffs(22, 123).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 4.5275F, 0.3722F, -0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r67 = crystal_c2.addOrReplaceChild("cube_r67", CubeListBuilder.create().texOffs(124, 26).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2255F, 2.3924F, 0.0F, 0.0F, 0.0F, -0.3491F));

        PartDefinition cube_r68 = crystal_c2.addOrReplaceChild("cube_r68", CubeListBuilder.create().texOffs(124, 8).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3119F, 4.8695F, 0.0F, 0.0F, 0.0F, -0.3491F));

        PartDefinition cube_r69 = crystal_c2.addOrReplaceChild("cube_r69", CubeListBuilder.create().texOffs(124, 12).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 2.0504F, -0.7142F, -0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r70 = crystal_c2.addOrReplaceChild("cube_r70", CubeListBuilder.create().texOffs(30, 124).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5675F, 4.1854F, 0.0F, 0.0F, 0.0F, 0.3491F));

        PartDefinition cube_r71 = crystal_c2.addOrReplaceChild("cube_r71", CubeListBuilder.create().texOffs(8, 124).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6539F, 1.7084F, 0.0F, 0.0F, 0.0F, 0.3491F));

        PartDefinition cube_r72 = crystal_c2.addOrReplaceChild("cube_r72", CubeListBuilder.create().texOffs(26, 124).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 4.5275F, -0.3722F, 0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r73 = crystal_c2.addOrReplaceChild("cube_r73", CubeListBuilder.create().texOffs(18, 123).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 2.0504F, 0.7142F, 0.3491F, 0.0F, 0.0F));

        PartDefinition right_wing = body.addOrReplaceChild("right_wing", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition cube_r74 = right_wing.addOrReplaceChild("cube_r74", CubeListBuilder.create().texOffs(60, 8).addBox(-16.5F, -0.5F, -0.5F, 17.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.9904F, -14.5F, 2.5F, 0.0F, 0.0F, -0.5236F));

        PartDefinition cube_r75 = right_wing.addOrReplaceChild("cube_r75", CubeListBuilder.create().texOffs(60, 24).addBox(-14.5F, -0.5F, -0.5F, 15.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, -7.5F, 2.5F, 0.0F, 0.0F, 0.5236F));

        PartDefinition crystal_c3 = right_wing.addOrReplaceChild("crystal_c3", CubeListBuilder.create().texOffs(60, 116).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, -8.0F, 2.5F, 0.0F, -0.7854F, 0.0F));

        PartDefinition cube_r76 = crystal_c3.addOrReplaceChild("cube_r76", CubeListBuilder.create().texOffs(56, 128).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 4.5275F, 0.3722F, -0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r77 = crystal_c3.addOrReplaceChild("cube_r77", CubeListBuilder.create().texOffs(128, 54).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2255F, 2.3924F, 0.0F, 0.0F, 0.0F, -0.3491F));

        PartDefinition cube_r78 = crystal_c3.addOrReplaceChild("cube_r78", CubeListBuilder.create().texOffs(52, 128).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3119F, 4.8695F, 0.0F, 0.0F, 0.0F, -0.3491F));

        PartDefinition cube_r79 = crystal_c3.addOrReplaceChild("cube_r79", CubeListBuilder.create().texOffs(128, 50).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 2.0504F, -0.7142F, -0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r80 = crystal_c3.addOrReplaceChild("cube_r80", CubeListBuilder.create().texOffs(48, 128).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5675F, 4.1854F, 0.0F, 0.0F, 0.0F, 0.3491F));

        PartDefinition cube_r81 = crystal_c3.addOrReplaceChild("cube_r81", CubeListBuilder.create().texOffs(128, 46).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6539F, 1.7084F, 0.0F, 0.0F, 0.0F, 0.3491F));

        PartDefinition cube_r82 = crystal_c3.addOrReplaceChild("cube_r82", CubeListBuilder.create().texOffs(44, 128).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 4.5275F, -0.3722F, 0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r83 = crystal_c3.addOrReplaceChild("cube_r83", CubeListBuilder.create().texOffs(128, 42).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 2.0504F, 0.7142F, 0.3491F, 0.0F, 0.0F));

        PartDefinition crystal_b2 = right_wing.addOrReplaceChild("crystal_b2", CubeListBuilder.create().texOffs(64, 116).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.0F, -10.0F, 2.5F, 0.0F, -0.7854F, 0.0F));

        PartDefinition cube_r84 = crystal_b2.addOrReplaceChild("cube_r84", CubeListBuilder.create().texOffs(72, 128).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 4.5275F, 0.3722F, -0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r85 = crystal_b2.addOrReplaceChild("cube_r85", CubeListBuilder.create().texOffs(128, 70).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2255F, 2.3924F, 0.0F, 0.0F, 0.0F, -0.3491F));

        PartDefinition cube_r86 = crystal_b2.addOrReplaceChild("cube_r86", CubeListBuilder.create().texOffs(68, 128).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3119F, 4.8695F, 0.0F, 0.0F, 0.0F, -0.3491F));

        PartDefinition cube_r87 = crystal_b2.addOrReplaceChild("cube_r87", CubeListBuilder.create().texOffs(128, 66).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 2.0504F, -0.7142F, -0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r88 = crystal_b2.addOrReplaceChild("cube_r88", CubeListBuilder.create().texOffs(64, 128).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5675F, 4.1854F, 0.0F, 0.0F, 0.0F, 0.3491F));

        PartDefinition cube_r89 = crystal_b2.addOrReplaceChild("cube_r89", CubeListBuilder.create().texOffs(128, 62).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6539F, 1.7084F, 0.0F, 0.0F, 0.0F, 0.3491F));

        PartDefinition cube_r90 = crystal_b2.addOrReplaceChild("cube_r90", CubeListBuilder.create().texOffs(60, 128).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 4.5275F, -0.3722F, 0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r91 = crystal_b2.addOrReplaceChild("cube_r91", CubeListBuilder.create().texOffs(128, 58).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 2.0504F, 0.7142F, 0.3491F, 0.0F, 0.0F));

        PartDefinition crystal_p2 = right_wing.addOrReplaceChild("crystal_p2", CubeListBuilder.create().texOffs(68, 116).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.0F, -12.0F, 2.5F, 0.0F, -0.7854F, 0.0F));

        PartDefinition cube_r92 = crystal_p2.addOrReplaceChild("cube_r92", CubeListBuilder.create().texOffs(128, 96).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 4.5275F, 0.3722F, -0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r93 = crystal_p2.addOrReplaceChild("cube_r93", CubeListBuilder.create().texOffs(88, 128).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2255F, 2.3924F, 0.0F, 0.0F, 0.0F, -0.3491F));

        PartDefinition cube_r94 = crystal_p2.addOrReplaceChild("cube_r94", CubeListBuilder.create().texOffs(84, 128).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3119F, 4.8695F, 0.0F, 0.0F, 0.0F, -0.3491F));

        PartDefinition cube_r95 = crystal_p2.addOrReplaceChild("cube_r95", CubeListBuilder.create().texOffs(128, 82).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 2.0504F, -0.7142F, -0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r96 = crystal_p2.addOrReplaceChild("cube_r96", CubeListBuilder.create().texOffs(80, 128).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5675F, 4.1854F, 0.0F, 0.0F, 0.0F, 0.3491F));

        PartDefinition cube_r97 = crystal_p2.addOrReplaceChild("cube_r97", CubeListBuilder.create().texOffs(128, 78).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6539F, 1.7084F, 0.0F, 0.0F, 0.0F, 0.3491F));

        PartDefinition cube_r98 = crystal_p2.addOrReplaceChild("cube_r98", CubeListBuilder.create().texOffs(76, 128).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 4.5275F, -0.3722F, 0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r99 = crystal_p2.addOrReplaceChild("cube_r99", CubeListBuilder.create().texOffs(128, 74).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 2.0504F, 0.7142F, 0.3491F, 0.0F, 0.0F));

        PartDefinition crystal_r2 = right_wing.addOrReplaceChild("crystal_r2", CubeListBuilder.create().texOffs(72, 116).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.0F, -13.0F, 2.5F, 0.0F, -0.7854F, 0.0F));

        PartDefinition cube_r100 = crystal_r2.addOrReplaceChild("cube_r100", CubeListBuilder.create().texOffs(128, 127).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 4.5275F, 0.3722F, -0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r101 = crystal_r2.addOrReplaceChild("cube_r101", CubeListBuilder.create().texOffs(124, 128).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2255F, 2.3924F, 0.0F, 0.0F, 0.0F, -0.3491F));

        PartDefinition cube_r102 = crystal_r2.addOrReplaceChild("cube_r102", CubeListBuilder.create().texOffs(128, 123).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3119F, 4.8695F, 0.0F, 0.0F, 0.0F, -0.3491F));

        PartDefinition cube_r103 = crystal_r2.addOrReplaceChild("cube_r103", CubeListBuilder.create().texOffs(128, 119).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 2.0504F, -0.7142F, -0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r104 = crystal_r2.addOrReplaceChild("cube_r104", CubeListBuilder.create().texOffs(128, 115).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5675F, 4.1854F, 0.0F, 0.0F, 0.0F, 0.3491F));

        PartDefinition cube_r105 = crystal_r2.addOrReplaceChild("cube_r105", CubeListBuilder.create().texOffs(102, 128).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6539F, 1.7084F, 0.0F, 0.0F, 0.0F, 0.3491F));

        PartDefinition cube_r106 = crystal_r2.addOrReplaceChild("cube_r106", CubeListBuilder.create().texOffs(128, 100).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 4.5275F, -0.3722F, 0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r107 = crystal_r2.addOrReplaceChild("cube_r107", CubeListBuilder.create().texOffs(98, 128).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 2.0504F, 0.7142F, 0.3491F, 0.0F, 0.0F));

        PartDefinition crystal_o2 = right_wing.addOrReplaceChild("crystal_o2", CubeListBuilder.create().texOffs(76, 116).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.0F, -11.0F, 2.5F, 0.0F, -0.7854F, 0.0F));

        PartDefinition cube_r108 = crystal_o2.addOrReplaceChild("cube_r108", CubeListBuilder.create().texOffs(130, 104).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 4.5275F, 0.3722F, -0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r109 = crystal_o2.addOrReplaceChild("cube_r109", CubeListBuilder.create().texOffs(130, 90).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2255F, 2.3924F, 0.0F, 0.0F, 0.0F, -0.3491F));

        PartDefinition cube_r110 = crystal_o2.addOrReplaceChild("cube_r110", CubeListBuilder.create().texOffs(130, 86).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3119F, 4.8695F, 0.0F, 0.0F, 0.0F, -0.3491F));

        PartDefinition cube_r111 = crystal_o2.addOrReplaceChild("cube_r111", CubeListBuilder.create().texOffs(130, 32).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 2.0504F, -0.7142F, -0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r112 = crystal_o2.addOrReplaceChild("cube_r112", CubeListBuilder.create().texOffs(12, 130).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5675F, 4.1854F, 0.0F, 0.0F, 0.0F, 0.3491F));

        PartDefinition cube_r113 = crystal_o2.addOrReplaceChild("cube_r113", CubeListBuilder.create().texOffs(130, 4).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6539F, 1.7084F, 0.0F, 0.0F, 0.0F, 0.3491F));

        PartDefinition cube_r114 = crystal_o2.addOrReplaceChild("cube_r114", CubeListBuilder.create().texOffs(130, 0).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 4.5275F, -0.3722F, 0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r115 = crystal_o2.addOrReplaceChild("cube_r115", CubeListBuilder.create().texOffs(92, 129).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 2.0504F, 0.7142F, 0.3491F, 0.0F, 0.0F));

        PartDefinition crystal_y2 = right_wing.addOrReplaceChild("crystal_y2", CubeListBuilder.create().texOffs(80, 116).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-21.0F, -9.0F, 2.5F, 0.0F, -0.7854F, 0.0F));

        PartDefinition cube_r116 = crystal_y2.addOrReplaceChild("cube_r116", CubeListBuilder.create().texOffs(16, 131).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 4.5275F, 0.3722F, -0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r117 = crystal_y2.addOrReplaceChild("cube_r117", CubeListBuilder.create().texOffs(4, 131).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2255F, 2.3924F, 0.0F, 0.0F, 0.0F, -0.3491F));

        PartDefinition cube_r118 = crystal_y2.addOrReplaceChild("cube_r118", CubeListBuilder.create().texOffs(0, 131).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3119F, 4.8695F, 0.0F, 0.0F, 0.0F, -0.3491F));

        PartDefinition cube_r119 = crystal_y2.addOrReplaceChild("cube_r119", CubeListBuilder.create().texOffs(118, 130).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 2.0504F, -0.7142F, -0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r120 = crystal_y2.addOrReplaceChild("cube_r120", CubeListBuilder.create().texOffs(114, 130).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5675F, 4.1854F, 0.0F, 0.0F, 0.0F, 0.3491F));

        PartDefinition cube_r121 = crystal_y2.addOrReplaceChild("cube_r121", CubeListBuilder.create().texOffs(110, 130).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6539F, 1.7084F, 0.0F, 0.0F, 0.0F, 0.3491F));

        PartDefinition cube_r122 = crystal_y2.addOrReplaceChild("cube_r122", CubeListBuilder.create().texOffs(130, 108).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 4.5275F, -0.3722F, 0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r123 = crystal_y2.addOrReplaceChild("cube_r123", CubeListBuilder.create().texOffs(106, 130).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 2.0504F, 0.7142F, 0.3491F, 0.0F, 0.0F));

        PartDefinition crystal_g2 = right_wing.addOrReplaceChild("crystal_g2", CubeListBuilder.create().texOffs(100, 116).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-24.0F, -7.0F, 2.5F, 0.0F, -0.7854F, 0.0F));

        PartDefinition cube_r124 = crystal_g2.addOrReplaceChild("cube_r124", CubeListBuilder.create().texOffs(24, 132).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 4.5275F, 0.3722F, -0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r125 = crystal_g2.addOrReplaceChild("cube_r125", CubeListBuilder.create().texOffs(132, 20).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2255F, 2.3924F, 0.0F, 0.0F, 0.0F, -0.3491F));

        PartDefinition cube_r126 = crystal_g2.addOrReplaceChild("cube_r126", CubeListBuilder.create().texOffs(132, 16).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3119F, 4.8695F, 0.0F, 0.0F, 0.0F, -0.3491F));

        PartDefinition cube_r127 = crystal_g2.addOrReplaceChild("cube_r127", CubeListBuilder.create().texOffs(132, 12).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 2.0504F, -0.7142F, -0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r128 = crystal_g2.addOrReplaceChild("cube_r128", CubeListBuilder.create().texOffs(132, 8).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5675F, 4.1854F, 0.0F, 0.0F, 0.0F, 0.3491F));

        PartDefinition cube_r129 = crystal_g2.addOrReplaceChild("cube_r129", CubeListBuilder.create().texOffs(8, 132).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6539F, 1.7084F, 0.0F, 0.0F, 0.0F, 0.3491F));

        PartDefinition cube_r130 = crystal_g2.addOrReplaceChild("cube_r130", CubeListBuilder.create().texOffs(128, 131).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 4.5275F, -0.3722F, 0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r131 = crystal_g2.addOrReplaceChild("cube_r131", CubeListBuilder.create().texOffs(20, 131).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 2.0504F, 0.7142F, 0.3491F, 0.0F, 0.0F));

        PartDefinition crystal_c4 = right_wing.addOrReplaceChild("crystal_c4", CubeListBuilder.create().texOffs(104, 116).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-27.0F, -6.0F, 2.5F, 0.0F, -0.7854F, 0.0F));

        PartDefinition cube_r132 = crystal_c4.addOrReplaceChild("cube_r132", CubeListBuilder.create().texOffs(132, 40).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 4.5275F, 0.3722F, -0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r133 = crystal_c4.addOrReplaceChild("cube_r133", CubeListBuilder.create().texOffs(40, 132).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2255F, 2.3924F, 0.0F, 0.0F, 0.0F, -0.3491F));

        PartDefinition cube_r134 = crystal_c4.addOrReplaceChild("cube_r134", CubeListBuilder.create().texOffs(132, 36).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3119F, 4.8695F, 0.0F, 0.0F, 0.0F, -0.3491F));

        PartDefinition cube_r135 = crystal_c4.addOrReplaceChild("cube_r135", CubeListBuilder.create().texOffs(36, 132).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 2.0504F, -0.7142F, -0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r136 = crystal_c4.addOrReplaceChild("cube_r136", CubeListBuilder.create().texOffs(32, 132).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5675F, 4.1854F, 0.0F, 0.0F, 0.0F, 0.3491F));

        PartDefinition cube_r137 = crystal_c4.addOrReplaceChild("cube_r137", CubeListBuilder.create().texOffs(132, 28).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6539F, 1.7084F, 0.0F, 0.0F, 0.0F, 0.3491F));

        PartDefinition cube_r138 = crystal_c4.addOrReplaceChild("cube_r138", CubeListBuilder.create().texOffs(28, 132).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 4.5275F, -0.3722F, 0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r139 = crystal_c4.addOrReplaceChild("cube_r139", CubeListBuilder.create().texOffs(132, 24).addBox(0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 2.0504F, 0.7142F, 0.3491F, 0.0F, 0.0F));

        PartDefinition left_arm = Flandre.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(0, 91).addBox(-1.0F, -1.0F, -2.0F, 3.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(5.0F, -23.0F, 0.0F));

        PartDefinition right_arm = Flandre.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(58, 91).addBox(-2.0F, -1.0F, -2.0F, 3.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-5.0F, -23.0F, 0.0F));

        PartDefinition Levatein = right_arm.addOrReplaceChild("Levatein", CubeListBuilder.create().texOffs(0, 30).addBox(-0.5F, -0.5F, -52.0F, 1.0F, 1.0F, 28.0F, new CubeDeformation(0.0F))
                .texOffs(94, 54).addBox(-0.5331F, -0.5F, 22.6782F, 1.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(90, 76).addBox(4.5402F, -0.5F, 40.6172F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(108, 37).addBox(10.7233F, -0.5F, 41.6352F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(4.8329F, -0.5F, -15.3481F, 1.0F, 1.0F, 29.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.0F, 0.0F, 1.5708F));

        PartDefinition cube_r140 = Levatein.addOrReplaceChild("cube_r140", CubeListBuilder.create().texOffs(60, 10).addBox(-0.5F, -0.5F, -3.0F, 1.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.8999F, 0.0F, 16.0F, 0.0F, -0.5236F, 0.0F));

        PartDefinition cube_r141 = Levatein.addOrReplaceChild("cube_r141", CubeListBuilder.create().texOffs(44, 115).addBox(-0.5F, -0.5F, -3.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.679F, 0.0F, -17.0564F, 0.0F, 0.3491F, 0.0F));

        PartDefinition cube_r142 = Levatein.addOrReplaceChild("cube_r142", CubeListBuilder.create().texOffs(30, 109).addBox(-0.5F, -0.5F, -3.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8114F, 0.0F, -22.0233F, 0.0F, 0.6981F, 0.0F));

        PartDefinition cube_r143 = Levatein.addOrReplaceChild("cube_r143", CubeListBuilder.create().texOffs(116, 116).addBox(-0.5F, -0.5F, -4.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.3872F, 0.0F, 48.1612F, 0.0F, -0.1745F, 0.0F));

        PartDefinition cube_r144 = Levatein.addOrReplaceChild("cube_r144", CubeListBuilder.create().texOffs(24, 116).addBox(-0.5F, -0.5F, -4.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.7413F, 0.0F, 43.4701F, 0.0F, -1.0472F, 0.0F));

        PartDefinition cube_r145 = Levatein.addOrReplaceChild("cube_r145", CubeListBuilder.create().texOffs(108, 116).addBox(-0.5F, -0.5F, -4.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.5223F, 0.0F, 44.7512F, 0.0F, 0.5236F, 0.0F));

        PartDefinition cube_r146 = Levatein.addOrReplaceChild("cube_r146", CubeListBuilder.create().texOffs(114, 22).addBox(-0.5F, -0.5F, -4.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.5223F, 0.0F, 45.2512F, 0.0F, -0.5236F, 0.0F));

        PartDefinition cube_r147 = Levatein.addOrReplaceChild("cube_r147", CubeListBuilder.create().texOffs(72, 96).addBox(-0.5F, -0.5F, -4.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.6563F, 0.0F, 45.2512F, 0.0F, 0.5236F, 0.0F));

        PartDefinition cube_r148 = Levatein.addOrReplaceChild("cube_r148", CubeListBuilder.create().texOffs(70, 110).addBox(-1.5F, -0.5F, -4.0F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.9931F, 0.0F, 42.1414F, 0.0F, 0.8727F, 0.0F));

        PartDefinition cube_r149 = Levatein.addOrReplaceChild("cube_r149", CubeListBuilder.create().texOffs(112, 10).addBox(-0.5F, -0.5F, -4.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.6359F, 0.0F, 41.3754F, 0.0F, 0.8727F, 0.0F));

        PartDefinition cube_r150 = Levatein.addOrReplaceChild("cube_r150", CubeListBuilder.create().texOffs(16, 75).addBox(-0.5F, -0.5F, -2.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.4742F, 0.0F, 40.7096F, 0.0F, 1.3963F, 0.0F));

        PartDefinition cube_r151 = Levatein.addOrReplaceChild("cube_r151", CubeListBuilder.create().texOffs(0, 116).addBox(-0.5F, -0.5F, -3.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.6478F, 0.0F, 39.7248F, 0.0F, 1.3963F, 0.0F));

        PartDefinition cube_r152 = Levatein.addOrReplaceChild("cube_r152", CubeListBuilder.create().texOffs(84, 111).addBox(-0.5F, -0.5F, -4.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.8215F, 0.0F, 38.74F, 0.0F, 1.3963F, 0.0F));

        PartDefinition cube_r153 = Levatein.addOrReplaceChild("cube_r153", CubeListBuilder.create().texOffs(102, 110).addBox(-0.5F, -0.5F, -4.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.7023F, 0.0F, 46.2049F, 0.0F, -0.3491F, 0.0F));

        PartDefinition cube_r154 = Levatein.addOrReplaceChild("cube_r154", CubeListBuilder.create().texOffs(72, 91).addBox(-0.5F, -0.5F, -4.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.1572F, 0.0F, 40.9385F, 0.0F, 0.6981F, 0.0F));

        PartDefinition cube_r155 = Levatein.addOrReplaceChild("cube_r155", CubeListBuilder.create().texOffs(96, 0).addBox(-0.5F, -0.5F, -4.0F, 1.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3048F, 0.0F, 34.266F, 0.0F, 0.3491F, 0.0F));

        PartDefinition flont = Levatein.addOrReplaceChild("flont", CubeListBuilder.create().texOffs(130, 94).addBox(1.4572F, -0.5F, -6.7444F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(130, 112).addBox(-3.4169F, -0.5F, -6.7444F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(44, 132).addBox(-0.9799F, -0.5F, 3.3603F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(50, 132).addBox(1.9094F, -0.5F, 4.4119F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(132, 50).addBox(1.9094F, -0.5F, 0.8407F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(92, 22).addBox(-4.0906F, -0.5F, -1.1593F, 8.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(12, 112).addBox(-3.5906F, -0.5F, -2.1593F, 7.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(42, 76).addBox(-3.0906F, -0.5F, -3.1593F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(114, 74).addBox(-2.0906F, -0.5F, -4.1593F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(0, 121).addBox(-1.5906F, -0.5F, -5.1593F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(132, 52).addBox(-1.0906F, -0.5F, 1.8407F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(132, 54).addBox(-3.8692F, -0.5F, 4.4119F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(42, 121).addBox(4.4415F, -0.5F, 2.1263F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(62, 132).addBox(-3.8692F, -0.5F, 0.8407F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(48, 121).addBox(-1.3371F, -0.5F, 2.1263F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(84, 121).addBox(0.3773F, -0.5F, 2.1263F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(90, 121).addBox(-5.4013F, -0.5F, 2.1263F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-0.0201F, 0.0F, -40.3603F));

        PartDefinition cube_r156 = flont.addOrReplaceChild("cube_r156", CubeListBuilder.create().texOffs(114, 110).addBox(0.0F, -0.5F, -4.5F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.3698F, 0.0F, -2.9552F, 0.0F, -0.6981F, 0.0F));

        PartDefinition cube_r157 = flont.addOrReplaceChild("cube_r157", CubeListBuilder.create().texOffs(12, 114).addBox(0.0F, -0.5F, -4.5F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.644F, 0.0F, -2.3124F, 0.0F, 0.6981F, 0.0F));

        PartDefinition cube_r158 = flont.addOrReplaceChild("cube_r158", CubeListBuilder.create().texOffs(114, 0).addBox(0.0F, -0.5F, -4.5F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.2302F, 0.0F, 1.6565F, 0.0F, -0.3491F, 0.0F));

        PartDefinition cube_r159 = flont.addOrReplaceChild("cube_r159", CubeListBuilder.create().texOffs(112, 54).addBox(0.0F, -0.5F, -4.5F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.3308F, 0.0F, 1.9985F, 0.0F, 0.3491F, 0.0F));

        PartDefinition cube_r160 = flont.addOrReplaceChild("cube_r160", CubeListBuilder.create().texOffs(132, 62).addBox(-1.0F, -0.5F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4245F, 0.0F, 1.8665F, 0.0F, -0.6981F, 0.0F));

        PartDefinition cube_r161 = flont.addOrReplaceChild("cube_r161", CubeListBuilder.create().texOffs(132, 60).addBox(-1.0F, -0.5F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.3138F, 0.0F, 1.8665F, 0.0F, 0.6981F, 0.0F));

        PartDefinition cube_r162 = flont.addOrReplaceChild("cube_r162", CubeListBuilder.create().texOffs(132, 58).addBox(-1.0F, -0.5F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4245F, 0.0F, 4.3861F, 0.0F, 0.6981F, 0.0F));

        PartDefinition cube_r163 = flont.addOrReplaceChild("cube_r163", CubeListBuilder.create().texOffs(132, 56).addBox(-1.0F, -0.5F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4648F, 0.0F, 1.8665F, 0.0F, 0.6981F, 0.0F));

        PartDefinition cube_r164 = flont.addOrReplaceChild("cube_r164", CubeListBuilder.create().texOffs(56, 132).addBox(-1.0F, -0.5F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.3541F, 0.0F, 4.3861F, 0.0F, 0.6981F, 0.0F));

        PartDefinition cube_r165 = flont.addOrReplaceChild("cube_r165", CubeListBuilder.create().texOffs(132, 48).addBox(-1.0F, -0.5F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.3138F, 0.0F, 4.3861F, 0.0F, -0.6981F, 0.0F));

        PartDefinition cube_r166 = flont.addOrReplaceChild("cube_r166", CubeListBuilder.create().texOffs(132, 46).addBox(-1.0F, -0.5F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.3541F, 0.0F, 1.8665F, 0.0F, -0.6981F, 0.0F));

        PartDefinition cube_r167 = flont.addOrReplaceChild("cube_r167", CubeListBuilder.create().texOffs(132, 44).addBox(-1.0F, -0.5F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4648F, 0.0F, 4.3861F, 0.0F, -0.6981F, 0.0F));

        PartDefinition cube_r168 = flont.addOrReplaceChild("cube_r168", CubeListBuilder.create().texOffs(18, 121).addBox(-1.0F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.6276F, 0.0F, -5.0758F, 0.0F, 0.6981F, 0.0F));

        PartDefinition cube_r169 = flont.addOrReplaceChild("cube_r169", CubeListBuilder.create().texOffs(116, 120).addBox(-1.0F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.9018F, 0.0F, -5.7186F, 0.0F, -0.6981F, 0.0F));

        PartDefinition cube_r170 = flont.addOrReplaceChild("cube_r170", CubeListBuilder.create().texOffs(132, 119).addBox(-1.0F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6482F, 0.0F, -5.9325F, 0.0F, -0.3491F, 0.0F));

        PartDefinition cube_r171 = flont.addOrReplaceChild("cube_r171", CubeListBuilder.create().texOffs(132, 117).addBox(-1.0F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6282F, 0.0F, -6.2745F, 0.0F, 0.3491F, 0.0F));

        PartDefinition left_leg = Flandre.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(74, 63).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, -12.0F, 0.0F));

        PartDefinition right_leg = Flandre.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(0, 75).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, -12.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 256, 256);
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

            this.left_wing.yRot  = -0.4F;
            this.right_wing.yRot = 0.4F;
            this.left_wing.zRot  = 0F;
            this.right_wing.zRot = 0F;
        } else {
            float flap = Mth.sin(ageInTicks * 1.5F) * 0.1F;
            this.left_wing.yRot  = -flap;
            this.right_wing.yRot = flap;

            // 上下にも少し動きをつけると自然
            this.left_wing.zRot  = -flap * 0.3F;
            this.right_wing.zRot = flap * 0.3F;
        }

        // --- 待機アニメ（ゆらゆら） ---
        float idleSwing = 0.05F * Mth.sin(ageInTicks * 0.1F);
        this.right_arm.zRot = idleSwing;
        this.left_arm.zRot  = -idleSwing;

        this.Levatein.xScale = 0.75F;
        this.Levatein.yScale = 0.75F;
        this.Levatein.zScale = 0.75F;

        this.head.yRot = netHeadYaw * ((float)Math.PI / 180F);
        this.head.xRot = headPitch * ((float)Math.PI / 180F);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        Flandre.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}