package com.lololowka.mod;

import net.minecraft.ChatFormatting;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

import java.util.List;

/**
 * Adventurer's Sword. Six tiers (0 wood ... 5 Materiyum).
 * Right-click: dash where you look (less fall damage afterwards).
 * Sneak + right-click from tier 3: blink (teleport) where you look.
 */
public class AdventurersSwordItem extends SwordItem {
    public static final String DASH_TAG = "lololowka_dash";
    private final int swordLevel;

    public AdventurersSwordItem(Tier tier, Properties props, int swordLevel) {
        super(tier, props);
        this.swordLevel = swordLevel;
    }

    private int dashCooldown() {
        return switch (swordLevel) { case 0 -> 70; case 1 -> 60; case 2 -> 50; case 3 -> 45; case 4 -> 35; default -> 25; };
    }

    private double dashPower() {
        return switch (swordLevel) { case 0 -> 1.1; case 1 -> 1.3; case 2 -> 1.5; case 3 -> 1.7; case 4 -> 1.9; default -> 2.2; };
    }

    private int blinkRange() {
        return switch (swordLevel) { case 3 -> 8; case 4 -> 14; case 5 -> 24; default -> 0; };
    }

    private int blinkCooldown() {
        return switch (swordLevel) { case 3 -> 80; case 4 -> 60; default -> 40; };
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level world, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        boolean blink = player.isShiftKeyDown() && blinkRange() > 0;
        if (!world.isClientSide && player instanceof ServerPlayer sp && world instanceof ServerLevel sl) {
            boolean ok = blink ? doBlink(sp, sl) : doDash(sp, sl);
            if (!ok) return InteractionResultHolder.fail(stack);
            sp.getPersistentData().putLong(DASH_TAG, sl.getGameTime());
            sp.getCooldowns().addCooldown(this, blink ? blinkCooldown() : dashCooldown());
        }
        return InteractionResultHolder.sidedSuccess(stack, world.isClientSide);
    }

    private boolean doDash(ServerPlayer sp, ServerLevel sl) {
        Vec3 v = sp.getLookAngle().scale(dashPower());
        if (sp.onGround()) v = v.add(0.0, 0.25, 0.0);
        sp.setDeltaMovement(v);
        sp.hurtMarked = true;
        sp.resetFallDistance();
        sl.sendParticles(swordLevel >= 5 ? ParticleTypes.ELECTRIC_SPARK : ParticleTypes.CLOUD,
                sp.getX(), sp.getY() + 0.2, sp.getZ(), 14, 0.3, 0.1, 0.3, 0.03);
        sl.playSound(null, sp.blockPosition(), SoundEvents.PLAYER_ATTACK_SWEEP, SoundSource.PLAYERS, 1.0f, 1.3f);
        return true;
    }

    private boolean doBlink(ServerPlayer sp, ServerLevel sl) {
        Vec3 eye = sp.getEyePosition();
        Vec3 look = sp.getLookAngle();
        double range = blinkRange();
        Vec3 end = eye.add(look.scale(range));
        BlockHitResult hit = sl.clip(new ClipContext(eye, end, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, sp));
        double dist = hit.getType() == HitResult.Type.MISS ? range : Math.max(0.0, eye.distanceTo(hit.getLocation()) - 0.6);
        for (double d = dist; d >= 1.0; d -= 0.5) {
            Vec3 off = look.scale(d);
            if (sl.noCollision(sp, sp.getBoundingBox().move(off.x, off.y, off.z))) {
                Vec3 from = sp.position();
                sl.sendParticles(ParticleTypes.PORTAL, from.x, from.y + 1.0, from.z, 24, 0.3, 0.6, 0.3, 0.2);
                Vec3 to = from.add(off);
                sp.connection.teleport(to.x, to.y, to.z, sp.getYRot(), sp.getXRot());
                sp.resetFallDistance();
                sl.sendParticles(swordLevel >= 5 ? ParticleTypes.ELECTRIC_SPARK : ParticleTypes.PORTAL,
                        to.x, to.y + 1.0, to.z, 24, 0.3, 0.6, 0.3, 0.2);
                sl.playSound(null, sp.blockPosition(), SoundEvents.ENDERMAN_TELEPORT, SoundSource.PLAYERS, 1.0f, 1.2f);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        if (target.level() instanceof ServerLevel sl) {
            sl.sendParticles(ParticleTypes.WAX_ON, target.getX(), target.getY() + target.getBbHeight() * 0.6, target.getZ(),
                    6, target.getBbWidth() * 0.4, target.getBbHeight() * 0.3, target.getBbWidth() * 0.4, 0.05);
        }
        attacker.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 60, swordLevel >= 4 ? 1 : 0));
        if (swordLevel >= 5) {
            target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40, 1));
        }
        return super.hurtEnemy(stack, target, attacker);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext ctx, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("item.lololowka.adventurers_sword.desc").withStyle(ChatFormatting.GOLD));
        tooltip.add(Component.translatable("tooltip.lololowka.sword_dash").withStyle(ChatFormatting.AQUA));
        if (blinkRange() > 0) {
            tooltip.add(Component.translatable("tooltip.lololowka.sword_blink", blinkRange()).withStyle(ChatFormatting.LIGHT_PURPLE));
        } else {
            tooltip.add(Component.translatable("tooltip.lololowka.sword_upgrade").withStyle(ChatFormatting.DARK_GRAY));
        }
    }
}
