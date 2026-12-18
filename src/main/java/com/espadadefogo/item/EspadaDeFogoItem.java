package com.espadadefogo.item;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tiers;

public class EspadaDeFogoItem extends SwordItem {
    private static final int FIRE_DURATION_SECONDS = 5;

    public EspadaDeFogoItem(Properties properties) {
        super(Tiers.NETHERITE, 3, -2.4F, properties);
    }

    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        boolean result = super.hurtEnemy(stack, target, attacker);

        if (!attacker.level().isClientSide && target.isAlive()) {
            target.setSecondsOnFire(FIRE_DURATION_SECONDS);

            if (attacker.level() instanceof ServerLevel serverLevel) {
                serverLevel.sendParticles(
                        ParticleTypes.FLAME,
                        target.getX(),
                        target.getY() + target.getBbHeight() * 0.5,
                        target.getZ(),
                        12,
                        0.25,
                        0.35,
                        0.25,
                        0.02
                );
            }
        }

        return result;
    }
}
