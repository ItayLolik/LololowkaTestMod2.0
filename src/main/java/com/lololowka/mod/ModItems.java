package com.lololowka.mod;

import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.SimpleTier;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(LololowkaMod.MODID);

    public static final SimpleTier ADVENTURER_TIER = new SimpleTier(
            BlockTags.INCORRECT_FOR_IRON_TOOL, 1561, 8.0f, 3.0f, 14,
            () -> Ingredient.of(Items.DIAMOND));

    public static final DeferredItem<Item> ADVENTURERS_SWORD = ITEMS.register("adventurers_sword",
            () -> new AdventurersSwordItem(ADVENTURER_TIER,
                    new Item.Properties().rarity(Rarity.RARE)
                            .attributes(SwordItem.createAttributes(ADVENTURER_TIER, 3, -2.4f))));

    /** Right-click: summons / calls your P.E.R.S.I.K pet. */
    public static final DeferredItem<Item> PERSIK = ITEMS.register("persik",
            () -> new PersikItem(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));
}
