package com.lololowka.mod;

import com.lololowka.mod.net.Payloads;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.network.PacketDistributor;

public class PmManager {
    public static final int MAX_TIER = 4;
    /** Cost to upgrade FROM tier 1, 2, 3. */
    private static final int[] UPGRADE_COST = {150, 600, 2000};

    public static int getPm(Player p) { return p.getData(ModAttachments.PM.get()); }
    public static int getTier(Player p) { return p.getData(ModAttachments.SHOP_TIER.get()); }

    public static int upgradeCost(int currentTier) {
        return currentTier >= MAX_TIER ? -1 : UPGRADE_COST[currentTier - 1];
    }

    public static void add(ServerPlayer p, int amount) {
        p.setData(ModAttachments.PM.get(), getPm(p) + amount);
        sync(p, amount);
    }

    public static boolean spend(ServerPlayer p, int cost) {
        int pm = getPm(p);
        if (cost < 0 || pm < cost) return false;
        p.setData(ModAttachments.PM.get(), pm - cost);
        sync(p, 0);
        return true;
    }

    public static void upgrade(ServerPlayer p) {
        int tier = getTier(p);
        int cost = upgradeCost(tier);
        if (cost < 0) return;
        if (spend(p, cost)) {
            p.setData(ModAttachments.SHOP_TIER.get(), tier + 1);
            sync(p, 0);
        }
    }

    public static void sync(ServerPlayer p, int gained) {
        PacketDistributor.sendToPlayer(p, new Payloads.Sync(getPm(p), getTier(p), gained));
    }
}
