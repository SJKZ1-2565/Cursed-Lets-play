package com.sjkz1.sjkz1_cursed_lets_play;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class CursedLetsPlay implements ModInitializer {

    public static Logger LOGGER = LogManager.getLogger();

    @Override
    public void onInitialize() {
        UseBlockCallback.EVENT.register(this::harvestCrop);
    }

    private InteractionResult harvestCrop(Player player, Level level, InteractionHand interactionHand, BlockHitResult blockHitResult) {
        if (!level.isClientSide()) {
            BlockPos pos = blockHitResult.getBlockPos();
            BlockState state = level.getBlockState(pos);
            if (state.is(BlockTags.CROPS) && state.getValue(CropBlock.AGE) == CropBlock.MAX_AGE && player.getMainHandItem().isEmpty()) {
                level.destroyBlock(pos, true, player);
                level.setBlockAndUpdate(pos, state.setValue(CropBlock.AGE, 0));
                return InteractionResult.SUCCESS_SERVER;
            }
        }
        return InteractionResult.PASS;
    }
}
