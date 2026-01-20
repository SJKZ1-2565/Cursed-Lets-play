package com.sjkz1.sjkz1_cursed_lets_play.client;

import com.sjkz1.sjkz1_cursed_lets_play.client.generator.CursedLetsPlayBlockLootTableProvider;
import com.sjkz1.sjkz1_cursed_lets_play.client.generator.CursedLetsPlayRecipeProvider;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

public class CursedLetsPlayDataGenerator implements DataGeneratorEntrypoint {

    @Override
    public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();
//        pack.addProvider(CursedLetsPlayBlockLootTableProvider::new);
        pack.addProvider(CursedLetsPlayRecipeProvider::new);
    }

}
