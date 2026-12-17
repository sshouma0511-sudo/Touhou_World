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

public class PatchouliModel<T extends Entity> extends EntityModel<T> {
    // This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("textures", "patchouli"), "main");
    private final ModelPart Patchouli;
    private final ModelPart head;
    private final ModelPart hear;
    private final ModelPart bone2;
    private final ModelPart bone3;
    private final ModelPart hat;
    private final ModelPart bone10;
    private final ModelPart bone11;
    private final ModelPart bone9;
    private final ModelPart body;
    private final ModelPart bone4;
    private final ModelPart bone;
    private final ModelPart bone8;
    private final ModelPart bone7;
    private final ModelPart bone12;
    private final ModelPart right_arm;
    private final ModelPart left_arm;
    private final ModelPart right_leg;
    private final ModelPart bone6;
    private final ModelPart left_leg;
    private final ModelPart bone5;

    public PatchouliModel(ModelPart root) {
        this.Patchouli = root.getChild("Patchouli");
        this.head = this.Patchouli.getChild("head");
        this.hear = this.head.getChild("hear");
        this.bone2 = this.hear.getChild("bone2");
        this.bone3 = this.hear.getChild("bone3");
        this.hat = this.head.getChild("hat");
        this.bone10 = this.hat.getChild("bone10");
        this.bone11 = this.hat.getChild("bone11");
        this.bone9 = this.hat.getChild("bone9");
        this.body = this.Patchouli.getChild("body");
        this.bone4 = this.body.getChild("bone4");
        this.bone = this.body.getChild("bone");
        this.bone8 = this.bone.getChild("bone8");
        this.bone7 = this.bone.getChild("bone7");
        this.bone12 = this.bone.getChild("bone12");
        this.right_arm = this.Patchouli.getChild("right_arm");
        this.left_arm = this.Patchouli.getChild("left_arm");
        this.right_leg = this.Patchouli.getChild("right_leg");
        this.bone6 = this.right_leg.getChild("bone6");
        this.left_leg = this.Patchouli.getChild("left_leg");
        this.bone5 = this.left_leg.getChild("bone5");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition Patchouli = partdefinition.addOrReplaceChild("Patchouli", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition head = Patchouli.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -24.0F, 0.0F));

