package com.lololowka.mod.client;

import com.lololowka.mod.LololowkaMod;
import com.lololowka.mod.ModEntities;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.event.ScreenEvent;
import net.neoforged.neoforge.common.NeoForge;

@Mod(value = LololowkaMod.MODID, dist = Dist.CLIENT)
public class LololowkaClient {
    public LololowkaClient(IEventBus modBus) {
        modBus.addListener((EntityRenderersEvent.RegisterRenderers e) ->
                e.registerEntityRenderer(ModEntities.PERSIK.get(), PersikRenderer::new));
        modBus.addListener((EntityRenderersEvent.RegisterRenderers e) ->
                e.registerEntityRenderer(ModEntities.SENTINEL.get(), SentinelRenderer::new));
        modBus.addListener((EntityRenderersEvent.RegisterLayerDefinitions e) ->
                e.registerLayerDefinition(PersikRenderer.LAYER, PersikModel::createBodyLayer));
        modBus.addListener((RegisterGuiLayersEvent e) ->
                e.registerAboveAll(ResourceLocation.fromNamespaceAndPath(LololowkaMod.MODID, "pm_popups"),
                        PmHud::renderPopups));
        NeoForge.EVENT_BUS.addListener((ScreenEvent.Render.Post e) -> PmHud.renderInventoryCounter(e));
    }
}
