package com.lololowka.mod;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;

import java.util.List;
import java.util.function.Supplier;

/** Raya Prime's stock. An entry is available when the player's shop tier >= entry.tier. */
public class ShopCatalog {
    public record Entry(int tier, Supplier<ItemStack> stack, int price) {}

    private static Entry e(int tier, ItemLike item, int count, int price) {
        return new Entry(tier, () -> new ItemStack(item, count), price);
    }

    public static final List<Entry> ENTRIES = List.of(
            // Tier 1 - basics
            e(1, Items.OAK_LOG, 16, 8),
            e(1, Items.COBBLESTONE, 32, 6),
            e(1, Items.COAL, 8, 10),
            e(1, Items.IRON_INGOT, 4, 20),
            e(1, Items.BREAD, 8, 8),
            e(1, Items.TORCH, 16, 4),
            e(1, Items.SAND, 16, 4),
            e(1, Items.WHITE_WOOL, 8, 10),
            // Tier 2
            e(2, Items.IRON_INGOT, 16, 70),
            e(2, Items.GOLD_INGOT, 4, 40),
            e(2, Items.REDSTONE, 16, 30),
            e(2, Items.LAPIS_LAZULI, 8, 25),
            e(2, Items.COOKED_BEEF, 8, 24),
            e(2, Items.ARROW, 16, 20),
            e(2, Items.LEATHER, 6, 18),
            e(2, Items.BOOKSHELF, 1, 30),
            // Tier 3
            e(3, Items.DIAMOND, 1, 120),
            e(3, Items.ENDER_PEARL, 2, 120),
            e(3, Items.GOLDEN_APPLE, 1, 150),
            e(3, Items.EXPERIENCE_BOTTLE, 4, 100),
            e(3, Items.OBSIDIAN, 4, 60),
            e(3, Items.BLAZE_ROD, 2, 70),
            new Entry(3, () -> new ItemStack(ModItems.ADVENTURERS_SWORD.get()), 350),
            new Entry(3, () -> new ItemStack(ModItems.PERSIK.get()), 300),
            // Tier 4
            e(4, Items.DIAMOND, 4, 440),
            e(4, Items.NETHERITE_SCRAP, 2, 700),
            e(4, Items.TOTEM_OF_UNDYING, 1, 900),
            e(4, Items.ENCHANTED_GOLDEN_APPLE, 1, 1500),
            e(4, Items.SHULKER_SHELL, 2, 600),
            e(4, Items.NETHERITE_INGOT, 1, 1800),
            e(4, Items.NETHER_STAR, 1, 2500)
    );
}
