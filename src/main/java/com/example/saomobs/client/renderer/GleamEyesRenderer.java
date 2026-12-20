package com.example.saomobs.client.renderer;

import com.example.saomobs.SAOMobsMod;
import com.example.saomobs.client.model.GleamEyesModel;
import com.example.saomobs.entity.GleamEyesEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class GleamEyesRenderer extends MobRenderer<GleamEyesEntity, GleamEyesModel> {
    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath(SAOMobsMod.MODID, "textures/entity/gleam_eyes.png");

    public GleamEyesRenderer(EntityRendererProvider.Context context) {
        super(context, new GleamEyesModel(context.bakeLayer(GleamEyesModel.LAYER_LOCATION)), 1.2F);
    }

    @Override
    public ResourceLocation getTextureLocation(GleamEyesEntity entity) {
        return TEXTURE;
    }
}
