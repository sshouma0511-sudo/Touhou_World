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

public class RemiliaModel<T extends Entity> extends EntityModel<T> {
    // This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("textures", "remilia"), "main");
    private final ModelPart Remilia;
    private final ModelPart head;
    private final ModelPart hair;
    private final ModelPart hat;
    private final ModelPart bone7;
    private final ModelPart bone6;
    private final ModelPart body;
    private final ModelPart bone8;
    private final ModelPart bone;
    private final ModelPart bone2;
    private final ModelPart left_wing;
    private final ModelPart left_wing_lether;
    private final ModelPart right_wing;
    private final ModelPart right_wing_lether;
    private final ModelPart left_arm;
    private final ModelPart bone3;
    private final ModelPart bone4;
    private final ModelPart right_arm;
    private final ModelPart bone5;
    private final ModelPart left_leg;
    private final ModelPart right_leg;

    public RemiliaModel(ModelPart root) {
        this.Remilia = root.getChild("Remilia");
        this.head = this.Remilia.getChild("head");
        this.hair = this.head.getChild("hair");
        this.hat = this.head.getChild("hat");
        this.bone7 = this.hat.getChild("bone7");
        this.bone6 = this.hat.getChild("bone6");
        this.body = this.Remilia.getChild("body");
        this.bone8 = this.body.getChild("bone8");
        this.bone = this.body.getChild("bone");
        this.bone2 = this.body.getChild("bone2");
        this.left_wing = this.body.getChild("left_wing");
        this.left_wing_lether = this.left_wing.getChild("left_wing_lether");
        this.right_wing = this.body.getChild("right_wing");
        this.right_wing_lether = this.right_wing.getChild("right_wing_lether");
        this.left_arm = this.Remilia.getChild("left_arm");
        this.bone3 = this.left_arm.getChild("bone3");
        this.bone4 = this.left_arm.getChild("bone4");
        this.right_arm = this.Remilia.getChild("right_arm");
        this.bone5 = this.right_arm.getChild("bone5");
        this.left_leg = this.Remilia.getChild("left_leg");
        this.right_leg = this.Remilia.getChild("right_leg");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition Remilia = partdefinition.addOrReplaceChild("Remilia", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition head = Remilia.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -24.0F, 0.0F));

