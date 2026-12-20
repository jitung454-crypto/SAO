package com.example.saomobs.client.model;

import com.example.saomobs.SAOMobsMod;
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
import net.minecraft.world.entity.monster.Monster;

public class KoboldModel<T extends Monster> extends EntityModel<T> {
    public static final ModelLayerLocation SENTINEL_LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(SAOMobsMod.MODID, "kobold_sentinel"), "main");
    public static final ModelLayerLocation ILLFANG_LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(SAOMobsMod.MODID, "illfang_lord"), "main");
    public static final ModelLayerLocation RED_ELITE_LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(SAOMobsMod.MODID, "red_elite_kobold"), "main");

    private final ModelPart head;
    private final ModelPart earLeft;
    private final ModelPart earRight;
    private final ModelPart body;
    private final ModelPart rightArm;
    private final ModelPart leftArm;
    private final ModelPart rightLeg;
    private final ModelPart leftLeg;
    private final ModelPart tail;

    public KoboldModel(ModelPart root) {
        this.head = root.getChild("head");
        this.earLeft = this.head.getChild("ear_left");
        this.earRight = this.head.getChild("ear_right");
        this.body = root.getChild("body");
        this.rightArm = root.getChild("right_arm");
        this.leftArm = root.getChild("left_arm");
        this.rightLeg = root.getChild("right_leg");
        this.leftLeg = root.getChild("left_leg");
        this.tail = root.getChild("tail");
    }

    public static LayerDefinition createBodyLayer(float scale) {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition root = meshdefinition.getRoot();

        PartDefinition head = root.addOrReplaceChild("head",
                CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-4.0F, -7.0F, -4.0F, 8.0F, 7.0F, 8.0F, new CubeDeformation(scale))
                        .texOffs(24, 0).addBox(-2.0F, -4.0F, -7.0F, 4.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 4.0F, 0.0F));

        head.addOrReplaceChild("ear_left",
                CubeListBuilder.create().texOffs(0, 16).addBox(3.5F, -11.0F, -1.0F, 2.0F, 5.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.35F));
        head.addOrReplaceChild("ear_right",
                CubeListBuilder.create().texOffs(0, 16).addBox(-5.5F, -11.0F, -1.0F, 2.0F, 5.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.35F));

        PartDefinition body = root.addOrReplaceChild("body",
                CubeListBuilder.create()
                        .texOffs(16, 16).addBox(-5.0F, 0.0F, -2.5F, 10.0F, 11.0F, 5.0F, new CubeDeformation(scale)),
                PartPose.offset(0.0F, 4.0F, 0.0F));
        body.addOrReplaceChild("pauldron_left",
                CubeListBuilder.create().texOffs(40, 16).addBox(4.5F, -1.0F, -3.0F, 4.0F, 5.0F, 6.0F),
                PartPose.ZERO);
        body.addOrReplaceChild("pauldron_right",
                CubeListBuilder.create().texOffs(40, 16).mirror().addBox(-8.5F, -1.0F, -3.0F, 4.0F, 5.0F, 6.0F),
                PartPose.ZERO);

        root.addOrReplaceChild("right_arm",
                CubeListBuilder.create().texOffs(40, 32).addBox(-3.0F, -1.0F, -2.0F, 4.0F, 11.0F, 4.0F),
                PartPose.offset(-6.0F, 5.0F, 0.0F));
        root.addOrReplaceChild("left_arm",
                CubeListBuilder.create().texOffs(40, 32).mirror().addBox(-1.0F, -1.0F, -2.0F, 4.0F, 11.0F, 4.0F),
                PartPose.offset(6.0F, 5.0F, 0.0F));

        root.addOrReplaceChild("right_leg",
                CubeListBuilder.create().texOffs(0, 32).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 9.0F, 4.0F),
                PartPose.offset(-2.5F, 15.0F, 0.0F));
        root.addOrReplaceChild("left_leg",
                CubeListBuilder.create().texOffs(0, 32).mirror().addBox(-2.0F, 0.0F, -2.0F, 4.0F, 9.0F, 4.0F),
                PartPose.offset(2.5F, 15.0F, 0.0F));

        root.addOrReplaceChild("tail",
                CubeListBuilder.create().texOffs(20, 34).addBox(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 9.0F),
                PartPose.offsetAndRotation(0.0F, 13.0F, 2.0F, -0.45F, 0.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 64, 64);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float breathe = Mth.sin(ageInTicks * 0.1F);
        this.body.y = 4.0F + breathe * 0.25F;
        this.head.y = 4.0F + breathe * 0.25F;

        this.head.yRot = netHeadYaw * ((float) Math.PI / 180F);
        this.head.xRot = headPitch * ((float) Math.PI / 180F);

        float twitch = Mth.sin(ageInTicks * 0.22F) * 0.07F;
        this.earLeft.zRot = 0.35F + twitch;
        this.earRight.zRot = -0.35F - twitch;

        this.rightArm.xRot = Mth.cos(limbSwing * 0.6662F + (float) Math.PI) * 1.4F * limbSwingAmount;
        this.leftArm.xRot = Mth.cos(limbSwing * 0.6662F) * 1.4F * limbSwingAmount;
        this.rightLeg.xRot = Mth.cos(limbSwing * 0.6662F) * 1.2F * limbSwingAmount;
        this.leftLeg.xRot = Mth.cos(limbSwing * 0.6662F + (float) Math.PI) * 1.2F * limbSwingAmount;

        float tailSpeed = 0.22F + limbSwingAmount * 0.35F;
        this.tail.yRot = Mth.cos(ageInTicks * tailSpeed) * (0.35F + limbSwingAmount * 0.2F);
        this.tail.xRot = -0.45F + Mth.sin(ageInTicks * 0.1F) * 0.08F;

        if (this.attackTime > 0.0F) {
            float swing = Mth.sin(this.attackTime * (float) Math.PI);
            this.body.yRot = swing * 0.45F;
            this.rightArm.xRot = -1.75F + swing * 2.1F;
            this.rightArm.yRot = swing * 0.4F;
            this.leftArm.xRot = -0.4F - swing * 0.4F;
        } else {
            this.body.yRot = 0.0F;
            this.rightArm.yRot = 0.0F;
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
        tail.render(poseStack, buffer, packedLight, packedOverlay, color);
    }
}
