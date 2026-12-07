package com.lololowka.mod.client;

import com.lololowka.mod.PmManager;
import com.lololowka.mod.ShopCatalog;
import com.lololowka.mod.net.Payloads;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.ArrayList;
import java.util.List;

/** Raya Prime's shop. Purchases are validated on the server. */
public class ShopScreen extends Screen {
    private static final int W = 288, H = 176, PER_PAGE = 8, BTN_W = 136, BTN_H = 22;

    private record Cell(int x, int y, ShopCatalog.Entry entry) {}

    private final List<Integer> available = new ArrayList<>();
    private final List<Cell> cells = new ArrayList<>();
    private int page = 0, left, top;

    public ShopScreen() {
        super(Component.translatable("gui.lololowka.shop_title"));
    }

    public void refresh() {
        this.rebuildWidgets();
    }

    @Override
    protected void init() {
        left = (width - W) / 2;
        top = (height - H) / 2;
        available.clear();
        cells.clear();
        for (int i = 0; i < ShopCatalog.ENTRIES.size(); i++) {
            if (ShopCatalog.ENTRIES.get(i).tier() <= ClientPm.tier) available.add(i);
        }
        int pages = pageCount();
        page = Math.min(page, pages - 1);

        for (int i = 0; i < PER_PAGE; i++) {
            int n = page * PER_PAGE + i;
            if (n >= available.size()) break;
            int globalIndex = available.get(n);
            ShopCatalog.Entry entry = ShopCatalog.ENTRIES.get(globalIndex);
            int x = left + 6 + (i % 2) * (BTN_W + 4);
            int y = top + 36 + (i / 2) * (BTN_H + 2);
            Button b = Button.builder(Component.empty(),
                            btn -> PacketDistributor.sendToServer(new Payloads.Buy(globalIndex)))
                    .bounds(x, y, BTN_W, BTN_H).build();
            b.active = ClientPm.pm >= entry.price();
            addRenderableWidget(b);
            cells.add(new Cell(x, y, entry));
        }

        int by = top + H - 28;
        Button prev = Button.builder(Component.literal("<"), b -> { page--; rebuildWidgets(); })
                .bounds(left + 6, by, 40, 20).build();
        prev.active = page > 0;
        addRenderableWidget(prev);

        Button next = Button.builder(Component.literal(">"), b -> { page++; rebuildWidgets(); })
                .bounds(left + W - 46, by, 40, 20).build();
        next.active = page < pages - 1;
        addRenderableWidget(next);

        int cost = PmManager.upgradeCost(ClientPm.tier);
        Component label = cost < 0
                ? Component.translatable("gui.lololowka.max_tier")
                : Component.translatable("gui.lololowka.upgrade", ClientPm.tier + 1, cost);
        Button up = Button.builder(label, b -> PacketDistributor.sendToServer(Payloads.Upgrade.INSTANCE))
                .bounds(left + 52, by, W - 104, 20).build();
        up.active = cost >= 0 && ClientPm.pm >= cost;
        addRenderableWidget(up);
    }

    private int pageCount() {
        return Math.max(1, (int) Math.ceil(available.size() / (double) PER_PAGE));
    }

    @Override
    public void renderBackground(GuiGraphics g, int mx, int my, float pt) {
        super.renderBackground(g, mx, my, pt);
        g.fill(left - 2, top - 2, left + W + 2, top + H + 2, 0xFFD4A03A);
        g.fill(left, top, left + W, top + H, 0xF0101018);
    }

    @Override
    public void render(GuiGraphics g, int mx, int my, float pt) {
        super.render(g, mx, my, pt);

        g.drawString(font, title, left + 8, top + 8, 0xFFFFC83C, true);
        g.drawString(font, Component.translatable("gui.lololowka.tier_page", ClientPm.tier, page + 1, pageCount()),
                left + 8, top + 22, 0xFF8A8A9A, false);

        String pmText = String.valueOf(ClientPm.shown());
        g.blit(PmHud.ICON, left + W - 14 - font.width(pmText) - 12, top + 5, 0, 0, 16, 16, 16, 16);
        g.drawString(font, pmText, left + W - 8 - font.width(pmText), top + 10, 0xFFFFDE70, true);

        Cell hovered = null;
        for (Cell c : cells) {
            ItemStack stack = c.entry().stack().get();
            g.renderItem(stack, c.x() + 3, c.y() + 3);
            g.renderItemDecorations(font, stack, c.x() + 3, c.y() + 3);

            String name = font.plainSubstrByWidth(stack.getHoverName().getString(), 70);
            g.drawString(font, name, c.x() + 23, c.y() + 7, 0xFFFFFFFF, true);

            String price = c.entry().price() + " PM";
            int color = ClientPm.pm >= c.entry().price() ? 0xFFFFDE70 : 0xFFFF5555;
            g.drawString(font, price, c.x() + BTN_W - 4 - font.width(price), c.y() + 7, color, true);

            if (mx >= c.x() && mx < c.x() + BTN_W && my >= c.y() && my < c.y() + BTN_H) hovered = c;
        }
        if (hovered != null) g.renderTooltip(font, hovered.entry().stack().get(), mx, my);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
