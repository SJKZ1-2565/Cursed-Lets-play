package com.sjkz1.sjkz1_cursed_lets_play.mixin;

import com.sjkz1.sjkz1_cursed_lets_play.utils.BlockUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LightBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;


/**
 * @author SteveKunG
 */
@Mixin(LightBlock.class)
public class LightBlockMixin extends Block {


    LightBlockMixin() {
        super(null);
    }

    @Inject(method = "useWithoutItem", at = @At("TAIL"))
    private void spawnLightParticleOnUse(BlockState blockState, Level level, BlockPos blockPos, Player player, BlockHitResult blockHitResult, CallbackInfoReturnable<InteractionResult> cir) {
        if (level.isClientSide()) {
            level.addParticle(new BlockParticleOption(ParticleTypes.BLOCK_MARKER, blockState.cycle(LightBlock.LEVEL)), blockPos.getX() + 0.5, blockPos.getY() + 0.5, blockPos.getZ() + 0.5, 0.0, 0.0, 0.0);
        }
    }


    @Override
    protected void spawnDestroyParticles(Level level, Player player, BlockPos blockPos, BlockState blockState) {
        BlockState newState = blockState.setValue(LightBlock.LEVEL, BlockUtils.getRelative(LightBlock.LEVEL.getPossibleValues(), blockState.getValue(LightBlock.LEVEL), true));
        if (!level.isClientSide()) {
            level.setBlockAndUpdate(blockPos, newState);
        } else {
            level.addParticle(new BlockParticleOption(ParticleTypes.BLOCK_MARKER, newState), blockPos.getX() + 0.5, blockPos.getY() + 0.5, blockPos.getZ() + 0.5, 0.0, 0.0, 0.0);
        }
    }

    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext blockPlaceContext) {
        FluidState fluidState = blockPlaceContext.getLevel().getFluidState(blockPlaceContext.getClickedPos());
        return this.defaultBlockState().setValue(LightBlock.WATERLOGGED, fluidState.is(FluidTags.WATER) && fluidState.getAmount() == 8);
    }

    @Override
    protected void attack(BlockState blockState, Level level, BlockPos blockPos, Player player) {
        var newState = blockState.setValue(LightBlock.LEVEL, BlockUtils.getRelative(LightBlock.LEVEL.getPossibleValues(), blockState.getValue(LightBlock.LEVEL), true));
        if (!level.isClientSide()) {
            level.setBlockAndUpdate(blockPos, newState);
        }
    }

    @Override
    public void spawnAfterBreak(BlockState blockState, ServerLevel serverLevel, BlockPos blockPos, ItemStack itemStack, boolean bl) {
        if (bl) {
            ItemEntity item = new ItemEntity(serverLevel, blockPos.getX(), blockPos.getY(), blockPos.getZ(), Items.LIGHT.getDefaultInstance());
            serverLevel.addFreshEntity(item);
        }
    }
}
