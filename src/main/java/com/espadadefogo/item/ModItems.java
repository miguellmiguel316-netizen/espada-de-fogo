package com.espadadefogo.item;

import com.espadadefogo.EspadaDeFogoMod;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.eventbus.api.IEventBus;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, EspadaDeFogoMod.MOD_ID);

    public static final RegistryObject<Item> ESPADA_DE_FOGO = ITEMS.register(
            "espada_de_fogo",
            () -> new EspadaDeFogoItem(new Item.Properties()
                    .durability(1000)
                    .rarity(Rarity.UNCOMMON)
                    .fireResistant())
    );

    private ModItems() {
    }

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
