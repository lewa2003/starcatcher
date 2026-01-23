package com.wdiscute.starcatcher;

import com.wdiscute.starcatcher.event.ModEvents;
import com.wdiscute.starcatcher.io.ModDataComponents;
import com.wdiscute.starcatcher.io.network.ModNetworking;
import com.wdiscute.starcatcher.registry.*;
import com.wdiscute.starcatcher.registry.blocks.ModBlockEntities;
import com.wdiscute.starcatcher.registry.blocks.ModBlocks;
import com.wdiscute.starcatcher.registry.custom.catchmodifiers.AbstractCatchModifier;
import com.wdiscute.starcatcher.registry.custom.catchmodifiers.ModCatchModifiers;
import com.wdiscute.starcatcher.registry.custom.minigamemodifiers.AbstractMinigameModifier;
import com.wdiscute.starcatcher.registry.custom.minigamemodifiers.ModMinigameModifiers;
import com.wdiscute.starcatcher.registry.custom.sweetspotbehaviour.AbstractSweetSpotBehaviour;
import com.wdiscute.starcatcher.registry.custom.sweetspotbehaviour.ModSweetSpotsBehaviour;
import com.wdiscute.starcatcher.registry.custom.tackleskin.AbstractTackleSkin;
import com.wdiscute.starcatcher.registry.custom.tackleskin.ModTackleSkins;
import com.wdiscute.starcatcher.storage.FishProperties;
import com.wdiscute.starcatcher.storage.TrophyProperties;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.registry.DynamicRegistries;
import net.fabricmc.fabric.api.event.registry.FabricRegistryBuilder;
import net.fabricmc.fabric.api.event.registry.RegistryAttribute;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.function.Supplier;

public class Starcatcher implements ModInitializer {
    public static final String MOD_ID = "starcatcher";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    // Custom Registry Keys
    public static final ResourceKey<Registry<FishProperties>> FISH_REGISTRY_KEY =
            ResourceKey.createRegistryKey(id("fish"));
    public static final ResourceKey<Registry<FishProperties>> FISH_REGISTRY = FISH_REGISTRY_KEY;

    public static final ResourceKey<Registry<TrophyProperties>> TROPHY_REGISTRY_KEY =
            ResourceKey.createRegistryKey(id("trophy"));
    public static final ResourceKey<Registry<TrophyProperties>> TROPHY_REGISTRY = TROPHY_REGISTRY_KEY;

    public static final ResourceKey<Registry<Supplier<? extends AbstractSweetSpotBehaviour>>> SWEET_SPOT_BEHAVIOUR_KEY =
            ResourceKey.createRegistryKey(id("sweet_spot_behaviour"));
    public static final ResourceKey<Registry<Supplier<? extends AbstractSweetSpotBehaviour>>> SWEET_SPOT_BEHAVIOUR = SWEET_SPOT_BEHAVIOUR_KEY;

    public static final ResourceKey<Registry<Supplier<AbstractMinigameModifier>>> MINIGAME_MODIFIERS_KEY =
            ResourceKey.createRegistryKey(id("minigame_modifiers"));
    public static final ResourceKey<Registry<Supplier<AbstractMinigameModifier>>> MINIGAME_MODIFIERS = MINIGAME_MODIFIERS_KEY;

    public static final ResourceKey<Registry<Supplier<AbstractCatchModifier>>> CATCH_MODIFIERS_KEY =
            ResourceKey.createRegistryKey(id("catch_modifiers"));
    public static final ResourceKey<Registry<Supplier<AbstractCatchModifier>>> CATCH_MODIFIERS = CATCH_MODIFIERS_KEY;

    public static final ResourceKey<Registry<Supplier<AbstractTackleSkin>>> TACKLE_SKIN_KEY =
            ResourceKey.createRegistryKey(id("bobber_skin"));
    public static final ResourceKey<Registry<Supplier<AbstractTackleSkin>>> TACKLE_SKIN = TACKLE_SKIN_KEY;

    // Custom Registries
    public static final Registry<Supplier<? extends AbstractSweetSpotBehaviour>> SWEET_SPOT_BEHAVIOUR_REGISTRY =
            FabricRegistryBuilder.<Supplier<? extends AbstractSweetSpotBehaviour>>createSimple(SWEET_SPOT_BEHAVIOUR_KEY)
                    .attribute(RegistryAttribute.SYNCED)
                    .buildAndRegister();

    public static final Registry<Supplier<AbstractMinigameModifier>> MINIGAME_MODIFIERS_REGISTRY =
            FabricRegistryBuilder.<Supplier<AbstractMinigameModifier>>createSimple(MINIGAME_MODIFIERS_KEY)
                    .attribute(RegistryAttribute.SYNCED)
                    .buildAndRegister();

    public static final Registry<Supplier<AbstractCatchModifier>> CATCH_MODIFIERS_REGISTRY =
            FabricRegistryBuilder.<Supplier<AbstractCatchModifier>>createSimple(CATCH_MODIFIERS_KEY)
                    .attribute(RegistryAttribute.SYNCED)
                    .buildAndRegister();

    public static final Registry<Supplier<AbstractTackleSkin>> TACKLE_SKIN_REGISTRY =
            FabricRegistryBuilder.<Supplier<AbstractTackleSkin>>createSimple(TACKLE_SKIN_KEY)
                    .attribute(RegistryAttribute.SYNCED)
                    .buildAndRegister();

    static {
        // Register data-driven (dynamic) registries
        DynamicRegistries.registerSynced(FISH_REGISTRY_KEY, FishProperties.CODEC);
        DynamicRegistries.registerSynced(TROPHY_REGISTRY_KEY, TrophyProperties.CODEC);
    }

    @Override
    public void onInitialize() {
        LOGGER.info("Initializing Starcatcher for Fabric");

        // Register all mod content
        ModItems.register();
        ModBlocks.register();
        ModBlockEntities.register();
        ModDataComponents.register();
        ModSounds.register();
        ModEntities.register();
        ModParticles.register();
        ModRecipes.register();
        ModMenuTypes.register();
        ModCreativeModeTabs.register();

        // Register custom registry content
        ModSweetSpotsBehaviour.register();
        ModMinigameModifiers.register();
        ModCatchModifiers.register();
        ModTackleSkins.register();

        // Register criterion triggers
        ModCriterionTriggers.register();

        // Register server-side events
        ModEvents.register();

        // Register networking payload types
        ModNetworking.registerC2SPackets();
        ModNetworking.registerS2CPayloadTypes();

        // Register config
        Config.register();

        LOGGER.info("Starcatcher initialization complete");
    }

    /**
     * Creates an ResourceLocation with the mod's namespace
     */
    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }

    /**
     * Alias for id() to maintain compatibility with existing code
     */
    public static ResourceLocation rl(String path) {
        return id(path);
    }

    /**
     * Generates a truncated normal distribution value
     */
    public static double truncatedNormal(double mean, double deviation) {
        while (true) {
            double value = mean + deviation * U.r.nextGaussian();
            if (value >= mean - deviation && value <= mean + deviation) {
                return value;
            }
        }
    }
}
