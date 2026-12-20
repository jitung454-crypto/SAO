package com.example.saomobs.client;

import com.example.saomobs.SAOMobsMod;
import com.example.saomobs.client.model.FrenzyBoarModel;
import com.example.saomobs.client.model.GleamEyesModel;
import com.example.saomobs.client.renderer.FrenzyBoarRenderer;
import com.example.saomobs.client.renderer.GleamEyesRenderer;
import com.example.saomobs.entity.ModEntities;
import net.minecraft.client.renderer.entity.VindicatorRenderer;
import net.minecraft.client.renderer.entity.PiglinBruteRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = SAOMobsMod.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientModEvents {
    @SubscribeEvent
    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(FrenzyBoarModel.LAYER_LOCATION, FrenzyBoarModel::createBodyLayer);
        event.registerLayerDefinition(GleamEyesModel.LAYER_LOCATION, GleamEyesModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.FRENZY_BOAR.get(), FrenzyBoarRenderer::new);
        event.registerEntityRenderer(ModEntities.GLEAM_EYES.get(), GleamEyesRenderer::new);
        event.registerEntityRenderer(ModEntities.KOBOLD_SENTINEL.get(), context -> new VindicatorRenderer(context));
        event.registerEntityRenderer(ModEntities.ILLFANG_LORD.get(), context -> new PiglinBruteRenderer(context));
    }
}
