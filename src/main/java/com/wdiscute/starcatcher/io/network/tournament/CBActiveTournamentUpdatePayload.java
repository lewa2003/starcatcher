package com.wdiscute.starcatcher.io.network.tournament;

import com.mojang.authlib.GameProfile;
import com.wdiscute.starcatcher.Starcatcher;
import com.wdiscute.starcatcher.tournament.Tournament;
import com.wdiscute.starcatcher.tournament.TournamentOverlay;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.core.UUIDUtil;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.players.PlayerList;
import net.minecraft.world.entity.player.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public record CBActiveTournamentUpdatePayload(List<GameProfile> listSignups, Tournament tour) implements CustomPacketPayload {

    public static CBActiveTournamentUpdatePayload helper(Player player, Tournament tournament) {
        if (player.level().isClientSide()) throw new RuntimeException("Cannot call helper on client");
        List<GameProfile> list = new ArrayList<>();
        PlayerList playerList = player.getServer().getPlayerList();
        if (playerList != null) {
            for (var entry : tournament.playerScores) {
                var gameProfile = playerList.getPlayer(entry.playerUUID);
                if (gameProfile != null) {
                    list.add(gameProfile.getGameProfile());
                }
            }
        }
        return new CBActiveTournamentUpdatePayload(list, tournament);
    }

    public static final StreamCodec<RegistryFriendlyByteBuf, GameProfile> GAME_PROFILE_CODEC = StreamCodec.composite(
            UUIDUtil.STREAM_CODEC, GameProfile::getId,
            ByteBufCodecs.STRING_UTF8, GameProfile::getName,
            GameProfile::new
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, List<GameProfile>> GAME_PROFILE_LIST_CODEC =
            GAME_PROFILE_CODEC.apply(ByteBufCodecs.list());

    public static final CustomPacketPayload.Type<CBActiveTournamentUpdatePayload> ID = new CustomPacketPayload.Type<>(Starcatcher.id("cb_active_tournament_update"));

    public static final StreamCodec<RegistryFriendlyByteBuf, CBActiveTournamentUpdatePayload> CODEC = StreamCodec.composite(
            GAME_PROFILE_LIST_CODEC, CBActiveTournamentUpdatePayload::listSignups,
            Tournament.STREAM_CODEC, CBActiveTournamentUpdatePayload::tour,
            CBActiveTournamentUpdatePayload::new
    );

    @Override
    public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
        return ID;
    }

    @Environment(EnvType.CLIENT)
    public static class ClientHandler implements ClientPlayNetworking.PlayPayloadHandler<CBActiveTournamentUpdatePayload> {
        @Override
        public void receive(CBActiveTournamentUpdatePayload payload, ClientPlayNetworking.Context context) {
            context.client().execute(() -> {
                TournamentOverlay.onTournamentReceived(payload.tour(), payload.listSignups());
            });
        }
    }
}
