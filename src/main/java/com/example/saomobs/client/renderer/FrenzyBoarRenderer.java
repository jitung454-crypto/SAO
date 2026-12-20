package com.example.saomobs.client.renderer;

import com.example.saomobs.SAOMobsMod;
import com.example.saomobs.client.model.FrenzyBoarModel;
import com.example.saomobs.entity.FrenzyBoarEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class FrenzyBoarRenderer extends MobRenderer<FrenzyBoarEntity, FrenzyBoarModel> {
    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath(SAOMobsMod.MODID, "textures/entity/frenzy_boar.png");

    public FrenzyBoarRenderer(EntityRendererProvider.Context context) {
        super(context, new FrenzyBoarModel(context.bakeLayer(FrenzyBoarModel.LAYER_LOCATION)), 0.7F);
    }

    @Override
    public ResourceLocation getTextureLocation(FrenzyBoarEntity entity) {
        return TEXTURE;
    }
}
