package com.lololowka.mod;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

import java.util.List;

/** P.E.R.S.I.K (Raya Prime): right-click to summon your flying pet, or call it back to you. */
public class PersikItem extends Item {
    public PersikItem(Properties props) {
        super(props);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (level instanceof ServerLevel sl) {
            var mine = sl.getEntities(ModEntities.PERSIK.get(), e -> e.isOwnedBy(player));
            if (!mine.isEmpty()) {
                for (PersikEntity p : mine) {
                    p.moveTo(player.getX(), player.getY() + 1.0, player.getZ());
                    p.getNavigation().stop();
                }
                player.displayClientMessage(Component.translatable("message.lololowka.persik_called"), true);
            } else {
                PersikEntity p = ModEntities.PERSIK.get().create(sl);
                if (p != null) {
                    p.moveTo(player.getX(), player.getY() + 1.0, player.getZ(), player.getYRot(), 0f);
                    p.tame(player);
                    p.setPersistenceRequired();
                    sl.addFreshEntity(p);
                    player.displayClientMessage(Component.translatable("message.lololowka.persik_summoned"), true);
                }
            }
            level.playSound(null, player.blockPosition(), SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.PLAYERS, 1f, 1.4f);
        }
        player.getCooldowns().addCooldown(this, 40);
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }

    @Override
    public boolean isFoil(ItemStack stack) {
        return true;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext ctx, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("item.lololowka.persik.desc").withStyle(ChatFormatting.LIGHT_PURPLE));
    }
}
