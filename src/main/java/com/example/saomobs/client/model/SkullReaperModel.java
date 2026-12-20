package com.example.saomobs.client.model;

import com.example.saomobs.SAOMobsMod;
import com.example.saomobs.entity.SkullReaperEntity;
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

public class SkullReaperModel extends EntityModel<SkullReaperEntity> {
    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(SAOMobsMod.MODID, "skull_reaper"), "main");

    private final ModelPart skull;
    private final ModelPart cloak;
    private final ModelPart rightArm;
    private final ModelPart leftArm;

    public SkullReaperModel(ModelPart root) {
        this.skull = root.getChild("skull");
        this.cloak = root.getChild("cloak");
        this.rightArm = root.getChild("right_arm");
        this.leftArm = root.getChild("left_arm");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        PartDefinition skull = root.addOrReplaceChild("skull",
                CubeListBuilder.create().texOffs(0, 0).addBox(-7.0F, -14.0F, -7.0F, 14.0F, 14.0F, 14.0F),
                PartPose.offset(0.0F, -24.0F, 0.0F));
        skull.addOrReplaceChild("crown_left",
                CubeListBuilder.create().texOffs(56, 0).addBox(5.0F, -24.0F, -2.0F, 4.0F, 14.0F, 4.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.25F));
        skull.addOrReplaceChild("crown_right",
                CubeListBuilder.create().texOffs(56, 0).mirror().addBox(-9.0F, -24.0F, -2.0F, 4.0F, 14.0F, 4.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.25F));

        root.addOrReplaceChild("cloak",
                CubeListBuilder.create().texOffs(0, 32).addBox(-12.0F, 0.0F, -8.0F, 24.0F, 46.0F, 16.0F),
                PartPose.offset(0.0F, -24.0F, 0.0F));

        PartDefinition rightArm = root.addOrReplaceChild("right_arm",
                CubeListBuilder.create().texOffs(80, 32).addBox(-5.0F, 0.0F, -3.0F, 5.0F, 36.0F, 6.0F),
                PartPose.offset(-12.0F, -20.0F, 0.0F));
        rightArm.addOrReplaceChild("blade",
                CubeListBuilder.create().texOffs(80, 80).addBox(-24.0F, 30.0F, -2.0F, 24.0F, 6.0F, 4.0F),
                PartPose.ZERO);

        root.addOrReplaceChild("left_arm",
                CubeListBuilder.create().texOffs(80, 32).mirror().addBox(0.0F, 0.0F, -3.0F, 5.0F, 36.0F, 6.0F),
                PartPose.offset(12.0F, -20.0F, 0.0F));

        return LayerDefinition.create(mesh, 128, 128);
    }

    @Override
    public void setupAnim(SkullReaperEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float hover = Mth.sin(ageInTicks * 0.1F) * 1.6F;
        this.skull.y = -24.0F + hover;
        this.cloak.y = -24.0F + hover;
        this.rightArm.y = -20.0F + hover * 0.85F;
        this.leftArm.y = -20.0F + hover * 0.85F;

        this.skull.yRot = netHeadYaw * ((float) Math.PI / 180F);
        this.skull.xRot = headPitch * ((float) Math.PI / 180F) + Mth.cos(ageInTicks * 0.08F) * 0.05F;
        this.cloak.xRot = 0.08F + limbSwingAmount * 0.18F;

        float armWave = Mth.sin(ageInTicks * 0.12F) * 0.12F;
        this.rightArm.xRot = -0.45F + armWave + Mth.cos(limbSwing * 0.6662F) * 0.6F * limbSwingAmount;
        this.leftArm.xRot = -0.45F - armWave + Mth.cos(limbSwing * 0.6662F + (float) Math.PI) * 0.6F * limbSwingAmount;

        if (this.attackTime > 0.0F) {
            float swing = Mth.sin(this.attackTime * (float) Math.PI);
            this.cloak.yRot = swing * 0.5F;
            this.rightArm.xRot = -1.6F + swing * 2.0F;
            this.rightArm.zRot = -0.5F + swing * 1.1F;
        } else {
            this.cloak.yRot = 0.0F;
            this.rightArm.zRot = 0.0F;
        }
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, int color) {
        skull.render(poseStack, buffer, packedLight, packedOverlay, color);
        cloak.render(poseStack, buffer, packedLight, packedOverlay, color);
        rightArm.render(poseStack, buffer, packedLight, packedOverlay, color);
        leftArm.render(poseStack, buffer, packedLight, packedOverlay, color);
    }
}
