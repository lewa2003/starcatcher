package com.wdiscute.starcatcher.io.network;

import com.wdiscute.starcatcher.Starcatcher;
import com.wdiscute.starcatcher.io.network.tournament.SBStandTournamentNameChangePayload;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;

/**
 * Centralized networking registration for Fabric
 */
public class ModNetworking {

    /**
     * Register Client-to-Server packets (called on server initialization)
     */
    public static void registerC2SPackets() {
        Starcatcher.LOGGER.info("Registering C2S packets");

        // FishingCompletedPayload - sent when player completes fishing minigame
        PayloadTypeRegistry.playC2S().register(FishingCompletedPayload.ID, FishingCompletedPayload.CODEC);
        ServerPlayNetworking.registerGlobalReceiver(FishingCompletedPayload.ID, new FishingCompletedPayload.ServerHandler());

        // FPsSeenPayload - sent when player has seen fish notifications
        PayloadTypeRegistry.playC2S().register(FPsSeenPayload.ID, FPsSeenPayload.CODEC);
        ServerPlayNetworking.registerGlobalReceiver(FPsSeenPayload.ID, new FPsSeenPayload.ServerHandler());

        // SBStandTournamentNameChangePayload - sent when player changes tournament name
        PayloadTypeRegistry.playC2S().register(SBStandTournamentNameChangePayload.ID, SBStandTournamentNameChangePayload.CODEC);
        ServerPlayNetworking.registerGlobalReceiver(SBStandTournamentNameChangePayload.ID, new SBStandTournamentNameChangePayload.ServerHandler());
    }

    /**
     * Register S2C payload types (called on server initialization).
     * The actual client handlers are registered separately in StarcatcherClient.
     */
    public static void registerS2CPayloadTypes() {
        PayloadTypeRegistry.playS2C().register(FishingStartedPayload.ID, FishingStartedPayload.CODEC);
        PayloadTypeRegistry.playS2C().register(FishCaughtPayload.ID, FishCaughtPayload.CODEC);
        PayloadTypeRegistry.playS2C().register(
                com.wdiscute.starcatcher.io.network.tournament.CBActiveTournamentUpdatePayload.ID,
                com.wdiscute.starcatcher.io.network.tournament.CBActiveTournamentUpdatePayload.CODEC);
        PayloadTypeRegistry.playS2C().register(
                com.wdiscute.starcatcher.io.network.tournament.CBClearTournamentPayload.ID,
                com.wdiscute.starcatcher.io.network.tournament.CBClearTournamentPayload.CODEC);
    }
}
