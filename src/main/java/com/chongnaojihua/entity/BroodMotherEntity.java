package com.chongnaojihua.entity;

import com.chongnaojihua.brain.BrainSnapshot;
import com.chongnaojihua.brain.MotherBrainThread;
import com.chongnaojihua.brain.SensoryFrameEncoder;
import com.chongnaojihua.agent.TaskManager;
import com.chongnaojihua.system.EggType;
import com.chongnaojihua.system.RelationMode;
import com.chongnaojihua.system.SaturationSystem;
import com.chongnaojihua.world.MotherRegistry;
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
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.item.Items;
import net.minecraft.util.math.Vec3d;

public class BroodMotherEntity extends AnimalEntity {
    private int eggCooldown = 400;
    private final MotherBrainThread motherBrain;
    private final SaturationSystem saturationSystem = new SaturationSystem();
    private final TaskManager taskManager = new TaskManager();
    private int sensoryFrameCooldown;
    private long dispatchedBrainTick = -1L;

    public BroodMotherEntity(EntityType<? extends AnimalEntity> type, World world) {
        super(type, world);
        motherBrain = world.isClient ? null : new MotherBrainThread(this.getUuid());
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
        if (!this.getWorld().isClient) {
            saturationSystem.tick();
            ServerWorld serverWorld = (ServerWorld) this.getWorld();
            MotherRegistry registry = MotherRegistry.get(serverWorld.getServer());
            if (!registry.isRegistered(this.getUuid())
                    && (registry.isEmpty() ? !registry.tryClaim(this.getUuid(), serverWorld)
                    : !this.getUuid().equals(registry.getMotherUuid()))) {
                this.discard();
                return;
            }
        }
        if (!this.getWorld().isClient && --sensoryFrameCooldown <= 0) {
            sensoryFrameCooldown = 1;
            ServerWorld serverWorld = (ServerWorld) this.getWorld();
            if (motherBrain != null) {
                motherBrain.offer(SensoryFrameEncoder.encode(serverWorld, this, this.getUuid()));
            }
        }
        if (!this.getWorld().isClient) {
            BrainSnapshot snapshot = motherBrain == null
                    ? BrainSnapshot.empty(this.getWorld().getTime())
                    : motherBrain.readSnapshot();
            if (snapshot.tick() != dispatchedBrainTick) {
                dispatchedBrainTick = snapshot.tick();
                taskManager.dispatch(snapshot.intent(), this.getWorld().getTime());
                executeMotorCommand(snapshot.motorCommand(), snapshot.confidence());
            }
            taskManager.expireTasks(this.getWorld().getTime());
        }
        if (!this.getWorld().isClient && --eggCooldown <= 0) {
            EggType eggType = chooseEggType();
            if (saturationSystem.consumeEgg(eggType)) {
                CocoonEntity cocoon = ModEntities.COCOON.create((ServerWorld) this.getWorld());
                if (cocoon != null) {
                    cocoon.refreshPositionAndAngles(this.getX() + (this.getRandom().nextDouble() - 0.5) * 3,
                            this.getY(), this.getZ() + (this.getRandom().nextDouble() - 0.5) * 3,
                            this.getRandom().nextFloat() * 360.0f, 0.0f);
                    cocoon.setCocoonType(toCocoonType(eggType));
                    if (this.getWorld().spawnEntity(cocoon)) {
                        eggCooldown = 600 + this.getRandom().nextInt(400);
                    } else {
                        saturationSystem.refundEgg(eggType);
                        eggCooldown = 100;
                    }
                } else {
                    saturationSystem.refundEgg(eggType);
                    eggCooldown = 100;
                }
            } else {
                eggCooldown = 100;
            }
        }
    }

    private void executeMotorCommand(com.chongnaojihua.brain.MotorCommand command, float confidence) {
        if (confidence < 0.20f || command.actionStrength() < 0.20f) {
            return;
        }
        this.setYaw(this.getYaw() + command.yawDelta());
        switch (command.action()) {
            case FLEE, MOVE, GATHER, INTERACT -> {
                Vec3d direction = this.getRotationVector();
                float speed = command.action() == com.chongnaojihua.brain.ActionType.FLEE
                        ? 0.13f
                        : 0.08f;
                this.setVelocity(direction.multiply(speed * command.actionStrength()));
            }
            default -> {
            }
        }
    }

