package com.example.saomobs.client.model;

import com.example.saomobs.SAOMobsMod;
import com.example.saomobs.entity.FrenzyBoarEntity;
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

public class FrenzyBoarModel extends EntityModel<FrenzyBoarEntity> {
    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(SAOMobsMod.MODID, "frenzy_boar"), "main");

    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart legFL;
    private final ModelPart legFR;
    private final ModelPart legBL;
    private final ModelPart legBR;

    public FrenzyBoarModel(ModelPart root) {
        this.body = root.getChild("body");
        this.head = root.getChild("head");
        this.legFL = root.getChild("leg_fl");
        this.legFR = root.getChild("leg_fr");
        this.legBL = root.getChild("leg_bl");
        this.legBR = root.getChild("leg_br");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        partdefinition.addOrReplaceChild("body",
                CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-6.0F, -6.0F, -8.0F, 12.0F, 10.0F, 16.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 14.0F, 0.0F));

        PartDefinition head = partdefinition.addOrReplaceChild("head",
                CubeListBuilder.create()
                        .texOffs(0, 26).addBox(-5.0F, -5.0F, -7.0F, 10.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 12.0F, -8.0F));

        head.addOrReplaceChild("tusk_left",
                CubeListBuilder.create().texOffs(10, 42).addBox(4.0F, -1.0F, -9.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.45F, 0.0F, 0.15F));
        head.addOrReplaceChild("tusk_right",
                CubeListBuilder.create().texOffs(26, 42).addBox(-6.0F, -1.0F, -9.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.45F, 0.0F, -0.15F));

        CubeListBuilder leg = CubeListBuilder.create().texOffs(40, 26).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 7.0F, 4.0F);
        partdefinition.addOrReplaceChild("leg_fl", leg, PartPose.offset(-4.0F, 17.0F, -5.0F));
        partdefinition.addOrReplaceChild("leg_fr", leg, PartPose.offset(4.0F, 17.0F, -5.0F));
        partdefinition.addOrReplaceChild("leg_bl", leg, PartPose.offset(-4.0F, 17.0F, 5.0F));
        partdefinition.addOrReplaceChild("leg_br", leg, PartPose.offset(4.0F, 17.0F, 5.0F));

        return LayerDefinition.create(meshdefinition, 64, 64);
    }

    @Override
    public void setupAnim(FrenzyBoarEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float breathe = Mth.sin(ageInTicks * 0.12F) * 0.04F;
        this.body.y = 14.0F + Mth.sin(ageInTicks * 0.12F) * 0.25F;
        this.body.xRot = breathe + Mth.cos(limbSwing * 0.6662F) * 0.08F * limbSwingAmount;
        this.body.zRot = Mth.sin(limbSwing * 0.6662F) * 0.05F * limbSwingAmount;

        this.head.yRot = netHeadYaw * ((float) Math.PI / 180F);
        this.head.xRot = headPitch * ((float) Math.PI / 180F) + (limbSwingAmount * 0.28F);

        if (this.attackTime > 0.0F) {
            float swing = Mth.sin(this.attackTime * (float) Math.PI);
            this.head.xRot -= swing * 0.9F;
            this.body.y -= swing * 1.0F;
        }

        float legSpeed = 0.85F;
        this.legFL.xRot = Mth.cos(limbSwing * legSpeed) * 1.4F * limbSwingAmount;
        this.legFR.xRot = Mth.cos(limbSwing * legSpeed + (float) Math.PI) * 1.4F * limbSwingAmount;
        this.legBL.xRot = Mth.cos(limbSwing * legSpeed + (float) Math.PI) * 1.4F * limbSwingAmount;
        this.legBR.xRot = Mth.cos(limbSwing * legSpeed) * 1.4F * limbSwingAmount;
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, int color) {
        body.render(poseStack, buffer, packedLight, packedOverlay, color);
        head.render(poseStack, buffer, packedLight, packedOverlay, color);
        legFL.render(poseStack, buffer, packedLight, packedOverlay, color);
        legFR.render(poseStack, buffer, packedLight, packedOverlay, color);
        legBL.render(poseStack, buffer, packedLight, packedOverlay, color);
        legBR.render(poseStack, buffer, packedLight, packedOverlay, color);
    }
}
