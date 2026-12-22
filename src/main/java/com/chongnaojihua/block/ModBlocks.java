package com.chongnaojihua.block;

import com.chongnaojihua.ModMain;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;

public final class ModBlocks {
    private ModBlocks() {}

    public static final Block HIVE_BLOCK = Registry.register(
            Registries.BLOCK,
            Identifier.of(ModMain.MOD_ID, "hive_block"),
            new HiveBlock(AbstractBlock.Settings.create()
                    .strength(1.5f, 4.0f)
                    .ticksRandomly()
                    .sounds(BlockSoundGroup.HONEY)));

    public static void register() {
    }
}
