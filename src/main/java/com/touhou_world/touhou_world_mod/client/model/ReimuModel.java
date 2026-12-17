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

public class ReimuModel<T extends Entity> extends EntityModel<T> {
    // This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("textures", "reimu"), "main");
    private final ModelPart reimu;
    private final ModelPart left_leg;
    private final ModelPart right_leg;
    private final ModelPart body;
    private final ModelPart bone4;
    private final ModelPart bone2;
    private final ModelPart bone;
    private final ModelPart left_arm;
    private final ModelPart sode;
    private final ModelPart head;
    private final ModelPart hear;
    private final ModelPart hear_back;
    private final ModelPart ribon;
    private final ModelPart ribon_up;
    private final ModelPart ribon_down;
    private final ModelPart right_arm;
    private final ModelPart sode2;

    public ReimuModel(ModelPart root) {
        this.reimu = root.getChild("reimu");
        this.left_leg = this.reimu.getChild("left_leg");
        this.right_leg = this.reimu.getChild("right_leg");
        this.body = this.reimu.getChild("body");
        this.bone4 = this.body.getChild("bone4");
        this.bone2 = this.body.getChild("bone2");
        this.bone = this.body.getChild("bone");
        this.left_arm = this.reimu.getChild("left_arm");
        this.sode = this.left_arm.getChild("sode");
        this.head = this.reimu.getChild("head");
        this.hear = this.head.getChild("hear");
        this.hear_back = this.hear.getChild("hear_back");
        this.ribon = this.head.getChild("ribon");
        this.ribon_up = this.ribon.getChild("ribon_up");
        this.ribon_down = this.ribon.getChild("ribon_down");
        this.right_arm = this.reimu.getChild("right_arm");
        this.sode2 = this.right_arm.getChild("sode2");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition reimu = partdefinition.addOrReplaceChild("reimu", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition left_leg = reimu.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(42, 45).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, -12.0F, 0.0F));

