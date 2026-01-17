package com.wdiscute.starcatcher.io.network;

import com.wdiscute.starcatcher.Starcatcher;
import com.wdiscute.starcatcher.U;
import io.netty.buffer.ByteBuf;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;

public record FishingCompletedPayload(int time, boolean completedTreasure, boolean perfectCatch,
                                      int hits) implements CustomPacketPayload {

    public static final CustomPacketPayload.Type<FishingCompletedPayload> ID = new CustomPacketPayload.Type<>(Starcatcher.id("fishing_completed"));

    public static final StreamCodec<ByteBuf, FishingCompletedPayload> CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT,
            FishingCompletedPayload::time,
            ByteBufCodecs.BOOL,
            FishingCompletedPayload::completedTreasure,
            ByteBufCodecs.BOOL,
            FishingCompletedPayload::perfectCatch,
            ByteBufCodecs.VAR_INT,
            FishingCompletedPayload::hits,
            FishingCompletedPayload::new
    );

    @Override
    public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
        return ID;
    }

    public static class ServerHandler implements ServerPlayNetworking.PlayPayloadHandler<FishingCompletedPayload> {
        @Override
        public void receive(FishingCompletedPayload payload, ServerPlayNetworking.Context context) {
            ServerPlayer player = context.player();
            context.server().execute(() -> {
                U.spawnFishFromPlayerFishing(player, payload.time(), payload.completedTreasure(), payload.perfectCatch(), payload.hits());
            });
        }
    }
}
