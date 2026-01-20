package com.sjkz1.sjkz1_cursed_lets_play.mixin;

import net.minecraft.world.level.block.Blocks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Blocks.class)
public class BlocksMixin {

    @ModifyConstant(method = "<clinit>", constant = @Constant(floatValue = -1.0F),
            slice = @Slice(
                    from = @At(value = "CONSTANT", args = "stringValue=light"),
                    to = @At(value = "CONSTANT", args = "stringValue=iron_trapdoor")),
            require = 1, allow = 1)
    private static float modifyLightStrength(float defaultValue) {
        return 0.1F;
    }

}
