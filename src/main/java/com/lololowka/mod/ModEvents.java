package com.lololowka.mod;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.TamableAnimal;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.living.LivingFallEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

public class ModEvents {
    public static final String PM_TAG = "lololowka_pm";
    public static final String TEAM = "lololowka_pm";
    /** Chance that a freshly spawned mob carries PM (shown by a few small sparkles, no glow outline). */
    public static final float GLOW_CHANCE = 0.20f;

    public static void onEntityJoin(EntityJoinLevelEvent e) {
        if (!(e.getLevel() instanceof ServerLevel level)) return;
        if (!(e.getEntity() instanceof Mob mob)) return;
        // Clean up the old see-through glow on mobs saved by earlier versions.
        if (e.loadedFromDisk()) {
            if (mob.getPersistentData().contains(PM_TAG) && mob.hasGlowingTag()) mob.setGlowingTag(false);
            return;
        }
        if (mob instanceof PersikEntity || mob instanceof TamableAnimal) return;
        if (mob.getPersistentData().contains(PM_TAG)) return;
        if (level.random.nextFloat() >= GLOW_CHANCE) return;

        int amount = Mth.clamp((int) (mob.getMaxHealth() / 4f), 1, 25) + level.random.nextInt(3);
        mob.getPersistentData().putInt(PM_TAG, amount);
    }

    /** Tiny sparkle effect on PM mobs. Particles are hidden by walls, unlike the glow outline. */
    public static void onEntityTick(EntityTickEvent.Post e) {
        if (!(e.getEntity() instanceof Mob mob)) return;
        if (!(mob.level() instanceof ServerLevel level)) return;
        if (level.getGameTime() % 12 != 0) return;
        if (mob.getPersistentData().getInt(PM_TAG) <= 0 || !mob.isAlive()) return;
        level.sendParticles(ParticleTypes.WAX_ON,
                mob.getX(), mob.getY() + mob.getBbHeight() * 0.7, mob.getZ(),
                1, mob.getBbWidth() * 0.3, mob.getBbHeight() * 0.2, mob.getBbWidth() * 0.3, 0.0);
    }

    public static void onDeath(LivingDeathEvent e) {
        LivingEntity dead = e.getEntity();
        if (dead.level().isClientSide) return;

        // Credit the player who dealt the killing blow OR who last hurt the mob
        // (so traps, lava, falls and spawner boxes still count when the player hit it).
        ServerPlayer player = null;
        if (e.getSource().getEntity() instanceof ServerPlayer sp) player = sp;
        else if (dead.getKillCredit() instanceof ServerPlayer sp2) player = sp2;
        if (player == null) return;

        int amount;
        if (dead instanceof SentinelEntity) amount = 5 + player.getRandom().nextInt(11);   // always 5-15 PM
        else amount = dead.getPersistentData().getInt(PM_TAG);
        if (amount <= 0) return;

        // Bonus +1 if the player's P.E.R.S.I.K is nearby.
        final ServerPlayer killer = player;
        var pets = player.level().getEntitiesOfClass(PersikEntity.class,
                killer.getBoundingBox().inflate(24), p -> p.isOwnedBy(killer));
        if (!pets.isEmpty()) amount += 1;

        PmManager.add(player, amount);
    }

    /** Dashing / blinking with the Adventurer's Sword greatly reduces the next fall damage. */
    public static void onFall(LivingFallEvent e) {
        if (!(e.getEntity() instanceof Player p)) return;
        long t = p.getPersistentData().getLong(AdventurersSwordItem.DASH_TAG);
        if (t > 0 && p.level().getGameTime() - t < 100) {
            e.setDamageMultiplier(e.getDamageMultiplier() * 0.3f);
        }
    }

    public static void onLogin(PlayerEvent.PlayerLoggedInEvent e) {
        if (e.getEntity() instanceof ServerPlayer sp) PmManager.sync(sp, 0);
    }

    public static void onRespawn(PlayerEvent.PlayerRespawnEvent e) {
        if (e.getEntity() instanceof ServerPlayer sp) PmManager.sync(sp, 0);
    }
}
