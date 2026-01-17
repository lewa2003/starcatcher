package com.wdiscute.starcatcher.io.components;

import net.minecraft.world.entity.player.Player;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.core.HolderLookup;
import org.ladysnake.cca.api.v3.component.sync.AutoSyncedComponent;

import java.util.UUID;

/**
 * Component for tracking player's fishing bob entity
 * Replaces FishingBobAttachment from NeoForge
 */
public class FishingBobComponent implements AutoSyncedComponent {

    private final Player player;
    private UUID fishingBobId = null;

    public FishingBobComponent(Player player) {
        this.player = player;
    }

    @Override
    public void readFromNbt(CompoundTag tag, HolderLookup.Provider registryLookup) {
        if (tag.hasUUID("fishing_bob_id")) {
            fishingBobId = tag.getUUID("fishing_bob_id");
        } else {
            fishingBobId = null;
        }
    }

    @Override
    public void writeToNbt(CompoundTag tag, HolderLookup.Provider registryLookup) {
        if (fishingBobId != null) {
            tag.putUUID("fishing_bob_id", fishingBobId);
        }
    }

    public UUID getFishingBobId() {
        return fishingBobId;
    }

    public void setFishingBobId(UUID id) {
        this.fishingBobId = id;
        ModComponents.FISHING_BOB.sync(player);
    }

    public void clearFishingBob() {
        this.fishingBobId = null;
        ModComponents.FISHING_BOB.sync(player);
    }

    public boolean hasFishingBob() {
        return fishingBobId != null;
    }

    public void sync() {
        ModComponents.FISHING_BOB.sync(player);
    }
}
