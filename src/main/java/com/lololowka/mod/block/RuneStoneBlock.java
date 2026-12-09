package com.lololowka.mod.block;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;

/** Right-click to cycle the symbol (0-3). Match the glowing runes on the ceiling to open the seals. */
public class RuneStoneBlock extends Block {
    public static final IntegerProperty SYMBOL = IntegerProperty.create("symbol", 0, 3);

    public RuneStoneBlock(Properties props) {
        super(props);
        registerDefaultState(this.stateDefinition.any().setValue(SYMBOL, 0));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(SYMBOL);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!level.isClientSide && level instanceof ServerLevel sl) {
            int next = (state.getValue(SYMBOL) + 1) % 4;
            sl.setBlock(pos, state.setValue(SYMBOL, next), 3);
            sl.playSound(null, pos, SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.BLOCKS, 1.0f, 0.8f + next * 0.2f);
            RunePuzzle.check(sl, pos);
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }
}
