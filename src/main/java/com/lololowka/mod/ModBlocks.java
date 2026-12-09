package com.lololowka.mod;

import com.lololowka.mod.block.RuneDisplayBlock;
import com.lololowka.mod.block.RuneStoneBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(LololowkaMod.MODID);

    public static final DeferredBlock<Block> RUNE_STONE = BLOCKS.register("rune_stone",
            () -> new RuneStoneBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PURPLE)
                    .strength(-1.0f, 3600000.0f).sound(SoundType.AMETHYST).lightLevel(s -> 6).noLootTable()));

    public static final DeferredBlock<Block> RUNE_DISPLAY = BLOCKS.register("rune_display",
            () -> new RuneDisplayBlock(BlockBehaviour.Properties.of().mapColor(MapColor.GOLD)
                    .strength(-1.0f, 3600000.0f).sound(SoundType.AMETHYST).lightLevel(s -> 10).noLootTable()));

    public static final DeferredBlock<Block> RUNE_SEAL = BLOCKS.register("rune_seal",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLUE)
                    .strength(-1.0f, 3600000.0f).sound(SoundType.AMETHYST).lightLevel(s -> 4).noLootTable()));
}
