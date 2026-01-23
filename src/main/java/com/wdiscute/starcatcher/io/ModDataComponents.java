package com.wdiscute.starcatcher.io;

import com.mojang.serialization.Codec;
import com.wdiscute.starcatcher.Starcatcher;
import com.wdiscute.starcatcher.secretnotes.SecretNote;
import com.wdiscute.starcatcher.storage.FishProperties;
import com.wdiscute.starcatcher.storage.TrophyProperties;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

/**
 * Data components registration for Fabric
 * Replaces NeoForge DeferredRegister with direct Registry calls
 */
public class ModDataComponents {

    // Bucketed fish
    public static final DataComponentType<SingleStackContainer> BUCKETED_FISH = register(
            "bucketed_fish",
            builder -> builder.persistent(SingleStackContainer.CODEC));

    // Rod menu components
    public static final DataComponentType<SingleStackContainer> BOBBER = register(
            "bobber",
            builder -> builder.persistent(SingleStackContainer.CODEC));

    public static final DataComponentType<SingleStackContainer> BAIT = register(
            "bait",
            builder -> builder.persistent(SingleStackContainer.CODEC));

    public static final DataComponentType<SingleStackContainer> HOOK = register(
            "hook",
            builder -> builder.persistent(SingleStackContainer.CODEC));

    public static final DataComponentType<TrophyProperties> TROPHY = register(
            "trophy",
            builder -> builder.persistent(TrophyProperties.CODEC));

    public static final DataComponentType<FishProperties> FISH_PROPERTIES = register(
            "fish_properties",
            builder -> builder.persistent(FishProperties.CODEC));

    public static final DataComponentType<SecretNote.Note> SECRET_NOTE = register(
            "secret_note",
            builder -> builder.persistent(SecretNote.Note.CODEC));

    public static final DataComponentType<SizeAndWeightInstance> SIZE_AND_WEIGHT = register(
            "size_and_weight",
            builder -> builder.persistent(SizeAndWeightInstance.CODEC));

    // Modifiers
    public static final DataComponentType<List<ResourceLocation>> MINIGAME_MODIFIERS = register(
            "minigame_modifiers",
            builder -> builder.persistent(ResourceLocation.CODEC.listOf()));

    public static final DataComponentType<List<ResourceLocation>> CATCH_MODIFIERS = register(
            "catch_modifiers",
            builder -> builder.persistent(ResourceLocation.CODEC.listOf()));

    public static final DataComponentType<ResourceLocation> TACKLE_SKIN = register(
            "tackle_skin",
            builder -> builder.persistent(ResourceLocation.CODEC));

    public static final DataComponentType<Boolean> NETHERITE_UPGRADE = register(
            "netherite_upgraded",
            builder -> builder.persistent(Codec.BOOL));

    // Helper methods for accessing components
    public static <T> void set(ItemStack stack, DataComponentType<T> component, T data) {
        stack.set(component, data);
    }

    public static <T> void set(ItemStack stack, Supplier<DataComponentType<T>> component, T data) {
        stack.set(component.get(), data);
    }

    @Nullable
    public static <T> T get(ItemStack stack, DataComponentType<T> component) {
        return stack.get(component);
    }

    @Nullable
    public static <T> T get(ItemStack stack, Supplier<DataComponentType<T>> component) {
        return stack.get(component.get());
    }

    public static <T> boolean has(ItemStack stack, DataComponentType<T> component) {
        return stack.has(component);
    }

    public static <T> boolean has(ItemStack stack, Supplier<DataComponentType<T>> component) {
        return stack.has(component.get());
    }

    public static <T> void remove(ItemStack stack, DataComponentType<T> component) {
        stack.remove(component);
    }

    public static <T> void remove(ItemStack stack, Supplier<DataComponentType<T>> component) {
        stack.remove(component.get());
    }

    @NotNull
    public static <T> T getOrDefault(ItemStack stack, DataComponentType<T> component, T defaultValue) {
        return stack.getOrDefault(component, defaultValue);
    }

    @NotNull
    public static <T> T getOrDefault(ItemStack stack, Supplier<DataComponentType<T>> component, T defaultValue) {
        return stack.getOrDefault(component.get(), defaultValue);
    }

    private static <T> DataComponentType<T> register(String name, UnaryOperator<DataComponentType.Builder<T>> builderOperator) {
        return Registry.register(
                BuiltInRegistries.DATA_COMPONENT_TYPE,
                Starcatcher.id(name),
                builderOperator.apply(DataComponentType.builder()).build()
        );
    }

    public static void register() {
        Starcatcher.LOGGER.info("Registering ModDataComponents for " + Starcatcher.MOD_ID);
    }
}
