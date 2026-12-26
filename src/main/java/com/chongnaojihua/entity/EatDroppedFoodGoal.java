package com.chongnaojihua.entity;

import java.util.EnumSet;

import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Box;

final class EatDroppedFoodGoal extends Goal {
    private static final double SEARCH_RANGE = 12.0;
    private final InsectEntity insect;
    private ItemEntity target;
    private int startedAt;

    EatDroppedFoodGoal(InsectEntity insect) {
        this.insect = insect;
        setControls(EnumSet.of(Control.MOVE, Control.LOOK));
    }

    @Override
    public boolean canStart() {
        if (insect.getSaturationSystem().getSaturation() >= insect.getSaturationSystem().getCapacity()) {
            return false;
        }
        if (hasNearbyThreat()) {
            return false;
        }
        Box searchBox = insect.getBoundingBox().expand(SEARCH_RANGE);
        target = insect.getWorld().getEntitiesByClass(
                        ItemEntity.class,
                        searchBox,
                        item -> item.isAlive() && InsectFood.nutrition(item.getStack()) > 0.0f
                ).stream()
                .min(java.util.Comparator.comparingDouble(insect::squaredDistanceTo))
                .orElse(null);
        return target != null;
    }

    @Override
    public boolean shouldContinue() {
        return target != null
                && insect.age - startedAt < 600
                && !hasNearbyThreat()
                && target.isAlive()
                && !target.getStack().isEmpty()
                && insect.getSaturationSystem().getSaturation() < insect.getSaturationSystem().getCapacity();
    }

    @Override
    public void start() {
        startedAt = insect.age;
        if (target != null) {
            insect.getNavigation().startMovingTo(target, 1.0);
        }
    }

    @Override
    public void stop() {
        target = null;
        insect.getNavigation().stop();
    }

    @Override
    public void tick() {
        if (target == null) {
            return;
        }
        insect.getLookControl().lookAt(target);
        if (insect.squaredDistanceTo(target) > 3.0) {
            return;
        }

        ItemStack stack = target.getStack();
        boolean wasHoneyBottle = stack.isOf(Items.HONEY_BOTTLE);
        float gained = insect.feed(InsectFood.nutrition(stack));
        if (gained <= 0.0f) {
            return;
        }
        stack.decrement(1);
        if (stack.isEmpty()) {
            target.discard();
        } else {
            target.setStack(stack);
        }
        if (wasHoneyBottle) {
            insect.getWorld().spawnEntity(new ItemEntity(
                    insect.getWorld(),
                    insect.getX(),
                    insect.getY(),
                    insect.getZ(),
                    new ItemStack(Items.GLASS_BOTTLE)
            ));
        }
        insect.getWorld().playSound(
                null,
                insect.getBlockPos(),
                SoundEvents.ENTITY_GENERIC_EAT,
                SoundCategory.NEUTRAL,
                0.4f,
                0.9f + insect.getRandom().nextFloat() * 0.2f
        );
    }

    private boolean hasNearbyThreat() {
        return !insect.getWorld().getEntitiesByClass(
                HostileEntity.class,
                insect.getBoundingBox().expand(8.0),
                HostileEntity::isAlive
        ).isEmpty();
    }
}
