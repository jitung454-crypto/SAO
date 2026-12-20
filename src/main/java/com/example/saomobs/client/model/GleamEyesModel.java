package com.example.saomobs.client.model;

import com.example.saomobs.SAOMobsMod;
import com.example.saomobs.entity.GleamEyesEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class GleamEyesModel extends EntityModel<GleamEyesEntity> {
    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(SAOMobsMod.MODID, "gleam_eyes"), "main");

    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart rightArm;
    private final ModelPart leftArm;
    private final ModelPart rightLeg;
    private final ModelPart leftLeg;

    public GleamEyesModel(ModelPart root) {
        this.head = root.getChild("head");
        this.body = root.getChild("body");
        this.rightArm = root.getChild("right_arm");
        this.leftArm = root.getChild("left_arm");
        this.rightLeg = root.getChild("right_leg");
        this.leftLeg = root.getChild("left_leg");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition head = partdefinition.addOrReplaceChild("head",
                CubeListBuilder.create().texOffs(24, 10).addBox(-6.0F, -12.0F, -6.0F, 12.0F, 12.0F, 12.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, -22.0F, 0.0F));

        head.addOrReplaceChild("horn_left",
                CubeListBuilder.create().texOffs(0, 0).addBox(5.0F, -18.0F, -2.0F, 3.0F, 10.0F, 3.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.25F, 0.0F, 0.35F));
        head.addOrReplaceChild("horn_right",
                CubeListBuilder.create().texOffs(0, 0).addBox(-8.0F, -18.0F, -2.0F, 3.0F, 10.0F, 3.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.25F, 0.0F, -0.35F));

        partdefinition.addOrReplaceChild("body",
                CubeListBuilder.create().texOffs(32, 42).addBox(-10.0F, 0.0F, -6.0F, 20.0F, 26.0F, 12.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, -22.0F, 0.0F));

        partdefinition.addOrReplaceChild("right_arm",
                CubeListBuilder.create().texOffs(0, 42).addBox(-6.0F, -2.0F, -4.0F, 6.0F, 28.0F, 8.0F),
                PartPose.offset(-10.0F, -20.0F, 0.0F));
        partdefinition.addOrReplaceChild("left_arm",
                CubeListBuilder.create().texOffs(0, 42).mirror().addBox(0.0F, -2.0F, -4.0F, 6.0F, 28.0F, 8.0F),
                PartPose.offset(10.0F, -20.0F, 0.0F));

        partdefinition.addOrReplaceChild("right_leg",
                CubeListBuilder.create().texOffs(0, 82).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 20.0F, 8.0F),
                PartPose.offset(-5.0F, 4.0F, 0.0F));
        partdefinition.addOrReplaceChild("left_leg",
                CubeListBuilder.create().texOffs(0, 82).mirror().addBox(-4.0F, 0.0F, -4.0F, 8.0F, 20.0F, 8.0F),
                PartPose.offset(5.0F, 4.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 128, 128);
    }

    @Override
    public void setupAnim(GleamEyesEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float breathe = Mth.sin(ageInTicks * 0.08F);
        this.body.y = -22.0F + breathe * 0.6F;
        this.body.xRot = breathe * 0.03F;
        this.head.y = -22.0F + breathe * 0.7F;

        this.head.yRot = netHeadYaw * ((float) Math.PI / 180F);
        this.head.xRot = headPitch * ((float) Math.PI / 180F) + breathe * 0.03F;

        this.rightArm.xRot = Mth.cos(limbSwing * 0.6662F + (float) Math.PI) * 1.4F * limbSwingAmount + breathe * 0.06F;
        this.leftArm.xRot = Mth.cos(limbSwing * 0.6662F) * 1.4F * limbSwingAmount - breathe * 0.06F;
        this.rightArm.zRot = 0.08F + Mth.cos(ageInTicks * 0.08F) * 0.04F;
        this.leftArm.zRot = -0.08F - Mth.cos(ageInTicks * 0.08F) * 0.04F;

        this.rightLeg.xRot = Mth.cos(limbSwing * 0.6662F) * 1.1F * limbSwingAmount;
        this.leftLeg.xRot = Mth.cos(limbSwing * 0.6662F + (float) Math.PI) * 1.1F * limbSwingAmount;

        if (this.attackTime > 0.0F) {
            float swing = Mth.sin(this.attackTime * (float) Math.PI);
            this.body.yRot = swing * 0.35F;
            this.rightArm.xRot = -1.9F + swing * 2.2F;
            this.leftArm.xRot = -1.4F + swing * 1.6F;
            this.head.xRot += swing * 0.25F;
        } else {
            this.body.yRot = 0.0F;
        }
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, int color) {
        head.render(poseStack, buffer, packedLight, packedOverlay, color);
        body.render(poseStack, buffer, packedLight, packedOverlay, color);
        rightArm.render(poseStack, buffer, packedLight, packedOverlay, color);
        leftArm.render(poseStack, buffer, packedLight, packedOverlay, color);
        rightLeg.render(poseStack, buffer, packedLight, packedOverlay, color);
        leftLeg.render(poseStack, buffer, packedLight, packedOverlay, color);
    }
}
