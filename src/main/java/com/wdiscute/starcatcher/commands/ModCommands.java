package com.wdiscute.starcatcher.commands;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.wdiscute.starcatcher.Starcatcher;
import com.wdiscute.starcatcher.StarcatcherTags;
import com.wdiscute.starcatcher.io.FishCaughtCounter;
import com.wdiscute.starcatcher.io.ModDataComponents;
import com.wdiscute.starcatcher.io.attachments.FishingGuideAttachment;
import com.wdiscute.starcatcher.io.network.FishingStartedPayload;
import com.wdiscute.starcatcher.registry.custom.catchmodifiers.AbstractCatchModifier;
import com.wdiscute.starcatcher.registry.custom.minigamemodifiers.AbstractMinigameModifier;
import com.wdiscute.starcatcher.registry.custom.tackleskin.AbstractTackleSkin;
import com.wdiscute.starcatcher.storage.FishProperties;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.arguments.ResourceKeyArgument;
import net.minecraft.world.item.ItemStack;
import net.minecraft.resources.ResourceKey;
import net.minecraft.commands.Commands;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.Holder;

import com.mojang.brigadier.context.CommandContext;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;

public class ModCommands
{
    @SuppressWarnings("unchecked")
    private static <T> ResourceKey<T> getKey(CommandContext<CommandSourceStack> context, String name) {
        return (ResourceKey<T>) context.getArgument(name, ResourceKey.class);
    }

    private static final DynamicCommandExceptionType ERROR_ROD = new DynamicCommandExceptionType(
            o -> Component.translatableWithFallback("commands.starcatcher.rod_not_found", "Rod not found: %s", o)
    );

    private static final DynamicCommandExceptionType ERROR_EMPTY = new DynamicCommandExceptionType(
            o -> Component.translatableWithFallback("commands.starcatcher.rod_not_found", "Rod not found: %s", o)
    );

    private static final DynamicCommandExceptionType ERROR_FISH_ENTRY_INVALID = new DynamicCommandExceptionType(
            o -> Component.translatableWithFallback("commands.starcatcher.fish_entry_not_found", "Fish entry not found: %s", o)
    );

    private static final DynamicCommandExceptionType ERROR_MODIFIER_INVALID = new DynamicCommandExceptionType(
            o -> Component.translatableWithFallback("commands.starcatcher.modifier_not_found", "Modifier not found: %s", o)
    );


