package com.wdiscute.starcatcher.io.network;

import com.wdiscute.starcatcher.Starcatcher;
import com.wdiscute.starcatcher.io.network.tournament.CBActiveTournamentUpdatePayload;
import com.wdiscute.starcatcher.io.network.tournament.CBClearTournamentPayload;
import com.wdiscute.starcatcher.io.network.tournament.SBStandTournamentNameChangePayload;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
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
     * Register Server-to-Client packets (called on client initialization)
     */
    public static void registerS2CPackets() {
        Starcatcher.LOGGER.info("Registering S2C packets");

        // FishingStartedPayload - sent when server initiates fishing minigame
        PayloadTypeRegistry.playS2C().register(FishingStartedPayload.ID, FishingStartedPayload.CODEC);
        ClientPlayNetworking.registerGlobalReceiver(FishingStartedPayload.ID, new FishingStartedPayload.ClientHandler());

        // FishCaughtPayload - sent when fish is caught to display toast
        PayloadTypeRegistry.playS2C().register(FishCaughtPayload.ID, FishCaughtPayload.CODEC);
        ClientPlayNetworking.registerGlobalReceiver(FishCaughtPayload.ID, new FishCaughtPayload.ClientHandler());

        // CBActiveTournamentUpdatePayload - sent when tournament data updates
        PayloadTypeRegistry.playS2C().register(CBActiveTournamentUpdatePayload.ID, CBActiveTournamentUpdatePayload.CODEC);
        ClientPlayNetworking.registerGlobalReceiver(CBActiveTournamentUpdatePayload.ID, new CBActiveTournamentUpdatePayload.ClientHandler());

        // CBClearTournamentPayload - sent when tournament should be cleared
        PayloadTypeRegistry.playS2C().register(CBClearTournamentPayload.ID, CBClearTournamentPayload.CODEC);
        ClientPlayNetworking.registerGlobalReceiver(CBClearTournamentPayload.ID, new CBClearTournamentPayload.ClientHandler());
    }
}
