package com.sjkz1.sjkz1_cursed_lets_play.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Player.class)
public abstract class PlayerMixin extends LivingEntity {


    @Shadow
    public int experienceLevel;

    protected PlayerMixin() {
        super(null, null);
    }

    @ModifyExpressionValue(method = "getBaseExperienceReward",at = @At(value = "INVOKE", target = "Ljava/lang/Math;min(II)I"))
    public int sjkz1$getBaseExperienceReward(int original) {
        return this.experienceLevel * 7;
    }
}
