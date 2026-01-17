package com.wdiscute.starcatcher.recipe;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.wdiscute.starcatcher.registry.ModRecipes;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

public class ModifierShapelessRecipe implements CraftingRecipe
{
    final String group;
    final CraftingBookCategory category;
    final ItemStack result;
    final NonNullList<Ingredient> ingredients;
    private final boolean isSimple;
    private final List<ResourceLocation> modifiers;

    public ModifierShapelessRecipe(String group, CraftingBookCategory category, ItemStack result, NonNullList<Ingredient> ingredients, List<ResourceLocation> modifiers)
    {
        this.group = group;
        this.category = category;
        this.result = result;
        this.ingredients = ingredients;
        this.isSimple = ingredients.stream().allMatch(Ingredient::isEmpty);
        this.modifiers = modifiers;
    }

    @Override
    public RecipeSerializer<? extends CraftingRecipe> getSerializer()
    {
        return ModRecipes.MODIFIER_SHAPELESS_RECIPE;
    }

    @Override
    public String getGroup()
    {
        return this.group;
    }

    @Override
    public CraftingBookCategory category()
    {
        return this.category;
    }

    @Override
    public ItemStack getResultItem(HolderLookup.Provider registries)
    {
        return this.result;
    }

    @Override
    public NonNullList<Ingredient> getIngredients()
    {
        return this.ingredients;
    }

    public boolean matches(CraftingInput input, Level level)
    {
        if (input.ingredientCount() != this.ingredients.size())
        {
            return false;
        }
        else if (!isSimple)
        {
            List<ItemStack> nonEmptyItems = new ArrayList<>(input.ingredientCount());
            for (int i = 0; i < input.size(); i++) {
                ItemStack stack = input.getItem(i);
                if (!stack.isEmpty()) {
                    nonEmptyItems.add(stack);
                }
            }
            return matchIngredients(nonEmptyItems, this.ingredients);
        }
        else
        {
            return input.size() == 1 && this.ingredients.size() == 1
                    ? this.ingredients.getFirst().test(input.getItem(0))
                    : input.stackedContents().canCraft(this, null);
        }
    }

    /**
     * Simple ingredient matching for shapeless recipes.
     * Checks if ingredients can be matched to input items in any order.
     */
    private static boolean matchIngredients(List<ItemStack> inputs, List<Ingredient> ingredients)
    {
        if (inputs.size() != ingredients.size()) {
            return false;
        }

        BitSet usedInputs = new BitSet(inputs.size());

        for (Ingredient ingredient : ingredients)
        {
            boolean found = false;
            for (int i = 0; i < inputs.size(); i++)
            {
                if (!usedInputs.get(i) && ingredient.test(inputs.get(i)))
                {
                    usedInputs.set(i);
                    found = true;
                    break;
                }
            }
            if (!found) {
                return false;
            }
        }

        return true;
    }

    public ItemStack assemble(CraftingInput input, HolderLookup.Provider registries)
    {
        return this.result.copy();
    }

    @Override
    public boolean canCraftInDimensions(int width, int height)
    {
        return width * height >= this.ingredients.size();
    }

    public static class Serializer implements RecipeSerializer<ModifierShapelessRecipe>
    {
        private static final MapCodec<ModifierShapelessRecipe> CODEC = RecordCodecBuilder.mapCodec(
                instance -> instance.group(
                                Codec.STRING.optionalFieldOf("group", "").forGetter(r -> r.group),
                                CraftingBookCategory.CODEC.fieldOf("category").orElse(CraftingBookCategory.MISC).forGetter(r -> r.category),
                                ItemStack.STRICT_CODEC.fieldOf("result").forGetter(r -> r.result),
                                Ingredient.CODEC
                                        .listOf()
                                        .fieldOf("ingredients")
                                        .flatXmap(
                                                list -> {
                                                    Ingredient[] ingredients = list.toArray(Ingredient[]::new);
                                                    if (ingredients.length == 0)
                                                    {
                                                        return DataResult.error(() -> "No ingredients for shapeless recipe");
                                                    }
                                                    else if (ingredients.length > 9)
                                                    {
                                                        return DataResult.error(() -> "Too many ingredients for shapeless recipe. The maximum is: 9");
                                                    }
                                                    return DataResult.success(NonNullList.of(Ingredient.EMPTY, ingredients));
                                                },
                                                DataResult::success
                                        )
                                        .forGetter(r -> r.ingredients),
                                ResourceLocation.CODEC.listOf().fieldOf("modifiers").forGetter(r -> r.modifiers)
                        )
                        .apply(instance, ModifierShapelessRecipe::new)
        );

        public static final StreamCodec<RegistryFriendlyByteBuf, ModifierShapelessRecipe> STREAM_CODEC = StreamCodec.of(
                ModifierShapelessRecipe.Serializer::toNetwork, ModifierShapelessRecipe.Serializer::fromNetwork
        );

        @Override
        public MapCodec<ModifierShapelessRecipe> codec()
        {
            return CODEC;
        }

        @Override
        public StreamCodec<RegistryFriendlyByteBuf, ModifierShapelessRecipe> streamCodec()
        {
            return STREAM_CODEC;
        }

        private static ModifierShapelessRecipe fromNetwork(RegistryFriendlyByteBuf buffer)
        {
            String group = buffer.readUtf();
            CraftingBookCategory category = buffer.readEnum(CraftingBookCategory.class);
            int size = buffer.readVarInt();
            NonNullList<Ingredient> ingredients = NonNullList.withSize(size, Ingredient.EMPTY);
            ingredients.replaceAll(ingredient -> Ingredient.CONTENTS_STREAM_CODEC.decode(buffer));
            ItemStack result = ItemStack.STREAM_CODEC.decode(buffer);
            List<ResourceLocation> modifiers = ResourceLocation.STREAM_CODEC.apply(ByteBufCodecs.list()).decode(buffer);
            return new ModifierShapelessRecipe(group, category, result, ingredients, modifiers);
        }

        private static void toNetwork(RegistryFriendlyByteBuf buffer, ModifierShapelessRecipe recipe)
        {
            buffer.writeUtf(recipe.group);
            buffer.writeEnum(recipe.category);
            buffer.writeVarInt(recipe.ingredients.size());

            for (Ingredient ingredient : recipe.ingredients)
            {
                Ingredient.CONTENTS_STREAM_CODEC.encode(buffer, ingredient);
            }

            ItemStack.STREAM_CODEC.encode(buffer, recipe.result);
            ResourceLocation.STREAM_CODEC.apply(ByteBufCodecs.list()).encode(buffer, recipe.modifiers);
        }
    }
}
