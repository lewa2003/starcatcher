package com.wdiscute.starcatcher.io.network;

import com.wdiscute.starcatcher.Starcatcher;
import com.wdiscute.starcatcher.StarcatcherClient;
import com.wdiscute.starcatcher.storage.FishProperties;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public record FishCaughtPayload(FishProperties fp, boolean newFish, int size, int weight) implements CustomPacketPayload {

    public static final CustomPacketPayload.Type<FishCaughtPayload> ID = new CustomPacketPayload.Type<>(Starcatcher.id("fish_caught"));

    public static final StreamCodec<RegistryFriendlyByteBuf, FishCaughtPayload> CODEC = StreamCodec.composite(
            FishProperties.STREAM_CODEC,
            FishCaughtPayload::fp,
            ByteBufCodecs.BOOL,
            FishCaughtPayload::newFish,
            ByteBufCodecs.VAR_INT,
            FishCaughtPayload::size,
            ByteBufCodecs.VAR_INT,
            FishCaughtPayload::weight,
            FishCaughtPayload::new
    );

    @Override
    public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
        return ID;
    }

    @Environment(EnvType.CLIENT)
    public static class ClientHandler implements ClientPlayNetworking.PlayPayloadHandler<FishCaughtPayload> {
        @Override
        public void receive(FishCaughtPayload payload, ClientPlayNetworking.Context context) {
            context.client().execute(() -> {
                StarcatcherClient.fishCaughtToast(payload.fp(), payload.newFish(), payload.size(), payload.weight());
            });
        }
    }
}
