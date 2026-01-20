package com.sjkz1.sjkz1_cursed_lets_play.mixin;

import com.sjkz1.sjkz1_cursed_lets_play.utils.EntityUtils;
import net.minecraft.world.entity.ItemSteerable;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.Pig;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(Pig.class)
public abstract class PigMixin extends Animal implements ItemSteerable {


    PigMixin() {
        super(null, null);
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (this.tickCount % 6000 == 0) {
            ItemStack itemStack = Items.COOKED_PORKCHOP.getDefaultInstance();
            itemStack.setCount(1);
            EntityUtils.entityDropItem(Pig.class.cast(this), this.level(), itemStack);
        }
    }
}
