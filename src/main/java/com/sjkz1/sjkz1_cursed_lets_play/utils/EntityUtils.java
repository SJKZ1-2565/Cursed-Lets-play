package com.sjkz1.sjkz1_cursed_lets_play.utils;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class EntityUtils {

    public static void entityDropItem(Entity entity, Level level, ItemStack itemStack) {
        if (entity != null && level != null) {
            if (!level.isClientSide() && entity instanceof LivingEntity livingEntity) {
                ItemEntity itemEntity = new ItemEntity(level,entity.getOnPos().getX(),entity.getOnPos().getY(),entity.getOnPos().getZ(),itemStack);
                livingEntity.level().addFreshEntity(itemEntity);
            }
        }
    }
}
