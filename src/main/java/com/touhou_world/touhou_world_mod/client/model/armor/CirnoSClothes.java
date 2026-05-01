package com.touhou_world.touhou_world_mod.client.model.armor;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

public class CirnoSClothes extends HumanoidModel<LivingEntity> {
    // This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("touhou_world", "cirno_s_clothes"), "main");
    public final ModelPart head;
    public final ModelPart hat;
    public final ModelPart bone15;
    public final ModelPart body;
    public final ModelPart upper_part;
    public final ModelPart bone;
    public final ModelPart ice;
    public final ModelPart bone3;
    public final ModelPart bone4;
    public final ModelPart bone5;
    public final ModelPart bone6;
    public final ModelPart bone7;
    public final ModelPart bone8;
    public final ModelPart bone9;
    public final ModelPart bone10;
    public final ModelPart bone11;
    public final ModelPart bone12;
    public final ModelPart bone13;
    public final ModelPart bone14;
    public final ModelPart bone16;
    public final ModelPart bottom;
    public final ModelPart bone2;
    public final ModelPart right_arm;
    public final ModelPart left_arm;
    public final ModelPart right_leg;
    public final ModelPart right_shooe;
    public final ModelPart left_leg;
    public final ModelPart left_shooe;

    public CirnoSClothes(ModelPart root) {
        super(root);
        this.head = root.getChild("head");
        this.hat = root.getChild("hat");
        this.bone15 = this.hat.getChild("bone15");
        this.body = root.getChild("body");
        this.upper_part = this.body.getChild("upper_part");
        this.bone = this.upper_part.getChild("bone");
        this.ice = this.upper_part.getChild("ice");
        this.bone3 = this.ice.getChild("bone3");
        this.bone4 = this.bone3.getChild("bone4");
        this.bone5 = this.ice.getChild("bone5");
        this.bone6 = this.bone5.getChild("bone6");
        this.bone7 = this.ice.getChild("bone7");
        this.bone8 = this.bone7.getChild("bone8");
        this.bone9 = this.ice.getChild("bone9");
        this.bone10 = this.bone9.getChild("bone10");
        this.bone11 = this.ice.getChild("bone11");
        this.bone12 = this.bone11.getChild("bone12");
        this.bone13 = this.ice.getChild("bone13");
        this.bone14 = this.bone13.getChild("bone14");
        this.bone16 = this.upper_part.getChild("bone16");
        this.bottom = this.body.getChild("bottom");
        this.bone2 = this.bottom.getChild("bone2");
        this.right_arm = root.getChild("right_arm");
        this.left_arm = root.getChild("left_arm");
        this.right_leg = root.getChild("right_leg");
        this.right_shooe = this.right_leg.getChild("right_shooe");
        this.left_leg = root.getChild("left_leg");
        this.left_shooe = this.left_leg.getChild("left_shooe");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition hat = partdefinition.addOrReplaceChild("hat", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition bone15 = hat.addOrReplaceChild("bone15", CubeListBuilder.create().texOffs(68, 39).addBox(-2.0F, -34.0F, 2.0F, 4.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition cube_r1 = bone15.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(76, 6).addBox(-1.0F, -6.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.3037F, -37.0264F, 3.0F, 0.0F, 0.0F, -1.3963F));

        PartDefinition cube_r2 = bone15.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(64, 75).addBox(-1.0F, -7.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.3037F, -36.0264F, 3.0F, 0.0F, 0.0F, -1.3963F));

        PartDefinition cube_r3 = bone15.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(18, 75).addBox(-1.0F, -8.0F, -1.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.3037F, -35.0264F, 3.0F, 0.0F, 0.0F, -1.3963F));

        PartDefinition cube_r4 = bone15.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(72, 74).addBox(-1.0F, -9.0F, -1.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.3037F, -34.0264F, 3.0F, 0.0F, 0.0F, -1.3963F));

