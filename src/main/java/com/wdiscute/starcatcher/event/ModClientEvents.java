package com.wdiscute.starcatcher.event;

import com.wdiscute.starcatcher.Config;
import com.wdiscute.starcatcher.Starcatcher;
import com.wdiscute.starcatcher.bob.FishingBobRenderer;
import com.wdiscute.starcatcher.fishentity.FishRenderer;
import com.wdiscute.starcatcher.fishentity.fishmodels.*;
import com.wdiscute.starcatcher.fishspotter.FishRadarLayer;
import com.wdiscute.starcatcher.guide.SettingsScreen;
import com.wdiscute.starcatcher.io.ModDataComponents;
import com.wdiscute.starcatcher.io.SizeAndWeightInstance;
import com.wdiscute.starcatcher.items.BucketTooltipRenderer;
import com.wdiscute.starcatcher.items.StarcaughtBucket;
import com.wdiscute.starcatcher.particles.FishingBitingLavaParticles;
import com.wdiscute.starcatcher.particles.FishingBitingParticles;
import com.wdiscute.starcatcher.particles.FishingNotificationParticles;
import com.wdiscute.starcatcher.registry.*;
import com.wdiscute.starcatcher.registry.custom.tackleskin.*;
import com.wdiscute.starcatcher.rod.FishingRodScreen;
import com.wdiscute.starcatcher.storage.FishProperties;
import com.wdiscute.starcatcher.storage.TrophyProperties;
import com.wdiscute.starcatcher.tournament.StandScreen;
import com.wdiscute.starcatcher.tournament.TournamentOverlay;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.client.rendering.v1.TooltipComponentCallback;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Component;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.ResourceLocation;
import com.wdiscute.libtooltips.Tooltips;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Client-side event registration for Fabric
 */
public class ModClientEvents {

    private static final FishRadarLayer FISH_RADAR_LAYER = new FishRadarLayer();
    private static final TournamentOverlay TOURNAMENT_OVERLAY = new TournamentOverlay();

