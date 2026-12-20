package com.example.saomobs.client.renderer;

import com.example.saomobs.SAOMobsMod;
import com.example.saomobs.client.model.NepenthesModel;
import com.example.saomobs.entity.NepenthesEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class NepenthesRenderer extends MobRenderer<NepenthesEntity, NepenthesModel> {
    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath(SAOMobsMod.MODID, "textures/entity/nepenthes.png");

    public NepenthesRenderer(EntityRendererProvider.Context context) {
        super(context, new NepenthesModel(context.bakeLayer(NepenthesModel.LAYER_LOCATION)), 0.7F);
    }

    @Override
    public ResourceLocation getTextureLocation(NepenthesEntity entity) {
        return TEXTURE;
    }
}
