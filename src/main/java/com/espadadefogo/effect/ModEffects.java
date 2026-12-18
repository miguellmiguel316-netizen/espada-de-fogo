package com.espadadefogo.effect;

import com.espadadefogo.EspadaDeFogoMod;
import net.minecraft.world.effect.MobEffect;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModEffects {
    public static final int QUEIMADURA_DURATION_TICKS = 5 * 20;

    public static final DeferredRegister<MobEffect> MOB_EFFECTS =
            DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, EspadaDeFogoMod.MOD_ID);

    public static final RegistryObject<MobEffect> QUEIMADURA = MOB_EFFECTS.register(
            "queimadura",
            QueimaduraEffect::new
    );

    private ModEffects() {
    }

    public static void register(IEventBus eventBus) {
        MOB_EFFECTS.register(eventBus);
    }
}
