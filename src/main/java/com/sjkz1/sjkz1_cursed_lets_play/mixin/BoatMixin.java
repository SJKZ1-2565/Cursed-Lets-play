package com.sjkz1.sjkz1_cursed_lets_play.mixin;

import net.minecraft.world.entity.Leashable;
import net.minecraft.world.entity.vehicle.AbstractBoat;
import net.minecraft.world.entity.vehicle.VehicleEntity;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(AbstractBoat.class)
public abstract class BoatMixin extends VehicleEntity implements Leashable {


    BoatMixin() {
        super(null, null);
    }

    @Override
    public float maxUpStep() {
        return 0.1F;
    }
}
