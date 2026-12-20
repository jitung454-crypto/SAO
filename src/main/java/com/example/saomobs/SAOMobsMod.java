package com.example.saomobs;

import com.example.saomobs.entity.DirewolfEntity;
import com.example.saomobs.entity.DungeonBeetleEntity;
import com.example.saomobs.entity.FrenzyBoarEntity;
import com.example.saomobs.entity.GleamEyesEntity;
import com.example.saomobs.entity.IllfangKoboldLordEntity;
import com.example.saomobs.entity.KoboldSentinelEntity;
import com.example.saomobs.entity.ModEntities;
import com.example.saomobs.entity.NepenthesEntity;
import com.example.saomobs.entity.RedEliteKoboldEntity;
import com.example.saomobs.entity.SkullReaperEntity;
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
        event.put(ModEntities.DUNGEON_BEETLE.get(), DungeonBeetleEntity.createAttributes().build());
        event.put(ModEntities.SKULL_REAPER.get(), SkullReaperEntity.createAttributes().build());
        event.put(ModEntities.DIREWOLF.get(), DirewolfEntity.createAttributes().build());
        event.put(ModEntities.RED_ELITE_KOBOLD.get(), RedEliteKoboldEntity.createAttributes().build());
        event.put(ModEntities.NEPENTHES.get(), NepenthesEntity.createAttributes().build());
    }
}
