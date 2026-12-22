package com.chongnaojihua;

import com.chongnaojihua.entity.BroodMotherEntity;
import com.chongnaojihua.entity.ModEntities;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

public class BroodMotherEggItem extends Item {
    public BroodMotherEggItem(Settings settings) {
        super(settings);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, net.minecraft.entity.player.PlayerEntity player, Hand hand) {
        ItemStack stack = player.getStackInHand(hand);
        if (!(world instanceof ServerWorld serverWorld)) {
            return TypedActionResult.success(stack);
        }

        BroodMotherEntity mother = new BroodMotherEntity(ModEntities.BROOD_MOTHER, serverWorld);
        mother.refreshPositionAndAngles(
                player.getX(), player.getY(), player.getZ(), player.getYaw(), 0.0f);
        serverWorld.spawnEntity(mother);
        if (!player.getAbilities().creativeMode) {
            stack.decrement(1);
        }
        return TypedActionResult.consume(stack);
    }
}
