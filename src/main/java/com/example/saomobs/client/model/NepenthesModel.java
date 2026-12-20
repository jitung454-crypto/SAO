package com.example.saomobs.client.model;

import com.example.saomobs.SAOMobsMod;
import com.example.saomobs.entity.NepenthesEntity;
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

public class NepenthesModel extends EntityModel<NepenthesEntity> {
    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(SAOMobsMod.MODID, "nepenthes"), "main");

    private final ModelPart stem;
    private final ModelPart bulb;
    private final ModelPart lid;
    private final ModelPart vineLeft;
    private final ModelPart vineRight;

    public NepenthesModel(ModelPart root) {
        this.stem = root.getChild("stem");
        this.bulb = root.getChild("bulb");
        this.lid = this.bulb.getChild("lid");
        this.vineLeft = root.getChild("vine_left");
        this.vineRight = root.getChild("vine_right");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        root.addOrReplaceChild("stem",
                CubeListBuilder.create().texOffs(0, 26).addBox(-4.0F, -14.0F, -4.0F, 8.0F, 14.0F, 8.0F),
                PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition bulb = root.addOrReplaceChild("bulb",
                CubeListBuilder.create().texOffs(0, 0).addBox(-6.0F, -14.0F, -6.0F, 12.0F, 14.0F, 12.0F),
                PartPose.offset(0.0F, 10.0F, 0.0F));

        // Openable jaw-like pitcher lid
        bulb.addOrReplaceChild("lid",
                CubeListBuilder.create().texOffs(0, 48).addBox(-5.5F, -2.0F, -11.0F, 11.0F, 2.0F, 11.0F),
                PartPose.offsetAndRotation(0.0F, -14.0F, 5.5F, -0.45F, 0.0F, 0.0F));

        root.addOrReplaceChild("vine_left",
                CubeListBuilder.create().texOffs(36, 26).addBox(0.0F, -2.0F, -1.5F, 10.0F, 3.0F, 3.0F),
                PartPose.offset(4.0F, 15.0F, 0.0F));
        root.addOrReplaceChild("vine_right",
                CubeListBuilder.create().texOffs(36, 26).mirror().addBox(-10.0F, -2.0F, -1.5F, 10.0F, 3.0F, 3.0F),
                PartPose.offset(-4.0F, 15.0F, 0.0F));

        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(NepenthesEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        // Organic plant sway
        float sway = Mth.sin(ageInTicks * 0.09F);
        this.bulb.zRot = sway * 0.08F;
        this.bulb.yRot = netHeadYaw * ((float) Math.PI / 180F);
        this.bulb.xRot = headPitch * ((float) Math.PI / 180F) + Mth.cos(limbSwing * 0.7F) * 0.14F * limbSwingAmount;

        // Breathing lid + bite snap attack
        float lidBase = -0.45F + Mth.sin(ageInTicks * 0.12F) * 0.12F;
        if (this.attackTime > 0.0F) {
            float snap = Mth.sin(this.attackTime * (float) Math.PI);
            this.lid.xRot = lidBase + snap * 0.75F;
            this.bulb.xRot += snap * 0.45F;
        } else {
            this.lid.xRot = lidBase;
        }

        // Whipping vine tentacles
        this.vineLeft.zRot = Mth.sin(ageInTicks * 0.16F) * 0.25F + Mth.cos(limbSwing * 0.8F) * 0.35F * limbSwingAmount;
        this.vineRight.zRot = -Mth.sin(ageInTicks * 0.16F) * 0.25F - Mth.cos(limbSwing * 0.8F) * 0.35F * limbSwingAmount;
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, int color) {
        stem.render(poseStack, buffer, packedLight, packedOverlay, color);
        bulb.render(poseStack, buffer, packedLight, packedOverlay, color);
        vineLeft.render(poseStack, buffer, packedLight, packedOverlay, color);
        vineRight.render(poseStack, buffer, packedLight, packedOverlay, color);
    }
}
