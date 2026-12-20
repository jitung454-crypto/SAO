package com.example.saomobs.client.model;

import com.example.saomobs.SAOMobsMod;
import com.example.saomobs.entity.DungeonBeetleEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class DungeonBeetleModel extends EntityModel<DungeonBeetleEntity> {
    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(SAOMobsMod.MODID, "dungeon_beetle"), "main");

    private final ModelPart carapace;
    private final ModelPart head;
    private final ModelPart[] legs = new ModelPart[6];

    public DungeonBeetleModel(ModelPart root) {
        this.carapace = root.getChild("carapace");
        this.head = root.getChild("head");
        for (int i = 0; i < 6; i++) {
            this.legs[i] = root.getChild("leg_" + i);
        }
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        root.addOrReplaceChild("carapace",
                CubeListBuilder.create().texOffs(0, 0).addBox(-7.0F, -6.0F, -7.0F, 14.0F, 9.0F, 16.0F),
                PartPose.offset(0.0F, 15.0F, 0.0F));

        PartDefinition head = root.addOrReplaceChild("head",
                CubeListBuilder.create().texOffs(0, 26).addBox(-4.5F, -4.0F, -6.0F, 9.0F, 6.0F, 6.0F),
                PartPose.offset(0.0F, 16.0F, -7.0F));
        head.addOrReplaceChild("horn",
                CubeListBuilder.create().texOffs(32, 26).addBox(-1.5F, -7.0F, -11.0F, 3.0F, 3.0F, 6.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.35F, 0.0F, 0.0F));

        float[] zOffsets = {-5.0F, 0.0F, 5.0F};
        for (int i = 0; i < 6; i++) {
            int side = (i % 2 == 0) ? -1 : 1;
            float z = zOffsets[i / 2];
            root.addOrReplaceChild("leg_" + i,
                    CubeListBuilder.create().texOffs(0, 40).addBox(side < 0 ? -7.0F : 0.0F, 0.0F, -1.0F, 7.0F, 6.0F, 2.0F),
                    PartPose.offset(side * 6.5F, 18.0F, z));
        }

        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(DungeonBeetleEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float pulse = Mth.sin(ageInTicks * 0.14F) * 0.25F;
        this.carapace.y = 15.0F + pulse;
        this.carapace.zRot = Mth.cos(limbSwing * 0.9F) * 0.06F * limbSwingAmount;

        this.head.yRot = netHeadYaw * ((float) Math.PI / 180F);
        this.head.xRot = headPitch * ((float) Math.PI / 180F);
        if (this.attackTime > 0.0F) {
            float swing = Mth.sin(this.attackTime * (float) Math.PI);
            this.head.xRot -= swing * 0.85F;
            this.carapace.xRot = -swing * 0.15F;
        } else {
            this.carapace.xRot = 0.0F;
        }

        for (int i = 0; i < 6; i++) {
            float phase = (i % 2 == 0 ? 0.0F : (float) Math.PI) + (i / 2) * 1.1F;
            this.legs[i].zRot = Mth.cos(limbSwing * 1.1F + phase) * 0.35F * limbSwingAmount;
            this.legs[i].yRot = Mth.sin(limbSwing * 1.1F + phase) * 0.25F * limbSwingAmount;
        }
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, int color) {
        carapace.render(poseStack, buffer, packedLight, packedOverlay, color);
        head.render(poseStack, buffer, packedLight, packedOverlay, color);
        for (ModelPart leg : legs) {
            leg.render(poseStack, buffer, packedLight, packedOverlay, color);
        }
    }
}
