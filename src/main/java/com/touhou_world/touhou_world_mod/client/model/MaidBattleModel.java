// Made with Blockbench 5.1.6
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

public class MaidBattleModel<T extends Entity> extends EntityModel<T> {
    // This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "maidbattlemodel"), "main");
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

    public MaidBattleModel(ModelPart root) {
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

        PartDefinition left_leg = Fairy.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(54, 24).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, -12.0F, 0.0F));

        PartDefinition right_leg = Fairy.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(0, 50).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, -12.0F, 0.0F));

        PartDefinition left_arm = Fairy.addOrReplaceChild("left_arm", CubeListBuilder.create(), PartPose.offset(5.5F, -23.0F, 0.0F));

        PartDefinition cube_r1 = left_arm.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(52, 56).addBox(-1.0F, -1.0F, -2.0F, 3.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 0.0F, 0.0F, 0.0F, 0.0F, -0.4363F));

        PartDefinition right_arm = Fairy.addOrReplaceChild("right_arm", CubeListBuilder.create(), PartPose.offset(-10.5F, -23.0F, 0.0F));

        PartDefinition cube_r2 = right_arm.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(60, 40).addBox(-2.0F, -1.0F, -2.0F, 3.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.5F, 0.0F, 0.0F, 0.0F, 0.0F, 0.4363F));

        PartDefinition body = Fairy.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 34).addBox(-4.0F, -24.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition bone = body.addOrReplaceChild("bone", CubeListBuilder.create().texOffs(64, 8).addBox(-4.5F, -21.5F, -2.5F, 9.0F, 7.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(26, 71).addBox(2.5F, -24.5F, -2.5F, 3.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(32, 71).addBox(-5.5F, -24.5F, -2.5F, 3.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition cube_r3 = bone.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(70, 31).addBox(-2.0F, -3.5F, 0.0F, 3.0F, 5.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(70, 26).addBox(6.0F, -3.5F, 0.0F, 3.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5F, -24.5F, -1.0F, -1.5708F, 0.0F, 0.0F));

        PartDefinition cube_r4 = bone.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(70, 24).addBox(-3.5F, -0.5F, -0.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -15.0F, 3.0F, 3.0641F, -0.0403F, -0.4784F));

        PartDefinition cube_r5 = bone.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(66, 62).addBox(-5.5F, -0.5F, -0.5F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -15.0F, 3.0F, 3.1416F, 0.2618F, -1.309F));

        PartDefinition cube_r6 = bone.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(66, 62).addBox(-5.5F, -0.5F, -0.5F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -15.0F, 3.0F, 3.1416F, 0.2618F, -1.8326F));

        PartDefinition cube_r7 = bone.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(34, 69).addBox(-0.5F, -0.5F, -0.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -15.0F, 3.0F, 3.1416F, 0.0F, 0.5236F));

        PartDefinition cube_r8 = bone.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(66, 60).addBox(-3.5F, -0.5F, -0.5F, 7.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -15.0F, 3.0F, 3.0573F, 0.0226F, 0.2608F));

        PartDefinition cube_r9 = bone.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(66, 60).addBox(-3.5F, -0.5F, -0.5F, 7.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -15.0F, 3.0F, 3.0564F, -0.0189F, -0.2174F));

        PartDefinition cube_r10 = bone.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(66, 60).addBox(-3.5F, -0.5F, -0.5F, 7.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -15.0F, 3.0F, 3.0543F, 0.0F, 0.0F));

        PartDefinition cube_r11 = bone.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(24, 69).addBox(-2.5F, -1.0F, 0.0F, 5.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -15.5F, 2.5F, 3.1416F, 0.0F, 0.0F));

        PartDefinition cube_r12 = bone.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(66, 70).addBox(-5.0F, -8.5F, 0.0F, 2.0F, 7.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(66, 70).addBox(-12.0F, -8.5F, 0.0F, 2.0F, 7.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(26, 71).addBox(-13.0F, -1.5F, 0.0F, 3.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(26, 71).addBox(-5.0F, -1.5F, 0.0F, 3.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.5F, -23.0F, 2.5F, 3.1416F, 0.0F, 0.0F));

        PartDefinition cube_r13 = bone.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(14, 69).addBox(-0.5F, 0.5F, 0.5F, 5.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0F, -17.0F, -2.0F, 0.0F, -1.5708F, 0.0F));

        PartDefinition cube_r14 = bone.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(14, 69).addBox(-0.5F, 0.5F, 0.5F, 5.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0F, -17.0F, -2.0F, 0.0F, -1.5708F, 0.0F));

        PartDefinition bone2 = body.addOrReplaceChild("bone2", CubeListBuilder.create().texOffs(32, 9).addBox(-5.0F, -15.0F, -3.0F, 10.0F, 3.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-6.0F, -6.5F, -4.0F, 12.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(40, 0).addBox(-6.0F, -12.0F, -4.0F, 12.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(32, 18).addBox(-7.0F, -9.0F, -5.0F, 14.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(16, 56).addBox(6.0F, -9.0F, -4.0F, 1.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(34, 56).addBox(-7.0F, -9.0F, -4.0F, 1.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(24, 34).addBox(-7.0F, -9.0F, 4.0F, 14.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(40, 4).addBox(-6.0F, -12.0F, 3.0F, 12.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(64, 15).addBox(-6.0F, -12.0F, -3.0F, 1.0F, 3.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(0, 66).addBox(5.0F, -12.0F, -3.0F, 1.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition left_wing = body.addOrReplaceChild("left_wing", CubeListBuilder.create().texOffs(50, 69).addBox(0.0F, -1.0F, 0.0F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(70, 36).addBox(1.0F, -2.0F, 0.0F, 3.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(70, 70).addBox(4.0F, -3.0F, 0.0F, 3.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(46, 8).addBox(4.0F, 1.0F, 0.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(16, 50).addBox(7.0F, -4.0F, 0.0F, 3.0F, 5.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(62, 21).addBox(10.0F, -3.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -20.0F, 2.0F, 0.0F, -0.48F, -0.1745F));

        PartDefinition right_wing = body.addOrReplaceChild("right_wing", CubeListBuilder.create().texOffs(42, 71).addBox(-1.0F, -1.0F, 0.0F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(14, 66).addBox(-11.0F, -3.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(14, 71).addBox(-4.0F, -2.0F, 0.0F, 3.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(20, 71).addBox(-7.0F, -3.0F, 0.0F, 3.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(50, 8).addBox(-6.0F, 1.0F, 0.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(44, 69).addBox(-10.0F, -4.0F, 0.0F, 3.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, -20.0F, 2.0F, 0.0F, 0.48F, 0.1745F));

        PartDefinition head = Fairy.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 9).addBox(-4.0F, -32.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition hear = head.addOrReplaceChild("hear", CubeListBuilder.create().texOffs(0, 25).addBox(-4.5F, -8.5F, -4.5F, 9.0F, 0.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(66, 58).addBox(-4.0F, -9.5F, -0.5F, 8.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(66, 56).addBox(-4.5F, -8.5F, -4.5F, 9.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(54, 72).addBox(-4.5F, -6.5F, -4.5F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(32, 24).addBox(-2.5F, -6.5F, -4.5F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(54, 8).addBox(-2.5F, -5.5F, -4.5F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(16, 55).addBox(-4.5F, -3.5F, -4.5F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(22, 54).addBox(1.5F, -6.5F, -4.5F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(62, 18).addBox(2.5F, -6.5F, -4.5F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(22, 50).addBox(3.5F, -6.5F, -4.5F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(24, 40).addBox(4.5F, -8.5F, -4.5F, 0.0F, 7.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(42, 40).addBox(-4.5F, -8.5F, -4.5F, 0.0F, 7.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(66, 0).addBox(4.5F, -1.5F, -2.5F, 0.0F, 1.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(50, 72).addBox(4.5F, -1.5F, 2.5F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(38, 71).addBox(-4.5F, -1.5F, 2.5F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(66, 64).addBox(-4.5F, -1.5F, -2.5F, 0.0F, 1.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(36, 24).addBox(-4.5F, -8.5F, 4.5F, 9.0F, 10.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(40, 8).addBox(-2.5F, 1.5F, 4.5F, 3.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -24.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 128, 128);
    }

    @Override
    public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        Fairy.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}