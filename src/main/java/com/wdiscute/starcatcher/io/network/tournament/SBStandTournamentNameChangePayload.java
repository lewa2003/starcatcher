package com.wdiscute.starcatcher.io.network.tournament;

import com.wdiscute.starcatcher.Starcatcher;
import com.wdiscute.starcatcher.tournament.StandMenu;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.core.UUIDUtil;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;

import java.util.UUID;

public record SBStandTournamentNameChangePayload(UUID uuid, String name) implements CustomPacketPayload {

    public static final CustomPacketPayload.Type<SBStandTournamentNameChangePayload> ID = new CustomPacketPayload.Type<>(Starcatcher.id("sb_stand_tournament_name"));

    public static final StreamCodec<RegistryFriendlyByteBuf, SBStandTournamentNameChangePayload> CODEC = StreamCodec.composite(
            UUIDUtil.STREAM_CODEC, SBStandTournamentNameChangePayload::uuid,
            ByteBufCodecs.STRING_UTF8, SBStandTournamentNameChangePayload::name,
            SBStandTournamentNameChangePayload::new
    );

    @Override
    public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
        return ID;
    }

    public static class ServerHandler implements ServerPlayNetworking.PlayPayloadHandler<SBStandTournamentNameChangePayload> {
        @Override
        public void receive(SBStandTournamentNameChangePayload payload, ServerPlayNetworking.Context context) {
            ServerPlayer player = context.player();
            context.server().execute(() -> {
                if (player.containerMenu instanceof StandMenu sm) {
                    sm.sbe.tournament.name = payload.name();
                }
            });
        }
    }
}