    public static void register(CommandDispatcher<CommandSourceStack> dispatcher, CommandBuildContext registryAccess)
    {
        dispatcher.register(Commands.literal("starcatcher")
                .requires(source -> source.hasPermission(2))


                //starcatcher simulate_fish starcatcher:aurora
                .then(Commands.literal("simulate_fish")
                        .then(Commands.argument("fish_entry", ResourceKeyArgument.key(Starcatcher.FISH_REGISTRY))
                                .executes(c ->
                                        startMinigame(
                                                c.getSource().getPlayer(),
                                                getKey(c, "fish_entry")
                                        )
                                )
                        )
                )


                //starcatcher add_modifier starcatcher:freeze_on_miss
                .then(Commands.literal("add_minigame_modifier")
                        .then(Commands.argument("modifier", ResourceKeyArgument.key(Starcatcher.MINIGAME_MODIFIERS))
                                .executes(c ->
                                        addMinigameModifier(
                                                c.getSource().getPlayer(),
                                                getKey(c, "modifier")
                                        )
                                ))
                )

                //starcatcher add_modifier starcatcher:ignore_daytime_and_weather_restrictions
                .then(Commands.literal("add_catch_modifier")
                        .then(Commands.argument("modifier", ResourceKeyArgument.key(Starcatcher.CATCH_MODIFIERS))
                                .executes(c ->
                                        addCatchModifier(
                                                c.getSource().getPlayer(),
                                                getKey(c, "modifier")
                                        )
                                ))
                )

                //starcatcher add_tackle_skin starcatcher:ignore_daytime_and_weather_restrictions
                .then(Commands.literal("add_tackle_skin")
                        .then(Commands.argument("modifier", ResourceKeyArgument.key(Starcatcher.TACKLE_SKIN))
                                .executes(c ->
                                        addTackleSkin(
                                                c.getSource().getPlayer(),
                                                getKey(c, "modifier")
                                        )
                                ))
                )

                //starcatcher remove_catch_modifier
                .then(Commands.literal("remove_minigame_modifier")
                        .executes(c ->
                                removeMinigameModifier(
                                        c.getSource().getPlayer()
                                )
                        )
                )

                //starcatcher remove_minigame_modifier
                .then(Commands.literal("remove_catch_modifier")
                        .executes(c ->
                                removeCatchModifier(
                                        c.getSource().getPlayer()
                                )
                        )
                )


                .then(Commands.literal("award_fish")
                        .executes(c -> awardAllFish(c.getSource().getPlayer()))
                        // -> /starcatcher award_fish all
                        .then(Commands.literal("all")
                                // -> /starcatcher award_fish all
                                .executes(c -> awardAllFish(c.getSource().getPlayer()))
                                // -> /starcatcher award_fish all 0 0 0
                                .then(Commands.argument("ticks", IntegerArgumentType.integer())
                                        .then(Commands.argument("size", IntegerArgumentType.integer())
                                                .then(Commands.argument("weight", IntegerArgumentType.integer())
                                                        .executes(c -> awardAllFish(
                                                                        c.getSource().getPlayer(),
                                                                        IntegerArgumentType.getInteger(c, "ticks"),
                                                                        IntegerArgumentType.getInteger(c, "size"),
                                                                        IntegerArgumentType.getInteger(c, "weight")
                                                                )
                                                        )
                                                )
                                        )
                                )
                        )
                        // -> starcatcher award_fish starcatcher:aurora
                        .then(Commands.argument("fish", ResourceKeyArgument.key(Starcatcher.FISH_REGISTRY))
                                .executes(c -> awardFish(
                                        c.getSource().getPlayer(),
                                        getKey(c, "fish"),
                                        0, 0, 0
                                ))
                                // -> /starcatcher award_fish 123, 123, 132
                                .then(Commands.argument("ticks", IntegerArgumentType.integer())
                                        .then(Commands.argument("size", IntegerArgumentType.integer())
                                                .then(Commands.argument("weight", IntegerArgumentType.integer())
                                                        .executes(c -> awardFish(
                                                                        c.getSource().getPlayer(),
                                                                        getKey(c, "fish"),
                                                                        IntegerArgumentType.getInteger(c, "ticks"),
                                                                        IntegerArgumentType.getInteger(c, "size"),
                                                                        IntegerArgumentType.getInteger(c, "weight")
                                                                )
                                                        )
                                                )
                                        )
                                )
                        )

                )


                .then(Commands.literal("revoke_fish")
                        // -> /starcatcher revoke_fish
                        .executes(c -> revokeAllFish(c.getSource().getPlayer()))
                        // -> /starcatcher revoke_fish all
                        .then(Commands.literal("all").executes(c -> revokeAllFish(c.getSource().getPlayer())))
                        // -> starcatcher revoke_fish starcatcher:aurora
                        .then(Commands.argument("fish", ResourceKeyArgument.key(Starcatcher.FISH_REGISTRY))
                                .executes(c -> revokeFish(
                                        c.getSource().getPlayer(),
                                        getKey(c, "fish")
                                ))
                        )
                )

        );
    }

    private static int revokeAllFish(ServerPlayer player)
    {
        FishingGuideAttachment.setFishesCaught(player, new java.util.HashMap<>());
        return 0;
    }

    private static int revokeFish(ServerPlayer player, ResourceKey<FishProperties> fish)
    {
        java.util.Map<ResourceLocation, FishCaughtCounter> fishesCaught = new java.util.HashMap<>(FishingGuideAttachment.getFishesCaught(player));
        fishesCaught.remove(fish.location());
        FishingGuideAttachment.setFishesCaught(player, fishesCaught);
        return 0;
    }

    private static int awardAllFish(ServerPlayer player, int ticks, int size, int weight)
    {
        for (FishProperties fp : player.serverLevel().registryAccess().registryOrThrow(Starcatcher.FISH_REGISTRY))
            FishCaughtCounter.awardFishCaughtCounter(fp, player, ticks, size, weight, false, false);

        return 0;
    }

    private static int awardAllFish(ServerPlayer player)
    {
        for (FishProperties fp : player.serverLevel().registryAccess().registryOrThrow(Starcatcher.FISH_REGISTRY))
            FishCaughtCounter.awardFishCaughtCounter(fp, player, 0, 0, 0, false, false);

        return 0;
    }

