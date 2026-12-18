package com.espadadefogo.effect;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;

public final class QueimaduraEffect extends MobEffect {
    private static final int DAMAGE_INTERVAL_TICKS = 40;
    private static final float DAMAGE_PER_INTERVAL = 2.0F;

    public QueimaduraEffect() {
        super(MobEffectCategory.HARMFUL, 0xE85D26);
    }

    @Override
    public boolean isDurationEffectTick(int duration, int amplifier) {
        // MobEffectInstance checks before decrementing. With the 100-tick
        // duration applied by the sword, this pulses after 40 and 80 ticks.
        int elapsedTicks = ModEffects.QUEIMADURA_DURATION_TICKS - duration;
        return duration > 0
                && elapsedTicks > 0
                && elapsedTicks % DAMAGE_INTERVAL_TICKS == 0;
    }

    @Override
    public void applyEffectTick(LivingEntity entity, int amplifier) {
        if (entity.level().isClientSide || !entity.isAlive()) {
            return;
        }

        entity.hurt(entity.damageSources().magic(), DAMAGE_PER_INTERVAL);

        if (entity.level() instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(
                    ParticleTypes.SMOKE,
                    entity.getX(),
                    entity.getY() + entity.getBbHeight() * 0.6,
                    entity.getZ(),
                    2,
                    0.15,
                    0.25,
                    0.15,
                    0.01
            );
        }
    }
}
