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

public class MarisaModel<T extends Entity> extends EntityModel<T> {
    // This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "marisa"), "main");
    private final ModelPart Marisa;
    private final ModelPart left_leg;
    private final ModelPart bone3;
    private final ModelPart right_leg;
    private final ModelPart bone4;
    private final ModelPart body;
    private final ModelPart bone;
    private final ModelPart bone2;
    private final ModelPart bone5;
    private final ModelPart left_arm;
    private final ModelPart right_arm;
    private final ModelPart head;
    private final ModelPart hair;
    private final ModelPart hat;
    private final ModelPart bone6;

    public MarisaModel(ModelPart root) {
        this.Marisa = root.getChild("Marisa");
        this.left_leg = this.Marisa.getChild("left_leg");
        this.bone3 = this.left_leg.getChild("bone3");
        this.right_leg = this.Marisa.getChild("right_leg");
        this.bone4 = this.right_leg.getChild("bone4");
        this.body = this.Marisa.getChild("body");
        this.bone = this.body.getChild("bone");
        this.bone2 = this.body.getChild("bone2");
        this.bone5 = this.body.getChild("bone5");
        this.left_arm = this.Marisa.getChild("left_arm");
        this.right_arm = this.Marisa.getChild("right_arm");
        this.head = this.Marisa.getChild("head");
        this.hair = this.head.getChild("hair");
        this.hat = this.head.getChild("hat");
        this.bone6 = this.hat.getChild("bone6");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition Marisa = partdefinition.addOrReplaceChild("Marisa", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition left_leg = Marisa.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(68, 83).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, -12.0F, 0.0F));

