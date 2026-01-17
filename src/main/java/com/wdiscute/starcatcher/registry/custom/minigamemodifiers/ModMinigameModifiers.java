package com.wdiscute.starcatcher.registry.custom.minigamemodifiers;

import com.mojang.datafixers.util.Pair;
import com.wdiscute.starcatcher.Starcatcher;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;

import java.util.function.Supplier;

public class ModMinigameModifiers {

    // ice fishes
    public static final Pair<ResourceLocation, Supplier<AbstractMinigameModifier>> FREEZE_ON_MISS =
            registerMinigameModifier("freeze_on_miss", FreezeOnMissModifier::new);

    // aurora?
    public static final Pair<ResourceLocation, Supplier<AbstractMinigameModifier>> SPAWN_FROZEN_SWEET_SPOTS =
            registerMinigameModifier("spawn_frozen_sweet_spots", SpawnFrozenSweetSpotsModifier::new);

    // base modifier
    public static final Pair<ResourceLocation, Supplier<AbstractMinigameModifier>> LOW_CHANCE_TREASURE_SPAWN =
            registerMinigameModifier("low_chance_treasure_spawn", LowChanceTreasureSpawnModifier::new);

    // gunpowder bait
    public static final Pair<ResourceLocation, Supplier<AbstractMinigameModifier>> SPAWN_TNT_SWEET_SPOTS =
            registerMinigameModifier("spawn_tnt_sweet_spots", SpawnTntSweetSpotsModifier::new);

    // faster spawn speed
    public static final Pair<ResourceLocation, Supplier<AbstractMinigameModifier>> SPAWN_TNT_SWEET_SPOTS_PLUS =
            registerMinigameModifier("spawn_tnt_sweet_spots_plus", () -> new SpawnTntSweetSpotsModifier(0.50f, 4));

    // shiny hook
    public static final Pair<ResourceLocation, Supplier<AbstractMinigameModifier>> SPAWN_TREASURE_ON_THREE_HITS =
            registerMinigameModifier("spawn_treasure_on_three_hits", ShinyHookModifier::new);

    // heavy hook
    public static final Pair<ResourceLocation, Supplier<AbstractMinigameModifier>> SLOWER_MOVING_SWEET_SPOTS =
            registerMinigameModifier("slower_moving_sweet_spots", () -> new HeavyHookModifier(2));
    public static final Pair<ResourceLocation, Supplier<AbstractMinigameModifier>> SLOWER_MOVING_SWEET_SPOTS_MORE =
            registerMinigameModifier("slower_moving_sweet_spots_more", () -> new HeavyHookModifier(3));
    public static final Pair<ResourceLocation, Supplier<AbstractMinigameModifier>> SLOWER_MOVING_SWEET_SPOTS_MORE_MORE =
            registerMinigameModifier("slower_moving_sweet_spots_more_more", () -> new HeavyHookModifier(4));
    public static final Pair<ResourceLocation, Supplier<AbstractMinigameModifier>> SLOWER_MOVING_SWEET_SPOTS_MORE_MORE_MORE =
            registerMinigameModifier("slower_moving_sweet_spots_more_more_more", () -> new HeavyHookModifier(5));

    // stone hook
    public static final Pair<ResourceLocation, Supplier<AbstractMinigameModifier>> STOP_DECAY_ON_HIT =
            registerMinigameModifier("stop_decay_on_hit", StoneHookModifier::new);

    // mossy hook
    public static final Pair<ResourceLocation, Supplier<AbstractMinigameModifier>> HARDER_WITH_TREASURE_ON_PERFECT =
            registerMinigameModifier("harder_with_treasure_on_perfect", MossyHookModifier::new);

    // steady bobber
    public static final Pair<ResourceLocation, Supplier<AbstractMinigameModifier>> BIGGER_GREEN_SWEET_SPOTS =
            registerMinigameModifier("bigger_green_sweet_spots", SteadyBobberModifier::new);

    // clear bobber
    public static final Pair<ResourceLocation, Supplier<AbstractMinigameModifier>> SLOWER_VANISHING =
            registerMinigameModifier("slower_vanishing", ClearBobberModifier::new);

    // aqua bobber
    public static final Pair<ResourceLocation, Supplier<AbstractMinigameModifier>> ADD_AQUA_SWEET_SPOT =
            registerMinigameModifier("add_aqua_sweet_spot", () -> new AquaBobberModifier(1));

    // unused
    public static final Pair<ResourceLocation, Supplier<AbstractMinigameModifier>> ADD_THREE_AQUA_SWEET_SPOT =
            registerMinigameModifier("add_three_aqua_sweet_spot", () -> new AquaBobberModifier(3));

    // MultiLayer
    public static final Pair<ResourceLocation, Supplier<AbstractMinigameModifier>> NIKDO53_MODIFIER =
            registerMinigameModifier("nikdo53_modifier", Nikdo53Modifier::new);

    private static Pair<ResourceLocation, Supplier<AbstractMinigameModifier>> registerMinigameModifier(
            String name, Supplier<AbstractMinigameModifier> sup) {
        ResourceLocation id = Starcatcher.id(name);
        Registry.register(Starcatcher.MINIGAME_MODIFIERS_REGISTRY, id, sup);
        return Pair.of(id, sup);
    }

    public static void register() {
        Starcatcher.LOGGER.info("Registering ModMinigameModifiers for " + Starcatcher.MOD_ID);
    }
}
