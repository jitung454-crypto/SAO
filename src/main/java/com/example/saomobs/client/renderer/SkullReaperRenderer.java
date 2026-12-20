package com.example.saomobs.client.renderer;

import com.example.saomobs.SAOMobsMod;
import com.example.saomobs.client.model.SkullReaperModel;
import com.example.saomobs.entity.SkullReaperEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class SkullReaperRenderer extends MobRenderer<SkullReaperEntity, SkullReaperModel> {
    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath(SAOMobsMod.MODID, "textures/entity/skull_reaper.png");

    public SkullReaperRenderer(EntityRendererProvider.Context context) {
        super(context, new SkullReaperModel(context.bakeLayer(SkullReaperModel.LAYER_LOCATION)), 1.3F);
    }

    @Override
    public ResourceLocation getTextureLocation(SkullReaperEntity entity) {
        return TEXTURE;
    }
}