        PartDefinition bone3 = left_leg.addOrReplaceChild("bone3", CubeListBuilder.create().texOffs(68, 79).addBox(-0.5F, -11.5F, -2.5F, 5.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(74, 116).addBox(-0.5F, -11.5F, 2.5F, 5.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(58, 90).addBox(-0.5F, -11.5F, -2.5F, 0.0F, 4.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(112, 48).addBox(4.5F, -11.5F, -2.5F, 0.0F, 4.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(72, 53).addBox(-1.0F, -8.0F, -3.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(110, 105).addBox(-1.0F, -8.0F, 2.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(46, 71).addBox(4.0F, -8.0F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(88, 114).addBox(-1.0F, -8.0F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, 12.0F, 0.0F));

        PartDefinition right_leg = Marisa.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(84, 83).addBox(-4.0F, -12.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition bone4 = right_leg.addOrReplaceChild("bone4", CubeListBuilder.create().texOffs(116, 81).addBox(-4.5F, -11.5F, -2.5F, 5.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(116, 85).addBox(-4.5F, -11.5F, 2.5F, 5.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(102, 112).addBox(-4.5F, -11.5F, -2.5F, 0.0F, 4.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(112, 112).addBox(0.5F, -11.5F, -2.5F, 0.0F, 4.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(74, 107).addBox(-5.0F, -8.0F, -3.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(46, 76).addBox(-4.0F, -8.0F, -3.0F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(88, 22).addBox(-4.0F, -8.0F, 2.0F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(88, 107).addBox(0.0F, -8.0F, -3.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition body = Marisa.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 59).addBox(-4.0F, -24.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition bone = body.addOrReplaceChild("bone", CubeListBuilder.create().texOffs(14, 93).addBox(-4.5F, -20.5F, -2.5F, 9.0F, 9.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(22, 75).addBox(-4.5F, -24.5F, -2.5F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(0, 113).addBox(-4.5F, -24.5F, -2.5F, 1.0F, 0.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(114, 16).addBox(3.5F, -24.5F, -2.5F, 1.0F, 0.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(80, 0).addBox(3.5F, -24.5F, -2.5F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(86, 53).addBox(3.5F, -24.5F, 2.5F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(96, 24).addBox(-4.5F, -24.5F, 2.5F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(40, 90).addBox(-4.5F, -22.5F, 2.5F, 9.0F, 11.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(14, 102).addBox(4.5F, -19.5F, -2.5F, 0.0F, 8.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(102, 48).addBox(-4.5F, -19.5F, -2.5F, 0.0F, 8.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(14, 90).addBox(-3.0F, -19.0F, -3.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(92, 31).addBox(-3.0F, -15.0F, -3.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(92, 33).addBox(2.0F, -15.0F, -3.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(92, 35).addBox(2.0F, -19.0F, -3.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition bone2 = body.addOrReplaceChild("bone2", CubeListBuilder.create().texOffs(60, 31).addBox(-5.0F, -12.0F, -3.0F, 10.0F, 1.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(88, 18).addBox(-6.0F, -11.0F, -4.0F, 12.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(88, 20).addBox(-6.0F, -11.0F, 3.0F, 12.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(42, 103).addBox(-6.0F, -11.0F, -3.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(0, 106).addBox(5.0F, -11.0F, -3.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(96, 65).addBox(-7.0F, -10.0F, -4.0F, 1.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(96, 74).addBox(6.0F, -10.0F, -4.0F, 1.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(56, 68).addBox(-8.0F, -9.0F, -5.0F, 1.0F, 1.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(24, 71).addBox(7.0F, -9.0F, -5.0F, 1.0F, 1.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(62, 11).addBox(-9.0F, -8.0F, -6.0F, 1.0F, 1.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(62, 55).addBox(8.0F, -8.0F, -6.0F, 1.0F, 1.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(32, 12).addBox(-10.0F, -7.0F, -7.0F, 1.0F, 1.0F, 14.0F, new CubeDeformation(0.0F))
                .texOffs(0, 44).addBox(9.0F, -7.0F, -7.0F, 1.0F, 1.0F, 14.0F, new CubeDeformation(0.0F))
                .texOffs(66, 45).addBox(-7.0F, -10.0F, -5.0F, 14.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(66, 47).addBox(-7.0F, -10.0F, 4.0F, 14.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(62, 24).addBox(-8.0F, -9.0F, -6.0F, 16.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(66, 43).addBox(-8.0F, -9.0F, 5.0F, 16.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(60, 27).addBox(-9.0F, -8.0F, -7.0F, 18.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(60, 29).addBox(-9.0F, -8.0F, 6.0F, 18.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(40, 9).addBox(-10.0F, -7.0F, -8.0F, 20.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(30, 53).addBox(-10.0F, -7.0F, 7.0F, 20.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(60, 38).addBox(-9.5F, -6.0F, -7.5F, 19.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(30, 28).addBox(-9.5F, -6.0F, -7.5F, 0.0F, 1.0F, 15.0F, new CubeDeformation(0.0F))
                .texOffs(0, 28).addBox(9.5F, -6.0F, -7.5F, 0.0F, 1.0F, 15.0F, new CubeDeformation(0.0F))
                .texOffs(60, 39).addBox(-9.5F, -6.0F, 7.5F, 19.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition bone5 = body.addOrReplaceChild("bone5", CubeListBuilder.create().texOffs(24, 64).addBox(-5.0F, -13.0F, -3.0F, 10.0F, 1.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(60, 40).addBox(-8.5F, -13.5F, 3.0F, 17.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(114, 24).addBox(-3.0F, -13.5F, 3.0F, 6.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition cube_r1 = bone5.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(114, 30).addBox(-3.0F, -1.5F, 0.0F, 6.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.306F, -11.0644F, 3.0F, 0.0F, 0.0F, -0.3491F));

        PartDefinition cube_r2 = bone5.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(114, 27).addBox(-3.0F, -1.5F, 0.0F, 6.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.6481F, -12.9959F, 3.0F, 0.0F, 0.0F, -0.3491F));

        PartDefinition cube_r3 = bone5.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(114, 64).addBox(-3.0F, -1.5F, 0.0F, 6.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.6481F, -12.9959F, 3.0F, 0.0F, 0.0F, 0.3491F));

        PartDefinition cube_r4 = bone5.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(114, 21).addBox(-3.0F, -1.5F, 0.0F, 6.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.306F, -11.0644F, 3.0F, 0.0F, 0.0F, 0.3491F));

        PartDefinition cube_r5 = bone5.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(112, 10).addBox(7.0F, 0.0F, -6.0F, 1.0F, 0.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(92, 99).addBox(6.0F, 0.0F, -7.0F, 1.0F, 0.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(110, 99).addBox(-5.0F, 0.0F, -6.0F, 1.0F, 0.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(74, 99).addBox(-4.0F, 0.0F, -7.0F, 1.0F, 0.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(40, 0).addBox(-3.0F, 0.0F, -8.0F, 9.0F, 0.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, -11.9991F, -3.3655F, 0.7854F, 0.0F, 0.0F));

        PartDefinition left_arm = Marisa.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(88, 49).addBox(-1.0F, -1.0F, -2.0F, 3.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(5.0F, -23.0F, 0.0F));

        PartDefinition right_arm = Marisa.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(0, 90).addBox(-2.0F, -1.0F, -2.0F, 3.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-5.0F, -23.0F, 0.0F));

        PartDefinition head = Marisa.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 12).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -24.0F, 0.0F));

        PartDefinition hair = head.addOrReplaceChild("hair", CubeListBuilder.create().texOffs(0, 75).addBox(-4.5F, -8.5F, -4.5F, 0.0F, 6.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(58, 99).addBox(-4.5F, -2.5F, -3.5F, 0.0F, 3.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(76, 0).addBox(-4.5F, 0.5F, 2.5F, 0.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(30, 44).addBox(-4.5F, -8.5F, -4.5F, 9.0F, 0.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(98, 33).addBox(-4.5F, -8.5F, 4.5F, 9.0F, 9.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(24, 59).addBox(1.5F, 0.5F, 4.5F, 3.0F, 5.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(114, 73).addBox(-4.5F, 0.5F, 4.5F, 6.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(78, 68).addBox(4.5F, -8.5F, -4.5F, 0.0F, 6.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(98, 22).addBox(4.5F, -2.5F, -3.5F, 0.0F, 3.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(18, 75).addBox(4.5F, 0.5F, 2.5F, 0.0F, 4.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(70, 110).addBox(4.5F, -6.5F, -3.5F, 1.0F, 13.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(102, 61).addBox(-4.5F, -8.5F, -4.5F, 9.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(96, 31).addBox(3.5F, -5.5F, -4.5F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(32, 27).addBox(-1.5F, -5.5F, -4.5F, 3.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(38, 27).addBox(-0.5F, -4.5F, -4.5F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(22, 79).addBox(-4.5F, -5.5F, -4.5F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition hat = head.addOrReplaceChild("hat", CubeListBuilder.create().texOffs(24, 103).addBox(5.0F, -7.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(24, 116).addBox(5.0F, -7.0F, 2.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(104, 0).addBox(-10.0F, -8.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(12, 115).addBox(-9.0F, -9.0F, -4.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(116, 33).addBox(-9.0F, -7.0F, 2.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(40, 115).addBox(5.0F, -8.0F, -4.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(116, 97).addBox(-8.0F, -9.0F, -5.0F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(46, 119).addBox(-8.0F, -7.0F, 4.0F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(0, 118).addBox(3.0F, -8.0F, -7.0F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(118, 109).addBox(3.0F, -6.0F, 6.0F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(116, 91).addBox(-7.0F, -9.0F, -7.0F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(116, 95).addBox(-7.0F, -7.0F, 6.0F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(10, 118).addBox(-6.0F, -9.0F, -8.0F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(56, 119).addBox(-6.0F, -7.0F, 7.0F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(36, 118).addBox(2.0F, -9.0F, -8.0F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(20, 119).addBox(2.0F, -6.0F, 7.0F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(56, 64).addBox(2.0F, -9.0F, -7.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(76, 5).addBox(2.0F, -6.0F, 5.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(40, 82).addBox(-4.0F, -7.0F, 8.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(40, 84).addBox(-4.0F, -9.0F, -9.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(104, 5).addBox(-2.0F, -10.0F, -9.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(0, 120).addBox(-2.0F, -9.0F, -5.0F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(40, 88).addBox(-4.0F, -8.0F, -5.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(120, 5).addBox(-5.0F, -8.0F, -5.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(116, 36).addBox(-5.0F, -7.0F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(10, 120).addBox(-5.0F, -6.0F, 2.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(114, 79).addBox(-4.0F, -6.0F, 4.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(120, 41).addBox(2.0F, -5.0F, 4.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(56, 110).addBox(4.0F, -6.0F, -2.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(30, 120).addBox(4.0F, -7.0F, -5.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(98, 114).addBox(3.0F, -7.0F, -5.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(54, 101).addBox(2.0F, -8.0F, -5.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(88, 65).addBox(2.0F, -10.0F, -6.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(38, 120).addBox(-5.0F, -10.0F, -6.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(82, 0).addBox(5.0F, -10.0F, -5.0F, 1.0F, 1.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(18, 82).addBox(-6.0F, -10.0F, -5.0F, 1.0F, 1.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-5.0F, -12.0F, -5.0F, 10.0F, 2.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(30, 55).addBox(-4.0F, -13.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(88, 11).addBox(-2.0F, -14.0F, -2.0F, 6.0F, 1.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(100, 42).addBox(0.0F, -15.0F, 0.0F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(24, 108).addBox(2.0F, -16.0F, 2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(40, 110).addBox(3.0F, -17.0F, 3.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(32, 101).addBox(-5.0F, -10.0F, 5.0F, 10.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(102, 107).addBox(-2.0F, -7.0F, 5.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(116, 89).addBox(3.0F, -8.0F, -6.0F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(40, 86).addBox(3.0F, -9.0F, -6.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(116, 93).addBox(3.0F, -6.0F, 5.0F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(74, 114).addBox(-8.0F, -9.0F, -6.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(114, 77).addBox(-8.0F, -7.0F, 5.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(52, 117).addBox(4.0F, -8.0F, -5.0F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(46, 79).addBox(5.0F, -9.0F, -5.0F, 1.0F, 1.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(66, 49).addBox(-5.0F, -9.0F, 5.0F, 10.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(100, 91).addBox(-6.0F, -9.0F, -2.0F, 1.0F, 1.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(32, 93).addBox(-6.0F, -8.0F, 2.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(66, 51).addBox(-5.0F, -8.0F, 5.0F, 10.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(62, 117).addBox(2.0F, -7.0F, 6.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(100, 83).addBox(5.0F, -8.0F, -2.0F, 1.0F, 1.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(96, 45).addBox(6.0F, -7.0F, 4.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(96, 47).addBox(5.0F, -7.0F, 5.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(118, 107).addBox(4.0F, -6.0F, 4.0F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 1.0F, 0.0F));

        PartDefinition bone6 = hat.addOrReplaceChild("bone6", CubeListBuilder.create().texOffs(32, 97).addBox(-1.0F, -12.0F, -6.5F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition cube_r6 = bone6.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(24, 113).addBox(-1.0F, -2.0F, 0.0F, 7.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.6382F, -12.0521F, -6.0F, 0.0F, 0.0F, 0.3491F));

        PartDefinition cube_r7 = bone6.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(92, 119).addBox(3.0F, -3.0F, 0.0F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.6267F, -9.6864F, -6.0F, 0.0F, 0.0F, -0.0873F));

        PartDefinition cube_r8 = bone6.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(84, 119).addBox(3.0F, -3.0F, 0.0F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.661F, -10.4708F, -6.0F, 0.0F, 0.0F, 0.0873F));

        PartDefinition cube_r9 = bone6.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(112, 57).addBox(-1.0F, -2.0F, 0.0F, 7.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.9397F, -10.342F, -6.0F, 0.0F, 0.0F, -0.3491F));

        PartDefinition cube_r10 = bone6.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(114, 70).addBox(-1.0F, -2.0F, 0.0F, 6.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0144F, -8.4105F, -6.0F, 0.0F, 0.0F, -0.3491F));

        PartDefinition cube_r11 = bone6.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(114, 67).addBox(-1.0F, -2.0F, 0.0F, 6.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2557F, -9.7786F, -6.0F, 0.0F, 0.0F, 0.3491F));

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
        Marisa.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}