package com.sjkz1.sjkz1_cursed_lets_play.feature.airdrop;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootTable;
import org.jetbrains.annotations.NotNull;

public enum AirDropTier {
    UNCOMMON(0.2F, BuiltInLootTables.BASTION_TREASURE, Blocks.GREEN_SHULKER_BOX.defaultBlockState()),
    RARE(0.1F, BuiltInLootTables.ANCIENT_CITY,Blocks.BLUE_SHULKER_BOX.defaultBlockState()),
    LEGENDARY(0.5F, BuiltInLootTables.END_CITY_TREASURE,Blocks.RED_SHULKER_BOX.defaultBlockState());

    private final float chance;
    private final ResourceKey<LootTable> loot;
    private final BlockState state;

     AirDropTier(float chance, @NotNull ResourceKey<LootTable> loot,@NotNull BlockState state) {
       this.chance = chance;
       this.loot = loot;
       this.state = state;
    }

    public float getChance() {
        return chance;
    }

    public BlockState getState() {
        return state;
    }

    public ResourceKey<LootTable> getLoot() {
        return loot;
    }
}