    private static int awardFish(ServerPlayer player, ResourceKey<FishProperties> fish, int ticks, int size, int weight) throws CommandSyntaxException
    {
        Optional<FishProperties> optional = player.serverLevel().registryAccess().registryOrThrow(Starcatcher.FISH_REGISTRY).getOptional(fish);
        if (optional.isPresent())
            FishCaughtCounter.awardFishCaughtCounter(optional.get(), player, ticks, size, weight, false, false);
        else
            throw ERROR_FISH_ENTRY_INVALID.create(fish);
        return 0;
    }

    private static int removeMinigameModifier(ServerPlayer player) throws CommandSyntaxException
    {
        ItemStack stack = player.getMainHandItem();
        if (stack.isEmpty()) throw ERROR_EMPTY.create(null);

        if (ModDataComponents.has(stack, ModDataComponents.MINIGAME_MODIFIERS))
        {
            ModDataComponents.remove(stack, ModDataComponents.MINIGAME_MODIFIERS);
        }
        return 1;
    }

    private static int removeCatchModifier(ServerPlayer player) throws CommandSyntaxException
    {
        ItemStack stack = player.getMainHandItem();
        if (stack.isEmpty()) throw ERROR_EMPTY.create(null);

        if (ModDataComponents.has(stack, ModDataComponents.CATCH_MODIFIERS))
        {
            ModDataComponents.remove(stack, ModDataComponents.CATCH_MODIFIERS);
        }
        return 1;
    }

    private static int addMinigameModifier(ServerPlayer player, ResourceKey<Supplier<AbstractMinigameModifier>> modifier) throws CommandSyntaxException
    {
        ItemStack stack = player.getMainHandItem();
        if (stack.isEmpty()) throw ERROR_EMPTY.create(null);

        if (ModDataComponents.has(stack, ModDataComponents.MINIGAME_MODIFIERS))
        {
            List<ResourceLocation> mods = new ArrayList<>(ModDataComponents.get(stack, ModDataComponents.MINIGAME_MODIFIERS));
            mods.add(modifier.location());
            ModDataComponents.set(stack, ModDataComponents.MINIGAME_MODIFIERS, mods);
        }
        else
        {
            ModDataComponents.set(stack, ModDataComponents.MINIGAME_MODIFIERS, List.of(modifier.location()));
        }

        return 1;
    }

    private static int addCatchModifier(ServerPlayer player, ResourceKey<Supplier<AbstractCatchModifier>> modifier) throws CommandSyntaxException
    {
        ItemStack stack = player.getMainHandItem();
        if (stack.isEmpty()) throw ERROR_EMPTY.create(null);

        if (ModDataComponents.has(stack, ModDataComponents.CATCH_MODIFIERS))
        {
            List<ResourceLocation> mods = new ArrayList<>(ModDataComponents.get(stack, ModDataComponents.CATCH_MODIFIERS));
            mods.add(modifier.location());
            ModDataComponents.set(stack, ModDataComponents.CATCH_MODIFIERS, mods);
        }
        else
        {
            ModDataComponents.set(stack, ModDataComponents.CATCH_MODIFIERS, List.of(modifier.location()));
        }

        return 1;
    }

    private static int addTackleSkin(ServerPlayer player, ResourceKey<Supplier<AbstractTackleSkin>> tackleSkin) throws CommandSyntaxException
    {
        ItemStack stack = player.getMainHandItem();
        if (!stack.is(StarcatcherTags.RODS)) throw ERROR_ROD.create(null);

        ModDataComponents.set(stack, ModDataComponents.TACKLE_SKIN, tackleSkin.location());

        return 1;
    }

    private static int startMinigame(ServerPlayer player, ResourceKey<FishProperties> fish) throws CommandSyntaxException
    {
        if (!player.getMainHandItem().is(StarcatcherTags.RODS)) throw ERROR_ROD.create(null);

        Optional<FishProperties> optional = player.serverLevel().registryAccess().registryOrThrow(Starcatcher.FISH_REGISTRY).getOptional(fish);

        if (optional.isPresent())
        {
            ServerPlayNetworking.send(player, new FishingStartedPayload(optional.get(), player.getMainHandItem()));
            return 1;
        }
        else
        {
            throw ERROR_FISH_ENTRY_INVALID.create(fish.location());
        }
    }
}
