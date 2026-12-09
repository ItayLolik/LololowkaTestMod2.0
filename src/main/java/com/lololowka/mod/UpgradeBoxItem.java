package com.lololowka.mod;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;

/** Sword upgrade box (works as a smithing template). Tier 1 = stone ... 5 = Materiyum. */
public class UpgradeBoxItem extends Item {
    private final int tier;

    public UpgradeBoxItem(Properties props, int tier) {
        super(props);
        this.tier = tier;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext ctx, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("tooltip.lololowka.upgrade_box").withStyle(ChatFormatting.GRAY));
        tooltip.add(Component.translatable("tooltip.lololowka.upgrade_box." + tier).withStyle(ChatFormatting.GOLD));
    }
}
