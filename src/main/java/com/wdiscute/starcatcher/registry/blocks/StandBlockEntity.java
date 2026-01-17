package com.wdiscute.starcatcher.registry.blocks;

import com.mojang.authlib.GameProfile;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.wdiscute.starcatcher.io.NBTCodecHelper;
import com.wdiscute.starcatcher.tournament.StandMenu;
import com.wdiscute.starcatcher.tournament.Tournament;
import com.wdiscute.starcatcher.tournament.TournamentHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.UUIDUtil;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

import java.util.*;

public class StandBlockEntity extends BlockEntity implements MenuProvider
{
    public Tournament tournament;
    public Map<UUID, String> profiles;
    private UUID uuid;

    public final SimpleContainer entryCost = new SimpleContainer(9) {
        @Override
        public int getMaxStackSize() {
            return 64;
        }
    };

    public StandBlockEntity(BlockPos pos, BlockState state)
    {
        super(ModBlockEntities.STAND, pos, state);
    }

    public Tournament makeOrGetTournament()
    {
        if (tournament != null) return tournament;

        Tournament t = TournamentHandler.getTournamentOrNull(getUuid());
        if (t != null)
        {
            tournament = t;
            return tournament;
        }

        tournament = Tournament.empty(getUuid());
        return tournament;
    }

    public UUID getUuid()
    {
        if (this.uuid == null)
        {
            setUuid(UUID.randomUUID());
        }
        return this.uuid;
    }

    public void setUuid(UUID uuid)
    {
        this.uuid = uuid;
        sync();
    }

    public void sync()
    {
        setChanged();

        if (level instanceof ServerLevel serverLevel)
        {
            serverLevel.getChunkSource().blockChanged(getBlockPos());
        }
    }

    // Helper method to check if this is the center block (for multiblock support)
    public boolean isCenter()
    {
        return true; // Simplified for now - adjust if multiblock support is needed
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int syncId, Inventory playerInventory, Player player)
    {
        return new StandMenu(syncId, playerInventory, this);
    }

    @Override
    protected void saveAdditional(CompoundTag nbt, HolderLookup.Provider registries)
    {
        super.saveAdditional(nbt, registries);

        if (!isCenter()) return;

        if (uuid != null)
            nbt.putUUID("tournament_uuid", uuid);

        NBTCodecHelper.encode(Tournament.CODEC, tournament, nbt, "tournament");
        StarcatcherGameProfileCache cache = gameProfilesHelper(level, tournament);
        NBTCodecHelper.encode(StarcatcherGameProfileCache.GAME_PROFILES_CODEC, cache, nbt, "profiles");
    }

    public record StarcatcherGameProfileCache(Map<UUID, String> map)
    {
        public static final Codec<StarcatcherGameProfileCache> GAME_PROFILES_CODEC =
                RecordCodecBuilder.create(instance ->
                        instance.group(
                                Codec.unboundedMap(UUIDUtil.STRING_CODEC, Codec.STRING).fieldOf("map").forGetter(StarcatcherGameProfileCache::map)
                        ).apply(instance, StarcatcherGameProfileCache::new)
                );
    }

    public static StarcatcherGameProfileCache gameProfilesHelper(Level level, Tournament tournament)
    {
        if (level == null || level.isClientSide()) return new StarcatcherGameProfileCache(new HashMap<>());
        if (tournament == null) return new StarcatcherGameProfileCache(new HashMap<>());

        Map<UUID, String> map = new HashMap<>();
        tournament.playerScores.forEach(entry ->
        {
            var playerList = level.getServer().getPlayerList();
            if (playerList != null)
            {
                var player = playerList.getPlayer(entry.playerUUID);
                if (player != null) {
                    map.put(player.getUUID(), player.getName().getString());
                }
            }
        });

        return new StarcatcherGameProfileCache(map);
    }

    @Override
    protected void loadAdditional(CompoundTag nbt, HolderLookup.Provider registries)
    {
        super.loadAdditional(nbt, registries);

        if (!isCenter()) return;

        if (nbt.contains("tournament_uuid"))
            uuid = nbt.getUUID("tournament_uuid");

        tournament = NBTCodecHelper.decode(Tournament.CODEC, nbt, "tournament");
        var awd = NBTCodecHelper.decode(StarcatcherGameProfileCache.GAME_PROFILES_CODEC, nbt, "profiles");
        if (awd != null)
            profiles = awd.map;
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries)
    {
        CompoundTag nbt = new CompoundTag();
        saveAdditional(nbt, registries);
        return nbt;
    }

    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket()
    {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public Component getDisplayName()
    {
        return Component.empty();
    }
}
