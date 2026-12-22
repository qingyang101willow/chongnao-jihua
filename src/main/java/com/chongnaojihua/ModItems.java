package com.chongnaojihua;

import com.chongnaojihua.block.ModBlocks;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public final class ModItems {
    private ModItems() {}

    public static final Item HIVE_BLOCK_ITEM = Registry.register(
            Registries.ITEM,
            Identifier.of(ModMain.MOD_ID, "hive_block"),
            new BlockItem(ModBlocks.HIVE_BLOCK, new Item.Settings()));

    public static final Item HIVE_SAMPLE = Registry.register(
            Registries.ITEM,
            Identifier.of(ModMain.MOD_ID, "hive_sample"),
            new Item(new Item.Settings()));

    public static final Item BROOD_EGG = Registry.register(
            Registries.ITEM,
            Identifier.of(ModMain.MOD_ID, "brood_mother_egg"),
            new BroodMotherEggItem(new Item.Settings().maxCount(16)));

    public static void register() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FUNCTIONAL).register(entries ->
                entries.add(HIVE_BLOCK_ITEM));
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(entries ->
                entries.add(HIVE_SAMPLE));
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(entries ->
                entries.add(BROOD_EGG));
    }
}
