package com.lololowka.mod;

import net.minecraft.ChatFormatting;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.scores.Scoreboard;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

public class ModEvents {
    public static final String PM_TAG = "lololowka_pm";
    public static final String TEAM = "lololowka_pm";
    /** Chance that a freshly spawned mob carries PM (and glows gold). */
    public static final float GLOW_CHANCE = 0.20f;

    public static void onEntityJoin(EntityJoinLevelEvent e) {
        if (!(e.getLevel() instanceof ServerLevel level)) return;
        if (e.loadedFromDisk()) return;
        if (!(e.getEntity() instanceof Mob mob)) return;
        if (mob instanceof PersikEntity || mob instanceof TamableAnimal) return;
        if (mob.getPersistentData().contains(PM_TAG)) return;
        if (level.random.nextFloat() >= GLOW_CHANCE) return;

        int amount = Mth.clamp((int) (mob.getMaxHealth() / 4f), 1, 25) + level.random.nextInt(3);
        mob.getPersistentData().putInt(PM_TAG, amount);
        mob.setGlowingTag(true);

        Scoreboard sb = level.getScoreboard();
        PlayerTeam team = sb.getPlayerTeam(TEAM);
        if (team == null) {
            team = sb.addPlayerTeam(TEAM);
            team.setColor(ChatFormatting.GOLD);
        }
        if (sb.getPlayersTeam(mob.getScoreboardName()) == null) {
            sb.addPlayerToTeam(mob.getScoreboardName(), team);
        }
    }

    public static void onDeath(LivingDeathEvent e) {
        if (e.getEntity().level().isClientSide) return;
        int amount = e.getEntity().getPersistentData().getInt(PM_TAG);
        if (amount <= 0) return;
        if (!(e.getSource().getEntity() instanceof ServerPlayer player)) return;

        // Bonus +1 if the player's P.E.R.S.I.K is nearby.
        var pets = player.level().getEntitiesOfClass(PersikEntity.class,
                player.getBoundingBox().inflate(24), p -> p.isOwnedBy(player));
        if (!pets.isEmpty()) amount += 1;

        PmManager.add(player, amount);
    }

    public static void onLogin(PlayerEvent.PlayerLoggedInEvent e) {
        if (e.getEntity() instanceof ServerPlayer sp) PmManager.sync(sp, 0);
    }

    public static void onRespawn(PlayerEvent.PlayerRespawnEvent e) {
        if (e.getEntity() instanceof ServerPlayer sp) PmManager.sync(sp, 0);
    }
}
