package com.sjkz1.sjkz1_cursed_lets_play.client.mixin.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientLevel.class)
public class ClientLevelMixin {


    @Shadow
    @Final
    private Minecraft minecraft;


    /**
     * @author SteveKung
     */


    @Nullable
    @Inject(method = "getMarkerParticleTarget", cancellable = true, at = @At("HEAD"))
    private void displayLightParticleInSurvival(CallbackInfoReturnable<Block> info) {

        if ((this.minecraft.gameMode.getPlayerMode() == GameType.SURVIVAL && this.minecraft.player.isHolding(Items.LIGHT))) {
            info.setReturnValue(Block.byItem(Items.LIGHT));
        }
    }
}