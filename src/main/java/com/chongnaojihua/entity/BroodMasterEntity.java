package com.chongnaojihua.entity;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.ai.goal.LookAtEntityGoal;
import net.minecraft.entity.ai.goal.WanderAroundFarGoal;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Box;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class BroodMasterEntity extends AnimalEntity {
    private int summonCooldown = 400;

    public BroodMasterEntity(EntityType<? extends AnimalEntity> type, World world) {
        super(type, world);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return AnimalEntity.createMobAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 30.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.20)
                .add(EntityAttributes.GENERIC_ARMOR, 3.0);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(1, new WanderAroundFarGoal(this, 0.7));
        this.goalSelector.add(2, new LookAtEntityGoal(this, PlayerEntity.class, 12.0f));
    }

    public boolean enforceMasterLimit() {
        if (!(this.getWorld() instanceof ServerWorld world)) return false;
        Box range = this.getBoundingBox().expand(512.0);
        int count = world.getEntitiesByType(ModEntities.BROOD_MASTER, range, master -> true).size();
        if (count > 4) {
            this.discard();
            return false;
        }
        return true;
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.getWorld().isClient) {
            if (this.age % 100 == 0) {
                enforceMasterLimit();
            }

            @Override
            protected void readCustomDataFromNbt(NbtCompound nbt) {
                super.readCustomDataFromNbt(nbt);
                summonCooldown = nbt.getInt("SummonCooldown");
            }

            @Override
            protected void writeCustomDataToNbt(NbtCompound nbt) {
                super.writeCustomDataToNbt(nbt);
                nbt.putInt("SummonCooldown", summonCooldown);
            }
            if (--summonCooldown <= 0) {
                summonCooldown = 800;
                if (!enforceMasterLimit()) return;

                ServerWorld world = (ServerWorld) this.getWorld();
                Box nearby = this.getBoundingBox().expand(32.0);
                int hunters = world.getEntitiesByType(ModEntities.HUNTER_BEE, nearby, bee -> true).size();
                int carriers = world.getEntitiesByType(ModEntities.CARRIER_BEE, nearby, bee -> true).size();
                CocoonEntity.CocoonType type =
                        hunters <= carriers ? CocoonEntity.CocoonType.HUNTER : CocoonEntity.CocoonType.CARRIER;

                CocoonEntity cocoon = ModEntities.COCOON.create(world);
                if (cocoon != null) {
                    cocoon.setCocoonType(type);
                    cocoon.refreshPositionAndAngles(
                            this.getX() + (this.getRandom().nextDouble() - 0.5) * 4.0,
                            this.getY(),
                            this.getZ() + (this.getRandom().nextDouble() - 0.5) * 4.0,
                            this.getRandom().nextFloat() * 360.0f,
                            0.0f);
                    cocoon.setPersistent();
                    world.spawnEntity(cocoon);
                }
            }
        }
    }

    @Nullable
    @Override
    public PassiveEntity createChild(ServerWorld world, PassiveEntity entity) {
        return null;
    }

    @Override
    public boolean isBreedingItem(ItemStack stack) {
        return false;
    }
}
