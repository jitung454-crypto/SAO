package com.example.saomobs.client.renderer;

import com.example.saomobs.SAOMobsMod;
import com.example.saomobs.client.model.DirewolfModel;
import com.example.saomobs.entity.DirewolfEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class DirewolfRenderer extends MobRenderer<DirewolfEntity, DirewolfModel> {
    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath(SAOMobsMod.MODID, "textures/entity/direwolf.png");

    public DirewolfRenderer(EntityRendererProvider.Context context) {
        super(context, new DirewolfModel(context.bakeLayer(DirewolfModel.LAYER_LOCATION)), 0.65F);
    }

    @Override
    public ResourceLocation getTextureLocation(DirewolfEntity entity) {
        return TEXTURE;
    }
}
