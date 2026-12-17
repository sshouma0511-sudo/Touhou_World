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

public class RumiaModelSummer<T extends Entity> extends EntityModel<T> {
    // This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "rumia_summer"), "main");
    private final ModelPart rumia;
    private final ModelPart left_leg;
    private final ModelPart right_leg;
    private final ModelPart body;
    private final ModelPart bone4;
    private final ModelPart bone2;
    private final ModelPart bone;
    private final ModelPart left_arm;
    private final ModelPart right_arm;
    private final ModelPart head;
    private final ModelPart hear;
    private final ModelPart bone3;
    private final ModelPart bone5;

    public RumiaModelSummer(ModelPart root) {
        this.rumia = root.getChild("rumia");
        this.left_leg = this.rumia.getChild("left_leg");
        this.right_leg = this.rumia.getChild("right_leg");
        this.body = this.rumia.getChild("body");
        this.bone4 = this.body.getChild("bone4");
        this.bone2 = this.body.getChild("bone2");
        this.bone = this.body.getChild("bone");
        this.left_arm = this.rumia.getChild("left_arm");
        this.right_arm = this.rumia.getChild("right_arm");
        this.head = this.rumia.getChild("head");
        this.hear = this.head.getChild("hear");
        this.bone3 = this.head.getChild("bone3");
        this.bone5 = this.head.getChild("bone5");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition rumia = partdefinition.addOrReplaceChild("rumia", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition left_leg = rumia.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(42, 32).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, -12.0F, 0.0F));