        PartDefinition hair = head.addOrReplaceChild("hair", CubeListBuilder.create().texOffs(0, 16).addBox(-4.5F, -8.5F, -4.5F, 9.0F, 0.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(72, 49).addBox(-4.5F, -8.5F, 4.5F, 9.0F, 10.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(92, 0).addBox(-4.5F, -8.5F, -4.5F, 9.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(30, 47).addBox(-4.5F, -6.5F, -4.5F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(78, 66).addBox(-2.5F, -6.5F, -4.5F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(4, 105).addBox(-0.5F, -6.5F, -4.5F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(20, 75).addBox(3.5F, -6.5F, -4.5F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(64, 101).addBox(1.5F, -6.5F, -4.5F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(0, 47).addBox(-4.5F, -8.5F, -4.5F, 0.0F, 7.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(18, 49).addBox(4.5F, -8.5F, -4.5F, 0.0F, 7.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(92, 2).addBox(-4.5F, -1.5F, -1.5F, 0.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(20, 77).addBox(-4.5F, -1.5F, -3.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(70, 80).addBox(4.5F, -1.5F, -3.5F, 0.0F, 2.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(12, 94).addBox(4.5F, 0.5F, 2.5F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(12, 104).addBox(-4.5F, 0.5F, 2.5F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition hat = head.addOrReplaceChild("hat", CubeListBuilder.create().texOffs(98, 67).addBox(-6.0F, -7.0F, -7.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(22, 103).addBox(-7.0F, -8.0F, -5.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(30, 103).addBox(-7.0F, -7.0F, -3.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(38, 103).addBox(-7.0F, -8.0F, -1.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(56, 103).addBox(-7.0F, -7.0F, 1.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(104, 77).addBox(-5.0F, -8.0F, 1.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(80, 104).addBox(-5.0F, -8.0F, -3.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(88, 103).addBox(-7.0F, -8.0F, 3.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(32, 105).addBox(-7.0F, -8.0F, 3.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(36, 105).addBox(-7.0F, -8.0F, 1.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(40, 105).addBox(-7.0F, -8.0F, -1.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(54, 105).addBox(-7.0F, -8.0F, -3.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(102, 88).addBox(-7.0F, -8.0F, -5.0F, 3.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(58, 105).addBox(-2.0F, -8.0F, -5.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(72, 15).addBox(-5.0F, -9.0F, -5.0F, 10.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(78, 67).addBox(-5.0F, -9.0F, 5.0F, 10.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(68, 26).addBox(5.0F, -9.0F, -5.0F, 0.0F, 1.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(50, 69).addBox(-5.0F, -9.0F, -5.0F, 0.0F, 1.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(88, 105).addBox(2.0F, -8.0F, -5.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(88, 100).addBox(-7.0F, -8.0F, 5.0F, 3.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(94, 99).addBox(-2.0F, -7.0F, -7.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(80, 100).addBox(2.0F, -7.0F, -7.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(16, 104).addBox(0.0F, -8.0F, -7.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(88, 101).addBox(0.0F, -8.0F, -7.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(104, 30).addBox(2.0F, -8.0F, -7.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(0, 101).addBox(4.0F, -8.0F, -7.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(104, 42).addBox(5.0F, -8.0F, -5.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(70, 69).addBox(5.0F, -10.0F, -5.0F, 0.0F, 1.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(72, 0).addBox(-5.0F, -10.0F, -5.0F, 0.0F, 1.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(78, 68).addBox(-5.0F, -10.0F, 5.0F, 10.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(88, 33).addBox(-5.0F, -10.0F, -5.0F, 10.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(72, 11).addBox(-5.0F, -10.0F, -5.0F, 10.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(92, 15).addBox(-4.0F, -11.0F, -4.0F, 8.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(92, 38).addBox(-4.0F, -11.0F, 4.0F, 8.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(36, 16).addBox(-4.0F, -11.0F, -4.0F, 8.0F, 0.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(16, 83).addBox(-5.0F, -10.0F, -4.0F, 1.0F, 0.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(86, 39).addBox(4.0F, -10.0F, -4.0F, 1.0F, 0.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(88, 24).addBox(4.0F, -11.0F, -4.0F, 0.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(52, 88).addBox(-4.0F, -11.0F, -4.0F, 0.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(72, 12).addBox(-5.0F, -10.0F, 4.0F, 10.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(104, 74).addBox(5.0F, -8.0F, -1.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(76, 104).addBox(5.0F, -8.0F, 3.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(96, 103).addBox(5.0F, -7.0F, -5.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(98, 16).addBox(4.0F, -8.0F, -5.0F, 3.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(42, 102).addBox(5.0F, -8.0F, -3.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(104, 16).addBox(5.0F, -8.0F, 1.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(28, 105).addBox(5.0F, -8.0F, -1.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(104, 21).addBox(5.0F, -8.0F, 3.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(24, 105).addBox(5.0F, -8.0F, 5.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(96, 101).addBox(5.0F, -8.0F, -3.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(64, 102).addBox(5.0F, -7.0F, -1.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(72, 102).addBox(5.0F, -7.0F, 3.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(102, 80).addBox(4.0F, -8.0F, 5.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(102, 82).addBox(2.0F, -7.0F, 5.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(92, 105).addBox(2.0F, -8.0F, 5.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(96, 105).addBox(-2.0F, -8.0F, 5.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(46, 104).addBox(4.0F, -8.0F, 5.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(50, 104).addBox(2.0F, -8.0F, 5.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(64, 104).addBox(0.0F, -8.0F, 5.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(68, 104).addBox(-2.0F, -8.0F, 5.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(72, 104).addBox(-4.0F, -8.0F, 5.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(102, 84).addBox(0.0F, -8.0F, 5.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(102, 86).addBox(-2.0F, -7.0F, 5.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(102, 99).addBox(-4.0F, -8.0F, 5.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(0, 103).addBox(-6.0F, -7.0F, 5.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(80, 102).addBox(5.0F, -8.0F, 1.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(104, 39).addBox(4.0F, -8.0F, -7.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(104, 24).addBox(-2.0F, -8.0F, -7.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(56, 101).addBox(-4.0F, -8.0F, -7.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(104, 27).addBox(-4.0F, -8.0F, -7.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition bone7 = hat.addOrReplaceChild("bone7", CubeListBuilder.create().texOffs(50, 62).addBox(-1.7643F, -0.1178F, 1.2908F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(42, 98).addBox(0.2357F, -2.1178F, 1.2908F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(20, 105).addBox(-0.7643F, -1.1178F, 1.2908F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(98, 61).addBox(-2.7643F, 0.8822F, 1.2908F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.7155F, -9.8822F, -1.5F, 0.0F, 0.5236F, 0.0F));

        PartDefinition cube_r1 = bone7.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(104, 4).addBox(5.0F, -2.0F, -11.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.7141F, -4.2392F, 12.2907F, 0.0F, 0.0F, 0.7854F));

        PartDefinition cube_r2 = bone7.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(8, 101).addBox(5.0F, -2.0F, -11.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.5928F, -3.3605F, 12.2907F, 0.0F, 0.0F, 0.7854F));

        PartDefinition bone6 = hat.addOrReplaceChild("bone6", CubeListBuilder.create().texOffs(104, 2).addBox(3.0F, 0.0F, -11.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(16, 75).addBox(5.0F, -2.0F, -11.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(8, 105).addBox(4.0F, -1.0F, -11.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(98, 65).addBox(2.0F, 1.0F, -11.0F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(-11.0F, -10.0F, 9.0F));

        PartDefinition cube_r3 = bone6.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(30, 91).addBox(5.0F, -2.0F, -11.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0503F, -4.1213F, 0.0F, 0.0F, 0.0F, 0.7854F));

        PartDefinition cube_r4 = bone6.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(16, 79).addBox(5.0F, -2.0F, -11.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8284F, -3.2426F, 0.0F, 0.0F, 0.0F, 0.7854F));

        PartDefinition body = Remilia.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 25).addBox(-4.0F, -12.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -12.0F, 0.0F));

        PartDefinition bone8 = body.addOrReplaceChild("bone8", CubeListBuilder.create().texOffs(56, 97).addBox(-2.0F, -1.0F, -1.0F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.0F, 3.0F, 0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r5 = bone8.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(96, 17).addBox(-3.0F, -2.0F, 2.0F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(32, 98).addBox(-1.0F, 0.0F, 2.0F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.9544F, 0.4791F, -3.0F, 0.0F, 0.0F, -0.1745F));

        PartDefinition cube_r6 = bone8.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(68, 90).addBox(-4.0F, -2.0F, 2.0F, 6.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.2981F, 2.9284F, -3.0F, 0.0F, 0.0F, 0.6981F));

        PartDefinition cube_r7 = bone8.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(22, 98).addBox(-3.0F, 0.0F, 2.0F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(94, 95).addBox(-3.0F, -2.0F, 2.0F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9696F, 0.6527F, -3.0F, 0.0F, 0.0F, 0.1745F));

        PartDefinition cube_r8 = bone8.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(90, 69).addBox(-3.0F, -2.0F, 2.0F, 6.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5321F, 2.2856F, -3.0F, 0.0F, 0.0F, -0.6981F));

        PartDefinition bone = body.addOrReplaceChild("bone", CubeListBuilder.create().texOffs(0, 41).addBox(-5.0F, 0.0F, -3.0F, 10.0F, 0.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(68, 95).addBox(-5.0F, 0.0F, -3.0F, 0.0F, 1.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(90, 74).addBox(-6.0F, 1.0F, -3.0F, 1.0F, 0.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(0, 75).addBox(-6.0F, 1.0F, -4.0F, 0.0F, 2.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(52, 80).addBox(-7.0F, 3.0F, -4.0F, 1.0F, 0.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(36, 80).addBox(6.0F, 1.0F, -4.0F, 0.0F, 2.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(80, 59).addBox(6.0F, 3.0F, -4.0F, 1.0F, 0.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(16, 91).addBox(5.0F, 1.0F, -3.0F, 1.0F, 0.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(0, 94).addBox(5.0F, 0.0F, -3.0F, 0.0F, 1.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(72, 14).addBox(-5.0F, 0.0F, 3.0F, 10.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(68, 20).addBox(-6.0F, 1.0F, 3.0F, 12.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(68, 22).addBox(-6.0F, 1.0F, 4.0F, 12.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(50, 65).addBox(-7.0F, 3.0F, 4.0F, 14.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(68, 16).addBox(-7.0F, 3.0F, -5.0F, 14.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(50, 66).addBox(-7.0F, 3.0F, 5.0F, 14.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(48, 26).addBox(-7.0F, 3.0F, -5.0F, 0.0F, 3.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(68, 17).addBox(-7.0F, 3.0F, -5.0F, 14.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(36, 49).addBox(7.0F, 3.0F, -5.0F, 0.0F, 3.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(0, 65).addBox(7.0F, 6.0F, -5.0F, 1.0F, 0.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(36, 24).addBox(-8.0F, 6.0F, 5.0F, 16.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(48, 25).addBox(-8.0F, 6.0F, -6.0F, 16.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(64, 39).addBox(-8.0F, 6.0F, -5.0F, 1.0F, 0.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(32, 41).addBox(-8.0F, 6.0F, 6.0F, 16.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(-12, 111).addBox(-8.0F, 7.0F, -6.0F, 16.0F, 0.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(32, 45).addBox(-8.0F, 6.0F, -6.0F, 16.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(32, 0).addBox(8.0F, 6.0F, -6.0F, 0.0F, 4.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(24, 25).addBox(-8.0F, 6.0F, -6.0F, 0.0F, 4.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(68, 37).addBox(-6.0F, 1.0F, -4.0F, 12.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(68, 21).addBox(-6.0F, 1.0F, -4.0F, 12.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(72, 13).addBox(-5.0F, 0.0F, -3.0F, 10.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition bone2 = body.addOrReplaceChild("bone2", CubeListBuilder.create().texOffs(50, 64).addBox(-3.5F, -11.5F, -2.5F, 3.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(82, 25).addBox(0.5F, -11.5F, -2.5F, 3.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(46, 96).addBox(1.5F, -12.5F, -2.5F, 3.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(22, 97).addBox(-4.5F, -12.5F, -2.5F, 3.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(94, 10).addBox(-4.5F, -12.5F, -2.5F, 2.0F, 0.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(70, 24).addBox(-4.5F, -12.5F, 2.5F, 9.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(94, 21).addBox(-2.5F, -11.5F, 2.5F, 5.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(80, 95).addBox(2.5F, -12.5F, -2.5F, 2.0F, 0.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(88, 36).addBox(0.5F, -10.5F, -2.5F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(30, 95).addBox(-2.5F, -10.5F, -2.5F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition left_wing = body.addOrReplaceChild("left_wing", CubeListBuilder.create(), PartPose.offset(1.5F, -7.5F, 2.5F));

        PartDefinition cube_r9 = left_wing.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(0, 63).addBox(-0.5F, -0.5F, -0.5F, 8.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.187F, -0.7057F, 0.0F, 0.0F, 0.0F, 1.3963F));

        PartDefinition cube_r10 = left_wing.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(92, 36).addBox(-0.5F, -0.5F, -0.5F, 7.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.0315F, -5.9428F, 0.0F, 0.0F, 0.0F, 0.8727F));

        PartDefinition cube_r11 = left_wing.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(98, 63).addBox(0.5F, -0.5F, -0.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.9274F, -8.3592F, 0.0F, 0.0F, 0.0F, 0.3491F));

        PartDefinition cube_r12 = left_wing.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(18, 47).addBox(-0.5F, -0.5F, -0.5F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.8175F, -3.5214F, 0.0F, 0.0F, 0.0F, -0.8727F));

        PartDefinition cube_r13 = left_wing.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(48, 39).addBox(-0.5F, -0.5F, -0.5F, 7.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.5236F));

        PartDefinition left_wing_lether = left_wing.addOrReplaceChild("left_wing_lether", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition cube_r14 = left_wing_lether.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(86, 89).addBox(-0.5F, 0.5F, -0.5F, 8.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.187F, -0.7057F, 0.0F, 0.0F, 0.0F, 1.3963F));

        PartDefinition cube_r15 = left_wing_lether.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(90, 47).addBox(-0.5F, 0.5F, -0.5F, 7.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.0315F, -5.9428F, 0.0F, 0.0F, 0.0F, 0.8727F));

        PartDefinition cube_r16 = left_wing_lether.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(0, 85).addBox(-0.5F, 0.5F, -0.5F, 7.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.5236F));

        PartDefinition right_wing = body.addOrReplaceChild("right_wing", CubeListBuilder.create(), PartPose.offset(-1.5F, -7.5F, 2.5F));

        PartDefinition cube_r17 = right_wing.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(88, 34).addBox(-7.5F, -0.5F, -0.5F, 8.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.187F, -0.7057F, 0.0F, 0.0F, 0.0F, -1.3963F));

        PartDefinition cube_r18 = right_wing.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(72, 59).addBox(-2.5F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.8068F, -7.6752F, 0.0F, 0.0F, 0.0F, -0.3491F));

        PartDefinition cube_r19 = right_wing.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(30, 96).addBox(-6.5F, -0.5F, -0.5F, 7.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.0315F, -5.9428F, 0.0F, 0.0F, 0.0F, -0.8727F));

        PartDefinition cube_r20 = right_wing.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(98, 59).addBox(-4.5F, -0.5F, -0.5F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.8175F, -3.5214F, 0.0F, 0.0F, 0.0F, 0.8727F));

        PartDefinition cube_r21 = right_wing.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(92, 22).addBox(-6.5F, -0.5F, -0.5F, 7.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5236F));

        PartDefinition right_wing_lether = right_wing.addOrReplaceChild("right_wing_lether", CubeListBuilder.create(), PartPose.offset(-13.187F, -0.7057F, 0.0F));

        PartDefinition cube_r22 = right_wing_lether.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(90, 53).addBox(-6.5F, 0.5F, -0.5F, 7.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.1556F, -5.2371F, 0.0F, 0.0F, 0.0F, -0.8727F));

        PartDefinition cube_r23 = right_wing_lether.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(86, 80).addBox(-6.5F, 0.5F, -0.5F, 7.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.187F, 0.7057F, 0.0F, 0.0F, 0.0F, 0.5236F));

        PartDefinition cube_r24 = right_wing_lether.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(34, 90).addBox(-7.5F, 0.5F, -0.5F, 8.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.3963F));

        PartDefinition left_arm = Remilia.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(36, 62).addBox(-1.0F, -1.0F, -2.0F, 3.0F, 14.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(5.0F, -23.0F, 0.0F));

        PartDefinition bone3 = left_arm.addOrReplaceChild("bone3", CubeListBuilder.create().texOffs(46, 97).addBox(1.5F, 7.0F, 2.5F, 0.0F, 2.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(72, 61).addBox(1.5F, 7.0F, 2.5F, 4.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(12, 97).addBox(5.5F, 7.0F, 2.5F, 0.0F, 2.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(72, 63).addBox(1.5F, 7.0F, 7.5F, 4.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(-3.0F, 1.0F, -5.0F));

        PartDefinition bone4 = left_arm.addOrReplaceChild("bone4", CubeListBuilder.create().texOffs(86, 47).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5F, 3.5F, -0.5F, 0.0F, -1.5708F, 0.0F));

        PartDefinition cube_r25 = bone4.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(104, 89).addBox(-3.4771F, -1.9658F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0977F, 0.2183F, -0.5F, 0.0F, 0.0F, -0.3491F));

        PartDefinition cube_r26 = bone4.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(104, 45).addBox(0.0F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0977F, 0.7817F, -0.5F, 0.0F, 0.0F, -0.3491F));

        PartDefinition cube_r27 = bone4.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(84, 104).addBox(0.0F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.158F, 0.4397F, -0.5F, 0.0F, 0.0F, 0.3491F));

        PartDefinition cube_r28 = bone4.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(104, 8).addBox(0.0F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4397F, 0.158F, -0.5F, 0.0F, 0.0F, 0.3491F));

        PartDefinition right_arm = Remilia.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(22, 65).addBox(-2.0F, -1.0F, -2.0F, 3.0F, 14.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-5.0F, -23.0F, 0.0F));

        PartDefinition bone5 = right_arm.addOrReplaceChild("bone5", CubeListBuilder.create().texOffs(104, 91).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5F, 3.5F, -0.5F, 0.0F, -1.5708F, 0.0F));

        PartDefinition cube_r29 = bone5.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(0, 105).addBox(-3.4771F, -1.9658F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0977F, 0.2183F, -0.5F, 0.0F, 0.0F, -0.3491F));

        PartDefinition cube_r30 = bone5.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(104, 103).addBox(0.0F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0977F, 0.7817F, -0.5F, 0.0F, 0.0F, -0.3491F));

        PartDefinition cube_r31 = bone5.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(104, 101).addBox(0.0F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.158F, 0.4397F, -0.5F, 0.0F, 0.0F, 0.3491F));

        PartDefinition cube_r32 = bone5.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(104, 93).addBox(0.0F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4397F, 0.158F, -0.5F, 0.0F, 0.0F, 0.3491F));

        PartDefinition left_leg = Remilia.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(56, 0).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, -12.0F, 0.0F));

        PartDefinition right_leg = Remilia.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(56, 49).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, -12.0F, 0.0F));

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

        this.left_wing_lether.zScale = 0.5F;
        this.right_wing_lether.zScale = 0.5F;

        this.head.yRot = netHeadYaw * ((float)Math.PI / 180F);
        this.head.xRot = headPitch * ((float)Math.PI / 180F);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        Remilia.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}