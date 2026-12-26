package com.chongnaojihua.entity;

import com.chongnaojihua.system.RelationMode;
import com.chongnaojihua.system.SaturationSystem;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.world.World;

public abstract class InsectEntity extends AnimalEntity {
    protected final SaturationSystem saturationSystem;

    protected InsectEntity(EntityType<? extends AnimalEntity> type, World world, float decayPerTick) {
        super(type, world);
        saturationSystem = new SaturationSystem(
                SaturationSystem.DEFAULT_CAPACITY,
                SaturationSystem.DEFAULT_CAPACITY,
                decayPerTick,
                RelationMode.SYMBIOTIC
        );
    }

    @Override
    public void tick() {
        super.tick();
        if (!getWorld().isClient) {
            saturationSystem.tick();
            if (saturationSystem.getSaturation() <= 0.0f && age % 200 == 0) {
                damage(getDamageSources().generic(), 1.0f);
            }
        }
    }

    public SaturationSystem getSaturationSystem() {
        return saturationSystem;
    }

    public float feed(float nutrition) {
        return saturationSystem.feed(nutrition);
    }

    @Override
    public void readCustomDataFromNbt(NbtCompound nbt) {
        super.readCustomDataFromNbt(nbt);
        if (nbt.contains("InsectSaturation")) {
            saturationSystem.setSaturation(nbt.getFloat("InsectSaturation"));
        }
        if (nbt.contains("InsectDecay")) {
            saturationSystem.setDecayPerTick(nbt.getFloat("InsectDecay"));
        }
    }

    @Override
    public void writeCustomDataToNbt(NbtCompound nbt) {
        super.writeCustomDataToNbt(nbt);
        nbt.putFloat("InsectSaturation", saturationSystem.getSaturation());
        nbt.putFloat("InsectDecay", saturationSystem.getDecayPerTick());
    }
}
