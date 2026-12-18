package com.espadadefogo;

import com.espadadefogo.effect.ModEffects;
import com.espadadefogo.item.ModItems;
import com.espadadefogo.tab.ModCreativeTabs;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(EspadaDeFogoMod.MOD_ID)
public final class EspadaDeFogoMod {
    public static final String MOD_ID = "espadadefogo";

    public EspadaDeFogoMod() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModEffects.register(modEventBus);
        ModItems.register(modEventBus);
        ModCreativeTabs.register(modEventBus);
    }
}