        PartDefinition right_leg = reimu.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(0, 50).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, -12.0F, 0.0F));

        PartDefinition body = reimu.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 34).addBox(-4.0F, -12.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -12.0F, 0.0F));

        PartDefinition bone4 = body.addOrReplaceChild("bone4", CubeListBuilder.create().texOffs(76, 59).addBox(-4.5F, -8.5F, 0.5F, 9.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(40, 61).addBox(-4.5F, -10.5F, 5.5F, 9.0F, 5.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(82, 39).addBox(-4.5F, -12.5F, 5.5F, 9.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(16, 59).addBox(1.5F, -9.5F, 0.5F, 3.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(90, 30).addBox(1.5F, -12.5F, 0.5F, 3.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(4, 92).addBox(-1.5F, -12.5F, 0.5F, 3.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(92, 91).addBox(-4.5F, -12.5F, 0.5F, 3.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(40, 66).addBox(-4.5F, -9.5F, 0.5F, 3.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(62, 88).addBox(4.5F, -8.5F, 0.5F, 0.0F, 3.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(88, 67).addBox(-4.5F, -8.5F, 0.5F, 0.0F, 3.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(92, 19).addBox(-4.5F, -9.5F, 1.5F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(92, 87).addBox(4.5F, -9.5F, 1.5F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(22, 55).addBox(4.5F, -12.5F, 0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(12, 86).addBox(4.5F, -12.5F, 4.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(70, 0).addBox(-4.5F, -12.5F, 0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(14, 66).addBox(-4.5F, -12.5F, 4.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(56, 43).addBox(-4.5F, -9.5F, 0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(88, 24).addBox(4.5F, -9.5F, 0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(88, 31).addBox(4.5F, -9.5F, 4.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(38, 79).addBox(-4.5F, -9.5F, 4.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, -3.0F));

        PartDefinition cube_r1 = bone4.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(88, 81).addBox(0.0F, -0.5F, -2.5F, 0.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, -12.5F, 3.0F, 0.0F, 0.0F, 1.5708F));

        PartDefinition cube_r2 = bone4.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(88, 75).addBox(0.0F, -0.5F, -2.5F, 0.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0F, -12.5F, 3.0F, 0.0F, 0.0F, 1.5708F));

        PartDefinition bone2 = body.addOrReplaceChild("bone2", CubeListBuilder.create().texOffs(32, 9).addBox(-5.0F, -5.0F, -3.0F, 10.0F, 4.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(56, 33).addBox(-6.0F, -1.0F, -4.0F, 12.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(36, 26).addBox(-7.0F, 3.0F, -5.0F, 14.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(40, 0).addBox(-7.0F, 3.0F, 4.0F, 14.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(56, 38).addBox(-6.0F, -1.0F, 3.0F, 12.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(40, 72).addBox(5.0F, -1.0F, -3.0F, 1.0F, 4.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(58, 43).addBox(6.0F, 3.0F, -4.0F, 1.0F, 4.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(58, 55).addBox(-7.0F, 3.0F, -4.0F, 1.0F, 4.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(54, 72).addBox(-6.0F, -1.0F, -3.0F, 1.0F, 4.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-6.0F, 5.5F, -4.0F, 12.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition bone = body.addOrReplaceChild("bone", CubeListBuilder.create().texOffs(32, 79).addBox(-1.0F, -11.0F, -3.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(32, 19).addBox(-0.5F, -10.5F, -3.0F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition cube_r3 = bone.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(20, 91).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -10.5F, -2.5F, 0.0274F, 0.1664F, 0.6354F));

        PartDefinition cube_r4 = bone.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(90, 24).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -10.5F, -2.5F, 0.0063F, 0.1133F, 0.4219F));

        PartDefinition cube_r5 = bone.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(62, 82).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -10.5F, -2.5F, -0.0028F, 0.057F, 0.2105F));

        PartDefinition cube_r6 = bone.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(0, 92).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -10.5F, -2.5F, 0.0772F, -0.1501F, -0.639F));

        PartDefinition cube_r7 = bone.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(28, 91).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -10.5F, -2.5F, 0.0407F, -0.1059F, -0.4237F));

        PartDefinition cube_r8 = bone.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(24, 91).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -10.5F, -2.5F, 0.0147F, -0.0551F, -0.211F));

        PartDefinition left_arm = reimu.addOrReplaceChild("left_arm", CubeListBuilder.create(), PartPose.offsetAndRotation(5.5F, -23.0F, 0.0F, 0.0F, 1.5708F, 0.0F));

        PartDefinition cube_r9 = left_arm.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(25, 35).addBox(-6.0F, -1.5F, -1.0F, 12.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 1.5708F));

        PartDefinition sode = left_arm.addOrReplaceChild("sode", CubeListBuilder.create(), PartPose.offset(-5.5F, 28.0F, 0.0F));

        PartDefinition cube_r10 = sode.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(89, 1).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.5F, -24.5F, 0.0F, 0.0F, 0.0F, 0.6981F));

        PartDefinition cube_r11 = sode.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(53, 83).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.5F, -24.5F, 0.0F, 0.0F, 0.0F, 0.6109F));

        PartDefinition cube_r12 = sode.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(43, 83).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.5F, -24.5F, 0.0F, 0.0F, 0.0F, 0.5236F));

        PartDefinition cube_r13 = sode.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(33, 83).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.5F, -24.5F, 0.0F, 0.0F, 0.0F, 0.4363F));

        PartDefinition cube_r14 = sode.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(1, 81).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.5F, -24.5F, 0.0F, 0.0F, 0.0F, 0.3491F));

        PartDefinition cube_r15 = sode.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(23, 80).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.5F, -24.5F, 0.0F, 0.0F, 0.0F, 0.2618F));

        PartDefinition cube_r16 = sode.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(79, 77).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.5F, -24.5F, 0.0F, 0.0F, 0.0F, 0.1745F));

        PartDefinition cube_r17 = sode.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(69, 77).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.5F, -24.5F, 0.0F, 0.0F, 0.0F, 0.0873F));

        PartDefinition head = reimu.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 9).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -24.0F, 0.0F));

        PartDefinition hear = head.addOrReplaceChild("hear", CubeListBuilder.create().texOffs(72, 0).addBox(-4.5F, -2.5F, -3.5F, 0.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(0, 25).addBox(-4.5F, -8.5F, -4.5F, 9.0F, 0.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(0, 66).addBox(4.5F, -8.5F, -2.5F, 0.0F, 7.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(94, 23).addBox(4.5F, -8.5F, -3.5F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(10, 80).addBox(4.5F, -8.5F, -4.5F, 0.0F, 8.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(24, 45).addBox(-4.5F, -8.5F, -4.5F, 0.0F, 6.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(88, 12).addBox(-4.5F, -1.5F, -1.5F, 0.0F, 1.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(16, 55).addBox(-4.5F, -0.5F, 1.5F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(72, 88).addBox(4.5F, -1.5F, -0.5F, 0.0F, 1.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(17, 51).addBox(4.5F, -0.5F, 1.5F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(22, 70).addBox(-4.5F, -8.5F, 4.5F, 9.0F, 9.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(36, 33).addBox(-4.5F, 0.5F, 3.5F, 9.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(46, 66).addBox(-4.5F, 0.5F, 2.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(76, 62).addBox(-4.5F, -8.5F, -4.5F, 9.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(12, 80).addBox(3.5F, -5.5F, -4.5F, 1.0F, 6.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(90, 41).addBox(2.5F, -5.5F, -4.5F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(50, 66).addBox(-1.5F, -5.5F, -4.5F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(40, 60).addBox(1.5F, -5.5F, -4.5F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(22, 59).addBox(-2.5F, -5.5F, -4.5F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(88, 41).addBox(-3.5F, -5.5F, -4.5F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(66, 82).addBox(-4.5F, -5.5F, -4.5F, 1.0F, 6.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-0.5F, -5.5F, -4.5F, 1.0F, 0.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition hear_back = hear.addOrReplaceChild("hear_back", CubeListBuilder.create().texOffs(10, 90).addBox(-1.0F, -32.5F, 4.5F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(14, 70).addBox(-1.0F, -30.5F, 5.5F, 2.0F, 18.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition ribon = head.addOrReplaceChild("ribon", CubeListBuilder.create(), PartPose.offset(0.0F, 23.75F, 0.0F));

        PartDefinition ribon_up = ribon.addOrReplaceChild("ribon_up", CubeListBuilder.create().texOffs(36, 31).addBox(-7.5F, -32.75F, 4.5F, 15.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.25F, 0.0F));

        PartDefinition cube_r18 = ribon_up.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(82, 37).addBox(-0.5F, -0.5F, -0.5F, 8.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -32.25F, 5.0F, -0.0396F, 0.0271F, -0.5206F));

        PartDefinition cube_r19 = ribon_up.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(82, 35).addBox(-0.5F, -0.5F, -0.5F, 8.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -32.25F, 5.0F, -0.0186F, 0.0275F, -0.3909F));

        PartDefinition cube_r20 = ribon_up.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(40, 7).addBox(-7.5F, -0.5F, -0.5F, 15.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -32.25F, 5.0F, -0.0084F, 0.0144F, -0.2608F));

        PartDefinition cube_r21 = ribon_up.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(40, 5).addBox(-7.5F, -0.5F, -0.5F, 15.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -32.25F, 5.0F, 0.0F, 0.0F, -0.1309F));

        PartDefinition cube_r22 = ribon_up.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(82, 33).addBox(-7.5F, -0.5F, -0.5F, 8.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -32.25F, 5.0F, 0.0201F, -0.0655F, 0.5179F));

        PartDefinition cube_r23 = ribon_up.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(76, 65).addBox(-7.5F, -0.5F, -0.5F, 8.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -32.25F, 5.0F, 0.0068F, -0.0491F, 0.3894F));

        PartDefinition cube_r24 = ribon_up.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(24, 43).addBox(-7.5F, -0.5F, -0.5F, 15.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -32.25F, 5.0F, 0.0067F, -0.0325F, 0.2596F));

        PartDefinition cube_r25 = ribon_up.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(24, 41).addBox(-7.5F, -0.5F, -0.5F, 15.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -32.25F, 5.0F, 0.0044F, -0.016F, 0.1298F));

        PartDefinition ribon_down = ribon.addOrReplaceChild("ribon_down", CubeListBuilder.create(), PartPose.offset(0.0F, 0.75F, 0.0F));

        PartDefinition cube_r26 = ribon_down.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(76, 57).addBox(-9.0F, -0.5F, -0.5F, 9.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -32.25F, 5.0F, 0.0199F, -0.0907F, -2.3904F));

        PartDefinition cube_r27 = ribon_down.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(76, 55).addBox(-9.0F, -0.5F, -0.5F, 9.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -32.25F, 5.0F, -0.005F, -0.063F, -2.3096F));

        PartDefinition cube_r28 = ribon_down.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(76, 53).addBox(-9.0F, -0.5F, -0.5F, 9.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -32.25F, 5.0F, -0.0105F, -0.0521F, -2.2228F));

        PartDefinition cube_r29 = ribon_down.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(76, 51).addBox(-9.0F, -0.5F, -0.5F, 9.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -32.25F, 5.0F, -0.015F, -0.0409F, -2.1362F));

        PartDefinition cube_r30 = ribon_down.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(76, 49).addBox(-9.0F, -0.5F, -0.5F, 9.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -32.25F, 5.0F, -0.0186F, -0.0292F, -2.0497F));

        PartDefinition cube_r31 = ribon_down.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(68, 31).addBox(-9.0F, -0.5F, -0.5F, 9.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -32.25F, 5.0F, -0.0211F, -0.0173F, -1.9632F));

        PartDefinition cube_r32 = ribon_down.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(76, 47).addBox(-9.0F, -0.5F, -0.5F, 9.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -32.25F, 5.0F, 0.0295F, 0.0336F, -0.7014F));

        PartDefinition cube_r33 = ribon_down.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(76, 45).addBox(-9.0F, -0.5F, -0.5F, 9.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -32.25F, 5.0F, 0.019F, 0.0276F, -0.7882F));

        PartDefinition cube_r34 = ribon_down.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(76, 43).addBox(-9.0F, -0.5F, -0.5F, 9.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -32.25F, 5.0F, 0.0089F, 0.0207F, -0.8748F));

        PartDefinition cube_r35 = ribon_down.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(68, 74).addBox(-9.0F, -0.5F, -0.5F, 9.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -32.25F, 5.0F, -0.0004F, 0.013F, -0.9614F));

        PartDefinition cube_r36 = ribon_down.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(68, 72).addBox(-9.0F, -0.5F, -0.5F, 9.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -32.25F, 5.0F, -0.0091F, 0.0045F, -1.0479F));

        PartDefinition cube_r37 = ribon_down.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(68, 24).addBox(-9.0F, -0.5F, -0.5F, 9.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -32.25F, 5.0F, -0.017F, -0.0048F, -1.1343F));

        PartDefinition right_arm = reimu.addOrReplaceChild("right_arm", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.0F, -24.0F, 0.0F, 0.0F, 1.5708F, 0.0F));

        PartDefinition cube_r38 = right_arm.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(25, 35).addBox(-6.0F, -1.5F, -1.0F, 12.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 5.5F, -0.5F, 0.0F, 0.0F, 1.5708F));

        PartDefinition sode2 = right_arm.addOrReplaceChild("sode2", CubeListBuilder.create(), PartPose.offset(-5.5F, 24.0F, -0.5F));

        PartDefinition cube_r39 = sode2.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(33, 83).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.5F, -19.5F, 0.0F, 0.0F, 0.0F, 0.4363F));

        PartDefinition cube_r40 = sode2.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(1, 81).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.5F, -19.5F, 0.0F, 0.0F, 0.0F, 0.3491F));

        PartDefinition cube_r41 = sode2.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(23, 80).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.5F, -19.5F, 0.0F, 0.0F, 0.0F, 0.2618F));

        PartDefinition cube_r42 = sode2.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(79, 77).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.5F, -19.5F, 0.0F, 0.0F, 0.0F, 0.1745F));

        PartDefinition cube_r43 = sode2.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(43, 83).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.5F, -19.5F, 0.0F, 0.0F, 0.0F, 0.5236F));

        PartDefinition cube_r44 = sode2.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(53, 83).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.5F, -19.5F, 0.0F, 0.0F, 0.0F, 0.6109F));

        PartDefinition cube_r45 = sode2.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(89, 1).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.5F, -19.5F, 0.0F, 0.0F, 0.0F, 0.6981F));

        PartDefinition cube_r46 = sode2.addOrReplaceChild("cube_r46", CubeListBuilder.create().texOffs(69, 77).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.5F, -19.5F, 0.0F, 0.0F, 0.0F, 0.0873F));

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
        reimu.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}