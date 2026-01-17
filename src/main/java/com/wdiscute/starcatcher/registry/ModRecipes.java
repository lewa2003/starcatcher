package com.wdiscute.starcatcher.registry;

import com.wdiscute.starcatcher.Starcatcher;
import com.wdiscute.starcatcher.recipe.FishingRodSmithingRecipe;
import com.wdiscute.starcatcher.recipe.ModifierShapedRecipe;
import com.wdiscute.starcatcher.recipe.ModifierShapelessRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;

public class ModRecipes {

    public static final RecipeSerializer<FishingRodSmithingRecipe> FISHING_ROD_SMITHING =
            Registry.register(Registries.RECIPE_SERIALIZER,
                    ResourceLocation.of(Starcatcher.MOD_ID, "fishing_rod_smithing"),
                    new FishingRodSmithingRecipe.Serializer());

    public static final RecipeSerializer<ModifierShapedRecipe> MODIFIER_SHAPED_RECIPE =
            Registry.register(Registries.RECIPE_SERIALIZER,
                    ResourceLocation.of(Starcatcher.MOD_ID, "modifier_shaped_recipe"),
                    new ModifierShapedRecipe.Serializer());

    public static final RecipeSerializer<ModifierShapelessRecipe> MODIFIER_SHAPELESS_RECIPE =
            Registry.register(Registries.RECIPE_SERIALIZER,
                    ResourceLocation.of(Starcatcher.MOD_ID, "modifier_shapeless_recipe"),
                    new ModifierShapelessRecipe.Serializer());

    public static void register() {
        Starcatcher.LOGGER.info("Registering ModRecipes for " + Starcatcher.MOD_ID);
    }
}
