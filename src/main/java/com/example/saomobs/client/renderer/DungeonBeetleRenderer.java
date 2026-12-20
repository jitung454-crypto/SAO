package com.example.saomobs.client.renderer;

import com.example.saomobs.SAOMobsMod;
import com.example.saomobs.client.model.DungeonBeetleModel;
import com.example.saomobs.entity.DungeonBeetleEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class DungeonBeetleRenderer extends MobRenderer<DungeonBeetleEntity, DungeonBeetleModel> {
    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath(SAOMobsMod.MODID, "textures/entity/dungeon_beetle.png");

    public DungeonBeetleRenderer(EntityRendererProvider.Context context) {
        super(context, new DungeonBeetleModel(context.bakeLayer(DungeonBeetleModel.LAYER_LOCATION)), 0.8F);
    }

    @Override
    public ResourceLocation getTextureLocation(DungeonBeetleEntity entity) {
        return TEXTURE;
    }
}
