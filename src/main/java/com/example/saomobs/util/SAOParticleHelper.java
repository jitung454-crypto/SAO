package com.example.saomobs.util;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;

public class SAOParticleHelper {
    /**
     * Triggers the iconic Sword Art Online polygon shatter burst when an enemy dies.
     */
    public static void triggerShatterDeath(LivingEntity entity) {
        if (entity.level() instanceof ServerLevel serverLevel) {
            double x = entity.getX();
            double y = entity.getY() + entity.getBbHeight() * 0.5D;
            double z = entity.getZ();

            // Glowing blue/white crystalline shards
            serverLevel.sendParticles(ParticleTypes.END_ROD, x, y, z, 35, 0.45D, 0.65D, 0.45D, 0.14D);
            serverLevel.sendParticles(ParticleTypes.ENCHANTED_HIT, x, y, z, 40, 0.55D, 0.75D, 0.55D, 0.18D);
            serverLevel.sendParticles(ParticleTypes.SNOWFLAKE, x, y, z, 25, 0.5D, 0.6D, 0.5D, 0.10D);

            // Glass-shatter audio cue
            serverLevel.playSound(null, entity.blockPosition(), SoundEvents.GLASS_BREAK, SoundSource.HOSTILE, 1.4F, 1.15F);
        }
    }
}
