package com.example.saomobs.entity;

import com.example.saomobs.SAOMobsMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(Registries.ENTITY_TYPE, SAOMobsMod.MODID);

    public static final DeferredHolder<EntityType<?>, EntityType<FrenzyBoarEntity>> FRENZY_BOAR =
            ENTITY_TYPES.register("frenzy_boar", () ->
                    EntityType.Builder.of(FrenzyBoarEntity::new, MobCategory.MONSTER)
                            .sized(1.2F, 1.0F)
                            .build("frenzy_boar"));

    public static final DeferredHolder<EntityType<?>, EntityType<GleamEyesEntity>> GLEAM_EYES =
            ENTITY_TYPES.register("gleam_eyes", () ->
                    EntityType.Builder.of(GleamEyesEntity::new, MobCategory.MONSTER)
                            .sized(1.8F, 4.2F)
                            .fireImmune()
                            .build("gleam_eyes"));

    public static final DeferredHolder<EntityType<?>, EntityType<KoboldSentinelEntity>> KOBOLD_SENTINEL =
            ENTITY_TYPES.register("kobold_sentinel", () ->
                    EntityType.Builder.of(KoboldSentinelEntity::new, MobCategory.MONSTER)
                            .sized(0.7F, 1.95F)
                            .build("kobold_sentinel"));

    public static final DeferredHolder<EntityType<?>, EntityType<IllfangKoboldLordEntity>> ILLFANG_LORD =
            ENTITY_TYPES.register("illfang_lord", () ->
                    EntityType.Builder.of(IllfangKoboldLordEntity::new, MobCategory.MONSTER)
                            .sized(1.1F, 2.7F)
                            .fireImmune()
                            .build("illfang_lord"));
}