        PartDefinition cube_r5 = bone15.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(74, 31).addBox(-1.0F, -9.0F, -1.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.1301F, -33.0416F, 3.0F, 0.0F, 0.0F, -1.3963F));

        PartDefinition cube_r6 = bone15.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(60, 75).addBox(-1.0F, -7.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.7828F, -35.0719F, 3.0F, 0.0F, 0.0F, 1.3963F));

        PartDefinition cube_r7 = bone15.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(14, 75).addBox(-1.0F, -8.0F, -1.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.3037F, -34.0264F, 3.0F, 0.0F, 0.0F, 1.3963F));

        PartDefinition cube_r8 = bone15.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(74, 26).addBox(-1.0F, -9.0F, -1.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.1301F, -33.0416F, 3.0F, 0.0F, 0.0F, 1.3963F));

        PartDefinition cube_r9 = bone15.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(68, 73).addBox(-1.0F, -9.0F, -1.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.9564F, -32.0568F, 3.0F, 0.0F, 0.0F, 1.3963F));

        PartDefinition cube_r10 = bone15.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(32, 73).addBox(-1.0F, -10.0F, -1.0F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.7828F, -31.0719F, 3.0F, 0.0F, 0.0F, 1.3963F));

        PartDefinition cube_r11 = bone15.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(30, 48).addBox(-1.0F, -10.0F, -1.0F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.9564F, -32.0568F, 3.0F, 0.0F, 0.0F, -1.3963F));

        PartDefinition cube_r12 = bone15.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(68, 16).addBox(-3.0F, -10.0F, -1.0F, 3.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.1602F, -26.4019F, 3.0F, 0.0F, 0.0F, 1.0472F));

        PartDefinition cube_r13 = bone15.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(18, 30).addBox(-3.0F, -10.0F, -1.0F, 3.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.6602F, -29.0F, 3.0F, 0.0F, 0.0F, -1.0472F));

        PartDefinition cube_r14 = bone15.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(56, 75).addBox(-1.0F, -7.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.2945F, -26.9592F, 3.0F, 0.0F, 0.0F, 0.0873F));

        PartDefinition cube_r15 = bone15.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(52, 75).addBox(-1.0F, -7.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.2907F, -27.0464F, 3.0F, 0.0F, 0.0F, -0.0873F));

        PartDefinition cube_r16 = bone15.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(48, 75).addBox(-1.0F, -7.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.8162F, -29.0085F, 3.0F, 0.0F, 0.0F, -0.1745F));

        PartDefinition cube_r17 = bone15.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(44, 75).addBox(-1.0F, -7.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.801F, -28.8349F, 3.0F, 0.0F, 0.0F, 0.1745F));

        PartDefinition cube_r18 = bone15.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(30, 54).addBox(-1.0F, -7.0F, -1.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.9F, -30.6308F, 3.0F, 0.0F, 0.0F, 0.1745F));

        PartDefinition cube_r19 = bone15.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(40, 75).addBox(-1.0F, -7.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.8848F, -30.8045F, 3.0F, 0.0F, 0.0F, -0.1745F));

        PartDefinition cube_r20 = bone15.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(24, 73).addBox(-1.0F, -5.0F, -1.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.8032F, -33.7341F, 3.0F, 0.0F, 0.0F, 0.5236F));

        PartDefinition cube_r21 = bone15.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(16, 73).addBox(-1.0F, -5.0F, -1.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.9372F, -33.2341F, 3.0F, 0.0F, 0.0F, -0.5236F));

        PartDefinition cube_r22 = bone15.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(68, 36).addBox(-1.0F, -5.0F, -1.0F, 4.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.7586F, -33.0842F, 3.0F, 0.0F, 0.0F, 0.8727F));

        PartDefinition cube_r23 = bone15.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(68, 23).addBox(-1.0F, -5.0F, -1.0F, 4.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.473F, -31.5521F, 3.0F, 0.0F, 0.0F, -0.8727F));

        PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition upper_part = body.addOrReplaceChild("upper_part", CubeListBuilder.create().texOffs(0, 9).addBox(-4.0F, -24.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition bone = upper_part.addOrReplaceChild("bone", CubeListBuilder.create().texOffs(36, 38).addBox(-4.5F, -8.5F, -3.5F, 9.0F, 9.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(36, 47).addBox(4.5F, -8.5F, -3.5F, 0.0F, 9.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(46, 47).addBox(-4.5F, -8.5F, -3.5F, 0.0F, 9.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(18, 38).addBox(-4.5F, -9.5F, 1.5F, 9.0F, 10.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(6, 75).addBox(2.5F, -12.5F, -3.5F, 2.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(50, 24).addBox(2.5F, -12.5F, 1.5F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(36, 75).addBox(-4.5F, -12.5F, 1.5F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(54, 16).addBox(-4.5F, -12.5F, -3.5F, 2.0F, 0.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(54, 21).addBox(2.5F, -12.5F, -3.5F, 2.0F, 0.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(10, 75).addBox(-4.5F, -12.5F, -3.5F, 2.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -12.0F, 1.0F));

        PartDefinition ice = upper_part.addOrReplaceChild("ice", CubeListBuilder.create(), PartPose.offset(0.0F, -12.0F, 1.0F));

        PartDefinition bone3 = ice.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offsetAndRotation(-5.0F, -10.5F, 4.5F, 0.0F, 0.5236F, 0.7854F));

        PartDefinition cube_r24 = bone3.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(28, 65).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.629F, 1.5F, -0.0436F, 0.0F, -0.2618F, 0.0F));

        PartDefinition cube_r25 = bone3.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(14, 65).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8879F, 1.5F, -2.9223F, 0.0F, 0.2618F, 0.0F));

        PartDefinition cube_r26 = bone3.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(54, 37).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3702F, 0.0095F, -1.5F, 0.0F, 0.0F, -0.2618F));

        PartDefinition cube_r27 = bone3.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(8, 69).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.5F, -1.366F, 0.0F, 0.5236F, 0.0F));

        PartDefinition cube_r28 = bone3.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(0, 69).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, -1.5F, 0.0F, -0.5236F, 0.0F));

        PartDefinition cube_r29 = bone3.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(68, 44).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.366F, -1.5F, 0.0F, 0.0F, -0.5236F));

        PartDefinition cube_r30 = bone3.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(68, 42).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.2321F, -1.5F, 0.0F, 0.0F, 0.5236F));

        PartDefinition cube_r31 = bone3.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(0, 25).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1467F, 2.8883F, -1.5F, 0.0F, 0.0F, 0.2618F));

        PartDefinition bone4 = bone3.addOrReplaceChild("bone4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.7854F, 0.0F, 0.0F));

        PartDefinition cube_r32 = bone4.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(56, 65).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.629F, 1.5F, -0.0436F, 0.0F, -0.2618F, 0.0F));

        PartDefinition cube_r33 = bone4.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(42, 65).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8879F, 1.5F, -2.9223F, 0.0F, 0.2618F, 0.0F));

        PartDefinition cube_r34 = bone4.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(54, 41).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3702F, 0.0095F, -1.5F, 0.0F, 0.0F, -0.2618F));

        PartDefinition cube_r35 = bone4.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(40, 69).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.5F, -1.366F, 0.0F, 0.5236F, 0.0F));

        PartDefinition cube_r36 = bone4.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(32, 69).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, -1.5F, 0.0F, -0.5236F, 0.0F));

        PartDefinition cube_r37 = bone4.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(24, 69).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.366F, -1.5F, 0.0F, 0.0F, -0.5236F));

        PartDefinition cube_r38 = bone4.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(16, 69).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.2321F, -1.5F, 0.0F, 0.0F, 0.5236F));

        PartDefinition cube_r39 = bone4.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(54, 39).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1467F, 2.8883F, -1.5F, 0.0F, 0.0F, 0.2618F));

        PartDefinition bone5 = ice.addOrReplaceChild("bone5", CubeListBuilder.create(), PartPose.offsetAndRotation(5.0F, -10.5F, 4.5F, 0.0F, 2.618F, -0.7854F));

        PartDefinition cube_r40 = bone5.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(56, 10).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.629F, 1.5F, -0.0436F, 0.0F, -0.2618F, 0.0F));

        PartDefinition cube_r41 = bone5.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(56, 8).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8878F, 1.5F, -2.9223F, 0.0F, 0.2618F, 0.0F));

        PartDefinition cube_r42 = bone5.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(54, 45).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3702F, 0.0095F, -1.5F, 0.0F, 0.0F, -0.2618F));

        PartDefinition cube_r43 = bone5.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(70, 8).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.5F, -1.366F, 0.0F, 0.5236F, 0.0F));

        PartDefinition cube_r44 = bone5.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(64, 69).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, -1.5F, 0.0F, -0.5236F, 0.0F));

        PartDefinition cube_r45 = bone5.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(56, 69).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.366F, -1.5F, 0.0F, 0.0F, -0.5236F));

        PartDefinition cube_r46 = bone5.addOrReplaceChild("cube_r46", CubeListBuilder.create().texOffs(48, 69).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.2321F, -1.5F, 0.0F, 0.0F, 0.5236F));

        PartDefinition cube_r47 = bone5.addOrReplaceChild("cube_r47", CubeListBuilder.create().texOffs(54, 43).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1467F, 2.8883F, -1.5F, 0.0F, 0.0F, 0.2618F));

        PartDefinition bone6 = bone5.addOrReplaceChild("bone6", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.7854F, 0.0F, 0.0F));

        PartDefinition cube_r48 = bone6.addOrReplaceChild("cube_r48", CubeListBuilder.create().texOffs(56, 49).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.629F, 1.5F, -0.0436F, 0.0F, -0.2618F, 0.0F));

        PartDefinition cube_r49 = bone6.addOrReplaceChild("cube_r49", CubeListBuilder.create().texOffs(56, 47).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8878F, 1.5F, -2.9223F, 0.0F, 0.2618F, 0.0F));

        PartDefinition cube_r50 = bone6.addOrReplaceChild("cube_r50", CubeListBuilder.create().texOffs(56, 14).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3702F, 0.0095F, -1.5F, 0.0F, 0.0F, -0.2618F));

        PartDefinition cube_r51 = bone6.addOrReplaceChild("cube_r51", CubeListBuilder.create().texOffs(70, 46).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.5F, -1.366F, 0.0F, 0.5236F, 0.0F));

        PartDefinition cube_r52 = bone6.addOrReplaceChild("cube_r52", CubeListBuilder.create().texOffs(70, 14).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, -1.5F, 0.0F, -0.5236F, 0.0F));

        PartDefinition cube_r53 = bone6.addOrReplaceChild("cube_r53", CubeListBuilder.create().texOffs(70, 12).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.366F, -1.5F, 0.0F, 0.0F, -0.5236F));

        PartDefinition cube_r54 = bone6.addOrReplaceChild("cube_r54", CubeListBuilder.create().texOffs(70, 10).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.2321F, -1.5F, 0.0F, 0.0F, 0.5236F));

        PartDefinition cube_r55 = bone6.addOrReplaceChild("cube_r55", CubeListBuilder.create().texOffs(56, 12).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1467F, 2.8883F, -1.5F, 0.0F, 0.0F, 0.2618F));

        PartDefinition bone7 = ice.addOrReplaceChild("bone7", CubeListBuilder.create(), PartPose.offsetAndRotation(4.0F, -7.5F, 4.5F, 0.0F, 2.7925F, 0.0F));

        PartDefinition cube_r56 = bone7.addOrReplaceChild("cube_r56", CubeListBuilder.create().texOffs(14, 57).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.629F, 1.5F, -0.0436F, 0.0F, -0.2618F, 0.0F));

        PartDefinition cube_r57 = bone7.addOrReplaceChild("cube_r57", CubeListBuilder.create().texOffs(56, 55).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8879F, 1.5F, -2.9223F, 0.0F, 0.2618F, 0.0F));

        PartDefinition cube_r58 = bone7.addOrReplaceChild("cube_r58", CubeListBuilder.create().texOffs(56, 53).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3702F, 0.0095F, -1.5F, 0.0F, 0.0F, -0.2618F));

        PartDefinition cube_r59 = bone7.addOrReplaceChild("cube_r59", CubeListBuilder.create().texOffs(70, 54).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.5F, -1.366F, 0.0F, 0.5236F, 0.0F));

        PartDefinition cube_r60 = bone7.addOrReplaceChild("cube_r60", CubeListBuilder.create().texOffs(70, 52).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, -1.5F, 0.0F, -0.5236F, 0.0F));

        PartDefinition cube_r61 = bone7.addOrReplaceChild("cube_r61", CubeListBuilder.create().texOffs(70, 50).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.366F, -1.5F, 0.0F, 0.0F, -0.5236F));

        PartDefinition cube_r62 = bone7.addOrReplaceChild("cube_r62", CubeListBuilder.create().texOffs(70, 48).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.2321F, -1.5F, 0.0F, 0.0F, 0.5236F));

        PartDefinition cube_r63 = bone7.addOrReplaceChild("cube_r63", CubeListBuilder.create().texOffs(56, 51).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1467F, 2.8883F, -1.5F, 0.0F, 0.0F, 0.2618F));

        PartDefinition bone8 = bone7.addOrReplaceChild("bone8", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.7854F, 0.0F, 0.0F));

        PartDefinition cube_r64 = bone8.addOrReplaceChild("cube_r64", CubeListBuilder.create().texOffs(56, 59).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.629F, 1.5F, -0.0436F, 0.0F, -0.2618F, 0.0F));

        PartDefinition cube_r65 = bone8.addOrReplaceChild("cube_r65", CubeListBuilder.create().texOffs(14, 59).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8879F, 1.5F, -2.9223F, 0.0F, 0.2618F, 0.0F));

        PartDefinition cube_r66 = bone8.addOrReplaceChild("cube_r66", CubeListBuilder.create().texOffs(0, 59).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3702F, 0.0095F, -1.5F, 0.0F, 0.0F, -0.2618F));

        PartDefinition cube_r67 = bone8.addOrReplaceChild("cube_r67", CubeListBuilder.create().texOffs(70, 62).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.5F, -1.366F, 0.0F, 0.5236F, 0.0F));

        PartDefinition cube_r68 = bone8.addOrReplaceChild("cube_r68", CubeListBuilder.create().texOffs(70, 60).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, -1.5F, 0.0F, -0.5236F, 0.0F));

        PartDefinition cube_r69 = bone8.addOrReplaceChild("cube_r69", CubeListBuilder.create().texOffs(70, 58).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.366F, -1.5F, 0.0F, 0.0F, -0.5236F));

        PartDefinition cube_r70 = bone8.addOrReplaceChild("cube_r70", CubeListBuilder.create().texOffs(70, 56).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.2321F, -1.5F, 0.0F, 0.0F, 0.5236F));

        PartDefinition cube_r71 = bone8.addOrReplaceChild("cube_r71", CubeListBuilder.create().texOffs(56, 57).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1467F, 2.8883F, -1.5F, 0.0F, 0.0F, 0.2618F));

        PartDefinition bone9 = ice.addOrReplaceChild("bone9", CubeListBuilder.create(), PartPose.offsetAndRotation(-4.0F, -7.5F, 4.5F, 0.0F, 0.3491F, 0.0F));

        PartDefinition cube_r72 = bone9.addOrReplaceChild("cube_r72", CubeListBuilder.create().texOffs(14, 67).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.629F, 1.5F, -0.0436F, 0.0F, -0.2618F, 0.0F));

        PartDefinition cube_r73 = bone9.addOrReplaceChild("cube_r73", CubeListBuilder.create().texOffs(0, 67).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8879F, 1.5F, -2.9223F, 0.0F, 0.2618F, 0.0F));

        PartDefinition cube_r74 = bone9.addOrReplaceChild("cube_r74", CubeListBuilder.create().texOffs(60, 28).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3702F, 0.0095F, -1.5F, 0.0F, 0.0F, -0.2618F));

        PartDefinition cube_r75 = bone9.addOrReplaceChild("cube_r75", CubeListBuilder.create().texOffs(8, 71).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.5F, -1.366F, 0.0F, 0.5236F, 0.0F));

        PartDefinition cube_r76 = bone9.addOrReplaceChild("cube_r76", CubeListBuilder.create().texOffs(0, 71).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, -1.5F, 0.0F, -0.5236F, 0.0F));

        PartDefinition cube_r77 = bone9.addOrReplaceChild("cube_r77", CubeListBuilder.create().texOffs(70, 66).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.366F, -1.5F, 0.0F, 0.0F, -0.5236F));

        PartDefinition cube_r78 = bone9.addOrReplaceChild("cube_r78", CubeListBuilder.create().texOffs(70, 64).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.2321F, -1.5F, 0.0F, 0.0F, 0.5236F));

        PartDefinition cube_r79 = bone9.addOrReplaceChild("cube_r79", CubeListBuilder.create().texOffs(60, 26).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1467F, 2.8883F, -1.5F, 0.0F, 0.0F, 0.2618F));

        PartDefinition bone10 = bone9.addOrReplaceChild("bone10", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.7854F, 0.0F, 0.0F));

        PartDefinition cube_r80 = bone10.addOrReplaceChild("cube_r80", CubeListBuilder.create().texOffs(42, 67).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.629F, 1.5F, -0.0436F, 0.0F, -0.2618F, 0.0F));

        PartDefinition cube_r81 = bone10.addOrReplaceChild("cube_r81", CubeListBuilder.create().texOffs(28, 67).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8879F, 1.5F, -2.9223F, 0.0F, 0.2618F, 0.0F));

        PartDefinition cube_r82 = bone10.addOrReplaceChild("cube_r82", CubeListBuilder.create().texOffs(60, 32).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3702F, 0.0095F, -1.5F, 0.0F, 0.0F, -0.2618F));

        PartDefinition cube_r83 = bone10.addOrReplaceChild("cube_r83", CubeListBuilder.create().texOffs(40, 71).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.5F, -1.366F, 0.0F, 0.5236F, 0.0F));

        PartDefinition cube_r84 = bone10.addOrReplaceChild("cube_r84", CubeListBuilder.create().texOffs(32, 71).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, -1.5F, 0.0F, -0.5236F, 0.0F));

        PartDefinition cube_r85 = bone10.addOrReplaceChild("cube_r85", CubeListBuilder.create().texOffs(24, 71).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.366F, -1.5F, 0.0F, 0.0F, -0.5236F));

        PartDefinition cube_r86 = bone10.addOrReplaceChild("cube_r86", CubeListBuilder.create().texOffs(16, 71).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.2321F, -1.5F, 0.0F, 0.0F, 0.5236F));

        PartDefinition cube_r87 = bone10.addOrReplaceChild("cube_r87", CubeListBuilder.create().texOffs(60, 30).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1467F, 2.8883F, -1.5F, 0.0F, 0.0F, 0.2618F));

        PartDefinition bone11 = ice.addOrReplaceChild("bone11", CubeListBuilder.create(), PartPose.offsetAndRotation(-4.0F, -3.5F, 4.5F, 0.0F, 0.1745F, -0.3491F));

        PartDefinition cube_r88 = bone11.addOrReplaceChild("cube_r88", CubeListBuilder.create().texOffs(68, 0).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.629F, 1.5F, -0.0436F, 0.0F, -0.2618F, 0.0F));

        PartDefinition cube_r89 = bone11.addOrReplaceChild("cube_r89", CubeListBuilder.create().texOffs(56, 67).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8879F, 1.5F, -2.9223F, 0.0F, 0.2618F, 0.0F));

        PartDefinition cube_r90 = bone11.addOrReplaceChild("cube_r90", CubeListBuilder.create().texOffs(0, 61).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3702F, 0.0095F, -1.5F, 0.0F, 0.0F, -0.2618F));

        PartDefinition cube_r91 = bone11.addOrReplaceChild("cube_r91", CubeListBuilder.create().texOffs(56, 71).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.5F, -1.366F, 0.0F, 0.5236F, 0.0F));

        PartDefinition cube_r92 = bone11.addOrReplaceChild("cube_r92", CubeListBuilder.create().texOffs(48, 71).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, -1.5F, 0.0F, -0.5236F, 0.0F));

        PartDefinition cube_r93 = bone11.addOrReplaceChild("cube_r93", CubeListBuilder.create().texOffs(14, 25).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.366F, -1.5F, 0.0F, 0.0F, -0.5236F));

        PartDefinition cube_r94 = bone11.addOrReplaceChild("cube_r94", CubeListBuilder.create().texOffs(36, 73).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.232F, -1.5F, 0.0F, 0.0F, 0.5236F));

        PartDefinition cube_r95 = bone11.addOrReplaceChild("cube_r95", CubeListBuilder.create().texOffs(60, 34).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1467F, 2.8883F, -1.5F, 0.0F, 0.0F, 0.2618F));

        PartDefinition bone12 = bone11.addOrReplaceChild("bone12", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.7854F, 0.0F, 0.0F));

        PartDefinition cube_r96 = bone12.addOrReplaceChild("cube_r96", CubeListBuilder.create().texOffs(68, 4).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.629F, 1.5F, -0.0436F, 0.0F, -0.2618F, 0.0F));

        PartDefinition cube_r97 = bone12.addOrReplaceChild("cube_r97", CubeListBuilder.create().texOffs(68, 2).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8879F, 1.5F, -2.9223F, 0.0F, 0.2618F, 0.0F));

        PartDefinition cube_r98 = bone12.addOrReplaceChild("cube_r98", CubeListBuilder.create().texOffs(28, 61).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3702F, 0.0095F, -1.5F, 0.0F, 0.0F, -0.2618F));

        PartDefinition cube_r99 = bone12.addOrReplaceChild("cube_r99", CubeListBuilder.create().texOffs(72, 68).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.5F, -1.366F, 0.0F, 0.5236F, 0.0F));

        PartDefinition cube_r100 = bone12.addOrReplaceChild("cube_r100", CubeListBuilder.create().texOffs(64, 71).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, -1.5F, 0.0F, -0.5236F, 0.0F));

        PartDefinition cube_r101 = bone12.addOrReplaceChild("cube_r101", CubeListBuilder.create().texOffs(28, 57).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.366F, -1.5F, 0.0F, 0.0F, -0.5236F));

        PartDefinition cube_r102 = bone12.addOrReplaceChild("cube_r102", CubeListBuilder.create().texOffs(44, 73).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.232F, -1.5F, 0.0F, 0.0F, 0.5236F));

        PartDefinition cube_r103 = bone12.addOrReplaceChild("cube_r103", CubeListBuilder.create().texOffs(14, 61).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1467F, 2.8883F, -1.5F, 0.0F, 0.0F, 0.2618F));

        PartDefinition bone13 = ice.addOrReplaceChild("bone13", CubeListBuilder.create(), PartPose.offsetAndRotation(4.0F, -3.5F, 4.5F, 0.0F, 2.9671F, 0.3491F));

        PartDefinition cube_r104 = bone13.addOrReplaceChild("cube_r104", CubeListBuilder.create().texOffs(14, 63).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.629F, 1.5F, -0.0436F, 0.0F, -0.2618F, 0.0F));

        PartDefinition cube_r105 = bone13.addOrReplaceChild("cube_r105", CubeListBuilder.create().texOffs(0, 63).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8879F, 1.5F, -2.9223F, 0.0F, 0.2618F, 0.0F));

        PartDefinition cube_r106 = bone13.addOrReplaceChild("cube_r106", CubeListBuilder.create().texOffs(56, 61).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3702F, 0.0095F, -1.5F, 0.0F, 0.0F, -0.2618F));

        PartDefinition cube_r107 = bone13.addOrReplaceChild("cube_r107", CubeListBuilder.create().texOffs(72, 72).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.5F, -1.366F, 0.0F, 0.5236F, 0.0F));

        PartDefinition cube_r108 = bone13.addOrReplaceChild("cube_r108", CubeListBuilder.create().texOffs(72, 70).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, -1.5F, 0.0F, -0.5236F, 0.0F));

        PartDefinition cube_r109 = bone13.addOrReplaceChild("cube_r109", CubeListBuilder.create().texOffs(28, 59).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.366F, -1.5F, 0.0F, 0.0F, -0.5236F));

        PartDefinition cube_r110 = bone13.addOrReplaceChild("cube_r110", CubeListBuilder.create().texOffs(52, 73).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.232F, -1.5F, 0.0F, 0.0F, 0.5236F));

        PartDefinition cube_r111 = bone13.addOrReplaceChild("cube_r111", CubeListBuilder.create().texOffs(42, 61).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1467F, 2.8883F, -1.5F, 0.0F, 0.0F, 0.2618F));

        PartDefinition bone14 = bone13.addOrReplaceChild("bone14", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.7854F, 0.0F, 0.0F));

        PartDefinition cube_r112 = bone14.addOrReplaceChild("cube_r112", CubeListBuilder.create().texOffs(0, 65).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.629F, 1.5F, -0.0436F, 0.0F, -0.2618F, 0.0F));

        PartDefinition cube_r113 = bone14.addOrReplaceChild("cube_r113", CubeListBuilder.create().texOffs(56, 63).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8879F, 1.5F, -2.9223F, 0.0F, 0.2618F, 0.0F));

        PartDefinition cube_r114 = bone14.addOrReplaceChild("cube_r114", CubeListBuilder.create().texOffs(42, 63).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3702F, 0.0095F, -1.5F, 0.0F, 0.0F, -0.2618F));

        PartDefinition cube_r115 = bone14.addOrReplaceChild("cube_r115", CubeListBuilder.create().texOffs(8, 73).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.5F, -1.366F, 0.0F, 0.5236F, 0.0F));

        PartDefinition cube_r116 = bone14.addOrReplaceChild("cube_r116", CubeListBuilder.create().texOffs(0, 73).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, -1.5F, 0.0F, -0.5236F, 0.0F));

        PartDefinition cube_r117 = bone14.addOrReplaceChild("cube_r117", CubeListBuilder.create().texOffs(68, 6).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.366F, -1.5F, 0.0F, 0.0F, -0.5236F));

        PartDefinition cube_r118 = bone14.addOrReplaceChild("cube_r118", CubeListBuilder.create().texOffs(60, 73).addBox(-3.0F, -2.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.232F, -1.5F, 0.0F, 0.0F, 0.5236F));

        PartDefinition cube_r119 = bone14.addOrReplaceChild("cube_r119", CubeListBuilder.create().texOffs(28, 63).addBox(-5.7F, -2.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1467F, 2.8883F, -1.5F, 0.0F, 0.0F, 0.2618F));

        PartDefinition bone16 = upper_part.addOrReplaceChild("bone16", CubeListBuilder.create().texOffs(0, 75).addBox(-1.0F, -11.0F, -3.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -12.0F, 0.0F));

        PartDefinition cube_r120 = bone16.addOrReplaceChild("cube_r120", CubeListBuilder.create().texOffs(26, 75).addBox(-0.5F, -3.866F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.134F, -9.5F, -3.0F, 0.0F, 0.0F, -0.5236F));

        PartDefinition cube_r121 = bone16.addOrReplaceChild("cube_r121", CubeListBuilder.create().texOffs(22, 75).addBox(0.0F, -3.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.134F, -10.5F, -3.0F, 0.0F, 0.0F, 0.5236F));

        PartDefinition cube_r122 = bone16.addOrReplaceChild("cube_r122", CubeListBuilder.create().texOffs(34, 48).addBox(-1.0F, -2.0F, 0.25F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6237F, -7.4626F, -3.0F, 0.0F, 0.0F, -0.3491F));

        PartDefinition cube_r123 = bone16.addOrReplaceChild("cube_r123", CubeListBuilder.create().texOffs(16, 41).addBox(-1.0F, -2.0F, 0.25F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.684F, -7.1206F, -3.0F, 0.0F, 0.0F, 0.3491F));

        PartDefinition bottom = body.addOrReplaceChild("bottom", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition bone2 = bottom.addOrReplaceChild("bone2", CubeListBuilder.create().texOffs(24, 9).addBox(-5.0F, 0.0F, -3.0F, 10.0F, 1.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-6.0F, 4.5F, -4.0F, 12.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(24, 24).addBox(-6.0F, 1.0F, -4.0F, 12.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(0, 51).addBox(5.0F, 1.0F, -3.0F, 1.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(54, 0).addBox(-6.0F, 1.0F, -3.0F, 1.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(0, 27).addBox(-6.0F, 1.0F, 3.0F, 12.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(24, 16).addBox(-7.0F, 3.0F, -5.0F, 14.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(26, 27).addBox(-7.0F, 3.0F, -4.0F, 1.0F, 3.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(0, 30).addBox(6.0F, 3.0F, -4.0F, 1.0F, 3.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(24, 20).addBox(-7.0F, 3.0F, 4.0F, 14.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -12.0F, 0.0F));

        PartDefinition right_arm = partdefinition.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(40, 0).addBox(-2.0F, -1.0F, -2.0F, 3.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-5.0F, 1.0F, 0.0F));

        PartDefinition left_arm = partdefinition.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(16, 48).addBox(-1.0F, -1.0F, -2.0F, 3.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(5.0F, 1.0F, 0.0F));

        PartDefinition right_leg = partdefinition.addOrReplaceChild("right_leg", CubeListBuilder.create(), PartPose.offset(-2.0F, 12.0F, 0.0F));

        PartDefinition right_shooe = right_leg.addOrReplaceChild("right_shooe", CubeListBuilder.create().texOffs(44, 27).addBox(-4.0F, -6.0F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, 12.0F, 0.0F));

        PartDefinition left_leg = partdefinition.addOrReplaceChild("left_leg", CubeListBuilder.create(), PartPose.offset(2.0F, 12.0F, 0.0F));

        PartDefinition left_shooe = left_leg.addOrReplaceChild("left_shooe", CubeListBuilder.create().texOffs(0, 41).addBox(0.0F, -6.0F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, 12.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 128, 128);
    }
    
    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        hat.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        right_arm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        left_arm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        right_leg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        left_leg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}