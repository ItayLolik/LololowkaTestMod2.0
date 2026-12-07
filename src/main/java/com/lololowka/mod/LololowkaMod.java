package com.lololowka.mod;

import com.lololowka.mod.net.Networking;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(LololowkaMod.MODID)
public class LololowkaMod {
    public static final String MODID = "lololowka";

    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MAIN_TAB =
            TABS.register("main", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.lololowka"))
                    .icon(() -> ModItems.PERSIK.get().getDefaultInstance())
                    .displayItems((params, output) -> {
                        output.accept(ModItems.ADVENTURERS_SWORD.get());
                        output.accept(ModItems.PERSIK.get());
                    })
                    .build());

    public LololowkaMod(IEventBus modBus) {
        ModItems.ITEMS.register(modBus);
        ModEntities.ENTITIES.register(modBus);
        ModAttachments.ATTACHMENTS.register(modBus);
        TABS.register(modBus);

        modBus.addListener(Networking::register);
        modBus.addListener((EntityAttributeCreationEvent e) ->
                e.put(ModEntities.PERSIK.get(), PersikEntity.createAttributes().build()));

        NeoForge.EVENT_BUS.addListener(ModEvents::onEntityJoin);
        NeoForge.EVENT_BUS.addListener(ModEvents::onEntityTick);
        NeoForge.EVENT_BUS.addListener(ModEvents::onDeath);
        NeoForge.EVENT_BUS.addListener(ModEvents::onLogin);
        NeoForge.EVENT_BUS.addListener(ModEvents::onRespawn);
    }
}
