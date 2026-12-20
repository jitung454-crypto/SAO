package com.example.saomobs.client;

import com.example.saomobs.SAOMobsMod;
import com.example.saomobs.client.model.DirewolfModel;
import com.example.saomobs.client.model.DungeonBeetleModel;
import com.example.saomobs.client.model.FrenzyBoarModel;
import com.example.saomobs.client.model.GleamEyesModel;
import com.example.saomobs.client.model.KoboldModel;
import com.example.saomobs.client.model.NepenthesModel;
import com.example.saomobs.client.model.SkullReaperModel;
import com.example.saomobs.client.renderer.DirewolfRenderer;
import com.example.saomobs.client.renderer.DungeonBeetleRenderer;
import com.example.saomobs.client.renderer.FrenzyBoarRenderer;
import com.example.saomobs.client.renderer.GleamEyesRenderer;
import com.example.saomobs.client.renderer.NepenthesRenderer;
import com.example.saomobs.client.renderer.SkullReaperRenderer;
import com.example.saomobs.entity.IllfangKoboldLordEntity;
import com.example.saomobs.entity.KoboldSentinelEntity;
import com.example.saomobs.entity.ModEntities;
import com.example.saomobs.entity.RedEliteKoboldEntity;
import net.minecraft.client.renderer.entity.MobRenderer;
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
    private static final ResourceLocation RED_ELITE_TEXTURE =
            ResourceLocation.fromNamespaceAndPath(SAOMobsMod.MODID, "textures/entity/red_elite_kobold.png");

    @SubscribeEvent
    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(FrenzyBoarModel.LAYER_LOCATION, FrenzyBoarModel::createBodyLayer);
        event.registerLayerDefinition(GleamEyesModel.LAYER_LOCATION, GleamEyesModel::createBodyLayer);
        event.registerLayerDefinition(KoboldModel.SENTINEL_LAYER, () -> KoboldModel.createBodyLayer(0.0F));
        event.registerLayerDefinition(KoboldModel.ILLFANG_LAYER, () -> KoboldModel.createBodyLayer(0.25F));
        event.registerLayerDefinition(KoboldModel.RED_ELITE_LAYER, () -> KoboldModel.createBodyLayer(0.15F));
        event.registerLayerDefinition(DungeonBeetleModel.LAYER_LOCATION, DungeonBeetleModel::createBodyLayer);
        event.registerLayerDefinition(SkullReaperModel.LAYER_LOCATION, SkullReaperModel::createBodyLayer);
        event.registerLayerDefinition(DirewolfModel.LAYER_LOCATION, DirewolfModel::createBodyLayer);
        event.registerLayerDefinition(NepenthesModel.LAYER_LOCATION, NepenthesModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.FRENZY_BOAR.get(), FrenzyBoarRenderer::new);
        event.registerEntityRenderer(ModEntities.GLEAM_EYES.get(), GleamEyesRenderer::new);
        event.registerEntityRenderer(ModEntities.DUNGEON_BEETLE.get(), DungeonBeetleRenderer::new);
        event.registerEntityRenderer(ModEntities.SKULL_REAPER.get(), SkullReaperRenderer::new);
        event.registerEntityRenderer(ModEntities.DIREWOLF.get(), DirewolfRenderer::new);
        event.registerEntityRenderer(ModEntities.NEPENTHES.get(), NepenthesRenderer::new);

        event.registerEntityRenderer(ModEntities.KOBOLD_SENTINEL.get(), context ->
                new MobRenderer<KoboldSentinelEntity, KoboldModel<KoboldSentinelEntity>>(
                        context, new KoboldModel<>(context.bakeLayer(KoboldModel.SENTINEL_LAYER)), 0.55F) {
                    @Override
                    public ResourceLocation getTextureLocation(KoboldSentinelEntity entity) {
                        return KOBOLD_TEXTURE;
                    }
                });

        event.registerEntityRenderer(ModEntities.ILLFANG_LORD.get(), context ->
                new MobRenderer<IllfangKoboldLordEntity, KoboldModel<IllfangKoboldLordEntity>>(
                        context, new KoboldModel<>(context.bakeLayer(KoboldModel.ILLFANG_LAYER)), 0.75F) {
                    @Override
                    public ResourceLocation getTextureLocation(IllfangKoboldLordEntity entity) {
                        return ILLFANG_TEXTURE;
                    }
                });

        event.registerEntityRenderer(ModEntities.RED_ELITE_KOBOLD.get(), context ->
                new MobRenderer<RedEliteKoboldEntity, KoboldModel<RedEliteKoboldEntity>>(
                        context, new KoboldModel<>(context.bakeLayer(KoboldModel.RED_ELITE_LAYER)), 0.65F) {
                    @Override
                    public ResourceLocation getTextureLocation(RedEliteKoboldEntity entity) {
                        return RED_ELITE_TEXTURE;
                    }
                });
    }
}