    public static void register() {
        Starcatcher.LOGGER.info("Registering client events");

        // Register entity renderers
        EntityRendererRegistry.register(ModEntities.FISHING_BOB, FishingBobRenderer::new);
        EntityRendererRegistry.register(ModEntities.BOTTLE, ThrownItemRenderer::new);
        EntityRendererRegistry.register(ModEntities.FISH, FishRenderer::new);

        // Register key bindings
        KeyBindingHelper.registerKeyBinding(ModKeymappings.MINIGAME_HIT);
        KeyBindingHelper.registerKeyBinding(ModKeymappings.EXPAND_TOURNAMENT);

        // Key press handler for tournament expansion
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (ModKeymappings.EXPAND_TOURNAMENT.consumeClick()) {
                TournamentOverlay.expandedType = TournamentOverlay.expandedType.next();
            }
        });

        // Register screens
        MenuScreens.register(ModMenuTypes.FISHING_ROD_MENU, FishingRodScreen::new);
        MenuScreens.register(ModMenuTypes.STAND_MENU, StandScreen::new);

        // Register HUD overlays
        HudRenderCallback.EVENT.register((context, deltaTracker) -> {
            FISH_RADAR_LAYER.render(context, deltaTracker);
            TOURNAMENT_OVERLAY.render(context, deltaTracker);
        });

        // Register particle factories
        ParticleFactoryRegistry.getInstance().register(ModParticles.FISHING_NOTIFICATION, FishingNotificationParticles.Provider::new);
        ParticleFactoryRegistry.getInstance().register(ModParticles.FISHING_BITING, FishingBitingParticles.Provider::new);
        ParticleFactoryRegistry.getInstance().register(ModParticles.FISHING_BITING_LAVA, FishingBitingLavaParticles.Provider::new);

        // Register entity model layers
        registerEntityModelLayers();

        // Register tooltip callback
        ItemTooltipCallback.EVENT.register(ModClientEvents::onTooltip);

        // Register custom tooltip components
        TooltipComponentCallback.EVENT.register(data -> {
            if (data instanceof StarcaughtBucket.BucketTooltip bucketTooltip) {
                return new BucketTooltipRenderer(bucketTooltip);
            }
            return null;
        });

        // Register custom item properties
        ModItemProperties.addCustomItemProperties();
    }

    private static void registerEntityModelLayers() {
        // Tackle skins
        EntityModelLayerRegistry.registerModelLayer(BaseTackleSkin.LAYER_LOCATION, BaseTackleSkin::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(PearlTackleSkin.LAYER_LOCATION, PearlTackleSkin::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(KimbeTackleSkin.LAYER_LOCATION, KimbeTackleSkin::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(FrogTackleSkin.LAYER_LOCATION, FrogTackleSkin::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(ColorfulTackleSkin.LAYER_LOCATION, ColorfulTackleSkin::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(ClearTackleSkin.LAYER_LOCATION, ClearTackleSkin::createBodyLayer);

        // Fish models
        EntityModelLayerRegistry.registerModelLayer(AgaveBream.LAYER_LOCATION, AgaveBream::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(BigeyeTuna.LAYER_LOCATION, BigeyeTuna::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(Boreal.LAYER_LOCATION, Boreal::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(CactiFish.LAYER_LOCATION, CactiFish::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(Charfish.LAYER_LOCATION, Charfish::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(CrystalbackBoreal.LAYER_LOCATION, CrystalbackBoreal::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(CrystalbackMinnow.LAYER_LOCATION, CrystalbackMinnow::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(DeepjawHerring.LAYER_LOCATION, DeepjawHerring::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(DownfallBream.LAYER_LOCATION, DownfallBream::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(Driftfin.LAYER_LOCATION, Driftfin::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(DriftingBream.LAYER_LOCATION, DriftingBream::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(DusktailSnapper.LAYER_LOCATION, DusktailSnapper::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(LilySnapper.LAYER_LOCATION, LilySnapper::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(PinkKoi.LAYER_LOCATION, PinkKoi::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(SilverveilPerch.LAYER_LOCATION, SilverveilPerch::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(SludgeCatfish.LAYER_LOCATION, SludgeCatfish::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(Whiteveil.LAYER_LOCATION, Whiteveil::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(WillowBream.LAYER_LOCATION, WillowBream::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(WinteryPike.LAYER_LOCATION, WinteryPike::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(CrystalbackTrout.LAYER_LOCATION, CrystalbackTrout::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(Embergill.LAYER_LOCATION, Embergill::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(FrostgillChub.LAYER_LOCATION, FrostgillChub::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(FrostjawTrout.LAYER_LOCATION, FrostjawTrout::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(HollowbellyDarter.LAYER_LOCATION, HollowbellyDarter::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(IcetoothSturgeon.LAYER_LOCATION, IcetoothSturgeon::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(MistbackChub.LAYER_LOCATION, MistbackChub::createBodyLayer);
    }

    private static void onTooltip(ItemStack stack, Item.TooltipContext context, TooltipFlag type, List<Component> lines) {
        // Modifiers tooltip
        if (ModDataComponents.has(stack, ModDataComponents.MINIGAME_MODIFIERS) || ModDataComponents.has(stack, ModDataComponents.CATCH_MODIFIERS)) {
            List<ResourceLocation> modifiers = new ArrayList<>();

            if (ModDataComponents.has(stack, ModDataComponents.CATCH_MODIFIERS)) {
                modifiers.addAll(Objects.requireNonNull(ModDataComponents.get(stack, ModDataComponents.CATCH_MODIFIERS)));
            }
            if (ModDataComponents.has(stack, ModDataComponents.MINIGAME_MODIFIERS)) {
                modifiers.addAll(Objects.requireNonNull(ModDataComponents.get(stack, ModDataComponents.MINIGAME_MODIFIERS)));
            }

            if (!modifiers.isEmpty()) {
                lines.add(Component.translatable("tooltip.starcatcher.modifiers").withStyle(ChatFormatting.GRAY));

                for (ResourceLocation id : modifiers) {
                    for (int i = 0; i < 100; i++) {
                        String key = "tooltip.modifier." + id.toLanguageKey() + "." + i;
                        if (I18n.exists(key)) {
                            MutableComponent start = i == 0 ? Component.literal("- ") : Component.literal("");
                            lines.add(start.append(Component.translatable(key)).withStyle(ChatFormatting.DARK_GRAY));
                        } else {
                            break;
                        }
                    }
                }
            }
        }

        // Size and weight
        if (ModDataComponents.has(stack, ModDataComponents.SIZE_AND_WEIGHT)) {
            SizeAndWeightInstance sw = ModDataComponents.get(stack, ModDataComponents.SIZE_AND_WEIGHT);

            SettingsScreen.Units units = Config.UNIT.get();

            String size = units.getSizeAsString(sw.sizeInCentimeters());
            String weight = units.getWeightAsString(sw.weightInGrams());

            lines.add(1, Component.literal(size + " - " + weight).withColor(0x888888));
        }

        // Tackle skin
        if (ModDataComponents.has(stack, ModDataComponents.TACKLE_SKIN)) {
            ResourceLocation id = ModDataComponents.get(stack, ModDataComponents.TACKLE_SKIN);
            lines.add(Component.translatable("tooltip.starcatcher.tackle").withStyle(ChatFormatting.GRAY));

            for (int i = 0; i < 100; i++) {
                String key = "tooltip.tackle." + id.toLanguageKey() + "." + i;
                if (I18n.exists(key)) {
                    MutableComponent start = i == 0 ? Component.literal("- ") : Component.literal("");
                    lines.add(start.append(Component.translatable(key)).withStyle(ChatFormatting.DARK_GRAY));
                } else {
                    break;
                }
            }
        }

        // Netherite upgrade
        if (ModDataComponents.has(stack, ModDataComponents.NETHERITE_UPGRADE)) {
            if (Boolean.TRUE.equals(ModDataComponents.get(stack, ModDataComponents.NETHERITE_UPGRADE))) {
                lines.add(1, Component.translatable("tooltip.starcatcher.rod.netherite").withStyle(ChatFormatting.DARK_PURPLE));
            }
        }

        // Fish properties - rarity name color and description
        if (ModDataComponents.has(stack, ModDataComponents.FISH_PROPERTIES)) {
            FishProperties fp = ModDataComponents.get(stack, ModDataComponents.FISH_PROPERTIES);
            if (fp != null && !lines.isEmpty()) {
                Component original = lines.get(0);
                lines.set(0, Component.literal(original.getString()).withStyle(fp.rarity().getStyle()));
            }

            // Fish description lines
            ResourceLocation itemId = net.minecraft.core.registries.BuiltInRegistries.ITEM.getKey(stack.getItem());
            for (int i = 0; i < 100; i++) {
                String key = "tooltip.starcatcher." + itemId.getPath() + "." + i;
                if (I18n.exists(key)) {
                    lines.add(Component.translatable(key).withStyle(ChatFormatting.GRAY));
                } else {
                    break;
                }
            }
        }

        // Item description tooltip (rods, hooks, baits, bobbers, etc.) - shown on Shift
        if (!ModDataComponents.has(stack, ModDataComponents.FISH_PROPERTIES)) {
            ResourceLocation itemId = net.minecraft.core.registries.BuiltInRegistries.ITEM.getKey(stack.getItem());
            String firstKey = "tooltip." + itemId.getNamespace() + "." + itemId.getPath() + ".0";
            if (I18n.exists(firstKey)) {
                if (Screen.hasShiftDown()) {
                    for (int i = 0; i < 100; i++) {
                        String key = "tooltip." + itemId.getNamespace() + "." + itemId.getPath() + "." + i;
                        if (I18n.exists(key)) {
                            lines.add(Tooltips.decodeTranslationKey(key).withStyle(ChatFormatting.GRAY));
                        } else {
                            break;
                        }
                    }
                } else {
                    lines.add(Component.translatable("tooltip.starcatcher.shift_for_details").withStyle(ChatFormatting.DARK_GRAY));
                }
            }
        }

        // Trophy stuff
        if (ModDataComponents.has(stack, ModDataComponents.TROPHY)) {
            TrophyProperties tp = ModDataComponents.get(stack, ModDataComponents.TROPHY);

            if (tp != null && tp.trophyType() == TrophyProperties.TrophyType.TROPHY) {
                if (type.isAdvanced()) { // Shift is held
                    lines.add(Component.translatable("tooltip.starcatcher.trophy.0"));
                    lines.add(Component.translatable("tooltip.starcatcher.trophy.1"));

                    List<Component> progressList = new ArrayList<>();

                    if (tp.all().total() != 0) {
                        progressList.add(Component.translatable("tooltip.starcatcher.trophy.total",
                                tp.all().total(),
                                Component.translatable("tooltip.starcatcher.trophy.all")));
                    }

                    if (tp.all().unique() != 0) {
                        progressList.add(Component.translatable("tooltip.starcatcher.trophy.unique",
                                tp.all().unique(),
                                Component.translatable("tooltip.starcatcher.trophy.all")));
                    }

                    for (FishProperties.Rarity value : FishProperties.Rarity.values()) {
                        TrophyProperties.RarityProgress progress = tp.getProgress(value);
                        if (progress.total() != 0) {
                            progressList.add(Component.translatable("tooltip.starcatcher.trophy.total",
                                    progress.total(),
                                    Component.translatable("tooltip.starcatcher.trophy." + value.getSerializedName())));
                        }
                        if (progress.unique() != 0) {
                            progressList.add(Component.translatable("tooltip.starcatcher.trophy.unique",
                                    progress.unique(),
                                    Component.translatable("tooltip.starcatcher.trophy." + value.getSerializedName())));
                        }
                    }

                    lines.addAll(progressList);
                } else {
                    lines.add(Component.translatable("tooltip.starcatcher.shift_for_details").withStyle(ChatFormatting.DARK_GRAY));
                }
            }
        }
    }
}
