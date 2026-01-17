package com.wdiscute.starcatcher;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.wdiscute.starcatcher.guide.FishingGuideScreen;
import com.wdiscute.starcatcher.guide.SettingsScreen;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.function.Supplier;

/**
 * Configuration for Starcatcher using simple JSON files
 * Replaces NeoForge ModConfigSpec with a simpler approach
 */
public class Config {

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path CONFIG_DIR = FabricLoader.getInstance().getConfigDir();

    // Client config
    private static ClientConfig clientConfig = new ClientConfig();
    // Server config
    private static ServerConfig serverConfig = new ServerConfig();

    // Client config values (wrapped as suppliers for compatibility)
    public static final ConfigValue<Double> MINIGAME_RENDER_SCALE = new ConfigValue<>(() -> clientConfig.minigameScale, v -> clientConfig.minigameScale = v);
    public static final ConfigValue<Double> HIT_DELAY = new ConfigValue<>(() -> clientConfig.hitDelay, v -> clientConfig.hitDelay = v);
    public static final ConfigValue<SettingsScreen.Units> UNIT = new ConfigValue<>(() -> clientConfig.units, v -> clientConfig.units = v);
    public static final ConfigValue<FishingGuideScreen.Sort> SORT = new ConfigValue<>(() -> clientConfig.sort, v -> clientConfig.sort = v);
    public static final ConfigValue<Boolean> VANILLA_PARTIAL_TICK = new ConfigValue<>(() -> clientConfig.vanillaPartialTicks, v -> clientConfig.vanillaPartialTicks = v);

    // Server config values
    public static final ConfigValue<Boolean> GIVE_GUIDE = new ConfigValue<>(() -> serverConfig.giveGuide, v -> serverConfig.giveGuide = v);
    public static final ConfigValue<Boolean> SHOW_EXCLAMATION_MARK_PARTICLE = new ConfigValue<>(() -> serverConfig.showExclamationMarkParticle, v -> serverConfig.showExclamationMarkParticle = v);
    public static final ConfigValue<Boolean> ENABLE_BONE_MEAL_ON_FARMLAND_FOR_WORMS = new ConfigValue<>(() -> serverConfig.enableWorms, v -> serverConfig.enableWorms = v);
    public static final ConfigValue<Boolean> ENABLE_MINIGAME = new ConfigValue<>(() -> serverConfig.enableMinigame, v -> serverConfig.enableMinigame = v);
    public static final ConfigValue<Boolean> ENABLE_FTB_TEAM_SHARING = new ConfigValue<>(() -> serverConfig.enableFtbTeamSharing, v -> serverConfig.enableFtbTeamSharing = v);
    public static final ConfigValue<Boolean> ENABLE_SEASONS = new ConfigValue<>(() -> serverConfig.enableSeasons, v -> serverConfig.enableSeasons = v);

    public static void register() {
        loadClientConfig();
        loadServerConfig();
        Starcatcher.LOGGER.info("Loaded Starcatcher configuration");
    }

    private static void loadClientConfig() {
        Path configPath = CONFIG_DIR.resolve("starcatcher-client.json");
        if (Files.exists(configPath)) {
            try {
                String json = Files.readString(configPath);
                clientConfig = GSON.fromJson(json, ClientConfig.class);
                if (clientConfig == null) {
                    clientConfig = new ClientConfig();
                }
            } catch (IOException e) {
                Starcatcher.LOGGER.error("Failed to load client config", e);
                clientConfig = new ClientConfig();
            }
        }
        saveClientConfig();
    }

    private static void loadServerConfig() {
        Path configPath = CONFIG_DIR.resolve("starcatcher-server.json");
        if (Files.exists(configPath)) {
            try {
                String json = Files.readString(configPath);
                serverConfig = GSON.fromJson(json, ServerConfig.class);
                if (serverConfig == null) {
                    serverConfig = new ServerConfig();
                }
            } catch (IOException e) {
                Starcatcher.LOGGER.error("Failed to load server config", e);
                serverConfig = new ServerConfig();
            }
        }
        saveServerConfig();
    }

    public static void saveClientConfig() {
        Path configPath = CONFIG_DIR.resolve("starcatcher-client.json");
        try {
            Files.writeString(configPath, GSON.toJson(clientConfig));
        } catch (IOException e) {
            Starcatcher.LOGGER.error("Failed to save client config", e);
        }
    }

    public static void saveServerConfig() {
        Path configPath = CONFIG_DIR.resolve("starcatcher-server.json");
        try {
            Files.writeString(configPath, GSON.toJson(serverConfig));
        } catch (IOException e) {
            Starcatcher.LOGGER.error("Failed to save server config", e);
        }
    }

    // Client config data class
    private static class ClientConfig {
        double minigameScale = 1.5;
        double hitDelay = 0.0;
        SettingsScreen.Units units = SettingsScreen.Units.METRIC;
        FishingGuideScreen.Sort sort = FishingGuideScreen.Sort.ALPHABETICAL_DOWN;
        boolean vanillaPartialTicks = true;
    }

    // Server config data class
    private static class ServerConfig {
        boolean giveGuide = true;
        boolean showExclamationMarkParticle = false;
        boolean enableWorms = true;
        boolean enableMinigame = true;
        boolean enableFtbTeamSharing = false;
        boolean enableSeasons = true;
    }

    /**
     * Wrapper class to provide get() method for config values
     * Compatible with NeoForge-style ConfigValue.get() calls
     */
    public static class ConfigValue<T> implements Supplier<T> {
        private final Supplier<T> getter;
        private final java.util.function.Consumer<T> setter;

        public ConfigValue(Supplier<T> getter, java.util.function.Consumer<T> setter) {
            this.getter = getter;
            this.setter = setter;
        }

        @Override
        public T get() {
            return getter.get();
        }

        public void set(T value) {
            setter.accept(value);
        }

        // For compatibility with getAsBoolean() calls
        public boolean getAsBoolean() {
            T value = get();
            if (value instanceof Boolean) {
                return (Boolean) value;
            }
            throw new UnsupportedOperationException("Config value is not a boolean");
        }
    }
}
