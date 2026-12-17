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

public class RumiaModelHalloween<T extends Entity> extends EntityModel<T> {
    // This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "rumia_halloween"), "main");
    private final ModelPart rumia;
    private final ModelPart left_leg;
    private final ModelPart right_leg;
    private final ModelPart body;
    private final ModelPart bone4;
    private final ModelPart bone2;
    private final ModelPart bone;
    private final ModelPart bone7;
    private final ModelPart left_arm;
    private final ModelPart right_arm;
    private final ModelPart head;
    private final ModelPart hear;
    private final ModelPart bone3;
    private final ModelPart bone5;
    private final ModelPart bone6;

    public RumiaModelHalloween(ModelPart root) {
        this.rumia = root.getChild("rumia");
        this.left_leg = this.rumia.getChild("left_leg");
        this.right_leg = this.rumia.getChild("right_leg");
        this.body = this.rumia.getChild("body");
        this.bone4 = this.body.getChild("bone4");
        this.bone2 = this.body.getChild("bone2");
        this.bone = this.body.getChild("bone");
        this.bone7 = this.body.getChild("bone7");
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

        PartDefinition left_leg = rumia.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(38, 56).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, -12.0F, 0.0F));

        PartDefinition right_leg = rumia.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(54, 56).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, -12.0F, 0.0F));

        PartDefinition body = rumia.addOrReplaceChild("body", CubeListBuilder.create().texOffs(32, 35).addBox(-4.0F, -12.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -12.0F, 0.0F));

        PartDefinition bone4 = body.addOrReplaceChild("bone4", CubeListBuilder.create().texOffs(72, 9).addBox(-4.5F, -8.5F, 0.5F, 9.0F, 8.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(70, 65).addBox(-4.5F, -10.5F, 5.5F, 9.0F, 10.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(18, 55).addBox(1.5F, -9.5F, 0.5F, 3.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(24, 55).addBox(-4.5F, -9.5F, 0.5F, 3.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(56, 50).addBox(-4.5F, -11.5F, 5.5F, 3.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(74, 49).addBox(1.5F, -11.5F, 5.5F, 3.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(74, 35).addBox(4.5F, -8.5F, 0.5F, 0.0F, 8.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(66, 75).addBox(-4.5F, -8.5F, 0.5F, 0.0F, 8.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(70, 14).addBox(-4.5F, -9.5F, 0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(64, 85).addBox(4.5F, -9.5F, 0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(12, 89).addBox(4.5F, -9.5F, 4.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(36, 70).addBox(-4.5F, -9.5F, 4.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(4, 89).addBox(2.5F, -12.5F, 0.5F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(8, 89).addBox(-4.5F, -12.5F, 0.5F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(14, 81).addBox(-4.5F, -12.5F, 5.5F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(84, 47).addBox(2.5F, -12.5F, 5.5F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(84, 37).addBox(2.5F, -12.5F, 0.5F, 2.0F, 0.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(84, 42).addBox(-4.5F, -12.5F, 0.5F, 2.0F, 0.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, -3.0F));

        PartDefinition bone2 = body.addOrReplaceChild("bone2", CubeListBuilder.create().texOffs(0, 46).addBox(-5.0F, 0.0F, -3.0F, 10.0F, 1.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(62, 50).addBox(-6.0F, 1.0F, -4.0F, 12.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(40, 14).addBox(-7.0F, 3.0F, -5.0F, 14.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(32, 51).addBox(-7.0F, 3.0F, 4.0F, 14.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(62, 53).addBox(-6.0F, 1.0F, 3.0F, 12.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(76, 75).addBox(5.0F, 1.0F, -3.0F, 1.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(0, 69).addBox(6.0F, 3.0F, -4.0F, 1.0F, 4.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(18, 70).addBox(-7.0F, 3.0F, -4.0F, 1.0F, 4.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(0, 81).addBox(-6.0F, 1.0F, -3.0F, 1.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(0, 10).addBox(-6.0F, 5.5F, -4.0F, 12.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition bone = body.addOrReplaceChild("bone", CubeListBuilder.create().texOffs(88, 65).addBox(-1.0F, -11.0F, -3.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(80, 49).addBox(-1.0F, -9.0F, -2.75F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(88, 72).addBox(-0.6037F, -8.4163F, -2.75F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(0, 89).addBox(-1.3963F, -8.4163F, -2.75F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition cube_r1 = bone.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(72, 88).addBox(-1.0F, -2.0F, 0.25F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5195F, -6.8251F, -3.0F, 0.0F, 0.0F, -0.6981F));

        PartDefinition cube_r2 = bone.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(66, 72).addBox(-1.0F, -2.0F, 0.25F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5195F, -6.8251F, -3.0F, 0.0F, 0.0F, 0.6981F));

        PartDefinition bone7 = body.addOrReplaceChild("bone7", CubeListBuilder.create().texOffs(50, 88).addBox(-6.0F, -13.0F, -9.0F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(32, 28).addBox(-6.0F, -7.0F, -11.0F, 12.0F, 1.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(36, 72).addBox(-7.0F, -8.0F, -11.0F, 1.0F, 6.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(36, 72).addBox(6.0F, -8.0F, -11.0F, 1.0F, 6.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(26, 85).addBox(3.0F, -8.0F, -13.0F, 2.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(26, 85).addBox(3.0F, -8.0F, -4.0F, 2.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(26, 85).addBox(-5.0F, -8.0F, -13.0F, 2.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(26, 85).addBox(-5.0F, -8.0F, -4.0F, 2.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(50, 81).addBox(-3.0F, -8.0F, -14.0F, 6.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(0, 35).addBox(-3.0F, -2.0F, -13.0F, 6.0F, 1.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(70, 56).addBox(-5.0F, -2.0F, -12.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(76, 83).addBox(-6.0F, -2.0F, -11.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(76, 83).addBox(5.0F, -2.0F, -11.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(70, 56).addBox(3.0F, -2.0F, -12.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(50, 81).addBox(-3.0F, -8.0F, -3.0F, 6.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(54, 88).addBox(-6.0F, -8.0F, -12.0F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(54, 88).addBox(5.0F, -8.0F, -12.0F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(54, 88).addBox(5.0F, -8.0F, -5.0F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(54, 88).addBox(-6.0F, -8.0F, -5.0F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(70, 17).addBox(-5.0F, -7.0F, -12.0F, 10.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(18, 53).addBox(-3.0F, -7.0F, -13.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(18, 53).addBox(-3.0F, -7.0F, -4.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(70, 17).addBox(-5.0F, -7.0F, -5.0F, 10.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(90, 10).addBox(-5.0F, -14.0F, -9.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(84, 35).addBox(-4.0F, -15.0F, -9.0F, 8.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(90, 10).addBox(4.0F, -14.0F, -9.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(50, 88).addBox(5.0F, -13.0F, -9.0F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition left_arm = rumia.addOrReplaceChild("left_arm", CubeListBuilder.create(), PartPose.offset(5.0F, -23.0F, 0.0F));

        PartDefinition cube_r3 = left_arm.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(40, 0).addBox(-1.0F, -1.0F, -2.0F, 12.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.0F, 1.0F, 0.0F, 1.5708F, 0.0F));

        PartDefinition right_arm = rumia.addOrReplaceChild("right_arm", CubeListBuilder.create(), PartPose.offset(-5.0F, -23.0F, 0.0F));

        PartDefinition cube_r4 = right_arm.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(40, 7).addBox(-11.0F, -1.0F, -2.0F, 12.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 0.0F, 1.0F, 0.0F, -1.5708F, 0.0F));

        PartDefinition head = rumia.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 19).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -24.0F, 0.0F));

        PartDefinition hear = head.addOrReplaceChild("hear", CubeListBuilder.create().texOffs(32, 19).addBox(-4.5F, -8.5F, -4.5F, 9.0F, 0.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(0, 53).addBox(4.5F, -8.5F, -4.5F, 0.0F, 7.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(56, 35).addBox(-4.5F, -8.5F, -4.5F, 0.0F, 6.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(50, 72).addBox(-4.5F, -2.5F, -3.5F, 0.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(14, 85).addBox(-4.5F, -1.5F, -1.5F, 0.0F, 1.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(58, 88).addBox(-4.5F, -0.5F, 1.5F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(90, 0).addBox(4.5F, -1.5F, -3.5F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(40, 84).addBox(4.5F, -1.5F, -0.5F, 0.0F, 1.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(88, 19).addBox(4.5F, -0.5F, 0.5F, 0.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(72, 0).addBox(-4.5F, -8.5F, 4.5F, 9.0F, 9.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(74, 48).addBox(-4.5F, 0.5F, 3.5F, 9.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(88, 47).addBox(-4.5F, 0.5F, 2.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(88, 68).addBox(3.5F, 0.5F, 1.5F, 1.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(14, 82).addBox(-4.5F, -8.5F, -4.5F, 9.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(32, 82).addBox(-0.5F, -5.5F, -4.5F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(90, 6).addBox(-4.5F, -5.5F, -4.5F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(88, 55).addBox(-2.5F, -5.5F, -4.5F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(70, 16).addBox(2.5F, -5.5F, -4.5F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(64, 81).addBox(3.5F, -5.5F, -4.5F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(30, 55).addBox(-4.5F, -3.5F, -4.5F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(84, 49).addBox(-1.0F, -3.5F, -4.5F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition bone3 = head.addOrReplaceChild("bone3", CubeListBuilder.create().texOffs(88, 24).addBox(4.2397F, -12.342F, 1.3084F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(88, 70).addBox(4.2397F, -12.342F, 1.2084F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(88, 70).addBox(4.2397F, -12.342F, 1.4084F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(88, 52).addBox(6.2397F, -9.342F, 1.3084F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(90, 3).addBox(8.2397F, -9.342F, 1.2084F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(90, 3).addBox(8.2397F, -9.342F, 1.4084F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(90, 8).addBox(6.2397F, -10.342F, 1.3084F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 0.0F, -1.0F, 0.0F, 0.2618F, 0.0F));

        PartDefinition cube_r5 = bone3.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(88, 49).addBox(-2.0F, -2.0F, 0.0F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(88, 33).addBox(-2.0F, -2.0F, 0.1F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(88, 33).addBox(-2.0F, -2.0F, -0.1F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.2397F, -9.5136F, 1.3084F, 0.0F, 0.0F, 0.7854F));

        PartDefinition cube_r6 = bone3.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(64, 88).addBox(-2.0F, -2.0F, 0.1F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(64, 88).addBox(-2.0F, -2.0F, -0.1F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(88, 30).addBox(-2.0F, -2.0F, 0.0F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.1184F, -8.6349F, 1.3084F, 0.0F, 0.0F, 0.7854F));

        PartDefinition bone5 = head.addOrReplaceChild("bone5", CubeListBuilder.create().texOffs(88, 24).addBox(4.0828F, -11.8392F, 0.2477F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(88, 70).addBox(4.0828F, -11.8392F, 0.1477F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(88, 70).addBox(4.0828F, -11.8392F, 0.3477F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(88, 52).addBox(6.0828F, -8.8392F, 0.2477F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(90, 3).addBox(8.0828F, -8.8392F, 0.1477F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(90, 3).addBox(8.0828F, -8.8392F, 0.3477F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(90, 8).addBox(6.0828F, -9.8392F, 0.2477F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -1.0F, -5.0F, -0.3491F, -0.48F, 0.0F));

        PartDefinition cube_r7 = bone5.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(88, 49).addBox(-2.0F, -2.0F, 0.0F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(88, 33).addBox(-2.0F, -2.0F, 0.1F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(88, 33).addBox(-2.0F, -2.0F, -0.1F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.0828F, -9.0108F, 0.2477F, 0.0F, 0.0F, 0.7854F));

        PartDefinition cube_r8 = bone5.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(64, 88).addBox(-2.0F, -2.0F, 0.1F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(64, 88).addBox(-2.0F, -2.0F, -0.1F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(88, 30).addBox(-2.0F, -2.0F, 0.0F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.9614F, -8.1321F, 0.2477F, 0.0F, 0.0F, 0.7854F));

        PartDefinition bone6 = head.addOrReplaceChild("bone6", CubeListBuilder.create().texOffs(0, 0).addBox(-5.0F, -9.0F, -5.0F, 10.0F, 0.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(68, 31).addBox(-5.0F, -9.0F, -5.0F, 10.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(68, 19).addBox(-5.0F, -9.0F, 5.0F, 10.0F, 12.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(18, 56).addBox(-5.0F, -9.0F, -5.0F, 0.0F, 4.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(18, 56).addBox(5.0F, -9.0F, -5.0F, 0.0F, 4.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(32, 84).addBox(5.0F, -5.0F, 1.0F, 0.0F, 8.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(32, 84).addBox(-5.0F, -5.0F, 1.0F, 0.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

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