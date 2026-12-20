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
                            .sized(0.75F, 1.95F)
                            .build("kobold_sentinel"));

    public static final DeferredHolder<EntityType<?>, EntityType<IllfangKoboldLordEntity>> ILLFANG_LORD =
            ENTITY_TYPES.register("illfang_lord", () ->
                    EntityType.Builder.of(IllfangKoboldLordEntity::new, MobCategory.MONSTER)
                            .sized(1.15F, 2.75F)
                            .fireImmune()
                            .build("illfang_lord"));

    public static final DeferredHolder<EntityType<?>, EntityType<DungeonBeetleEntity>> DUNGEON_BEETLE =
            ENTITY_TYPES.register("dungeon_beetle", () ->
                    EntityType.Builder.of(DungeonBeetleEntity::new, MobCategory.MONSTER)
                            .sized(1.35F, 1.1F)
                            .build("dungeon_beetle"));

    public static final DeferredHolder<EntityType<?>, EntityType<SkullReaperEntity>> SKULL_REAPER =
            ENTITY_TYPES.register("skull_reaper", () ->
                    EntityType.Builder.of(SkullReaperEntity::new, MobCategory.MONSTER)
                            .sized(1.9F, 4.6F)
                            .fireImmune()
                            .build("skull_reaper"));

    public static final DeferredHolder<EntityType<?>, EntityType<DirewolfEntity>> DIREWOLF =
            ENTITY_TYPES.register("direwolf", () ->
                    EntityType.Builder.of(DirewolfEntity::new, MobCategory.MONSTER)
                            .sized(0.95F, 1.05F)
                            .build("direwolf"));

    public static final DeferredHolder<EntityType<?>, EntityType<RedEliteKoboldEntity>> RED_ELITE_KOBOLD =
            ENTITY_TYPES.register("red_elite_kobold", () ->
                    EntityType.Builder.of(RedEliteKoboldEntity::new, MobCategory.MONSTER)
                            .sized(0.95F, 2.3F)
                            .fireImmune()
                            .build("red_elite_kobold"));

    public static final DeferredHolder<EntityType<?>, EntityType<NepenthesEntity>> NEPENTHES =
            ENTITY_TYPES.register("nepenthes", () ->
                    EntityType.Builder.of(NepenthesEntity::new, MobCategory.MONSTER)
                            .sized(1.0F, 2.2F)
                            .build("nepenthes"));
}
