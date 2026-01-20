package com.sjkz1.sjkz1_cursed_lets_play.client.generator;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public class CursedLetsPlayRecipeProvider extends FabricRecipeProvider {


    public CursedLetsPlayRecipeProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected @NotNull RecipeProvider createRecipeProvider(HolderLookup.Provider registryLookup, RecipeOutput exporter) {
        return new RecipeProvider(registryLookup, exporter) {
            @Override
            public void buildRecipes() {
                HolderLookup.RegistryLookup<Item> itemLookup = registries.lookupOrThrow(Registries.ITEM);

                shapeless(RecipeCategory.REDSTONE, Items.STRING,4)
                        .requires(ItemTags.WOOL)
                        .unlockedBy(getHasName(Items.STRING), has(ItemTags.WOOL))
                        .save(output);
                shapeless(RecipeCategory.BUILDING_BLOCKS, Items.LIGHT,2)
                        .requires(Items.TORCH)
                        .unlockedBy(getHasName(Items.LIGHT), has(Items.TORCH))
                        .save(output);
            }
        };
    }

    @Override
    public String getName() {
        return "CursedLetsPlayRecipeProvider";
    }
}
