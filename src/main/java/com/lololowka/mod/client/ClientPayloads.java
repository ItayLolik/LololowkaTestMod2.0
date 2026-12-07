package com.lololowka.mod.client;

import com.lololowka.mod.net.Payloads;
import net.minecraft.client.Minecraft;

public class ClientPayloads {
    public static void onSync(Payloads.Sync p) {
        ClientPm.onSync(p);
    }

    public static void onOpenShop() {
        Minecraft.getInstance().setScreen(new ShopScreen());
    }
}
