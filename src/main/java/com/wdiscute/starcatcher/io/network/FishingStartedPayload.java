package com.wdiscute.starcatcher.io.network;

import com.wdiscute.starcatcher.Starcatcher;
import com.wdiscute.starcatcher.storage.FishProperties;
import com.wdiscute.starcatcher.minigame.FishingMinigameScreen;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.Minecraft;
import net.minecraft.world.item.ItemStack;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public record FishingStartedPayload(FishProperties fp, ItemStack rod) implements CustomPacketPayload {

    public static final CustomPacketPayload.Type<FishingStartedPayload> ID = new CustomPacketPayload.Type<>(Starcatcher.id("fishing_started"));

    public static final StreamCodec<RegistryFriendlyByteBuf, FishingStartedPayload> CODEC = StreamCodec.composite(
            FishProperties.STREAM_CODEC,
            FishingStartedPayload::fp,
            ItemStack.STREAM_CODEC,
            FishingStartedPayload::rod,
            FishingStartedPayload::new
    );

    @Override
    public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
        return ID;
    }

    @Environment(EnvType.CLIENT)
    public static class ClientHandler implements ClientPlayNetworking.PlayPayloadHandler<FishingStartedPayload> {
        @Override
        public void receive(FishingStartedPayload payload, ClientPlayNetworking.Context context) {
            context.client().execute(() -> {
                Minecraft.getInstance().setScreen(new FishingMinigameScreen(payload.fp(), payload.rod()));
            });
        }
    }
}
