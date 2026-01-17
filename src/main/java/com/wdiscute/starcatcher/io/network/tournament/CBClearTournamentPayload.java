package com.wdiscute.starcatcher.io.network.tournament;

import com.wdiscute.starcatcher.Starcatcher;
import com.wdiscute.starcatcher.tournament.TournamentOverlay;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public record CBClearTournamentPayload(String text) implements CustomPacketPayload {

    public static final CustomPacketPayload.Type<CBClearTournamentPayload> ID = new CustomPacketPayload.Type<>(Starcatcher.id("cb_clear_tournament"));

    public static final StreamCodec<RegistryFriendlyByteBuf, CBClearTournamentPayload> CODEC = StreamCodec.composite(
            ByteBufCodecs.STRING_UTF8, CBClearTournamentPayload::text,
            CBClearTournamentPayload::new
    );

    @Override
    public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
        return ID;
    }

    @Environment(EnvType.CLIENT)
    public static class ClientHandler implements ClientPlayNetworking.PlayPayloadHandler<CBClearTournamentPayload> {
        @Override
        public void receive(CBClearTournamentPayload payload, ClientPlayNetworking.Context context) {
            context.client().execute(() -> {
                TournamentOverlay.clear();
            });
        }
    }
}
