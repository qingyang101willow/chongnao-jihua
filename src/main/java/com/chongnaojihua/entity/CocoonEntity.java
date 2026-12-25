package com.chongnaojihua.entity;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class CocoonEntity extends AnimalEntity {
    private static final int DEFAULT_HATCH_TICKS = 300;

    public enum CocoonType {
        MASTER, HUNTER, CARRIER
    }

    private CocoonType cocoonType = CocoonType.HUNTER;
    private int hatchTicks = DEFAULT_HATCH_TICKS;

    public CocoonEntity(EntityType<? extends AnimalEntity> type, World world) {
        super(type, world);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return AnimalEntity.createMobAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 8.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.0);
    }

    public void setCocoonType(CocoonType cocoonType) {
        this.cocoonType = cocoonType;
    }

    public CocoonType getCocoonType() {
        return cocoonType;
    }

    public int getHatchTicks() {
        return hatchTicks;
    }

    public float getHatchProgress() {
        return 1.0f - (float) Math.max(hatchTicks, 0) / (float) DEFAULT_HATCH_TICKS;
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getWorld().isClient && this.getWorld().getTime() % 20L == 0L) {
            this.getWorld().addParticle(
                    ParticleTypes.WAX_ON,
                    this.getX(),
                    this.getY() + this.getHeight() * 0.6,
                    this.getZ(),
                    0.0,
                    0.01,
                    0.0
            );
        }
        if (!this.getWorld().isClient) {
            boolean nearHive = false;
            for (int dx = -1; dx <= 1 && !nearHive; dx++) {
                for (int dz = -1; dz <= 1 && !nearHive; dz++) {
                    for (int dy = -1; dy <= 1; dy++) {
                        if (this.getWorld().getBlockState(this.getBlockPos().add(dx, dy, dz))
                                .isOf(com.chongnaojihua.block.ModBlocks.HIVE_BLOCK)) {
                            nearHive = true;
                            break;
                        }
                    }
                }
            }
            if (nearHive) {
                hatchTicks -= 3;
            }
            hatchTicks = Math.max(hatchTicks, 0);
            if (--hatchTicks <= 0) {
                hatch();
            }
        }
    }

    private void hatch() {
        if (!(this.getWorld() instanceof ServerWorld world)) return;

        net.minecraft.entity.Entity hatchling = switch (cocoonType) {
            case MASTER -> {
                if (world.getEntitiesByType(ModEntities.BROOD_MASTER,
                        this.getBoundingBox().expand(512.0), master -> true).size() >= 4) {
                    yield ModEntities.COMMON_WORM.create(world);
                }
                yield ModEntities.BROOD_MASTER.create(world);
            }
            case HUNTER -> ModEntities.HUNTER_BEE.create(world);
            case CARRIER -> ModEntities.CARRIER_BEE.create(world);
        };

        if (hatchling != null) {
            hatchling.refreshPositionAndAngles(this.getX(), this.getY(), this.getZ(), this.getYaw(), 0.0f);
            if (world.spawnEntity(hatchling)) {
                world.spawnParticles(
                        ParticleTypes.POOF,
                        this.getX(),
                        this.getY() + 0.5,
                        this.getZ(),
                        8,
                        0.35,
                        0.3,
                        0.35,
                        0.02
                );
                world.playSound(
                        null,
                        this.getBlockPos(),
                        SoundEvents.BLOCK_AMETHYST_BLOCK_CHIME,
                        SoundCategory.BLOCKS,
                        0.8f,
                        1.1f
                );
                this.discard();
            } else {
                hatchTicks = 20;
            }
        } else {
            hatchTicks = 20;
        }
    }

    @Override
    public void readCustomDataFromNbt(NbtCompound nbt) {
        super.readCustomDataFromNbt(nbt);
        try {
            cocoonType = CocoonType.valueOf(nbt.getString("CocoonType"));
        } catch (IllegalArgumentException | NullPointerException invalidType) {
            cocoonType = CocoonType.HUNTER;
        }
        hatchTicks = Math.max(0, nbt.getInt("HatchTicks"));
    }

    @Override
    public void writeCustomDataToNbt(NbtCompound nbt) {
        super.writeCustomDataToNbt(nbt);
        nbt.putString("CocoonType", cocoonType.name());
        nbt.putInt("HatchTicks", hatchTicks);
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
