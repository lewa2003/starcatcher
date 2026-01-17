package com.wdiscute.starcatcher.io.network;

import com.wdiscute.starcatcher.Starcatcher;
import com.wdiscute.starcatcher.io.FishCaughtCounter;
import com.wdiscute.starcatcher.io.components.FishingGuideComponent;
import com.wdiscute.starcatcher.io.components.ModComponents;
import io.netty.buffer.ByteBuf;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.resources.ResourceLocation;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public record FPsSeenPayload(List<ResourceLocation> locs) implements CustomPacketPayload {

    public static final CustomPacketPayload.Type<FPsSeenPayload> ID = new CustomPacketPayload.Type<>(Starcatcher.id("fps_seen"));

    public static final StreamCodec<ByteBuf, FPsSeenPayload> CODEC = StreamCodec.composite(
            ResourceLocation.STREAM_CODEC.apply(ByteBufCodecs.list()),
            FPsSeenPayload::locs,
            FPsSeenPayload::new
    );

    @Override
    public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
        return ID;
    }

    public static class ServerHandler implements ServerPlayNetworking.PlayPayloadHandler<FPsSeenPayload> {
        @Override
        public void receive(FPsSeenPayload payload, ServerPlayNetworking.Context context) {
            ServerPlayer player = context.player();
            context.server().execute(() -> {
                FishingGuideComponent component = ModComponents.FISHING_GUIDE.get(player);
                Map<ResourceLocation, FishCaughtCounter> map = new HashMap<>(component.getFishesCaught());

                payload.locs().forEach(loc -> {
                    FishCaughtCounter fishCaughtCounter = map.get(loc);
                    if (fishCaughtCounter != null) {
                        map.replace(loc, fishCaughtCounter.removeNotification());
                    }
                });

                component.setFishesCaught(map);
            });
        }
    }
}
