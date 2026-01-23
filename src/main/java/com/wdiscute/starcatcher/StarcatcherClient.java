package com.wdiscute.starcatcher;

import com.wdiscute.starcatcher.event.ModClientEvents;
import com.wdiscute.starcatcher.guide.FishCaughtToast;
import com.wdiscute.starcatcher.guide.SettingsScreen;
import com.wdiscute.starcatcher.io.network.FishCaughtPayload;
import com.wdiscute.starcatcher.io.network.FishingStartedPayload;
import com.wdiscute.starcatcher.io.network.tournament.CBActiveTournamentUpdatePayload;
import com.wdiscute.starcatcher.io.network.tournament.CBClearTournamentPayload;
import com.wdiscute.starcatcher.storage.FishProperties;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

@Environment(EnvType.CLIENT)
public class StarcatcherClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        Starcatcher.LOGGER.info("Initializing Starcatcher client");

        // Register client-side events
        ModClientEvents.register();

        // Register S2C packet handlers (client-side only)
        registerS2CHandlers();

        Starcatcher.LOGGER.info("Starcatcher client initialization complete");
    }

    private static void registerS2CHandlers() {
        ClientPlayNetworking.registerGlobalReceiver(FishingStartedPayload.ID, new FishingStartedPayload.ClientHandler());
        ClientPlayNetworking.registerGlobalReceiver(FishCaughtPayload.ID, new FishCaughtPayload.ClientHandler());
        ClientPlayNetworking.registerGlobalReceiver(CBActiveTournamentUpdatePayload.ID, new CBActiveTournamentUpdatePayload.ClientHandler());
        ClientPlayNetworking.registerGlobalReceiver(CBClearTournamentPayload.ID, new CBClearTournamentPayload.ClientHandler());
    }

    /**
     * Called when a fish is caught to display toast and message
     */
    public static void fishCaughtToast(FishProperties fp, boolean newFish, int sizeCM, int weightCM) {
        Minecraft client = Minecraft.getInstance();

        if (newFish) {
            client.getToasts().addToast(new FishCaughtToast(fp));
        }

        SettingsScreen.Units units = Config.UNIT.get();

        String size = units.getSizeAsString(sizeCM);
        String weight = units.getWeightAsString(weightCM);

        if (client.player != null) {
            client.player.displayClientMessage(
                    Component.literal("")
                            .append(Component.translatable(fp.catchInfo().fish().value().getDescriptionId()))
                            .append(Component.literal(" - " + size + " - " + weight)),
                    true
            );
        }

        // Clear any overlay message
        client.gui.setOverlayMessage(Component.empty(), false);
    }
}
