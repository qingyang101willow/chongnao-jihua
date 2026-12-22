package com.chongnaojihua.entity;

import com.chongnaojihua.ModMain;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public final class ModEntities {
    private ModEntities() {}

    public static final EntityType<CommonWormEntity> COMMON_WORM = register("common_worm",
            FabricEntityTypeBuilder.create(SpawnGroup.CREATURE, CommonWormEntity::new)
                    .dimensions(EntityDimensions.fixed(0.7f, 0.4f)).build());

    public static final EntityType<BroodMotherEntity> BROOD_MOTHER = register("brood_mother",
            FabricEntityTypeBuilder.create(SpawnGroup.CREATURE, BroodMotherEntity::new)
                    .dimensions(EntityDimensions.fixed(1.8f, 1.2f)).build());

    public static final EntityType<BroodMasterEntity> BROOD_MASTER = register("brood_master",
            FabricEntityTypeBuilder.create(SpawnGroup.CREATURE, BroodMasterEntity::new)
                    .dimensions(EntityDimensions.fixed(1.1f, 0.8f)).build());

    public static final EntityType<HunterBeeEntity> HUNTER_BEE = register("hunter_bee",
            FabricEntityTypeBuilder.create(SpawnGroup.CREATURE, HunterBeeEntity::new)
                    .dimensions(EntityDimensions.fixed(0.9f, 0.7f)).build());

    public static final EntityType<CarrierBeeEntity> CARRIER_BEE = register("carrier_bee",
            FabricEntityTypeBuilder.create(SpawnGroup.CREATURE, CarrierBeeEntity::new)
                    .dimensions(EntityDimensions.fixed(0.9f, 0.7f)).build());

    public static final EntityType<CocoonEntity> COCOON = register("cocoon",
            FabricEntityTypeBuilder.create(SpawnGroup.CREATURE, CocoonEntity::new)
                    .dimensions(EntityDimensions.fixed(0.8f, 1.0f)).build());

    private static <T extends net.minecraft.entity.Entity> EntityType<T> register(String name, EntityType<T> type) {
        return Registry.register(Registries.ENTITY_TYPE, Identifier.of(ModMain.MOD_ID, name), type);
    }

    public static void register() {
        FabricDefaultAttributeRegistry.register(COMMON_WORM, CommonWormEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(BROOD_MOTHER, BroodMotherEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(BROOD_MASTER, BroodMasterEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(HUNTER_BEE, HunterBeeEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(CARRIER_BEE, CarrierBeeEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(COCOON, CocoonEntity.createAttributes());
    }
}
