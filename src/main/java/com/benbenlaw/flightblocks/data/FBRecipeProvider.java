package com.benbenlaw.flightblocks.data;

import com.benbenlaw.flightblocks.block.FBBLocks;
import net.minecraft.advancements.Advancement;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;
import net.neoforged.neoforge.common.Tags;

public class FBRecipeProvider extends RecipeProvider {

    public FBRecipeProvider(BootstrapContext<Recipe<?>> recipes, BootstrapContext<Advancement> advancements) {
        super(recipes, advancements);
    }

    @Override
    protected void buildRecipes() {
        //Flight Block
        shaped(RecipeCategory.MISC, FBBLocks.FLIGHT_BLOCK.get())
                .pattern("ABA")
                .pattern("CCC")
                .define('A', Items.IRON_BARS)
                .define('B', Items.FIREWORK_ROCKET)
                .define('C', Tags.Items.INGOTS_IRON)
                .group("utility")
                .unlockedBy("has_item", has(Tags.Items.INGOTS_IRON))
                .save(output);
    }
}
