package com.lololowka.mod.block;

import com.lololowka.mod.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public final class RunePuzzle {
    private RunePuzzle() {}

    /** Every rune stone near the clicked one must match the hint rune somewhere above it. */
    public static void check(ServerLevel level, BlockPos origin) {
        int checked = 0;
        for (BlockPos p : BlockPos.betweenClosed(origin.offset(-8, -2, -8), origin.offset(8, 2, 8))) {
            BlockState s = level.getBlockState(p);
            if (!s.is(ModBlocks.RUNE_STONE.get())) continue;
            BlockState hint = hintAbove(level, p);
            if (hint == null) continue;
            checked++;
            if (hint.getValue(RuneStoneBlock.SYMBOL) != s.getValue(RuneStoneBlock.SYMBOL)) return;
        }
        if (checked == 0) return;

        int opened = 0;
        for (BlockPos p : BlockPos.betweenClosed(origin.offset(-12, -3, -12), origin.offset(12, 5, 12))) {
            if (level.getBlockState(p).is(ModBlocks.RUNE_SEAL.get())) {
                BlockPos q = p.immutable();
                level.setBlock(q, Blocks.AIR.defaultBlockState(), 3);
                level.sendParticles(ParticleTypes.END_ROD, q.getX() + 0.5, q.getY() + 0.5, q.getZ() + 0.5, 4, 0.3, 0.3, 0.3, 0.02);
                opened++;
            }
        }
        if (opened > 0) {
            level.playSound(null, origin, SoundEvents.UI_TOAST_CHALLENGE_COMPLETE, SoundSource.BLOCKS, 1.0f, 1.0f);
        }
    }

    private static BlockState hintAbove(ServerLevel level, BlockPos p) {
        for (int dy = 1; dy <= 6; dy++) {
            BlockState s = level.getBlockState(p.above(dy));
            if (s.is(ModBlocks.RUNE_DISPLAY.get())) return s;
        }
        return null;
    }
}
