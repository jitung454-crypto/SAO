package com.example.saomobs;

import com.example.saomobs.entity.FrenzyBoarEntity;
import com.example.saomobs.entity.GleamEyesEntity;
import com.example.saomobs.entity.IllfangKoboldLordEntity;
import com.example.saomobs.entity.KoboldSentinelEntity;
import com.example.saomobs.entity.ModEntities;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;

@Mod(SAOMobsMod.MODID)
public class SAOMobsMod {
    public static final String MODID = "saomobs";

    public SAOMobsMod(IEventBus modEventBus) {
        ModEntities.ENTITY_TYPES.register(modEventBus);
        modEventBus.addListener(this::registerAttributes);
    }

    private void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.FRENZY_BOAR.get(), FrenzyBoarEntity.createAttributes().build());
        event.put(ModEntities.GLEAM_EYES.get(), GleamEyesEntity.createAttributes().build());
        event.put(ModEntities.KOBOLD_SENTINEL.get(), KoboldSentinelEntity.createAttributes().build());
        event.put(ModEntities.ILLFANG_LORD.get(), IllfangKoboldLordEntity.createAttributes().build());
    }
}
