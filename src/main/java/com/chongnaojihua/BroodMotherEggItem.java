package com.chongnaojihua;

import com.chongnaojihua.entity.BroodMotherEntity;
import com.chongnaojihua.entity.ModEntities;
import com.chongnaojihua.world.MotherRegistry;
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

        MotherRegistry registry = MotherRegistry.get(serverWorld.getServer());
        if (!registry.isEmpty()) {
            player.sendMessage(net.minecraft.text.Text.literal(
                    "母虫卵无法使用：整个存档已有母虫。"), true);
            return TypedActionResult.fail(stack);
        }

        BroodMotherEntity mother = new BroodMotherEntity(ModEntities.BROOD_MOTHER, serverWorld);
        mother.refreshPositionAndAngles(
                player.getX(), player.getY(), player.getZ(), player.getYaw(), 0.0f);
        if (!registry.tryClaim(mother.getUuid(), serverWorld)) {
            registry.release(mother.getUuid());
            player.sendMessage(net.minecraft.text.Text.literal("母虫卵使用失败，母虫未进入世界。"), true);
            return TypedActionResult.fail(stack);
        }
        registry.updateLocation(mother.getUuid(), serverWorld, mother.getBlockPos());
        if (!serverWorld.spawnEntity(mother)) {
            registry.release(mother.getUuid());
            player.sendMessage(net.minecraft.text.Text.literal("母虫卵使用失败，母虫未进入世界。"), true);
            return TypedActionResult.fail(stack);
        }
        if (!player.getAbilities().creativeMode) {
            stack.decrement(1);
        }
        return TypedActionResult.consume(stack);
    }
}
