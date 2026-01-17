package com.wdiscute.starcatcher.io.components;

import com.wdiscute.starcatcher.Starcatcher;
import net.minecraft.world.entity.player.Player;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.ResourceLocation;
import org.ladysnake.cca.api.v3.component.sync.AutoSyncedComponent;

/**
 * Component for storing player's tackle skin preference
 * Replaces TACKLE_SKIN attachment from NeoForge
 */
public class TackleSkinComponent implements AutoSyncedComponent {

    private static final ResourceLocation DEFAULT_SKIN = Starcatcher.id("base");

    private final Player player;
    private ResourceLocation tackleSkin = DEFAULT_SKIN;

    public TackleSkinComponent(Player player) {
        this.player = player;
    }

    @Override
    public void readFromNbt(CompoundTag tag, HolderLookup.Provider registryLookup) {
        if (tag.contains("tackle_skin")) {
            ResourceLocation id = ResourceLocation.tryParse(tag.getString("tackle_skin"));
            tackleSkin = id != null ? id : DEFAULT_SKIN;
        } else {
            tackleSkin = DEFAULT_SKIN;
        }
    }

    @Override
    public void writeToNbt(CompoundTag tag, HolderLookup.Provider registryLookup) {
        tag.putString("tackle_skin", tackleSkin.toString());
    }

    public ResourceLocation getTackleSkin() {
        return tackleSkin;
    }

    public void setTackleSkin(ResourceLocation skin) {
        this.tackleSkin = skin != null ? skin : DEFAULT_SKIN;
        ModComponents.TACKLE_SKIN.sync(player);
    }

    public void sync() {
        ModComponents.TACKLE_SKIN.sync(player);
    }
}
