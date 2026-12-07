package com.lololowka.mod.client;

import com.lololowka.mod.net.Payloads;
import net.minecraft.Util;
import net.minecraft.client.Minecraft;

import java.util.ArrayList;
import java.util.List;

/** Client-side copy of the player's PM, plus the active "+N PM" popups. */
public class ClientPm {
    public static int pm = 0;
    public static int tier = 1;
    private static float shown = -1f;

    public static class Popup {
        public final int amount;
        public final long start = Util.getMillis();
        public float y = -1f;
        Popup(int amount) { this.amount = amount; }
    }

    public static final List<Popup> POPUPS = new ArrayList<>();

    public static void onSync(Payloads.Sync p) {
        pm = p.pm();
        tier = p.tier();
        if (p.gained() > 0) {
            POPUPS.add(new Popup(p.gained()));
            if (POPUPS.size() > 5) POPUPS.remove(0);
        }
        if (Minecraft.getInstance().screen instanceof ShopScreen s) s.refresh();
    }

    /** Smoothly counting number for display. */
    public static int shown() {
        if (shown < 0) shown = pm;
        shown += (pm - shown) * 0.15f;
        if (Math.abs(pm - shown) < 0.5f) shown = pm;
        return Math.round(shown);
    }
}
