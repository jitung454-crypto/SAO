package com.example.saomobs.client;

import com.example.saomobs.SAOMobsMod;
import com.example.saomobs.client.model.FrenzyBoarModel;
import com.example.saomobs.client.model.GleamEyesModel;
import com.example.saomobs.client.renderer.FrenzyBoarRenderer;
import com.example.saomobs.client.renderer.GleamEyesRenderer;
import com.example.saomobs.entity.IllfangKoboldLordEntity;
import com.example.saomobs.entity.KoboldSentinelEntity;
import com.example.saomobs.entity.ModEntities;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = SAOMobsMod.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientModEvents {
    private static final ResourceLocation KOBOLD_TEXTURE =
            ResourceLocation.fromNamespaceAndPath(SAOMobsMod.MODID, "textures/entity/kobold_sentinel.png");
    private static final ResourceLocation ILLFANG_TEXTURE =
            ResourceLocation.fromNamespaceAndPath(SAOMobsMod.MODID, "textures/entity/illfang_lord.png");

    @SubscribeEvent
    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(FrenzyBoarModel.LAYER_LOCATION, FrenzyBoarModel::createBodyLayer);
        event.registerLayerDefinition(GleamEyesModel.LAYER_LOCATION, GleamEyesModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.FRENZY_BOAR.get(), FrenzyBoarRenderer::new);
        event.registerEntityRenderer(ModEntities.GLEAM_EYES.get(), GleamEyesRenderer::new);

        event.registerEntityRenderer(ModEntities.KOBOLD_SENTINEL.get(), context ->
                new HumanoidMobRenderer<KoboldSentinelEntity, HumanoidModel<KoboldSentinelEntity>>(
                        context,
                        new HumanoidModel<>(context.bakeLayer(ModelLayers.PLAYER)),
                        0.5F
                ) {
                    @Override
                    public ResourceLocation getTextureLocation(KoboldSentinelEntity entity) {
                        return KOBOLD_TEXTURE;
                    }
                });

        event.registerEntityRenderer(ModEntities.ILLFANG_LORD.get(), context ->
                new HumanoidMobRenderer<IllfangKoboldLordEntity, HumanoidModel<IllfangKoboldLordEntity>>(
                        context,
                        new HumanoidModel<>(context.bakeLayer(ModelLayers.PLAYER)),
                        0.7F
                ) {
                    @Override
                    public ResourceLocation getTextureLocation(IllfangKoboldLordEntity entity) {
                        return ILLFANG_TEXTURE;
                    }
                });
    }
}