        PartDefinition right_leg = rumia.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(18, 48).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, -12.0F, 0.0F));

        PartDefinition body = rumia.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 25).addBox(-4.0F, -12.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -12.0F, 0.0F));

        PartDefinition cube_r1 = body.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(36, 20).addBox(-1.0F, -2.0F, -1.0F, 8.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, -7.7786F, 1.7443F, 0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r2 = body.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(46, 57).addBox(5.0F, -2.0F, -3.0F, 2.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8938F, -5.7265F, 1.0F, 0.0F, 0.0F, -0.3491F));

        PartDefinition cube_r3 = body.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(46, 57).addBox(5.0F, -2.0F, -3.0F, 2.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.3825F, -9.8307F, 1.0F, 0.0F, 0.0F, 0.3491F));

        PartDefinition cube_r4 = body.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(36, 20).addBox(-1.0F, -2.0F, -1.0F, 8.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, -7.7786F, -1.7443F, -0.3491F, 0.0F, 0.0F));

        PartDefinition bone4 = body.addOrReplaceChild("bone4", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, -3.0F));

        PartDefinition bone2 = body.addOrReplaceChild("bone2", CubeListBuilder.create().texOffs(32, 7).addBox(-5.0F, 0.0F, -3.0F, 10.0F, 1.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(36, 14).addBox(-6.0F, 1.0F, -4.0F, 12.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(36, 17).addBox(-6.0F, 1.0F, 3.0F, 12.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(0, 56).addBox(5.0F, 1.0F, -3.0F, 1.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(56, 20).addBox(-6.0F, 1.0F, -3.0F, 1.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition bone = body.addOrReplaceChild("bone", CubeListBuilder.create().texOffs(58, 43).addBox(-1.0F, -11.0F, -3.5F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(18, 47).addBox(-1.0F, -9.0F, -3.5F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(14, 62).addBox(-0.6037F, -8.4163F, -3.5F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(64, 4).addBox(-1.3963F, -8.4163F, -3.5F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition cube_r5 = bone.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(14, 59).addBox(-1.0F, -2.0F, 0.25F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5195F, -6.8251F, -3.75F, 0.0F, 0.0F, -0.6981F));

        PartDefinition cube_r6 = bone.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(14, 56).addBox(-1.0F, -2.0F, 0.25F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5195F, -6.8251F, -3.75F, 0.0F, 0.0F, 0.6981F));

        PartDefinition left_arm = rumia.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(24, 25).addBox(-1.0F, -1.0F, -2.0F, 12.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(5.0F, -23.0F, 0.0F));

        PartDefinition right_arm = rumia.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(32, 0).addBox(-11.0F, -1.0F, -2.0F, 12.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-5.0F, -23.0F, 0.0F));

        PartDefinition head = rumia.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -24.0F, 0.0F));

        PartDefinition hear = head.addOrReplaceChild("hear", CubeListBuilder.create().texOffs(0, 16).addBox(-4.5F, -8.5F, -4.5F, 9.0F, 0.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(24, 32).addBox(4.5F, -8.5F, -4.5F, 0.0F, 7.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(0, 41).addBox(-4.5F, -8.5F, -4.5F, 0.0F, 6.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(52, 48).addBox(-4.5F, -2.5F, -3.5F, 0.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(34, 57).addBox(-4.5F, -1.5F, -1.5F, 0.0F, 1.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(58, 63).addBox(-4.5F, -0.5F, 1.5F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(64, 7).addBox(4.5F, -1.5F, -3.5F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(58, 32).addBox(4.5F, -1.5F, -0.5F, 0.0F, 1.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(58, 38).addBox(4.5F, -0.5F, 0.5F, 0.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(34, 48).addBox(-4.5F, -8.5F, 4.5F, 9.0F, 9.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(56, 31).addBox(-4.5F, 0.5F, 3.5F, 9.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(62, 19).addBox(-4.5F, 0.5F, 2.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(64, 0).addBox(3.5F, 0.5F, 1.5F, 1.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(56, 28).addBox(-4.5F, -8.5F, -4.5F, 9.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(32, 14).addBox(-0.5F, -5.5F, -4.5F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(64, 10).addBox(-4.5F, -5.5F, -4.5F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(62, 47).addBox(-2.5F, -5.5F, -4.5F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(18, 64).addBox(2.5F, -5.5F, -4.5F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(12, 64).addBox(3.5F, -5.5F, -4.5F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(22, 47).addBox(-4.5F, -3.5F, -4.5F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(58, 47).addBox(-1.0F, -3.5F, -4.5F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition bone3 = head.addOrReplaceChild("bone3", CubeListBuilder.create().texOffs(18, 41).addBox(4.2397F, -12.342F, 1.3084F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(64, 2).addBox(4.2395F, -12.344F, 1.2084F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(64, 2).addBox(4.2395F, -12.344F, 1.4084F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(62, 14).addBox(6.2397F, -9.342F, 1.3084F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(8, 64).addBox(8.2399F, -9.34F, 1.2084F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(8, 64).addBox(8.2399F, -9.34F, 1.4084F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(64, 12).addBox(6.2397F, -10.342F, 1.3084F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 0.0F, -1.0F, 0.0F, 0.2618F, 0.0F));

        PartDefinition cube_r7 = bone3.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(58, 60).addBox(-2.0F, -2.0F, 0.0F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.2397F, -9.5136F, 1.3084F, 0.0F, 0.0F, 0.7854F));

        PartDefinition cube_r8 = bone3.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(62, 17).addBox(-2.0F, -2.0F, 0.1F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.2395F, -9.5156F, 1.3084F, 0.0F, 0.0F, 0.7854F));

        PartDefinition cube_r9 = bone3.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(62, 17).addBox(-2.0F, -2.0F, -0.1F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.2395F, -9.5156F, 1.3084F, 0.0F, 0.0F, 0.7854F));

        PartDefinition cube_r10 = bone3.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(0, 64).addBox(-2.0F, -2.0F, 0.1F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(0, 64).addBox(-2.0F, -2.0F, -0.1F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.1186F, -8.6329F, 1.3084F, 0.0F, 0.0F, 0.7854F));

        PartDefinition cube_r11 = bone3.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(58, 57).addBox(-2.0F, -2.0F, 0.0F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.1184F, -8.6349F, 1.3084F, 0.0F, 0.0F, 0.7854F));

        PartDefinition bone5 = head.addOrReplaceChild("bone5", CubeListBuilder.create().texOffs(18, 41).addBox(4.0828F, -11.8392F, 0.2477F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(64, 2).addBox(4.0826F, -11.8394F, 0.1477F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(64, 2).addBox(4.083F, -11.8394F, 0.3477F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(62, 14).addBox(6.083F, -8.839F, 0.2477F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(8, 64).addBox(8.083F, -8.839F, 0.1477F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(8, 64).addBox(8.0828F, -8.8392F, 0.3477F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(64, 12).addBox(6.0828F, -9.8392F, 0.2477F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -1.0F, -5.0F, -0.3491F, -0.48F, 0.0F));

        PartDefinition cube_r12 = bone5.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(58, 60).addBox(-2.0F, -2.0F, 0.0F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.0828F, -9.0108F, 0.2477F, 0.0F, 0.0F, 0.7854F));

        PartDefinition cube_r13 = bone5.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(62, 17).addBox(-2.0F, -2.0F, 0.1F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.083F, -9.011F, 0.2477F, 0.0F, 0.0F, 0.7854F));

        PartDefinition cube_r14 = bone5.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(62, 17).addBox(-2.0F, -2.0F, -0.1F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.0826F, -9.011F, 0.2477F, 0.0F, 0.0F, 0.7854F));

        PartDefinition cube_r15 = bone5.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(0, 64).addBox(-2.0F, -2.0F, 0.1F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.9614F, -8.1321F, 0.2477F, 0.0F, 0.0F, 0.7854F));

        PartDefinition cube_r16 = bone5.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(0, 64).addBox(-2.0F, -2.0F, -0.1F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.9617F, -8.1319F, 0.2477F, 0.0F, 0.0F, 0.7854F));

        PartDefinition cube_r17 = bone5.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(58, 57).addBox(-2.0F, -2.0F, 0.0F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.9614F, -8.1321F, 0.2477F, 0.0F, 0.0F, 0.7854F));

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