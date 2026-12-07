package com.lololowka.mod.net;

import com.lololowka.mod.PmManager;
import com.lololowka.mod.ShopCatalog;
import com.lololowka.mod.client.ClientPayloads;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

public class Networking {
    public static void register(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar r = event.registrar("1");

        r.playToClient(Payloads.Sync.TYPE, Payloads.Sync.CODEC,
                (p, ctx) -> ctx.enqueueWork(() -> ClientPayloads.onSync(p)));
        r.playToClient(Payloads.OpenShop.TYPE, Payloads.OpenShop.CODEC,
                (p, ctx) -> ctx.enqueueWork(() -> ClientPayloads.onOpenShop()));

        r.playToServer(Payloads.Buy.TYPE, Payloads.Buy.CODEC,
                (p, ctx) -> ctx.enqueueWork(() -> buy((ServerPlayer) ctx.player(), p.index())));
        r.playToServer(Payloads.Upgrade.TYPE, Payloads.Upgrade.CODEC,
                (p, ctx) -> ctx.enqueueWork(() -> PmManager.upgrade((ServerPlayer) ctx.player())));
    }

    private static void buy(ServerPlayer player, int index) {
        if (index < 0 || index >= ShopCatalog.ENTRIES.size()) return;
        ShopCatalog.Entry entry = ShopCatalog.ENTRIES.get(index);
        if (entry.tier() > PmManager.getTier(player)) return;
        if (!PmManager.spend(player, entry.price())) return;
        player.getInventory().placeItemBackInInventory(entry.stack().get());
        player.level().playSound(null, player.blockPosition(),
                SoundEvents.EXPERIENCE_ORB_PICKUP, SoundSource.PLAYERS, 0.6f, 1.4f);
    }
}
