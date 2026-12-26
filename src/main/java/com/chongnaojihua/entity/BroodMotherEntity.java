package com.chongnaojihua.entity;

import com.chongnaojihua.brain.BrainSnapshot;
import com.chongnaojihua.brain.MotherBrainThread;
import com.chongnaojihua.brain.SensoryFrameEncoder;
import com.chongnaojihua.agent.TaskManager;
import com.chongnaojihua.system.EggType;
import com.chongnaojihua.system.RelationMode;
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
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.particle.ParticleTypes;
import com.chongnaojihua.block.ModBlocks;
import com.chongnaojihua.brain.ActionType;
import com.chongnaojihua.brain.MotorCommand;
import com.chongnaojihua.brain.Intent;
import net.minecraft.entity.mob.HostileEntity;

public class BroodMotherEntity extends InsectEntity {
    private int eggCooldown = 400;
    private final MotherBrainThread motherBrain;
    private final TaskManager taskManager = new TaskManager();
    private int sensoryFrameCooldown;
    private long dispatchedBrainTick = -1L;
    private BlockPos cachedHivePos;
    private int hiveSearchCooldown;
    private String cachedHiveDimension;

    public BroodMotherEntity(EntityType<? extends AnimalEntity> type, World world) {
        super(type, world, 0.02f);
        motherBrain = world.isClient ? null : new MotherBrainThread(this.getUuid());
        this.setCustomName(net.minecraft.text.Text.literal("母虫"));
        this.setCustomNameVisible(true);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return AnimalEntity.createMobAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 40.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.16)
                .add(EntityAttributes.GENERIC_ARMOR, 2.0);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new EatDroppedFoodGoal(this));
        this.goalSelector.add(1, new WanderAroundFarGoal(this, 0.6));
        this.goalSelector.add(2, new LookAtEntityGoal(this, PlayerEntity.class, 8.0f));
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.getWorld().isClient) {
            ServerWorld serverWorld = (ServerWorld) this.getWorld();
            MotherRegistry registry = MotherRegistry.get(serverWorld.getServer());
            if (registry.isEmpty()) {
                if (!registry.tryClaim(this.getUuid(), serverWorld)) {
                    this.discard();
                    return;
                }
            } else if (!registry.isRegistered(this.getUuid())) {
                this.discard();
                return;
            }
            registry.updateLocation(this.getUuid(), serverWorld, this.getBlockPos());
        }
        if (!this.getWorld().isClient && --sensoryFrameCooldown <= 0) {
            sensoryFrameCooldown = 1;
            ServerWorld serverWorld = (ServerWorld) this.getWorld();
            if (motherBrain != null) {
                updateCachedHivePos(serverWorld);
                motherBrain.offer(SensoryFrameEncoder.encode(
                        serverWorld,
                        this,
                        this.getUuid(),
                        cachedHivePos == null ? this.getBlockPos() : cachedHivePos,
                        saturationSystem.getSaturation() / saturationSystem.getCapacity()
                ));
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
                if (eggCooldown <= 0 && snapshot.intent().type() == com.chongnaojihua.brain.IntentType.REPRODUCE) {
                    tryLayEgg(snapshot.intent());
                }
            }
            taskManager.expireTasks(this.getWorld().getTime());
        }
        if (!this.getWorld().isClient && eggCooldown > 0) {
            eggCooldown--;
        }
    }

    private void tryLayEgg(Intent intent) {
        Double eggValue = intent.params().get("egg");
        if (eggValue == null || !Double.isFinite(eggValue)
                || eggValue != Math.rint(eggValue)
                || eggValue < 0 || eggValue >= EggType.values().length) {
            eggCooldown = 100;
            return;
        }
        EggType eggType = EggType.values()[eggValue.intValue()];
        if (eggType == EggType.MOTHER || !saturationSystem.consumeEgg(eggType)) {
            eggCooldown = 100;
            return;
        }

        ServerWorld world = (ServerWorld) this.getWorld();
        CocoonEntity cocoon = ModEntities.COCOON.create(world);
        if (cocoon == null) {
            saturationSystem.refundEgg(eggType);
            eggCooldown = 100;
            return;
        }
        cocoon.refreshPositionAndAngles(
                this.getX() + 0.5,
                this.getY(),
                this.getZ() + 0.5,
                this.getYaw(),
                0.0f
        );
        cocoon.setCocoonType(toCocoonType(eggType));
        if (world.spawnEntity(cocoon)) {
            eggCooldown = 800;
        } else {
            saturationSystem.refundEgg(eggType);
            eggCooldown = 100;
        }
    }

    private void executeMotorCommand(MotorCommand command, float confidence) {
        if (command == null || command.velocity() == null
                || !Float.isFinite(confidence)
                || !Float.isFinite(command.actionStrength())
                || !Float.isFinite(command.yawDelta())
                || !Float.isFinite(command.pitchDelta())
                || !Double.isFinite(command.velocity().x)
                || !Double.isFinite(command.velocity().y)
                || !Double.isFinite(command.velocity().z)
                || command.action() == null) {
            return;
        }
        if (command.action() == ActionType.IDLE) {
            this.setSprinting(false);
            this.setVelocity(0.0, this.getVelocity().y, 0.0);
            return;
        }
        if (confidence < 0.20f || command.actionStrength() < 0.20f) {
            return;
        }
        float strength = MathHelper.clamp(command.actionStrength(), 0.0f, 1.0f);
        this.setYaw(this.getYaw() + MathHelper.clamp(command.yawDelta(), -180.0f, 180.0f));
        this.setPitch(MathHelper.clamp(
                this.getPitch() + MathHelper.clamp(command.pitchDelta(), -90.0f, 90.0f),
                -90.0f,
                90.0f
        ));
        this.setSprinting(command.sprint());
        if (command.jump() && this.isOnGround()) {
            this.setVelocity(this.getVelocity().x, 0.42, this.getVelocity().z);
        }
        switch (command.action()) {
            case FLEE, MOVE, GATHER, INTERACT, BUILD -> {
                Vec3d requestedVelocity = command.velocity();
                double requestedSpeed = requestedVelocity.horizontalLength();
                if (!Double.isFinite(requestedSpeed)) {
                    return;
                }
                if (requestedSpeed > 1.0E-5) {
                    double maxSpeed = this.getAttributeValue(EntityAttributes.GENERIC_MOVEMENT_SPEED);
                    if (command.sprint()) {
                        maxSpeed *= 1.35;
                    }
                    Vec3d horizontalVelocity = requestedVelocity.multiply(
                            Math.min(1.0, maxSpeed / requestedSpeed) * strength
                    );
                    double yVelocity = Math.abs(requestedVelocity.y) > 1.0E-5
                            ? MathHelper.clamp(requestedVelocity.y * strength, -0.42, 0.42)
                            : this.getVelocity().y;
                    if (command.jump() && this.isOnGround()) {
                        yVelocity = Math.max(yVelocity, 0.42);
                    }
                    this.setVelocity(horizontalVelocity.x, yVelocity, horizontalVelocity.z);
                }
            }
            case ATTACK -> {
                HostileEntity target = this.getWorld().getEntitiesByClass(
                                HostileEntity.class,
                                this.getBoundingBox().expand(16.0),
                                entity -> entity.isAlive())
                        .stream()
                        .min(java.util.Comparator.comparingDouble(this::squaredDistanceTo))
                        .orElse(null);
                if (target != null && this.squaredDistanceTo(target) <= 9.0) {
                    target.damage(this.getDamageSources().mobAttack(this), 4.0f * strength);
                } else if (target != null) {
                    Vec3d direction = new Vec3d(
                            target.getX() - this.getX(),
                            0.0,
                            target.getZ() - this.getZ()
                    ).normalize();
                    float targetYaw = (float) (Math.atan2(-direction.x, direction.z) * 180.0 / Math.PI);
                    this.setYaw(targetYaw);
                    double speed = Math.min(
                            this.getAttributeValue(EntityAttributes.GENERIC_MOVEMENT_SPEED),
                            0.16
                    ) * strength;
                    this.setVelocity(direction.x * speed, this.getVelocity().y, direction.z * speed);
                }
            }
            case IDLE -> {
            }
        }
    }

    private void updateCachedHivePos(ServerWorld world) {
        String currentDimension = world.getRegistryKey().getValue().toString();
        if (!currentDimension.equals(cachedHiveDimension)) {
            cachedHivePos = null;
            hiveSearchCooldown = 0;
            cachedHiveDimension = currentDimension;
        }
        if (cachedHivePos != null
                && world.isChunkLoaded(cachedHivePos)
                && !world.getBlockState(cachedHivePos).isOf(ModBlocks.HIVE_BLOCK)) {
            cachedHivePos = null;
            hiveSearchCooldown = 0;
        }
        if (cachedHivePos != null) {
            return;
        }
        if (--hiveSearchCooldown <= 0) {
            cachedHivePos = findNearbyHive(world, this.getBlockPos());
            hiveSearchCooldown = 200;
        }
    }

    @Nullable
    private BlockPos findNearbyHive(ServerWorld world, BlockPos origin) {
        for (int radius = 0; radius <= 8; radius++) {
            for (int dx = -radius; dx <= radius; dx++) {
                for (int dy = -radius; dy <= radius; dy++) {
                    for (int dz = -radius; dz <= radius; dz++) {
                        if (Math.max(Math.max(Math.abs(dx), Math.abs(dy)), Math.abs(dz)) != radius) {
                            continue;
                        }
                        BlockPos candidate = origin.add(dx, dy, dz);
                        if (world.getBlockState(candidate).isOf(ModBlocks.HIVE_BLOCK)) {
                            return candidate.toImmutable();
                        }
                    }
                }
            }
        }
        return null;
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
            player.sendMessage(net.minecraft.text.Text.literal("这不是母虫可食用的食物。"), true);
            return ActionResult.PASS;
        }
        float before = saturationSystem.getSaturation();
        feedMother(nutrition);
        float gained = saturationSystem.getSaturation() - before;
        if (gained <= 0.0f) {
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
                "喂食成功，饱食度 +" + String.format(java.util.Locale.ROOT, "%.1f", gained)
                        + "（当前 " + String.format(java.util.Locale.ROOT, "%.1f",
                        saturationSystem.getSaturation()) + "）"), true);
        ServerWorld serverWorld = (ServerWorld) this.getWorld();
        serverWorld.playSound(
                null,
                this.getBlockPos(),
                SoundEvents.ENTITY_GENERIC_EAT,
                SoundCategory.NEUTRAL,
                0.8f,
                0.9f + this.getRandom().nextFloat() * 0.2f
        );
        serverWorld.spawnParticles(
                ParticleTypes.HEART,
                this.getX(),
                this.getY() + this.getHeight() + 0.2,
                this.getZ(),
                3,
                0.25,
                0.15,
                0.25,
                0.0
        );
        return ActionResult.CONSUME;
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
        feed(nutrition);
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
            motherBrain.close(reason == Entity.RemovalReason.CHANGED_DIMENSION);
        }
        if (!this.getWorld().isClient
                && (reason == Entity.RemovalReason.KILLED || reason == Entity.RemovalReason.DISCARDED)
                && this.getWorld() instanceof ServerWorld serverWorld) {
            MotherRegistry.get(serverWorld.getServer()).release(this.getUuid());
        }
        super.remove(reason);
    }

    @Override
    public void readCustomDataFromNbt(NbtCompound nbt) {
        super.readCustomDataFromNbt(nbt);
        eggCooldown = nbt.getInt("EggCooldown");
        if (nbt.contains("CachedHivePos")) {
            cachedHivePos = BlockPos.fromLong(nbt.getLong("CachedHivePos"));
            cachedHiveDimension = nbt.getString("CachedHiveDimension");
        } else {
            cachedHivePos = null;
            cachedHiveDimension = null;
        }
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
        if (cachedHivePos != null && cachedHiveDimension != null) {
            nbt.putLong("CachedHivePos", cachedHivePos.asLong());
            nbt.putString("CachedHiveDimension", cachedHiveDimension);
        }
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
