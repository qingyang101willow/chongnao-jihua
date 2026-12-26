package com.chongnaojihua.entity;

import com.chongnaojihua.block.ModBlocks;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ai.goal.WanderAroundFarGoal;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class CarrierBeeEntity extends InsectEntity {
    private int buildCooldown = 100;

    public CarrierBeeEntity(EntityType<? extends AnimalEntity> type, World world) {
        super(type, world, 0.004f);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return AnimalEntity.createMobAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 16.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.28);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new EatDroppedFoodGoal(this));
        this.goalSelector.add(1, new WanderAroundFarGoal(this, 0.9));
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.getWorld().isClient && --buildCooldown <= 0) {
            buildCooldown = 300;
            BlockPos pos = this.getBlockPos().down();
            if (this.getWorld().isAir(pos) && this.getWorld().getRandom().nextInt(3) == 0) {
                this.getWorld().setBlockState(pos, ModBlocks.HIVE_BLOCK.getDefaultState());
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
