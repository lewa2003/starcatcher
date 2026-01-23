package com.wdiscute.starcatcher.io;

import com.wdiscute.starcatcher.Starcatcher;
import com.wdiscute.starcatcher.io.attachments.FishingBobAttachment;
import com.wdiscute.starcatcher.io.attachments.FishingGuideAttachment;
import com.wdiscute.starcatcher.io.components.FishingBobComponent;
import com.wdiscute.starcatcher.io.components.FishingGuideComponent;
import com.wdiscute.starcatcher.io.components.ModComponents;
import com.wdiscute.starcatcher.io.components.TackleSkinComponent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.resources.ResourceLocation;

import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Facade for data attachments that redirects to Cardinal Components.
 * This maintains API compatibility while using Fabric's component system internally.
 */
public class ModDataAttachments
{
    // Attachment type markers for API compatibility
    public static final AttachmentType<FishingBobAttachment> FISHING_BOB = new AttachmentType<>("fishing_bob");
    public static final AttachmentType<FishingGuideAttachment> FISHING_GUIDE = new AttachmentType<>("fishing_guide");
    public static final AttachmentType<ResourceLocation> TACKLE_SKIN = new AttachmentType<>("tackle_skin");

    // Deprecated legacy types
    @Deprecated
    public static final AttachmentType<Boolean> RECEIVED_GUIDE = new AttachmentType<>("received_guide");
    @Deprecated
    public static final AttachmentType<List<LegacyFishCaughtCounter>> FISHES_CAUGHT = new AttachmentType<>("fishes_caught");
    @Deprecated
    public static final AttachmentType<List<ResourceLocation>> TROPHIES_CAUGHT = new AttachmentType<>("trophies_caught");
    @Deprecated
    public static final AttachmentType<List<ResourceLocation>> FISHES_NOTIFICATION = new AttachmentType<>("fishes_notification");

    /**
     * Marker class for attachment types - used for type checking in get/set methods
     */
    public static class AttachmentType<T> {
        private final String name;

        public AttachmentType(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }
    }

    @SuppressWarnings("unchecked")
    public static <T> T get(Entity holder, AttachmentType<T> attachmentType)
    {
        if (holder == null) throw new RuntimeException("Called Starcatcher DataAttachments Get() with a null entity");

        if (!(holder instanceof Player player)) {
            // For non-player entities, only FISHING_BOB is supported
            if (attachmentType == FISHING_BOB) {
                return (T) new FishingBobAttachment("");
            }
            throw new RuntimeException("Attachment type not supported for non-player entities: " + attachmentType.getName());
        }

        if (attachmentType == FISHING_BOB) {
            FishingBobComponent component = ModComponents.FISHING_BOB.get(player);
            UUID bobId = component.getFishingBobId();
            return (T) new FishingBobAttachment(bobId != null ? bobId.toString() : "");
        }
        else if (attachmentType == FISHING_GUIDE) {
            FishingGuideComponent component = ModComponents.FISHING_GUIDE.get(player);
            return (T) new FishingGuideAttachment(
                    convertResourceLocationMap(component.getFishesCaught()),
                    convertIntMap(component.getTrophiesCaught()),
                    component.hasReceivedGuide()
            );
        }
        else if (attachmentType == TACKLE_SKIN) {
            TackleSkinComponent component = ModComponents.TACKLE_SKIN.get(player);
            return (T) component.getTackleSkin();
        }
        else if (attachmentType == RECEIVED_GUIDE) {
            FishingGuideComponent component = ModComponents.FISHING_GUIDE.get(player);
            return (T) Boolean.valueOf(component.hasReceivedGuide());
        }
        else if (attachmentType == FISHES_CAUGHT) {
            // Legacy - return empty list
            return (T) List.of();
        }
        else if (attachmentType == TROPHIES_CAUGHT) {
            // Legacy - return empty list
            return (T) List.of();
        }
        else if (attachmentType == FISHES_NOTIFICATION) {
            // Legacy - return empty list
            return (T) List.of();
        }

        throw new RuntimeException("Unknown attachment type: " + attachmentType.getName());
    }

    public static <T> void set(Entity holder, AttachmentType<T> attachmentType, T data)
    {
        if (holder == null) return;

        if (!(holder instanceof Player player)) {
            return; // Silently ignore for non-player entities
        }

        if (attachmentType == FISHING_BOB && data instanceof FishingBobAttachment bobData) {
            FishingBobComponent component = ModComponents.FISHING_BOB.get(player);
            String uuidStr = bobData.getUuidString();
            if (uuidStr != null && !uuidStr.isEmpty()) {
                component.setFishingBobId(java.util.UUID.fromString(uuidStr));
            } else {
                component.clearFishingBob();
            }
        }
        else if (attachmentType == FISHING_GUIDE && data instanceof FishingGuideAttachment guideData) {
            FishingGuideComponent component = ModComponents.FISHING_GUIDE.get(player);
            component.setFishesCaught(convertToResourceLocationMap(guideData.fishesCaught));
            component.setTrophiesCaught(convertToIntMap(guideData.trophiesCaught));
            component.setReceivedGuide(guideData.receivedGuide);
        }
        else if (attachmentType == TACKLE_SKIN && data instanceof ResourceLocation skinId) {
            TackleSkinComponent component = ModComponents.TACKLE_SKIN.get(player);
            component.setTackleSkin(skinId);
        }
    }

    public static <T> void remove(Entity holder, AttachmentType<T> attachmentType)
    {
        if (holder == null) return;

        if (!(holder instanceof Player player)) {
            return;
        }

        if (attachmentType == FISHING_BOB) {
            FishingBobComponent component = ModComponents.FISHING_BOB.get(player);
            component.clearFishingBob();
        }
        // Other types don't need explicit removal handling
    }

    // Helper methods for map conversion
    private static Map<ResourceLocation, FishCaughtCounter> convertResourceLocationMap(Map<ResourceLocation, FishCaughtCounter> map) {
        return map;
    }

    private static Map<ResourceLocation, Integer> convertIntMap(Map<ResourceLocation, Integer> map) {
        return map;
    }

    private static Map<ResourceLocation, FishCaughtCounter> convertToResourceLocationMap(Map<?, FishCaughtCounter> map) {
        @SuppressWarnings("unchecked")
        Map<ResourceLocation, FishCaughtCounter> result = (Map<ResourceLocation, FishCaughtCounter>) map;
        return result;
    }

    private static Map<ResourceLocation, Integer> convertToIntMap(Map<?, Integer> map) {
        @SuppressWarnings("unchecked")
        Map<ResourceLocation, Integer> result = (Map<ResourceLocation, Integer>) map;
        return result;
    }

    /**
     * No-op for Fabric - components are registered via entrypoints
     */
    public static void register() {
        Starcatcher.LOGGER.info("ModDataAttachments facade initialized (using Cardinal Components)");
    }
}
