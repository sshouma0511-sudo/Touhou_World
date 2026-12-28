package com.touhou_world.touhou_world_mod.client.model;// Made with Blockbench 5.1.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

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

// Made with Blockbench 5.1.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


public class SakuyaModel<T extends Entity> extends EntityModel<T> {
    // This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "sakuyamodel"), "main");
    private final ModelPart left_leg;
    private final ModelPart right_leg;
    private final ModelPart body;
    private final ModelPart skart;
    private final ModelPart fuku;
    private final ModelPart left_arm;
    private final ModelPart right_arm;
    private final ModelPart head;
    private final ModelPart hear;
    private final ModelPart kazari;
    private final ModelPart bb_main;

    public SakuyaModel(ModelPart root) {
        this.left_leg = root.getChild("left_leg");
        this.right_leg = root.getChild("right_leg");
        this.body = root.getChild("body");
        this.skart = this.body.getChild("skart");
        this.fuku = this.body.getChild("fuku");
        this.left_arm = root.getChild("left_arm");
        this.right_arm = root.getChild("right_arm");
        this.head = root.getChild("head");
        this.hear = this.head.getChild("hear");
        this.kazari = this.head.getChild("kazari");
        this.bb_main = root.getChild("bb_main");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition left_leg = partdefinition.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(24, 57).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, 12.0F, 0.0F));

        PartDefinition right_leg = partdefinition.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(40, 57).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, 12.0F, 0.0F));

        PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(36, 41).addBox(-5.0F, -24.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(1.0F, 24.0F, 0.0F));

        PartDefinition skart = body.addOrReplaceChild("skart", CubeListBuilder.create().texOffs(48, 0).addBox(-6.0F, -13.0F, -3.0F, 10.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(0, 13).addBox(-7.0F, -11.0F, -4.0F, 12.0F, 2.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-8.0F, -9.0F, -5.0F, 14.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition cube_r1 = skart.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(40, 22).addBox(-3.0F, 1.0F, 1.0F, 7.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, -10.9019F, -5.366F, -0.5236F, 0.0F, 0.0F));

        PartDefinition cube_r2 = skart.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(48, 8).addBox(-4.0F, -3.0F, 1.0F, 9.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, -11.768F, -4.866F, -0.5236F, 0.0F, 0.0F));

        PartDefinition fuku = body.addOrReplaceChild("fuku", CubeListBuilder.create().texOffs(60, 41).addBox(-5.5F, -23.5F, 2.5F, 9.0F, 11.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(28, 39).addBox(1.5F, -24.5F, 2.5F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(30, 56).addBox(3.5F, -24.5F, 2.5F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(28, 40).addBox(-5.5F, -24.5F, 2.5F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(68, 56).addBox(-6.5F, -24.5F, 2.5F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(14, 59).addBox(3.5F, -21.5F, -2.5F, 0.0F, 9.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(70, 52).addBox(-5.5F, -21.5F, -2.5F, 0.0F, 9.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(68, 22).addBox(-5.5F, -21.5F, -2.5F, 9.0F, 9.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(76, 19).addBox(1.5F, -24.5F, -2.5F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(32, 54).addBox(-5.5F, -24.5F, -2.5F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(30, 77).addBox(-6.5F, -24.5F, -2.5F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(28, 77).addBox(3.5F, -24.5F, -2.5F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(68, 31).addBox(-6.5F, -24.5F, -2.5F, 3.0F, 0.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(68, 36).addBox(1.5F, -24.5F, -2.5F, 3.0F, 0.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition cube_r3 = fuku.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(70, 66).addBox(-6.3173F, -2.1843F, -1.0F, 6.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(30, 73).addBox(-0.3173F, -2.1843F, -1.0F, 6.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, -13.7739F, 3.0F, 0.2956F, -0.0779F, 0.2502F));

        PartDefinition cube_r4 = fuku.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(24, 50).addBox(-5.4353F, -5.734F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, -13.7739F, 3.0F, 0.2783F, 0.1274F, -0.4185F));

        PartDefinition cube_r5 = fuku.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(70, 70).addBox(-5.6827F, -2.1843F, -1.0F, 6.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(14, 73).addBox(0.3173F, -2.1843F, -1.0F, 6.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, -13.7739F, 3.0F, 0.2956F, 0.0779F, -0.2502F));

        PartDefinition cube_r6 = fuku.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(70, 74).addBox(-5.0F, -2.2261F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(60, 52).addBox(3.0F, -2.2261F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, -13.7739F, 3.0F, 0.3054F, 0.0F, 0.0F));

        PartDefinition cube_r7 = fuku.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(62, 73).addBox(3.4353F, -5.734F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, -13.7739F, 3.0F, 0.2783F, -0.1274F, 0.4185F));

        PartDefinition cube_r8 = fuku.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(54, 73).addBox(-1.7614F, -2.0918F, -1.0F, 2.0F, 9.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, -13.7739F, 3.0F, 0.288F, -0.103F, 0.3341F));

        PartDefinition cube_r9 = fuku.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(46, 73).addBox(-0.2386F, -2.0918F, -1.0F, 2.0F, 9.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, -13.7739F, 3.0F, 0.288F, 0.103F, -0.3341F));

        PartDefinition left_arm = partdefinition.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(56, 57).addBox(-2.0F, -2.0F, -2.0F, 3.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-5.0F, 2.0F, 0.0F));

        PartDefinition right_arm = partdefinition.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(0, 59).addBox(-1.0F, -2.0F, -2.0F, 3.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(5.0F, 2.0F, 0.0F));

        PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 23).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition hear = head.addOrReplaceChild("hear", CubeListBuilder.create().texOffs(32, 23).addBox(-4.5F, -32.5F, -4.5F, 9.0F, 0.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition cube_r10 = hear.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(76, 13).addBox(-5.0F, 0.0F, 2.0F, 1.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5F, -24.5F, -4.5F, 1.5708F, 0.0F, 1.5708F));

        PartDefinition cube_r11 = hear.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(54, 22).addBox(-5.0F, 0.0F, 2.0F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.5F, -24.5F, -4.5F, 1.5708F, 0.0F, 1.5708F));

        PartDefinition cube_r12 = hear.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(0, 40).addBox(-5.0F, 0.0F, 2.0F, 9.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5F, -24.5F, -4.5F, 1.5708F, 0.0F, 1.5708F));

        PartDefinition cube_r13 = hear.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(24, 56).addBox(-5.0F, 0.0F, 3.0F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -24.5F, -4.5F, 1.5708F, 0.0F, 1.5708F));

        PartDefinition cube_r14 = hear.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(0, 39).addBox(-5.0F, 0.0F, 3.0F, 9.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -24.5F, -4.5F, 1.5708F, 0.0F, 1.5708F));

        PartDefinition cube_r15 = hear.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(0, 50).addBox(-5.0F, 0.0F, -5.0F, 3.0F, 0.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -27.5F, -4.5F, 1.5708F, 0.0F, 1.5708F));

        PartDefinition cube_r16 = hear.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(20, 77).addBox(3.0F, 0.0F, 3.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5F, -26.5F, 4.5F, 1.5708F, 0.0F, 1.5708F));

        PartDefinition cube_r17 = hear.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(64, 56).addBox(3.0F, 0.0F, 3.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.5F, -26.5F, 4.5F, 1.5708F, 0.0F, 1.5708F));

        PartDefinition cube_r18 = hear.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(76, 17).addBox(3.0F, 0.0F, 2.0F, 1.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5F, -26.5F, 4.5F, 1.5708F, 0.0F, 1.5708F));

        PartDefinition cube_r19 = hear.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(76, 15).addBox(3.0F, 0.0F, 2.0F, 1.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -26.5F, 4.5F, 1.5708F, 0.0F, 1.5708F));

        PartDefinition cube_r20 = hear.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(0, 41).addBox(-5.0F, 0.0F, -5.0F, 9.0F, 0.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -27.5F, 4.5F, 1.5708F, 0.0F, 1.5708F));

        PartDefinition cube_r21 = hear.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(60, 56).addBox(1.0F, 0.0F, -5.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(64, 22).addBox(1.0F, 0.0F, 1.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(20, 40).addBox(1.0F, 0.0F, -6.0F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.5F, -24.5F, 1.5F, 0.0F, 0.0F, 1.5708F));

        PartDefinition cube_r22 = hear.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(60, 22).addBox(1.0F, 0.0F, -5.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(20, 39).addBox(1.0F, 0.0F, -13.0F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.5F, -24.5F, 8.5F, 0.0F, 0.0F, 1.5708F));

        PartDefinition cube_r23 = hear.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(40, 13).addBox(-5.0F, 0.0F, -5.0F, 9.0F, 0.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.5F, -27.5F, 0.5F, 0.0F, 0.0F, 1.5708F));

        PartDefinition cube_r24 = hear.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(32, 32).addBox(-5.0F, 0.0F, -5.0F, 9.0F, 0.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.5F, -27.5F, 0.5F, 0.0F, 0.0F, 1.5708F));

        PartDefinition kazari = head.addOrReplaceChild("kazari", CubeListBuilder.create().texOffs(66, 8).addBox(-4.0F, -34.0F, -0.5F, 8.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(32, 50).addBox(-5.0F, -33.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(6, 75).addBox(4.0F, -33.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition cube_r25 = kazari.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(26, 77).addBox(0.0F, -2.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5F, -23.0F, -4.5F, 0.0F, 0.0F, 1.5708F));

        PartDefinition cube_r26 = kazari.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(24, 77).addBox(0.0F, -2.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.5F, -23.0F, -4.5F, 0.0F, 0.0F, 1.5708F));

        PartDefinition bb_main = partdefinition.addOrReplaceChild("bb_main", CubeListBuilder.create().texOffs(0, 75).addBox(-1.0F, -23.0F, -3.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition cube_r27 = bb_main.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(18, 77).addBox(-1.0F, -2.0F, 0.25F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.684F, -19.1206F, -3.0F, 0.0F, 0.0F, 0.3491F));

        PartDefinition cube_r28 = bb_main.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(68, 52).addBox(-1.0F, -2.0F, 0.25F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6237F, -19.4626F, -3.0F, 0.0F, 0.0F, -0.3491F));

        PartDefinition cube_r29 = bb_main.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(14, 77).addBox(0.0F, -3.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.134F, -22.5F, -3.0F, 0.0F, 0.0F, 0.5236F));

        PartDefinition cube_r30 = bb_main.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(10, 75).addBox(-0.5F, -3.866F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.134F, -21.5F, -3.0F, 0.0F, 0.0F, -0.5236F));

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
        left_leg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        right_leg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        left_arm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        right_arm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        bb_main.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}