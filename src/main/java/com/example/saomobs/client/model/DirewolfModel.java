package com.example.saomobs.client.model;

import com.example.saomobs.SAOMobsMod;
import com.example.saomobs.entity.DirewolfEntity;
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

public class DirewolfModel extends EntityModel<DirewolfEntity> {
    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(SAOMobsMod.MODID, "direwolf"), "main");

    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart mane;
    private final ModelPart tail;
    private final ModelPart legFL;
    private final ModelPart legFR;
    private final ModelPart legBL;
    private final ModelPart legBR;

    public DirewolfModel(ModelPart root) {
        this.head = root.getChild("head");
        this.body = root.getChild("body");
        this.mane = root.getChild("mane");
        this.tail = root.getChild("tail");
        this.legFL = root.getChild("leg_fl");
        this.legFR = root.getChild("leg_fr");
        this.legBL = root.getChild("leg_bl");
        this.legBR = root.getChild("leg_br");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        PartDefinition head = root.addOrReplaceChild("head",
                CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-3.5F, -3.5F, -5.0F, 7.0F, 7.0F, 6.0F)
                        .texOffs(26, 0).addBox(-2.0F, 0.0F, -9.0F, 4.0F, 3.0F, 4.0F),
                PartPose.offset(0.0F, 12.0F, -8.0F));
        head.addOrReplaceChild("ear_left",
                CubeListBuilder.create().texOffs(42, 0).addBox(1.5F, -6.5F, -1.5F, 2.0F, 3.0F, 2.0F),
                PartPose.ZERO);
        head.addOrReplaceChild("ear_right",
                CubeListBuilder.create().texOffs(42, 0).addBox(-3.5F, -6.5F, -1.5F, 2.0F, 3.0F, 2.0F),
                PartPose.ZERO);

        root.addOrReplaceChild("mane",
                CubeListBuilder.create().texOffs(0, 14).addBox(-5.0F, -4.5F, -4.0F, 10.0F, 9.0F, 7.0F),
                PartPose.offset(0.0F, 13.0F, -4.5F));

        root.addOrReplaceChild("body",
                CubeListBuilder.create().texOffs(0, 30).addBox(-4.0F, -3.5F, -5.0F, 8.0F, 7.0F, 12.0F),
                PartPose.offset(0.0F, 13.5F, 3.5F));

        root.addOrReplaceChild("tail",
                CubeListBuilder.create().texOffs(40, 14).addBox(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 9.0F),
                PartPose.offsetAndRotation(0.0F, 12.5F, 10.0F, -0.35F, 0.0F, 0.0F));

        CubeListBuilder leg = CubeListBuilder.create().texOffs(40, 30).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 9.0F, 3.0F);
        root.addOrReplaceChild("leg_fl", leg, PartPose.offset(-3.0F, 15.0F, -5.5F));
        root.addOrReplaceChild("leg_fr", leg, PartPose.offset(3.0F, 15.0F, -5.5F));
        root.addOrReplaceChild("leg_bl", leg, PartPose.offset(-3.0F, 15.0F, 8.0F));
        root.addOrReplaceChild("leg_br", leg, PartPose.offset(3.0F, 15.0F, 8.0F));

        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(DirewolfEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float breathe = Mth.sin(ageInTicks * 0.14F) * 0.25F;
        this.mane.y = 13.0F + breathe;
        this.body.y = 13.5F + breathe * 0.7F;

        this.head.yRot = netHeadYaw * ((float) Math.PI / 180F);
        this.head.xRot = headPitch * ((float) Math.PI / 180F);

        if (this.attackTime > 0.0F) {
            float lunge = Mth.sin(this.attackTime * (float) Math.PI);
            this.head.xRot -= lunge * 0.75F;
            this.body.xRot = -lunge * 0.2F;
        } else {
            this.body.xRot = 0.0F;
        }

        float speed = 0.9F;
        this.legFL.xRot = Mth.cos(limbSwing * speed) * 1.4F * limbSwingAmount;
        this.legFR.xRot = Mth.cos(limbSwing * speed + (float) Math.PI) * 1.4F * limbSwingAmount;
        this.legBL.xRot = Mth.cos(limbSwing * speed + (float) Math.PI) * 1.4F * limbSwingAmount;
        this.legBR.xRot = Mth.cos(limbSwing * speed) * 1.4F * limbSwingAmount;

        this.tail.yRot = Mth.cos(ageInTicks * (0.28F + limbSwingAmount * 0.4F)) * 0.45F;
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, int color) {
        head.render(poseStack, buffer, packedLight, packedOverlay, color);
        mane.render(poseStack, buffer, packedLight, packedOverlay, color);
        body.render(poseStack, buffer, packedLight, packedOverlay, color);
        tail.render(poseStack, buffer, packedLight, packedOverlay, color);
        legFL.render(poseStack, buffer, packedLight, packedOverlay, color);
        legFR.render(poseStack, buffer, packedLight, packedOverlay, color);
        legBL.render(poseStack, buffer, packedLight, packedOverlay, color);
        legBR.render(poseStack, buffer, packedLight, packedOverlay, color);
    }
}