        PartDefinition hear = head.addOrReplaceChild("hear", CubeListBuilder.create().texOffs(0, 16).addBox(-4.5F, -8.5F, -4.5F, 9.0F, 0.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(20, 49).addBox(-4.5F, -8.5F, 4.5F, 9.0F, 15.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(44, 33).addBox(4.5F, -8.5F, -4.5F, 0.0F, 6.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(44, 48).addBox(-4.5F, -8.5F, -4.5F, 0.0F, 6.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(96, 23).addBox(-4.5F, -2.5F, -0.5F, 0.0F, 3.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(20, 41).addBox(-4.5F, 0.5F, 3.5F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(22, 41).addBox(4.5F, 0.5F, 3.5F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(50, 81).addBox(-4.5F, -2.5F, -3.5F, 0.0F, 2.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(42, 91).addBox(4.5F, -2.5F, -3.5F, 0.0F, 2.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(96, 31).addBox(4.5F, -2.5F, -0.5F, 0.0F, 3.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(90, 17).addBox(-4.5F, -8.5F, -4.5F, 9.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(102, 68).addBox(-1.5F, -5.5F, -4.5F, 3.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(90, 101).addBox(2.5F, -5.5F, -4.5F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(56, 83).addBox(3.5F, -4.5F, -4.5F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(56, 84).addBox(-4.5F, -4.5F, -4.5F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(106, 88).addBox(-4.5F, -5.5F, -4.5F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition cube_r1 = hear.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(32, 91).addBox(2.5F, 0.5F, -2.5F, 2.0F, 11.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0185F, -7.211F, 0.0F, 0.0F, 0.0F, -0.1745F));

        PartDefinition cube_r2 = hear.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 89).addBox(2.5F, 0.5F, -2.5F, 2.0F, 11.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.8762F, -8.4265F, 0.0F, 0.0F, 0.0F, 0.1745F));

        PartDefinition bone2 = hear.addOrReplaceChild("bone2", CubeListBuilder.create().texOffs(16, 58).addBox(1.7972F, 9.9634F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(-6.8762F, -8.4265F, -3.0F));

        PartDefinition cube_r3 = bone2.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(0, 106).addBox(2.5F, 8.5F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.1331F, 3.1598F, 0.0F, 0.0F, 0.0F, -0.5236F));

        PartDefinition cube_r4 = bone2.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(28, 105).addBox(2.5F, 8.5F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.1611F, 3.6938F, 0.0F, 0.0F, 0.0F, -0.5236F));

        PartDefinition cube_r5 = bone2.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(34, 105).addBox(2.5F, 8.5F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.86F, 1.7735F, 0.0F, 0.0F, 0.0F, 0.8727F));

        PartDefinition cube_r6 = bone2.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(22, 105).addBox(2.5F, 8.5F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.1972F, 0.2361F, 0.0F, 0.0F, 0.0F, 0.8727F));

        PartDefinition cube_r7 = bone2.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(16, 54).addBox(2.5F, 8.5F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4154F, 0.779F, 0.0F, 0.0F, 0.0F, 0.3491F));

        PartDefinition cube_r8 = bone2.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(104, 99).addBox(2.5F, 8.5F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.1745F));

        PartDefinition bone3 = hear.addOrReplaceChild("bone3", CubeListBuilder.create().texOffs(64, 16).addBox(-0.8681F, 10.3036F, -2.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(4.9461F, -8.7667F, -1.0F));

        PartDefinition cube_r9 = bone3.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(58, 63).addBox(2.5F, 8.5F, -2.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.1245F, 3.1713F, 0.0F, 0.0F, 0.0F, -0.3491F));

        PartDefinition cube_r10 = bone3.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(64, 105).addBox(2.5F, 8.5F, -2.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.028F, 0.5339F, 0.0F, 0.0F, 0.0F, 0.5236F));

        PartDefinition cube_r11 = bone3.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(6, 106).addBox(2.5F, 8.5F, -2.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.7677F, 5.9386F, 0.0F, 0.0F, 0.0F, -0.8727F));

        PartDefinition cube_r12 = bone3.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(58, 105).addBox(2.5F, 8.5F, -2.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.9646F, 1.5557F, 0.0F, 0.0F, 0.0F, -0.1745F));

        PartDefinition cube_r13 = bone3.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(12, 106).addBox(2.5F, 8.5F, -2.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.4305F, 7.4759F, 0.0F, 0.0F, 0.0F, -0.8727F));

        PartDefinition cube_r14 = bone3.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(70, 105).addBox(2.5F, 8.5F, -2.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5236F));

        PartDefinition hat = head.addOrReplaceChild("hat", CubeListBuilder.create().texOffs(50, 86).addBox(2.0F, -8.0F, -7.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(42, 107).addBox(2.0F, -9.0F, -5.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(98, 75).addBox(-3.0F, -8.0F, -7.0F, 3.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(104, 90).addBox(-3.0F, -9.0F, -5.0F, 3.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(70, 86).addBox(-7.0F, -8.0F, -6.0F, 2.0F, 0.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(18, 106).addBox(-5.0F, -9.0F, -5.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(46, 107).addBox(-7.0F, -9.0F, -6.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(104, 101).addBox(-7.0F, -9.0F, -7.0F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(106, 89).addBox(-7.0F, -9.0F, -3.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(106, 106).addBox(-7.0F, -9.0F, 2.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(22, 107).addBox(-7.0F, -9.0F, 4.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(106, 105).addBox(-7.0F, -9.0F, 0.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(96, 39).addBox(-7.0F, -9.0F, -3.0F, 2.0F, 0.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(24, 99).addBox(-7.0F, -9.0F, 2.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(98, 77).addBox(-5.0F, -9.0F, 5.0F, 3.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(10, 100).addBox(1.0F, -9.0F, 5.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(98, 79).addBox(-2.0F, -8.0F, 5.0F, 3.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(106, 26).addBox(-2.0F, -9.0F, 5.0F, 3.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(18, 101).addBox(3.0F, -8.0F, 5.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(56, 107).addBox(3.0F, -9.0F, 5.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(52, 101).addBox(5.0F, -9.0F, 5.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(62, 98).addBox(5.0F, -8.0F, 2.0F, 2.0F, 0.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(26, 101).addBox(5.0F, -9.0F, 2.0F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(38, 63).addBox(5.0F, -11.0F, -5.0F, 0.0F, 2.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(68, 0).addBox(4.0F, -11.0F, -5.0F, 1.0F, 0.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(68, 10).addBox(-5.0F, -11.0F, -5.0F, 1.0F, 0.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(96, 21).addBox(-4.0F, -11.0F, 4.0F, 8.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(96, 22).addBox(-4.0F, -11.0F, -5.0F, 8.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(64, 20).addBox(-4.0F, -12.0F, -4.0F, 8.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(50, 89).addBox(4.0F, -12.0F, -4.0F, 0.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(66, 89).addBox(-4.0F, -12.0F, -4.0F, 0.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(24, 25).addBox(-4.0F, -12.0F, -4.0F, 8.0F, 0.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(64, 21).addBox(-4.0F, -12.0F, 4.0F, 8.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(16, 64).addBox(-5.0F, -11.0F, -5.0F, 0.0F, 2.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(90, 13).addBox(-5.0F, -11.0F, 5.0F, 10.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(90, 15).addBox(-5.0F, -11.0F, -5.0F, 10.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(60, 101).addBox(5.0F, -9.0F, -4.0F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(98, 69).addBox(5.0F, -9.0F, -1.0F, 2.0F, 0.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(72, 98).addBox(5.0F, -8.0F, -4.0F, 2.0F, 0.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(30, 107).addBox(5.0F, -9.0F, -1.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(34, 107).addBox(5.0F, -9.0F, 2.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(38, 107).addBox(5.0F, -9.0F, 5.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(26, 107).addBox(5.0F, -9.0F, -4.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(98, 72).addBox(5.0F, -9.0F, -7.0F, 2.0F, 0.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(98, 88).addBox(-7.0F, -8.0F, 0.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(106, 23).addBox(-5.0F, -9.0F, 0.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(52, 98).addBox(-7.0F, -8.0F, 4.0F, 2.0F, 0.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(42, 60).addBox(-5.0F, -9.0F, 4.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(32, 82).addBox(-5.0F, -9.0F, 5.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(80, 86).addBox(1.0F, -9.0F, 5.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(32, 88).addBox(3.0F, -9.0F, 5.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(6, 103).addBox(5.0F, -9.0F, 5.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(32, 85).addBox(-2.0F, -9.0F, 5.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(60, 23).addBox(-5.0F, -9.0F, -6.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(12, 73).addBox(-3.0F, -9.0F, -7.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(32, 76).addBox(0.0F, -9.0F, -7.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(32, 79).addBox(2.0F, -9.0F, -7.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(48, 104).addBox(4.0F, -9.0F, -7.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(56, 31).addBox(4.0F, -9.0F, -7.0F, 1.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(42, 96).addBox(0.0F, -9.0F, -7.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(98, 86).addBox(-5.0F, -9.0F, -7.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 2.0F, 0.0F));

        PartDefinition bone10 = hat.addOrReplaceChild("bone10", CubeListBuilder.create().texOffs(66, 101).addBox(3.0F, -2.0F, -3.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, -9.0F, 4.0F));

        PartDefinition cube_r15 = bone10.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(10, 102).addBox(3.0F, -2.0F, -3.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.0261F, 1.8191F, 0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r16 = bone10.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(84, 101).addBox(3.0F, -2.0F, -3.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.9054F, 1.135F, -0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r17 = bone10.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(72, 101).addBox(3.0F, -2.0F, -3.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.342F, -2.0603F, -0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r18 = bone10.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(78, 101).addBox(3.0F, -2.0F, -3.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4626F, -1.3763F, 0.3491F, 0.0F, 0.0F));

        PartDefinition bone11 = hat.addOrReplaceChild("bone11", CubeListBuilder.create().texOffs(102, 45).addBox(2.0F, -2.9054F, -4.135F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-8.0F, -8.0946F, 5.135F));

        PartDefinition cube_r19 = bone11.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(102, 57).addBox(2.0F, -2.0F, -3.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.3681F, -2.5113F, 0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r20 = bone11.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(102, 53).addBox(2.0F, -2.0F, -3.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5634F, -3.1953F, -0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r21 = bone11.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(102, 61).addBox(2.0F, -2.0F, -3.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.9315F, 0.684F, 0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r22 = bone11.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(24, 95).addBox(2.0F, -2.0F, -3.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.3491F, 0.0F, 0.0F));

        PartDefinition bone9 = hat.addOrReplaceChild("bone9", CubeListBuilder.create().texOffs(82, 105).addBox(8.4853F, 7.4853F, 1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(106, 27).addBox(10.8995F, 5.0711F, 1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(100, 105).addBox(8.4853F, 3.6569F, 1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(-6.4853F, -17.4853F, -7.0F));

        PartDefinition cube_r23 = bone9.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(106, 49).addBox(11.0F, -1.0F, 1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.4142F, 0.0F, 0.0F, 0.0F, 0.7854F));

        PartDefinition cube_r24 = bone9.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(94, 105).addBox(10.0F, -2.0F, 1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, -2.0F, 0.0F, 0.0F, 0.0F, 0.7854F));

        PartDefinition cube_r25 = bone9.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(88, 105).addBox(10.0F, -1.0F, 1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.4142F, 15.5563F, 0.0F, 0.0F, 0.0F, -0.7854F));

        PartDefinition cube_r26 = bone9.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(106, 40).addBox(11.0F, -1.0F, 1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.7854F));

        PartDefinition body = Patchouli.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 25).addBox(-4.0F, -12.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -12.0F, 0.0F));

        PartDefinition bone4 = body.addOrReplaceChild("bone4", CubeListBuilder.create().texOffs(76, 105).addBox(-8.0263F, -8.0981F, 2.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(7.0263F, -2.9019F, -5.0F));

        PartDefinition cube_r27 = bone4.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(98, 81).addBox(-1.0F, -11.0F, 2.0F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.0526F, -1.7321F, 0.0F, 0.0F, 0.0F, 1.0472F));

        PartDefinition cube_r28 = bone4.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(98, 83).addBox(-1.0F, -11.0F, 2.0F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.0472F));

        PartDefinition bone = body.addOrReplaceChild("bone", CubeListBuilder.create().texOffs(36, 23).addBox(-5.5F, -9.5F, -3.5F, 11.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(36, 24).addBox(-5.5F, -9.5F, 2.5F, 11.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(82, 96).addBox(-5.5F, -9.5F, -2.5F, 1.0F, 0.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(96, 91).addBox(4.5F, -9.5F, -2.5F, 1.0F, 0.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(80, 45).addBox(-5.5F, -9.5F, -3.5F, 11.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(96, 3).addBox(-5.5F, -6.5F, -3.5F, 11.0F, 0.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(84, 80).addBox(-5.5F, -9.5F, -3.5F, 0.0F, 4.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(84, 69).addBox(5.5F, -9.5F, -3.5F, 0.0F, 4.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(84, 49).addBox(-5.5F, -9.5F, 3.5F, 11.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(62, 22).addBox(-4.5F, -23.5F, -2.5F, 9.0F, 14.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(98, 90).addBox(-4.5F, -24.5F, -2.5F, 3.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(82, 91).addBox(-4.5F, -24.5F, -2.5F, 2.0F, 0.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(94, 96).addBox(-4.5F, -24.5F, -2.5F, 0.0F, 1.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(10, 95).addBox(2.5F, -24.5F, -2.5F, 2.0F, 0.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(42, 98).addBox(4.5F, -24.5F, -2.5F, 0.0F, 1.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(96, 20).addBox(-4.5F, -24.5F, 2.5F, 9.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(18, 100).addBox(1.5F, -24.5F, -2.5F, 3.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(12, 76).addBox(4.5F, -23.5F, -2.5F, 0.0F, 14.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(62, 36).addBox(-4.5F, -23.5F, 2.5F, 9.0F, 14.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(22, 76).addBox(-4.5F, -23.5F, -2.5F, 0.0F, 14.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 12.0F, 0.0F));

        PartDefinition bone8 = bone.addOrReplaceChild("bone8", CubeListBuilder.create().texOffs(52, 103).addBox(6.0F, 6.0F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(1.0F, -12.0F, -2.0F));

        PartDefinition cube_r29 = bone8.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(104, 42).addBox(6.0F, 6.0F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.7039F, -3.9918F, 0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r30 = bone8.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(104, 96).addBox(6.0F, 6.0F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0801F, -0.4544F, 0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r31 = bone8.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(102, 65).addBox(6.0F, 6.0F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.7039F, 3.9918F, -0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r32 = bone8.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(42, 104).addBox(6.0F, 6.0F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0801F, 0.4544F, -0.3491F, 0.0F, 0.0F));

        PartDefinition bone7 = bone.addOrReplaceChild("bone7", CubeListBuilder.create().texOffs(90, 102).addBox(6.0F, 5.6382F, -4.0521F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-14.0F, -11.6382F, 1.0521F));

        PartDefinition cube_r33 = bone7.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(102, 102).addBox(6.0F, 6.0F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.684F, -7.9836F, 0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r34 = bone7.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(96, 102).addBox(6.0F, 6.0F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.6237F, -3.5374F, -0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r35 = bone7.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(0, 103).addBox(6.0F, 6.0F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0603F, -4.4463F, 0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r36 = bone7.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(16, 103).addBox(6.0F, 6.0F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.3491F, 0.0F, 0.0F));

        PartDefinition bone12 = bone.addOrReplaceChild("bone12", CubeListBuilder.create().texOffs(56, 25).addBox(3.0F, 3.0F, -1.0F, 3.0F, 6.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(32, 0).addBox(6.0F, 3.0F, -1.0F, 0.0F, 6.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(58, 67).addBox(3.0F, 0.0F, 0.0F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(80, 20).addBox(5.0F, 0.0F, 0.0F, 0.0F, 3.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(0, 70).addBox(4.0F, -13.0F, 1.0F, 0.0F, 13.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(38, 49).addBox(3.0F, -13.0F, 1.0F, 1.0F, 13.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(42, 49).addBox(2.0F, -13.0F, 1.0F, 1.0F, 11.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(56, 75).addBox(1.0F, -13.0F, 1.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(56, 79).addBox(-4.0F, -13.0F, 1.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(36, 64).addBox(-5.0F, -13.0F, 1.0F, 1.0F, 11.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(12, 70).addBox(-7.0F, 0.0F, 0.0F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(50, 75).addBox(-8.0F, 3.0F, -1.0F, 3.0F, 6.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(62, 50).addBox(5.0F, 3.0F, -1.0F, 1.0F, 0.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(38, 62).addBox(3.0F, 3.0F, -1.0F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(84, 53).addBox(4.0F, 0.0F, 0.0F, 1.0F, 0.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(20, 48).addBox(3.0F, 0.0F, 0.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(84, 61).addBox(-7.0F, 0.0F, 0.0F, 1.0F, 0.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(40, 49).addBox(-6.0F, -13.0F, 1.0F, 1.0F, 13.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(80, 49).addBox(-6.0F, 0.0F, 0.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(50, 88).addBox(-7.0F, 3.0F, -1.0F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(62, 60).addBox(-8.0F, 3.0F, -1.0F, 1.0F, 0.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(36, 16).addBox(-8.0F, 3.0F, 9.0F, 14.0F, 6.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(36, 22).addBox(-7.0F, 3.0F, 8.0F, 12.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(80, 42).addBox(-7.0F, 0.0F, 8.0F, 12.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(90, 12).addBox(-6.0F, 0.0F, 7.0F, 10.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(0, 41).addBox(-6.0F, -13.0F, 7.0F, 10.0F, 13.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(80, 31).addBox(-7.0F, 0.0F, 0.0F, 0.0F, 3.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(24, 33).addBox(-8.0F, 3.0F, -1.0F, 0.0F, 6.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(58, 70).addBox(-6.0F, -13.0F, 1.0F, 0.0F, 13.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(90, 0).addBox(-6.0F, -13.0F, 1.0F, 3.0F, 0.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(90, 6).addBox(1.0F, -13.0F, 1.0F, 3.0F, 0.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(98, 85).addBox(-3.0F, -13.0F, 6.0F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(1.0F, -12.0F, -4.0F));

        PartDefinition right_arm = Patchouli.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(70, 70).addBox(-1.0F, -1.0F, -2.0F, 3.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(5.0F, -23.0F, 0.0F));

        PartDefinition left_arm = Patchouli.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(36, 75).addBox(-2.0F, -1.0F, -2.0F, 3.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-5.0F, -23.0F, 0.0F));

        PartDefinition right_leg = Patchouli.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(0, 54).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, -12.0F, 0.0F));

        PartDefinition bone6 = right_leg.addOrReplaceChild("bone6", CubeListBuilder.create().texOffs(106, 36).addBox(0.634F, -4.0981F, 1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.634F, 12.0981F, -4.0F));

        PartDefinition cube_r37 = bone6.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(106, 86).addBox(-2.0F, -4.0F, 1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.366F, 0.366F, 0.0F, 0.0F, 0.0F, 0.5236F));

        PartDefinition cube_r38 = bone6.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(52, 106).addBox(-2.0F, -4.0F, 1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.866F, -1.5F, 0.0F, 0.0F, 0.0F, -0.5236F));

        PartDefinition cube_r39 = bone6.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(106, 51).addBox(-2.0F, -4.0F, 1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5F, -1.134F, 0.0F, 0.0F, 0.0F, -0.5236F));

        PartDefinition cube_r40 = bone6.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(106, 38).addBox(-2.0F, -4.0F, 1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5236F));

        PartDefinition left_leg = Patchouli.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(52, 0).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, -12.0F, 0.0F));

        PartDefinition bone5 = left_leg.addOrReplaceChild("bone5", CubeListBuilder.create().texOffs(16, 62).addBox(1.866F, -2.9641F, 1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.866F, 10.9641F, -4.0F));

        PartDefinition cube_r41 = bone5.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(106, 30).addBox(1.0F, -4.0F, 1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0981F, -1.8301F, 0.0F, 0.0F, 0.0F, 1.0472F));

        PartDefinition cube_r42 = bone5.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(22, 103).addBox(1.0F, -4.0F, 1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.366F, -0.366F, 0.0F, 0.0F, 0.0F, 0.5236F));

        PartDefinition cube_r43 = bone5.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(106, 34).addBox(1.0F, -4.0F, 1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7321F, -2.1962F, 0.0F, 0.0F, 0.0F, 1.0472F));

        PartDefinition cube_r44 = bone5.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(106, 32).addBox(1.0F, -4.0F, 1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5236F));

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
        Patchouli.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}
