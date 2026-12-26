package com.chongnaojihua.entity;

import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

public final class InsectFood {
    private InsectFood() {
    }

    public static float nutrition(ItemStack stack) {
        if (stack.isOf(Items.BEEF) || stack.isOf(Items.PORKCHOP) || stack.isOf(Items.ROTTEN_FLESH)) {
            return 8.0f;
        }
        if (stack.isOf(Items.HONEY_BOTTLE) || stack.isOf(Items.APPLE) || stack.isOf(Items.WHEAT)) {
            return 4.0f;
        }
        return 0.0f;
    }
}