    @Override
    public ActionResult interactMob(PlayerEntity player, Hand hand) {
        ItemStack stack = player.getStackInHand(hand);
        boolean wasHoneyBottle = stack.isOf(Items.HONEY_BOTTLE);
        if (this.getWorld().isClient) {
            return ActionResult.CONSUME;
        }
        float nutrition = 0.0f;
        if (stack.isOf(Items.BEEF) || stack.isOf(Items.PORKCHOP)
                || stack.isOf(Items.ROTTEN_FLESH)) {
            nutrition = 8.0f;
        } else if (stack.isOf(Items.HONEY_BOTTLE) || stack.isOf(Items.APPLE)
                || stack.isOf(Items.WHEAT)) {
            nutrition = 4.0f;
        }
        if (nutrition <= 0.0f) {
            return ActionResult.PASS;
        }
        float before = saturationSystem.getSaturation();
        feedMother(nutrition);
        if (saturationSystem.getSaturation() <= before) {
            player.sendMessage(net.minecraft.text.Text.literal("母虫已经饱食。"), true);
            return ActionResult.CONSUME;
        }
        if (!player.getAbilities().creativeMode) {
            stack.decrement(1);
            if (wasHoneyBottle) {
                player.giveItemStack(new ItemStack(Items.GLASS_BOTTLE));
            }
        }
        player.sendMessage(net.minecraft.text.Text.literal(
                "母虫饱食度: " + String.format(java.util.Locale.ROOT, "%.1f",
                        saturationSystem.getSaturation())), true);
        return ActionResult.CONSUME;
    }

    private EggType chooseEggType() {
        float roll = this.getWorld().getRandom().nextFloat();
        if (roll < 0.10f) {
            return EggType.COMMAND;
        }
        if (roll < 0.45f) {
            return EggType.HUNTER;
        }
        return EggType.WORKER;
    }

    private CocoonEntity.CocoonType toCocoonType(EggType eggType) {
        return switch (eggType) {
            case COMMAND -> CocoonEntity.CocoonType.MASTER;
            case HUNTER -> CocoonEntity.CocoonType.HUNTER;
            case WORKER -> CocoonEntity.CocoonType.CARRIER;
            case MOTHER -> CocoonEntity.CocoonType.MASTER;
        };
    }

    public void feedMother(float nutrition) {
        saturationSystem.feed(nutrition);
    }

    public SaturationSystem getSaturationSystem() {
        return saturationSystem;
    }

    public TaskManager getTaskManager() {
        return taskManager;
    }

    public BrainSnapshot getBrainSnapshot() {
        return motherBrain == null ? BrainSnapshot.empty(this.getWorld().getTime()) : motherBrain.readSnapshot();
    }

    @Override
    public void remove(Entity.RemovalReason reason) {
        if (motherBrain != null) {
            motherBrain.close();
        }
        super.remove(reason);
    }

    @Override
    public void readCustomDataFromNbt(NbtCompound nbt) {
        super.readCustomDataFromNbt(nbt);
        eggCooldown = nbt.getInt("EggCooldown");
        if (nbt.contains("MotherSaturation")) {
            saturationSystem.setSaturation(nbt.getFloat("MotherSaturation"));
        }
        if (nbt.contains("MotherDecay")) {
            saturationSystem.setDecayPerTick(nbt.getFloat("MotherDecay"));
        }
        try {
            saturationSystem.setRelationMode(RelationMode.valueOf(nbt.getString("MotherRelationMode")));
        } catch (IllegalArgumentException | NullPointerException invalidMode) {
            saturationSystem.setRelationMode(RelationMode.SYMBIOTIC);
        }
        float foodConversion = nbt.contains("MotherFoodConversion")
                ? nbt.getFloat("MotherFoodConversion")
                : 1.0f;
        float influence = nbt.contains("MotherInfluence")
                ? nbt.getFloat("MotherInfluence")
                : 1.0f;
        saturationSystem.setCustomFactors(foodConversion, influence);
    }

    @Override
    public void writeCustomDataToNbt(NbtCompound nbt) {
        super.writeCustomDataToNbt(nbt);
        nbt.putInt("EggCooldown", eggCooldown);
        nbt.putFloat("MotherSaturation", saturationSystem.getSaturation());
        nbt.putFloat("MotherDecay", saturationSystem.getDecayPerTick());
        nbt.putString("MotherRelationMode", saturationSystem.getRelationMode().name());
        nbt.putFloat("MotherFoodConversion", saturationSystem.getFoodConversionRate());
        nbt.putFloat("MotherInfluence", saturationSystem.getInfluenceStrength());
    }

    @Override
    public void onDeath(DamageSource source) {
        super.onDeath(source);
        if (!this.getWorld().isClient) {
            this.dropStack(new ItemStack(com.chongnaojihua.ModItems.BROOD_EGG), 1.0f);
            if (this.getWorld() instanceof ServerWorld serverWorld) {
                MotherRegistry.get(serverWorld.getServer()).release(this.getUuid());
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
