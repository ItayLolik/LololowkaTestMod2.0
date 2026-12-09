package com.lololowka.mod;

import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.common.SimpleTier;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(LololowkaMod.MODID);

    // ---- materials ----
    public static final DeferredItem<Item> MATERIYUM_INGOT = ITEMS.register("materiyum_ingot",
            () -> new Item(new Item.Properties().rarity(Rarity.EPIC)));

    // ---- sword tiers (0 wood -> 5 Materiyum) ----
    public static final SimpleTier TIER_WOOD = new SimpleTier(BlockTags.INCORRECT_FOR_WOODEN_TOOL, 160, 2.0f, 0.0f, 15,
            () -> Ingredient.of(ItemTags.PLANKS));
    public static final SimpleTier TIER_STONE = new SimpleTier(BlockTags.INCORRECT_FOR_STONE_TOOL, 320, 4.0f, 1.0f, 8,
            () -> Ingredient.of(Items.COBBLESTONE));
    public static final SimpleTier TIER_IRON = new SimpleTier(BlockTags.INCORRECT_FOR_IRON_TOOL, 640, 6.0f, 2.0f, 14,
            () -> Ingredient.of(Items.IRON_INGOT));
    public static final SimpleTier TIER_DIAMOND = new SimpleTier(BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 1561, 8.0f, 3.0f, 10,
            () -> Ingredient.of(Items.DIAMOND));
    public static final SimpleTier TIER_NETHERITE = new SimpleTier(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 2400, 9.0f, 4.0f, 15,
            () -> Ingredient.of(Items.NETHERITE_INGOT));
    public static final SimpleTier TIER_MATERIYUM = new SimpleTier(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 3500, 10.0f, 5.0f, 20,
            () -> Ingredient.of(MATERIYUM_INGOT.get()));

    private static DeferredItem<Item> sword(String id, SimpleTier tier, int level, Rarity rarity) {
        return ITEMS.register(id, () -> {
            Item.Properties p = new Item.Properties().rarity(rarity)
                    .attributes(SwordItem.createAttributes(tier, 3, -2.4f));
            if (level >= 4) p.fireResistant();
            return new AdventurersSwordItem(tier, p, level);
        });
    }

    public static final DeferredItem<Item> ADVENTURERS_SWORD = sword("adventurers_sword", TIER_WOOD, 0, Rarity.UNCOMMON);
    public static final DeferredItem<Item> ADVENTURERS_SWORD_STONE = sword("adventurers_sword_stone", TIER_STONE, 1, Rarity.UNCOMMON);
    public static final DeferredItem<Item> ADVENTURERS_SWORD_IRON = sword("adventurers_sword_iron", TIER_IRON, 2, Rarity.RARE);
    public static final DeferredItem<Item> ADVENTURERS_SWORD_DIAMOND = sword("adventurers_sword_diamond", TIER_DIAMOND, 3, Rarity.RARE);
    public static final DeferredItem<Item> ADVENTURERS_SWORD_NETHERITE = sword("adventurers_sword_netherite", TIER_NETHERITE, 4, Rarity.EPIC);
    public static final DeferredItem<Item> ADVENTURERS_SWORD_MATERIYUM = sword("adventurers_sword_materiyum", TIER_MATERIYUM, 5, Rarity.EPIC);

    // ---- upgrade boxes (smithing templates) ----
    private static DeferredItem<Item> box(String id, int tier, Rarity rarity) {
        return ITEMS.register(id, () -> new UpgradeBoxItem(new Item.Properties().stacksTo(16).rarity(rarity), tier));
    }

    public static final DeferredItem<Item> UPGRADE_BOX_STONE = box("upgrade_box_stone", 1, Rarity.UNCOMMON);
    public static final DeferredItem<Item> UPGRADE_BOX_IRON = box("upgrade_box_iron", 2, Rarity.UNCOMMON);
    public static final DeferredItem<Item> UPGRADE_BOX_DIAMOND = box("upgrade_box_diamond", 3, Rarity.RARE);
    public static final DeferredItem<Item> UPGRADE_BOX_NETHERITE = box("upgrade_box_netherite", 4, Rarity.EPIC);
    public static final DeferredItem<Item> UPGRADE_BOX_MATERIYUM = box("upgrade_box_materiyum", 5, Rarity.EPIC);

    /** Right-click: summons / calls your P.E.R.S.I.K pet. */
    public static final DeferredItem<Item> PERSIK = ITEMS.register("persik",
            () -> new PersikItem(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));

    /** Admin only: +1 PM on use. */
    public static final DeferredItem<Item> PM_TOKEN = ITEMS.register("pm_token",
            () -> new AdminPmItem(new Item.Properties().rarity(Rarity.EPIC)));

    // ---- block items ----
    public static final DeferredItem<Item> RUNE_STONE = ITEMS.register("rune_stone",
            () -> new BlockItem(ModBlocks.RUNE_STONE.get(), new Item.Properties()));
    public static final DeferredItem<Item> RUNE_DISPLAY = ITEMS.register("rune_display",
            () -> new BlockItem(ModBlocks.RUNE_DISPLAY.get(), new Item.Properties()));
    public static final DeferredItem<Item> RUNE_SEAL = ITEMS.register("rune_seal",
            () -> new BlockItem(ModBlocks.RUNE_SEAL.get(), new Item.Properties()));

    public static final DeferredItem<Item> SENTINEL_SPAWN_EGG = ITEMS.register("sentinel_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntities.SENTINEL, 0x0b1a4a, 0x3ad0ff, new Item.Properties()));
}
