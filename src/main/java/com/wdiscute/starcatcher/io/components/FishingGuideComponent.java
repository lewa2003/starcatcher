package com.wdiscute.starcatcher.io.components;

import com.wdiscute.starcatcher.io.FishCaughtCounter;
import net.minecraft.world.entity.player.Player;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.nbt.ListTag;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.ResourceLocation;
import org.ladysnake.cca.api.v3.component.sync.AutoSyncedComponent;

import java.util.HashMap;
import java.util.Map;

/**
 * Component for tracking fishing guide data (fish caught, trophies, etc.)
 * Replaces FishingGuideAttachment from NeoForge
 */
public class FishingGuideComponent implements AutoSyncedComponent {

    private final Player player;
    private Map<ResourceLocation, FishCaughtCounter> fishesCaught = new HashMap<>();
    private Map<ResourceLocation, Integer> trophiesCaught = new HashMap<>();
    public boolean receivedGuide = false;

    public FishingGuideComponent(Player player) {
        this.player = player;
    }

    @Override
    public void readFromNbt(CompoundTag tag, HolderLookup.Provider registryLookup) {
        fishesCaught.clear();
        trophiesCaught.clear();

        if (tag.contains("fishes_caught", Tag.TAG_LIST)) {
            ListTag fishList = tag.getList("fishes_caught", Tag.TAG_COMPOUND);
            for (int i = 0; i < fishList.size(); i++) {
                CompoundTag fishTag = fishList.getCompound(i);
                ResourceLocation id = ResourceLocation.tryParse(fishTag.getString("id"));
                if (id != null) {
                    FishCaughtCounter counter = FishCaughtCounter.CODEC.parse(
                            net.minecraft.nbt.NbtOps.INSTANCE, fishTag.getCompound("data"))
                            .result().orElse(new FishCaughtCounter(0, 0, 0, 0, 0, false, false, false));
                    fishesCaught.put(id, counter);
                }
            }
        }

        if (tag.contains("trophies_caught", Tag.TAG_LIST)) {
            ListTag trophyList = tag.getList("trophies_caught", Tag.TAG_COMPOUND);
            for (int i = 0; i < trophyList.size(); i++) {
                CompoundTag trophyTag = trophyList.getCompound(i);
                ResourceLocation id = ResourceLocation.tryParse(trophyTag.getString("id"));
                if (id != null) {
                    trophiesCaught.put(id, trophyTag.getInt("count"));
                }
            }
        }

        receivedGuide = tag.getBoolean("received_guide");
    }

    @Override
    public void writeToNbt(CompoundTag tag, HolderLookup.Provider registryLookup) {
        ListTag fishList = new ListTag();
        for (Map.Entry<ResourceLocation, FishCaughtCounter> entry : fishesCaught.entrySet()) {
            CompoundTag fishTag = new CompoundTag();
            fishTag.putString("id", entry.getKey().toString());
            fishTag.put("data", FishCaughtCounter.CODEC.encodeStart(
                    net.minecraft.nbt.NbtOps.INSTANCE, entry.getValue())
                    .result().orElse(new CompoundTag()));
            fishList.add(fishTag);
        }
        tag.put("fishes_caught", fishList);

        ListTag trophyList = new ListTag();
        for (Map.Entry<ResourceLocation, Integer> entry : trophiesCaught.entrySet()) {
            CompoundTag trophyTag = new CompoundTag();
            trophyTag.putString("id", entry.getKey().toString());
            trophyTag.putInt("count", entry.getValue());
            trophyList.add(trophyTag);
        }
        tag.put("trophies_caught", trophyList);

        tag.putBoolean("received_guide", receivedGuide);
    }

    // Getters and setters
    public Map<ResourceLocation, FishCaughtCounter> getFishesCaught() {
        return fishesCaught;
    }

    public void setFishesCaught(Map<ResourceLocation, FishCaughtCounter> map) {
        this.fishesCaught = new HashMap<>(map);
        ModComponents.FISHING_GUIDE.sync(player);
    }

    public Map<ResourceLocation, Integer> getTrophiesCaught() {
        return trophiesCaught;
    }

    public void setTrophiesCaught(Map<ResourceLocation, Integer> map) {
        this.trophiesCaught = new HashMap<>(map);
        ModComponents.FISHING_GUIDE.sync(player);
    }

    public boolean hasReceivedGuide() {
        return receivedGuide;
    }

    public void setReceivedGuide(boolean received) {
        this.receivedGuide = received;
        ModComponents.FISHING_GUIDE.sync(player);
    }

    public void addFishCaught(ResourceLocation fishId, FishCaughtCounter counter) {
        fishesCaught.put(fishId, counter);
        ModComponents.FISHING_GUIDE.sync(player);
    }

    public void addTrophyCaught(ResourceLocation trophyId) {
        trophiesCaught.merge(trophyId, 1, Integer::sum);
        ModComponents.FISHING_GUIDE.sync(player);
    }

    public void sync() {
        ModComponents.FISHING_GUIDE.sync(player);
    }

    /**
     * Check if player has legacy data that needs to be migrated
     * This is for compatibility with older save data formats
     */
    public static boolean hasLegacyData(Player player) {
        // TODO: Implement legacy data check if needed
        // For now, return false as this is a fresh Fabric port
        return false;
    }

    /**
     * Load data from legacy format
     * This is for compatibility with older save data formats
     */
    public void loadFromLegacy(Player player) {
        // TODO: Implement legacy data loading if needed
        // For now, this is a no-op as this is a fresh Fabric port
    }
}
