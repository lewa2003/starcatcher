package com.wdiscute.starcatcher.io.components;

import com.wdiscute.starcatcher.Starcatcher;
import org.ladysnake.cca.api.v3.component.ComponentKey;
import org.ladysnake.cca.api.v3.component.ComponentRegistry;
import org.ladysnake.cca.api.v3.entity.EntityComponentFactoryRegistry;
import org.ladysnake.cca.api.v3.entity.EntityComponentInitializer;
import org.ladysnake.cca.api.v3.entity.RespawnCopyStrategy;

/**
 * Cardinal Components API registration
 * Replaces NeoForge Data Attachments
 */
public class ModComponents implements EntityComponentInitializer {

    // Component keys
    public static final ComponentKey<FishingGuideComponent> FISHING_GUIDE =
            ComponentRegistry.getOrCreate(Starcatcher.id("fishing_guide"), FishingGuideComponent.class);

    public static final ComponentKey<TackleSkinComponent> TACKLE_SKIN =
            ComponentRegistry.getOrCreate(Starcatcher.id("tackle_skin"), TackleSkinComponent.class);

    public static final ComponentKey<FishingBobComponent> FISHING_BOB =
            ComponentRegistry.getOrCreate(Starcatcher.id("fishing_bob"), FishingBobComponent.class);

    @Override
    public void registerEntityComponentFactories(EntityComponentFactoryRegistry registry) {
        // Register components for players
        // ALWAYS_COPY means data persists through death
        registry.registerForPlayers(FISHING_GUIDE, FishingGuideComponent::new, RespawnCopyStrategy.ALWAYS_COPY);
        registry.registerForPlayers(TACKLE_SKIN, TackleSkinComponent::new, RespawnCopyStrategy.ALWAYS_COPY);
        registry.registerForPlayers(FISHING_BOB, FishingBobComponent::new, RespawnCopyStrategy.LOSSLESS_ONLY);

        Starcatcher.LOGGER.info("Registered Cardinal Components for players");
    }
}
