package com.lololowka.mod.block;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;

/** Static hint rune. Never changes; the rune stones below it must copy its symbol. */
public class RuneDisplayBlock extends Block {
    public RuneDisplayBlock(Properties props) {
        super(props);
        registerDefaultState(this.stateDefinition.any().setValue(RuneStoneBlock.SYMBOL, 0));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(RuneStoneBlock.SYMBOL);
    }
}
