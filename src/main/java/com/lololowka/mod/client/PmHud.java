package com.lololowka.mod.client;

import com.lololowka.mod.LololowkaMod;
import net.minecraft.Util;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.neoforged.neoforge.client.event.ScreenEvent;

import java.util.Iterator;

public class PmHud {
    public static final ResourceLocation ICON =
            ResourceLocation.fromNamespaceAndPath(LololowkaMod.MODID, "textures/gui/pm_icon.png");

    private static final long LIFE = 2600;     // total popup lifetime (ms)
    private static final long FADE_IN = 380;
    private static final long FADE_OUT = 700;

    private static int argb(int a, int r, int g, int b) {
        return (Mth.clamp(a, 0, 255) << 24) | (r << 16) | (g << 8) | b;
    }

    /** Top-left "+N PM" popups: slide in with a little pop, hold, then float up and fade. */
    public static void renderPopups(GuiGraphics g, DeltaTracker dt) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.options.hideGui || mc.player == null || ClientPm.POPUPS.isEmpty()) return;
        Font font = mc.font;
        long now = Util.getMillis();
        int slot = 0;

        Iterator<ClientPm.Popup> it = ClientPm.POPUPS.iterator();
        while (it.hasNext()) {
            ClientPm.Popup p = it.next();
            long age = now - p.start;
            if (age > LIFE) { it.remove(); continue; }

            float in = Mth.clamp(age / (float) FADE_IN, 0f, 1f);
            float easeIn = 1f - (float) Math.pow(1f - in, 3);
            float out = Mth.clamp((age - (LIFE - FADE_OUT)) / (float) FADE_OUT, 0f, 1f);
            float alpha = easeIn * (1f - out);

            float target = 10 + slot * 24;
            if (p.y < 0) p.y = target;
            p.y += (target - p.y) * Math.min(1f, 0.25f * dt.getRealtimeDeltaTicks());
            slot++;

            float x = 8 + (1f - easeIn) * -80f;
            float y = p.y - out * 12f;
            float scale = 1f + 0.12f * (float) Math.sin(in * Math.PI);

            String text = "+" + p.amount + " PM";
            int w = 30 + font.width(text);
            int a = (int) (alpha * 255);
            if (a < 6) continue;

            g.pose().pushPose();
            g.pose().translate(x, y, 0);
            g.pose().scale(scale, scale, 1f);

            g.fill(0, 0, w, 20, argb((int) (alpha * 170), 14, 14, 22));
            g.fill(0, 0, 2, 20, argb(a, 255, 196, 60));
            g.fill(2, 19, w, 20, argb((int) (alpha * 90), 255, 196, 60));

            g.setColor(1f, 1f, 1f, alpha);
            g.blit(ICON, 5, 2, 0, 0, 16, 16, 16, 16);
            g.setColor(1f, 1f, 1f, 1f);

            g.drawString(font, text, 26, 6, argb(a, 255, 224, 120), true);
            g.pose().popPose();
        }
    }

    /** PM bar drawn just above the survival inventory window. */
    public static void renderInventoryCounter(ScreenEvent.Render.Post e) {
        if (!(e.getScreen() instanceof InventoryScreen s)) return;
        GuiGraphics g = e.getGuiGraphics();
        Font font = Minecraft.getInstance().font;

        int x = s.getGuiLeft();
        int w = s.getXSize();
        int y = Math.max(2, s.getGuiTop() - 24);

        g.fill(x - 1, y - 1, x + w + 1, y + 21, 0xFFD4A03A);
        g.fill(x, y, x + w, y + 20, 0xF0141420);
        g.blit(ICON, x + 4, y + 2, 0, 0, 16, 16, 16, 16);
        g.drawString(font, Component.translatable("gui.lololowka.pm_label"), x + 24, y + 6, 0xFFB8A878, false);
        String n = String.valueOf(ClientPm.shown());
        g.drawString(font, n, x + w - 6 - font.width(n), y + 6, 0xFFFFDE70, true);
    }
}
