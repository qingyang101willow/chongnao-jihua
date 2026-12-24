package com.chongnaojihua.entity;

import com.chongnaojihua.brain.BrainSnapshot;
import com.chongnaojihua.brain.MotherBrainThread;
import com.chongnaojihua.brain.SensoryFrameEncoder;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ai.goal.LookAtEntityGoal;
import net.minecraft.entity.ai.goal.WanderAroundFarGoal;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class BroodMotherEntity extends AnimalEntity {
    private int eggCooldown = 400;
    private final MotherBrainThread motherBrain = new MotherBrainThread();
    private int sensoryFrameCooldown;

    public BroodMotherEntity(EntityType<? extends AnimalEntity> type, World world) {
        super(type, world);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return AnimalEntity.createMobAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 40.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.16)
                .add(EntityAttributes.GENERIC_ARMOR, 2.0);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(1, new WanderAroundFarGoal(this, 0.6));
        this.goalSelector.add(2, new LookAtEntityGoal(this, PlayerEntity.class, 8.0f));
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.getWorld().isClient && --sensoryFrameCooldown <= 0) {
            sensoryFrameCooldown = 20;
            ServerWorld serverWorld = (ServerWorld) this.getWorld();
            motherBrain.offer(SensoryFrameEncoder.encode(serverWorld, this));
        }
        if (!this.getWorld().isClient && --eggCooldown <= 0) {
            eggCooldown = 600 + this.getRandom().nextInt(400);
            CocoonEntity cocoon = ModEntities.COCOON.create((ServerWorld) this.getWorld());
            if (cocoon != null) {
                cocoon.refreshPositionAndAngles(this.getX() + (this.getRandom().nextDouble() - 0.5) * 3,
                        this.getY(), this.getZ() + (this.getRandom().nextDouble() - 0.5) * 3,
                        this.getRandom().nextFloat() * 360.0f, 0.0f);
                cocoon.setCocoonType(this.getWorld().getRandom().nextFloat() < 0.25f
                        ? CocoonEntity.CocoonType.MASTER
                        : (this.getWorld().getRandom().nextBoolean()
                        ? CocoonEntity.CocoonType.HUNTER
                        : CocoonEntity.CocoonType.CARRIER));
                this.getWorld().spawnEntity(cocoon);
            }
        }
    }

    public BrainSnapshot getBrainSnapshot() {
        return motherBrain.readSnapshot();
    }

    @Override
    public void remove(Entity.RemovalReason reason) {
        motherBrain.close();
        super.remove(reason);
    }

    @Override
    public void readCustomDataFromNbt(NbtCompound nbt) {
        super.readCustomDataFromNbt(nbt);
        eggCooldown = nbt.getInt("EggCooldown");
    }

    @Override
    public void writeCustomDataToNbt(NbtCompound nbt) {
        super.writeCustomDataToNbt(nbt);
        nbt.putInt("EggCooldown", eggCooldown);
    }

    @Override
    public void onDeath(DamageSource source) {
        super.onDeath(source);
        if (!this.getWorld().isClient) {
            this.dropStack(new ItemStack(com.chongnaojihua.ModItems.BROOD_EGG), 1.0f);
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
