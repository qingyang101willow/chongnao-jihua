package com.chongnaojihua.block;

import com.chongnaojihua.entity.ModEntities;
import com.chongnaojihua.entity.CocoonEntity;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import net.minecraft.text.Text;

public class HiveBlock extends Block {
    private static final int COCOON_LIMIT = 12;
    private static final double HIVE_RANGE = 8.0;

    public HiveBlock(Settings settings) {
        super(settings);
    }

    @Override
    public void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        if (random.nextInt(8) == 0 && countNearbyCocoons(world, pos) < COCOON_LIMIT) {
            var cocoon = ModEntities.COCOON.create(world);
            if (cocoon != null) {
                cocoon.refreshPositionAndAngles(pos.getX() + 0.5, pos.getY() + 1.0,
                        pos.getZ() + 0.5, 0.0f, 0.0f);
                cocoon.setCocoonType(chooseCocoonType(random));
                world.spawnEntity(cocoon);
            }
        }
    }

    private CocoonEntity.CocoonType chooseCocoonType(Random random) {
        float roll = random.nextFloat();
        if (roll < 0.20f) {
            return CocoonEntity.CocoonType.MASTER;
        }
        if (roll < 0.55f) {
            return CocoonEntity.CocoonType.HUNTER;
        }
        return CocoonEntity.CocoonType.CARRIER;
    }

    private int countNearbyCocoons(ServerWorld world, BlockPos pos) {
        Box range = new Box(pos).expand(HIVE_RANGE);
        return world.getEntitiesByType(
                ModEntities.COCOON,
                range,
                cocoon -> true
        ).size();
    }

    @Override
    protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
        if (!world.isClient) {
            player.giveItemStack(com.chongnaojihua.ModItems.HIVE_SAMPLE.getDefaultStack());
            int nearbyCocoons = countNearbyCocoons((ServerWorld) world, pos);
            player.sendMessage(Text.literal(
                    "虫巢状态: 附近虫卵 " + nearbyCocoons + "/" + COCOON_LIMIT
            ), false);
        }
        return ActionResult.SUCCESS;
    }
}
