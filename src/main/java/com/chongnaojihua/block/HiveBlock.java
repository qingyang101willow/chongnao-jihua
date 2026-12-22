package com.chongnaojihua.block;

import com.chongnaojihua.entity.ModEntities;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;

public class HiveBlock extends Block {
    public HiveBlock(Settings settings) {
        super(settings);
    }

    @Override
    public void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        if (random.nextInt(8) == 0) {
            var cocoon = ModEntities.COCOON.create(world);
            if (cocoon != null) {
                cocoon.refreshPositionAndAngles(pos.getX() + 0.5, pos.getY() + 1.0,
                        pos.getZ() + 0.5, 0.0f, 0.0f);
                world.spawnEntity(cocoon);
            }
        }
    }

    @Override
    protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
        if (!world.isClient) {
            player.giveItemStack(com.chongnaojihua.ModItems.HIVE_SAMPLE.getDefaultStack());
        }
        return ActionResult.SUCCESS;
    }
}
