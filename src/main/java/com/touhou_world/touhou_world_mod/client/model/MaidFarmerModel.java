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

public class MaidFarmerModel<T extends Entity> extends EntityModel<T> {
    // This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("textures", "maid_farmer"), "main");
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

    public MaidFarmerModel(ModelPart root) {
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
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition Fairy = partdefinition.addOrReplaceChild("Fairy", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition left_leg = Fairy.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(16, 59).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, -12.0F, 0.0F));

        PartDefinition right_leg = Fairy.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(0, 51).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, -12.0F, 0.0F));

        PartDefinition left_arm = Fairy.addOrReplaceChild("left_arm", CubeListBuilder.create(), PartPose.offset(5.5F, -23.0F, 0.0F));

        PartDefinition cube_r1 = left_arm.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(60, 41).addBox(-1.0F, -1.0F, -2.0F, 3.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 0.0F, 0.0F, 0.0F, 0.0F, -0.4363F));

        PartDefinition right_arm = Fairy.addOrReplaceChild("right_arm", CubeListBuilder.create(), PartPose.offset(-10.5F, -23.0F, 0.0F));

        PartDefinition cube_r2 = right_arm.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 67).addBox(-2.0F, -1.0F, -2.0F, 3.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.5F, 0.0F, 0.0F, 0.0F, 0.0F, 0.4363F));

        PartDefinition body = Fairy.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 35).addBox(-4.0F, -24.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition bone = body.addOrReplaceChild("bone", CubeListBuilder.create().texOffs(68, 57).addBox(-4.5F, -21.5F, -2.5F, 9.0F, 7.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(16, 56).addBox(2.5F, -24.5F, -2.5F, 3.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(26, 75).addBox(-5.5F, -24.5F, -2.5F, 3.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition cube_r3 = bone.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(74, 41).addBox(-2.0F, -3.5F, 0.0F, 3.0F, 5.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(72, 73).addBox(6.0F, -3.5F, 0.0F, 3.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5F, -24.5F, -1.0F, -1.5708F, 0.0F, 0.0F));

        PartDefinition cube_r4 = bone.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(56, 72).addBox(-3.5F, -0.5F, -0.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -15.0F, 3.0F, 3.0641F, -0.0403F, -0.4784F));

        PartDefinition cube_r5 = bone.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(68, 24).addBox(-5.5F, -0.5F, -0.5F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -15.0F, 3.0F, 3.1416F, 0.2618F, -1.309F));

        PartDefinition cube_r6 = bone.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(68, 24).addBox(-5.5F, -0.5F, -0.5F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -15.0F, 3.0F, 3.1416F, 0.2618F, -1.8326F));

        PartDefinition cube_r7 = bone.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(72, 9).addBox(-0.5F, -0.5F, -0.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -15.0F, 3.0F, 3.1416F, 0.0F, 0.5236F));

        PartDefinition cube_r8 = bone.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(68, 22).addBox(-3.5F, -0.5F, -0.5F, 7.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -15.0F, 3.0F, 3.0573F, 0.0226F, 0.2608F));

        PartDefinition cube_r9 = bone.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(68, 22).addBox(-3.5F, -0.5F, -0.5F, 7.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -15.0F, 3.0F, 3.0564F, -0.0189F, -0.2174F));

        PartDefinition cube_r10 = bone.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(68, 22).addBox(-3.5F, -0.5F, -0.5F, 7.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -15.0F, 3.0F, 3.0543F, 0.0F, 0.0F));

        PartDefinition cube_r11 = bone.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(68, 26).addBox(-2.5F, -1.0F, 0.0F, 5.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -15.5F, 2.5F, 3.1416F, 0.0F, 0.0F));

        PartDefinition cube_r12 = bone.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(74, 46).addBox(-5.0F, -8.5F, 0.0F, 2.0F, 7.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(74, 46).addBox(-12.0F, -8.5F, 0.0F, 2.0F, 7.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(16, 56).addBox(-13.0F, -1.5F, 0.0F, 3.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(16, 56).addBox(-5.0F, -1.5F, 0.0F, 3.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.5F, -23.0F, 2.5F, 3.1416F, 0.0F, 0.0F));

        PartDefinition cube_r13 = bone.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(58, 16).addBox(-0.5F, 0.5F, 0.5F, 5.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0F, -17.0F, -2.0F, 0.0F, -1.5708F, 0.0F));

        PartDefinition cube_r14 = bone.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(58, 16).addBox(-0.5F, 0.5F, 0.5F, 5.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0F, -17.0F, -2.0F, 0.0F, -1.5708F, 0.0F));

        PartDefinition bone2 = body.addOrReplaceChild("bone2", CubeListBuilder.create().texOffs(32, 28).addBox(-5.0F, -15.0F, -3.0F, 10.0F, 3.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(0, 10).addBox(-6.0F, -6.5F, -4.0F, 12.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(64, 28).addBox(-6.0F, -12.0F, -4.0F, 12.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(24, 37).addBox(-7.0F, -9.0F, -5.0F, 14.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(32, 59).addBox(6.0F, -9.0F, -4.0F, 1.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(50, 59).addBox(-7.0F, -9.0F, -4.0F, 1.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(40, 0).addBox(-7.0F, -9.0F, 4.0F, 14.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(64, 32).addBox(-6.0F, -12.0F, 3.0F, 12.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(68, 64).addBox(-6.0F, -12.0F, -3.0F, 1.0F, 3.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(72, 0).addBox(5.0F, -12.0F, -3.0F, 1.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition left_wing = body.addOrReplaceChild("left_wing", CubeListBuilder.create().texOffs(56, 41).addBox(0.0F, -1.0F, 0.0F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(74, 53).addBox(1.0F, -2.0F, 0.0F, 3.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(56, 74).addBox(4.0F, -3.0F, 0.0F, 3.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(28, 36).addBox(4.0F, 1.0F, 0.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(16, 51).addBox(7.0F, -4.0F, 0.0F, 3.0F, 5.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(14, 67).addBox(10.0F, -3.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -20.0F, 2.0F, 0.0F, -0.48F, -0.1745F));

        PartDefinition right_wing = body.addOrReplaceChild("right_wing", CubeListBuilder.create().texOffs(58, 41).addBox(-1.0F, -1.0F, 0.0F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(70, 0).addBox(-11.0F, -3.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(14, 75).addBox(-4.0F, -2.0F, 0.0F, 3.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(20, 75).addBox(-7.0F, -3.0F, 0.0F, 3.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(40, 18).addBox(-6.0F, 1.0F, 0.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(66, 73).addBox(-10.0F, -4.0F, 0.0F, 3.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, -20.0F, 2.0F, 0.0F, 0.48F, 0.1745F));

        PartDefinition head = Fairy.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 19).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(40, 6).addBox(-6.5F, -6.5F, -7.0F, 13.0F, 0.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(40, 6).addBox(-6.5F, -6.5F, 4.0F, 13.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -24.0F, 0.0F));

        PartDefinition cube_r15 = head.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(54, 37).addBox(-5.5F, 0.0F, -2.0F, 10.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -8.5F, 5.0F, -1.5708F, 0.0F, 3.1416F));

        PartDefinition cube_r16 = head.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(40, 12).addBox(-4.5F, 0.0F, -2.0F, 10.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -8.5F, -5.0F, -1.5708F, 0.0F, 3.1416F));

        PartDefinition cube_r17 = head.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(54, 37).addBox(-5.5F, 0.0F, -1.0F, 10.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0F, -7.5F, 0.5F, 0.0F, -1.5708F, 1.5708F));

        PartDefinition cube_r18 = head.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(40, 12).addBox(-4.5F, 0.0F, -1.0F, 10.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, -7.5F, -0.5F, 0.0F, -1.5708F, 1.5708F));

        PartDefinition cube_r19 = head.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(40, 9).addBox(-8.5F, 0.0F, -1.0F, 13.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, -6.5F, 2.0F, 0.0F, -1.5708F, 0.0F));

        PartDefinition cube_r20 = head.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(0, 0).addBox(-7.5F, 0.0F, -1.0F, 10.0F, 0.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, -10.5F, 2.5F, 0.0F, -1.5708F, 0.0F));

        PartDefinition cube_r21 = head.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(40, 9).addBox(-8.5F, 0.0F, -2.0F, 13.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0F, -6.5F, 2.0F, 0.0F, -1.5708F, 0.0F));

        PartDefinition hear = head.addOrReplaceChild("hear", CubeListBuilder.create().texOffs(32, 19).addBox(-4.5F, -8.5F, -4.5F, 9.0F, 0.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(40, 16).addBox(-4.5F, -8.5F, -4.5F, 9.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(46, 78).addBox(-4.5F, -6.5F, -4.5F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(24, 36).addBox(-2.5F, -6.5F, -4.5F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(30, 35).addBox(-2.5F, -5.5F, -4.5F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(44, 18).addBox(-4.5F, -3.5F, -4.5F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(54, 41).addBox(1.5F, -6.5F, -4.5F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(22, 55).addBox(2.5F, -6.5F, -4.5F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(22, 51).addBox(3.5F, -6.5F, -4.5F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(24, 43).addBox(4.5F, -8.5F, -4.5F, 0.0F, 7.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(42, 43).addBox(-4.5F, -8.5F, -4.5F, 0.0F, 7.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(32, 72).addBox(4.5F, -1.5F, -2.5F, 0.0F, 1.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(26, 78).addBox(4.5F, -1.5F, 2.5F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(62, 74).addBox(-4.5F, -1.5F, 2.5F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(46, 72).addBox(-4.5F, -1.5F, -2.5F, 0.0F, 1.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(68, 12).addBox(-4.5F, -8.5F, 4.5F, 9.0F, 10.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(24, 35).addBox(-2.5F, 1.5F, 4.5F, 3.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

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
    }
}