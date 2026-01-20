package com.sjkz1.sjkz1_cursed_lets_play.feature.airdrop;

import com.sjkz1.sjkz1_cursed_lets_play.CursedLetsPlay;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.world.level.block.state.BlockState;

import java.util.Random;


public class AirDropSpawner {

    public static void spawnAirDrops(Level level, BlockPos pos) {
        for (AirDropTier dropTier : AirDropTier.values()) {
            RandomSource rand = level.getRandom();
            if (rand.nextFloat() < dropTier.getChance()) {
                BlockState blockState = dropTier.getState();
                ShulkerBoxBlockEntity shulkerBoxBlockEntity = new ShulkerBoxBlockEntity(pos, blockState);
                shulkerBoxBlockEntity.setLootTable(dropTier.getLoot());
                level.setBlockAndUpdate(pos, blockState);
                level.setBlockEntity(shulkerBoxBlockEntity);
                FallingBlockEntity fallingBlockEntity = FallingBlockEntity.fall(level, pos, blockState);
                CompoundTag customTag = new CompoundTag();
                customTag.putString("LootTable", dropTier.getLoot().location().toString());
                fallingBlockEntity.blockData = customTag;
                CursedLetsPlay.LOGGER.debug("Spawning air drops");
            }
        }
    }

}
