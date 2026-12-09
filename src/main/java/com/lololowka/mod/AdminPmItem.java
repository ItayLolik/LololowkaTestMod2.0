package com.lololowka.mod;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/** Admin only: right-click gives +1 PM. Only players with permission level 2+ (ops) can use it. */
public class AdminPmItem extends Item {
    public AdminPmItem(Properties props) {
        super(props);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide && player instanceof ServerPlayer sp) {
            if (!sp.createCommandSourceStack().hasPermission(2)) {
                sp.displayClientMessage(Component.translatable("message.lololowka.admin_only"), true);
                return InteractionResultHolder.fail(stack);
            }
            PmManager.add(sp, 1);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }

    @Override
    public boolean isFoil(ItemStack stack) {
        return true;
    }
}
