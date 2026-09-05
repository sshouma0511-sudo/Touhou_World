package com.touhou_world.touhou_world_mod.client.model.item;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.model.Model;

public class KnifeModel extends Model {

    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(new ResourceLocation("touhou_world", "item_knife"), "main");

    public final ModelPart group;

    public KnifeModel(ModelPart root) {
        super(RenderType::entityCutoutNoCull);
        this.group = root.getChild("group");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        root.addOrReplaceChild("group",
                CubeListBuilder.create()
                        .texOffs(32, 31).addBox(-2.0F, -0.75F, 5.0F, 0.5F, 0.75F, 0.5F)
                        .texOffs(0, 0).addBox(0.5F, -0.75F, -6.0F, 1.0F, 0.75F, 14.0F)
                        .texOffs(0, 15).addBox(0.0F, -0.75F, -4.5F, 0.5F, 0.75F, 12.5F)
                        .texOffs(0, 29).addBox(-0.5F, -0.75F, -2.5F, 0.5F, 0.75F, 6.5F)
                        .texOffs(16, 29).addBox(2.0F, -0.75F, -2.5F, 0.5F, 0.75F, 6.5F)
                        .texOffs(28, 15).addBox(1.5F, -0.75F, -4.5F, 0.5F, 0.75F, 12.5F)
                        .texOffs(30, 10).addBox(0.5F, -0.75F, 9.0F, 1.0F, 0.75F, 1.0F)
                        .texOffs(30, 0).addBox(-0.5F, -0.75F, 7.5F, 1.0F, 0.75F, 1.5F)
                        .texOffs(30, 6).addBox(-1.5F, -0.75F, 5.0F, 1.5F, 0.75F, 1.0F)
                        .texOffs(30, 8).addBox(2.0F, -0.75F, 5.0F, 1.5F, 0.75F, 1.0F)
                        .texOffs(30, 3).addBox(1.5F, -0.75F, 7.5F, 1.0F, 0.75F, 1.5F)
                        .texOffs(30, 12).addBox(1.5F, -0.75F, 9.0F, 0.5F, 0.75F, 0.5F)
                        .texOffs(32, 33).addBox(3.5F, -0.75F, 5.0F, 0.5F, 0.75F, 0.5F)
                        .texOffs(32, 29).addBox(0.0F, -0.75F, 9.0F, 0.5F, 0.75F, 0.5F),
                PartPose.offset(-1.0F, 24.0F, -2.0F));

        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void renderToBuffer(
            PoseStack poseStack,
            VertexConsumer vertexConsumer,
            int packedLight,
            int packedOverlay,
            float red, float green, float blue, float alpha
    ) {
        group.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}
