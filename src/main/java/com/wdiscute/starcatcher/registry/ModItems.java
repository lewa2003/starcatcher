package com.wdiscute.starcatcher.registry;

import com.wdiscute.starcatcher.Starcatcher;
import com.wdiscute.starcatcher.guide.FishingGuideItem;
import com.wdiscute.starcatcher.items.*;
import com.wdiscute.starcatcher.items.cheater.*;
import com.wdiscute.starcatcher.items.helper.BasicItem;
import com.wdiscute.starcatcher.items.helper.FireResistantBasicItem;
import com.wdiscute.starcatcher.items.helper.SingleStackBasicItem;
import com.wdiscute.starcatcher.items.modifieritem.CatchModifierItem;
import com.wdiscute.starcatcher.items.modifieritem.MinigameModifierItem;
import com.wdiscute.starcatcher.items.modifieritem.TackleSkinItem;
import com.wdiscute.starcatcher.registry.custom.catchmodifiers.ModCatchModifiers;
import com.wdiscute.starcatcher.registry.custom.minigamemodifiers.ModMinigameModifiers;
import com.wdiscute.starcatcher.registry.custom.tackleskin.ModTackleSkins;
import com.wdiscute.starcatcher.rod.StarcatcherFishingRodItem;
import com.wdiscute.starcatcher.secretnotes.NoteContainer;
import com.wdiscute.starcatcher.secretnotes.SecretNote;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.item.Item;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;

import java.util.ArrayList;
import java.util.List;

/**
 * Mod items registration for Fabric
 */
public class ModItems {

    // Lists to track items by category (for creative tabs)
    public static final List<Item> ALL_ITEMS = new ArrayList<>();
    public static final List<Item> RODS = new ArrayList<>();
    public static final List<Item> BAITS = new ArrayList<>();
    public static final List<Item> HOOKS = new ArrayList<>();
    public static final List<Item> BOBBERS = new ArrayList<>();
    public static final List<Item> FISH = new ArrayList<>();
    public static final List<Item> TRASH = new ArrayList<>();
    public static final List<Item> TEMPLATES = new ArrayList<>();
    public static final List<Item> DEV_ITEMS = new ArrayList<>();

    // Dev items
    public static Item SETTINGS;
    public static Item MISSINGNO;
    public static Item UNKNOWN_FISH;

    // General items
    public static Item GUIDE;
    public static Item FISH_RADAR;
    public static Item STARCATCHER_TWINE;

    // Hooks
    public static Item HOOK;
    public static Item SHINY_HOOK;
    public static Item GOLD_HOOK;
    public static Item MOSSY_HOOK;
    public static Item STONE_HOOK;
    public static Item SPLIT_HOOK;
    public static Item HEAVY_HOOK;

    // Bobbers
    public static Item BOBBER;
    public static Item STEADY_BOBBER;
    public static Item CLEAR_BOBBER;
    public static Item AQUA_BOBBER;
    public static Item VANILLA_BOBBER;

    // Baits
    public static Item WORM;
    public static Item ALMIGHTY_WORM;
    public static Item SEEKING_WORM;
    public static Item GUNPOWDER_BAIT;
    public static Item CHERRY_BAIT;
    public static Item LUSH_BAIT;
    public static Item SCULK_BAIT;
    public static Item DRIPSTONE_BAIT;
    public static Item MURKWATER_BAIT;
    public static Item LEGENDARY_BAIT;
    public static Item METEOROLOGICAL_BAIT;

    // Bobber skin templates
    public static Item PEARL_SMITHING_TEMPLATE;
    public static Item KIMBE_SMITHING_TEMPLATE;
    public static Item COLORFUL_SMITHING_TEMPLATE;
    public static Item CLEAR_SMITHING_TEMPLATE;
    public static Item FROG_SMITHING_TEMPLATE;
    public static Item KING_SMITHING_TEMPLATE;

    // Rods
    public static Item ROD;
    public static Item NATURALIST_ROD;
    public static Item ICEBORN_ROD;
    public static Item MAGMAFORGED_ROD;
    public static Item SLIMED_ROD;
    public static Item SHARKTOOTH_ROD;
    public static Item AZURE_CRYSTAL_ROD;
    public static Item GOOD_OLD_ROD;
    public static Item BAMBOO_ROD;
    public static Item OBSIDIAN_ROD;
    public static Item ALPHA_ROD;
    public static Item BONER_ROD;
    public static Item SKY_ROD;
    public static Item LUSH_GLOWBERRY_ROD;
    public static Item HUMBLE_ROD;

    // Secrets
    public static Item SECRET_NOTE;
    public static Item BROKEN_BOTTLE;

    // Notes
    public static Item DRIFTING_WATERLOGGED_BOTTLE;
    public static Item SCALDING_BOTTLE;
    public static Item BURNING_BOTTLE;
    public static Item HOPEFUL_BOTTLE;
    public static Item HOPELESS_BOTTLE;
    public static Item TRUE_BLUE_BOTTLE;
    public static Item WITHERED_BOTTLE;

    // Cheater items
    public static Item AWARD_ALL_FISHES;
    public static Item AWARD_ONE_FISH;
    public static Item REVOKE_ALL_FISHES;
    public static Item AWARD_ALL_TROPHIES;
    public static Item REVOKE_ALL_TROPHIES;
    public static Item AWARD_ALL_SECRETS;
    public static Item REVOKE_ALL_SECRETS;
    public static Item REVOKE_ALL_EXTRAS;

    // Treasure
    public static Item WATERLOGGED_SATCHEL;
    public static Item FISH_BONES;

    // =================== FISH ===================

    // Lake fish
    public static Item OBIDONTIEE;
    public static Item SILVERVEIL_PERCH;
    public static Item ELDERSCALE;
    public static Item DRIFTFIN;
    public static Item TWILIGHT_KOI;
    public static Item THUNDER_BASS;
    public static Item LIGHTNING_BASS;
    public static Item BOOT;

    // Swamp fish
    public static Item SLUDGE_CATFISH;
    public static Item LILY_SNAPPER;
    public static Item SAGE_CATFISH;
    public static Item MOSSY_BOOT;

    // Dark oak forest
    public static Item PALE_CARP;
    public static Item PALE_PINFISH;
    public static Item PINFISH;

    // Icy lake
    public static Item FROSTJAW_TROUT;
    public static Item CRYSTALBACK_TROUT;
    public static Item AURORA;
    public static Item WINTERY_PIKE;

    // Warm lake
    public static Item SANDTAIL;
    public static Item MIRAGE_CARP;
    public static Item SCORCHFISH;
    public static Item CACTIFISH;
    public static Item AGAVE_BREAM;

    // Mountain
    public static Item SUNNY_STURGEON;
    public static Item ROCKGILL;
    public static Item PEAKDWELLER;
    public static Item SUN_SEEKING_CARP;

    // Cherry grove
    public static Item BLOSSOMFISH;
    public static Item PETALDRIFT_CARP;
    public static Item PINK_KOI;
    public static Item MORGANITE;
    public static Item ROSE_SIAMESE_FISH;
    public static Item VESANI;

    // Icy mountain
    public static Item CRYSTALBACK_STURGEON;
    public static Item ICETOOTH_STURGEON;
    public static Item BOREAL;
    public static Item CRYSTALBACK_BOREAL;

    // Rivers
    public static Item SILVERFIN_PIKE;
    public static Item CARPENJOE;
    public static Item WILLOW_BREAM;
    public static Item DRIFTING_BREAM;
    public static Item DOWNFALL_BREAM;
    public static Item HOLLOWBELLY_DARTER;
    public static Item MISTBACK_CHUB;
    public static Item BLUEGIGI;
    public static Item DRIED_SEAWEED;

    // Icy river
    public static Item FROSTGILL_CHUB;
    public static Item CRYSTALBACK_MINNOW;
    public static Item AZURE_CRYSTALBACK_MINNOW;
    public static Item BLUE_CRYSTAL_FIN;

    // Saltwater
    public static Item IRONJAW_HERRING;
    public static Item DEEPJAW_HERRING;
    public static Item DUSKTAIL_SNAPPER;
    public static Item JOEL;
    public static Item REDSCALED_TUNA;
    public static Item BIGEYE_TUNA;
    public static Item SEA_BASS;
    public static Item WATERLOGGED_BOTTLE;

    // Beaches
    public static Item CONCH;
    public static Item CLAM;

    // Mushroom islands
    public static Item SHROOMFISH;
    public static Item SPOREFISH;

    // Underground
    public static Item GOLD_FAN;
    public static Item GEODE_EEL;

    // Caves
    public static Item WHITEVEIL;
    public static Item BLACK_EEL;
    public static Item AMETHYSTBACK;
    public static Item STONEFISH;

    // Dripstone caves
    public static Item FOSSILIZED_ANGELFISH;
    public static Item DRIPFIN;
    public static Item YELLOWSTONE_FISH;

    // Lush caves
    public static Item LUSH_PIKE;
    public static Item VIVID_MOSS;
    public static Item THE_QUARRISH;

    // Deepslate
    public static Item GHOSTLY_PIKE;
    public static Item AQUAMARINE_PIKE;
    public static Item GARNET_MACKEREL;
    public static Item BRIGHT_AMETHYST_SNAPPER;
    public static Item DARK_AMETHYST_SNAPPER;
    public static Item DEEPSLATEFISH;

    // Deep dark
    public static Item SCULKFISH;
    public static Item WARD;
    public static Item GLOWING_DARK;

    // Overworld surface lava
    public static Item SUNEATER;
    public static Item PYROTROUT;
    public static Item OBSIDIAN_EEL;

    // Overworld underground lava
    public static Item MOLTEN_SHRIMP;
    public static Item OBSIDIAN_CRAB;

    // Overworld deepslate lava
    public static Item SCORCHED_BLOODSUCKER;
    public static Item MOLTEN_DEEPSLATE_CRAB;

    // Nether
    public static Item EMBERGILL;
    public static Item SCALDING_PIKE;
    public static Item CINDER_SQUID;
    public static Item LAVA_CRAB;
    public static Item MAGMA_FISH;
    public static Item GLOWSTONE_SEEKER;
    public static Item GLOWSTONE_PUFFERFISH;
    public static Item WILLISH;
    public static Item CERBERAY;
    public static Item LAVA_CRAB_CLAW;

    // The End
    public static Item CHARFISH;
    public static Item CHORUS_CRAB;
    public static Item END_GLOW;
    public static Item VOIDBITER;

    // Bucket
    public static Item STARCAUGHT_BUCKET;

    /**
     * Register all items
     */
    public static void register() {
        Starcatcher.LOGGER.info("Registering items");

        // Dev items
        SETTINGS = registerDev("settings", new Item(new Item.Properties()));
        MISSINGNO = registerDev("missingno", new BasicItem());
        UNKNOWN_FISH = registerDev("unknown_fish", new BasicItem());

        // General items
        GUIDE = registerItem("starcatcher_guide", new FishingGuideItem());
        FISH_RADAR = registerItem("fish_radar", new SingleStackBasicItem());
        STARCATCHER_TWINE = registerItem("starcatcher_twine", new SingleStackBasicItem());

        // Hooks
        HOOK = registerHook("hook", new SingleStackBasicItem());
        SHINY_HOOK = registerHook("shiny_hook", new MinigameModifierItem(ModMinigameModifiers.SPAWN_TREASURE_ON_THREE_HITS));
        GOLD_HOOK = registerHook("gold_hook", new CatchModifierItem(ModCatchModifiers.EXTRA_EXP_BASED_ON_PERFORMANCE));
        MOSSY_HOOK = registerHook("mossy_hook", new MinigameModifierItem(ModMinigameModifiers.HARDER_WITH_TREASURE_ON_PERFECT));
        STONE_HOOK = registerHook("stone_hook", new MinigameModifierItem(ModMinigameModifiers.STOP_DECAY_ON_HIT));
        SPLIT_HOOK = registerHook("split_hook", new CatchModifierItem(ModCatchModifiers.EXTRA_ITEM));
        HEAVY_HOOK = registerHook("heavy_hook", new MinigameModifierItem(ModMinigameModifiers.SLOWER_MOVING_SWEET_SPOTS));

        // Bobbers
        BOBBER = registerBobber("bobber", new SingleStackBasicItem());
        STEADY_BOBBER = registerBobber("steady_bobber", new MinigameModifierItem(ModMinigameModifiers.BIGGER_GREEN_SWEET_SPOTS));
        CLEAR_BOBBER = registerBobber("clear_bobber", new MinigameModifierItem(ModMinigameModifiers.SLOWER_VANISHING));
        AQUA_BOBBER = registerBobber("aqua_bobber", new MinigameModifierItem(ModMinigameModifiers.ADD_AQUA_SWEET_SPOT));
        VANILLA_BOBBER = registerBobber("vanilla_bobber", new CatchModifierItem(ModCatchModifiers.VANILLA_LOOT));

        // Baits
        WORM = registerBait("worm", new CatchModifierItem(64, ModCatchModifiers.DECREASES_LURE_TIME));
        ALMIGHTY_WORM = registerBait("almighty_worm", new CatchModifierItem(64, ModCatchModifiers.DECREASES_LURE_TIME, ModCatchModifiers.FISH_ENTITY));
        SEEKING_WORM = registerBait("seeking_worm", new CatchModifierItem(64, ModCatchModifiers.DECREASES_LURE_TIME, ModCatchModifiers.GUARANTEE_NEW_FISH_ALWAYS));
        GUNPOWDER_BAIT = registerBait("gunpowder_bait", new CatchModifierItem(64, ModCatchModifiers.DECREASES_LURE_TIME));
        CHERRY_BAIT = registerBait("cherry_bait", new CatchModifierItem(64, ModCatchModifiers.DECREASES_LURE_TIME));
        LUSH_BAIT = registerBait("lush_bait", new CatchModifierItem(64, ModCatchModifiers.DECREASES_LURE_TIME));
        SCULK_BAIT = registerBait("sculk_bait", new CatchModifierItem(64, ModCatchModifiers.DECREASES_LURE_TIME));
        DRIPSTONE_BAIT = registerBait("dripstone_bait", new CatchModifierItem(64, ModCatchModifiers.DECREASES_LURE_TIME));
        MURKWATER_BAIT = registerBait("murkwater_bait", new CatchModifierItem(64, ModCatchModifiers.DECREASES_LURE_TIME));
        LEGENDARY_BAIT = registerBait("legendary_bait", new CatchModifierItem(64, ModCatchModifiers.DECREASES_LURE_TIME));
        METEOROLOGICAL_BAIT = registerBait("meteorological_bait", new CatchModifierItem(64, ModCatchModifiers.DECREASES_LURE_TIME, ModCatchModifiers.IGNORE_DAYTIME_AND_WEATHER_RESTRICTIONS));

        // Templates
        PEARL_SMITHING_TEMPLATE = registerTemplate("pearl_smithing_template", new TackleSkinItem(ModTackleSkins.PEARL_TACKLE_SKIN));
        KIMBE_SMITHING_TEMPLATE = registerTemplate("kimbe_smithing_template", new TackleSkinItem(ModTackleSkins.KIMBE_TACKLE_SKIN));
        COLORFUL_SMITHING_TEMPLATE = registerTemplate("colorful_smithing_template", new TackleSkinItem(ModTackleSkins.COLORFUL_TACKLE_SKIN));
        CLEAR_SMITHING_TEMPLATE = registerTemplate("clear_smithing_template", new TackleSkinItem(ModTackleSkins.CLEAR_TACKLE_SKIN));
        FROG_SMITHING_TEMPLATE = registerTemplate("frog_smithing_template", new TackleSkinItem(ModTackleSkins.FROG_TACKLE_SKIN));
        KING_SMITHING_TEMPLATE = registerTemplate("king_smithing_template", new TackleSkinItem(ModTackleSkins.KING_TACKLE_SKIN));

        // Rods
        ROD = registerRod("starcatcher_rod", new StarcatcherFishingRodItem());
        NATURALIST_ROD = registerRod("naturalist_rod", new StarcatcherFishingRodItem());
        ICEBORN_ROD = registerRod("iceborn_rod", new StarcatcherFishingRodItem());
        MAGMAFORGED_ROD = registerRod("magmaforged_rod", new StarcatcherFishingRodItem());
        SLIMED_ROD = registerRod("slimed_rod", new StarcatcherFishingRodItem());
        SHARKTOOTH_ROD = registerRod("sharktooth_rod", new StarcatcherFishingRodItem());
        AZURE_CRYSTAL_ROD = registerRod("azure_crystal_rod", new StarcatcherFishingRodItem());
        GOOD_OLD_ROD = registerRod("good_old_rod", new StarcatcherFishingRodItem());
        BAMBOO_ROD = registerRod("bamboo_rod", new StarcatcherFishingRodItem());
        OBSIDIAN_ROD = registerRod("obsidian_rod", new StarcatcherFishingRodItem());
        ALPHA_ROD = registerRod("alpha_rod", new StarcatcherFishingRodItem());
        BONER_ROD = registerRod("boner_rod", new StarcatcherFishingRodItem());
        SKY_ROD = registerRod("sky_rod", new StarcatcherFishingRodItem());
        LUSH_GLOWBERRY_ROD = registerRod("lush_glowberry_rod", new StarcatcherFishingRodItem());
        HUMBLE_ROD = registerRod("humble_rod", new StarcatcherFishingRodItem());

        // Secrets
        SECRET_NOTE = registerItem("secret_note", new SecretNote());
        BROKEN_BOTTLE = registerItem("broken_bottle", new BrokenBottle());

        // Notes
        DRIFTING_WATERLOGGED_BOTTLE = registerItem("drifting_waterlogged_bottle", new NoteContainer(SecretNote.Note.CRYSTAL_HOOK));
        SCALDING_BOTTLE = registerItem("scalding_bottle", new NoteContainer(new Item.Properties().stacksTo(1).fireResistant(), SecretNote.Note.ARNWULF_1));
        BURNING_BOTTLE = registerItem("burning_bottle", new NoteContainer(new Item.Properties().stacksTo(1).fireResistant(), SecretNote.Note.ARNWULF_2));
        HOPEFUL_BOTTLE = registerItem("hopeful_bottle", new NoteContainer(SecretNote.Note.HOPEFUL_NOTE));
        HOPELESS_BOTTLE = registerItem("hopeless_bottle", new NoteContainer(SecretNote.Note.HOPELESS_NOTE));
        TRUE_BLUE_BOTTLE = registerItem("true_blue_bottle", new NoteContainer(SecretNote.Note.TRUE_BLUE));
        WITHERED_BOTTLE = registerItem("withered_bottle", new NoteContainer(SecretNote.Note.WITHER));

        // Cheater items
        AWARD_ALL_FISHES = registerDev("award_all_fishes", new AwardAllFishes());
        AWARD_ONE_FISH = registerDev("award_one_fish", new AwardOneFish());
        REVOKE_ALL_FISHES = registerDev("revoke_all_fishes", new RevokeAllFishes());
        AWARD_ALL_TROPHIES = registerDev("award_all_trophies", new AwardAllTrophies());
        REVOKE_ALL_TROPHIES = registerDev("revoke_all_trophies", new RevokeAllTrophies());
        AWARD_ALL_SECRETS = registerDev("award_all_secrets", new AwardAllSecrets());
        REVOKE_ALL_SECRETS = registerDev("revoke_all_secrets", new RevokeAllSecrets());
        REVOKE_ALL_EXTRAS = registerDev("revoke_all_extras", new RevokeAllExtras());

        // Treasure
        WATERLOGGED_SATCHEL = registerItem("waterlogged_satchel", new WaterloggedSatchel());
        FISH_BONES = registerItem("fish_bones", new BasicItem());

        // =================== FISH ===================
        registerAllFish();

        // Bucket
        STARCAUGHT_BUCKET = registerItem("starcaught_bucket", new StarcaughtBucket(Fluids.WATER));

        Starcatcher.LOGGER.info("Registered {} items", ALL_ITEMS.size());
    }

    private static void registerAllFish() {
        // Lake fish
        OBIDONTIEE = registerFish("obidontiee", new FishItem());
        SILVERVEIL_PERCH = registerFish("silverveil_perch", new FishItem());
        ELDERSCALE = registerFish("elderscale", new FishItem());
        DRIFTFIN = registerFish("driftfin", new FishItem());
        TWILIGHT_KOI = registerFish("twilight_koi", new FishItem());
        THUNDER_BASS = registerFish("thunder_bass", new FishItem());
        LIGHTNING_BASS = registerFish("lightning_bass", new FishItem());
        BOOT = registerTrash("boot", new BasicItem());

        // Swamp fish
        SLUDGE_CATFISH = registerFish("sludge_catfish", new FishItem());
        LILY_SNAPPER = registerFish("lily_snapper", new FishItem());
        SAGE_CATFISH = registerFish("sage_catfish", new FishItem());
        MOSSY_BOOT = registerTrash("mossy_boot", new BasicItem());

        // Dark oak forest
        PALE_CARP = registerFish("pale_carp", new FishItem());
        PALE_PINFISH = registerFish("pale_pinfish", new FishItem());
        PINFISH = registerFish("pinfish", new FishItem());

        // Icy lake
        FROSTJAW_TROUT = registerFish("frostjaw_trout", new FishItem());
        CRYSTALBACK_TROUT = registerFish("crystalback_trout", new FishItem());
        AURORA = registerFish("aurora", new FishItem());
        WINTERY_PIKE = registerFish("wintery_pike", new FishItem());

        // Warm lake
        SANDTAIL = registerFish("sandtail", new FishItem());
        MIRAGE_CARP = registerFish("mirage_carp", new FishItem());
        SCORCHFISH = registerFish("scorchfish", new FishItem());
        CACTIFISH = registerFish("cactifish", new FishItem());
        AGAVE_BREAM = registerFish("agave_bream", new FishItem());

        // Mountain
        SUNNY_STURGEON = registerFish("sunny_sturgeon", new FishItem());
        ROCKGILL = registerFish("rockgill", new FishItem());
        PEAKDWELLER = registerFish("peakdweller", new FishItem());
        SUN_SEEKING_CARP = registerFish("sun_seeking_carp", new FishItem());

        // Cherry grove
        BLOSSOMFISH = registerFish("blossomfish", new FishItem());
        PETALDRIFT_CARP = registerFish("petaldrift_carp", new FishItem());
        PINK_KOI = registerFish("pink_koi", new FishItem());
        MORGANITE = registerFish("morganite", new FishItem());
        ROSE_SIAMESE_FISH = registerFish("rose_siamese_fish", new FishItem());
        VESANI = registerFish("vesani", new FishItem());

        // Icy mountain
        CRYSTALBACK_STURGEON = registerFish("crystalback_sturgeon", new FishItem());
        ICETOOTH_STURGEON = registerFish("icetooth_sturgeon", new FishItem());
        BOREAL = registerFish("boreal", new FishItem());
        CRYSTALBACK_BOREAL = registerFish("crystalback_boreal", new FishItem());

        // Rivers
        SILVERFIN_PIKE = registerFish("silverfin_pike", new FishItem());
        CARPENJOE = registerFish("carpenjoe", new FishItem());
        WILLOW_BREAM = registerFish("willow_bream", new FishItem());
        DRIFTING_BREAM = registerFish("drifting_bream", new FishItem());
        DOWNFALL_BREAM = registerFish("downfall_bream", new FishItem());
        HOLLOWBELLY_DARTER = registerFish("hollowbelly_darter", new FishItem());
        MISTBACK_CHUB = registerFish("mistback_chub", new FishItem());
        BLUEGIGI = registerFish("bluegigi", new FishItem());
        DRIED_SEAWEED = registerTrash("dried_seaweed", new FishItem());

        // Icy river
        FROSTGILL_CHUB = registerFish("frostgill_chub", new FishItem());
        CRYSTALBACK_MINNOW = registerFish("crystalback_minnow", new FishItem());
        AZURE_CRYSTALBACK_MINNOW = registerFish("azure_crystalback_minnow", new FishItem());
        BLUE_CRYSTAL_FIN = registerFish("blue_crystal_fin", new FishItem());

        // Saltwater
        IRONJAW_HERRING = registerFish("ironjaw_herring", new FishItem());
        DEEPJAW_HERRING = registerFish("deepjaw_herring", new FishItem());
        DUSKTAIL_SNAPPER = registerFish("dusktail_snapper", new FishItem());
        JOEL = registerFish("joel", new FishItem());
        REDSCALED_TUNA = registerFish("redscaled_tuna", new FishItem());
        BIGEYE_TUNA = registerFish("bigeye_tuna", new FishItem());
        SEA_BASS = registerFish("sea_bass", new FishItem());
        WATERLOGGED_BOTTLE = registerTrash("waterlogged_bottle", new BasicItem());

        // Beaches
        CONCH = registerTrash("conch", new BasicItem());
        CLAM = registerTrash("clam", new BasicItem());

        // Mushroom islands
        SHROOMFISH = registerFish("shroomfish", new FishItem());
        SPOREFISH = registerFish("sporefish", new FishItem());

        // Underground
        GOLD_FAN = registerFish("gold_fan", new FishItem());
        GEODE_EEL = registerFish("geode_eel", new FishItem());

        // Caves
        WHITEVEIL = registerFish("whiteveil", new FishItem());
        BLACK_EEL = registerFish("black_eel", new FishItem());
        AMETHYSTBACK = registerFish("amethystback", new FishItem());
        STONEFISH = registerFish("stonefish", new FishItem());

        // Dripstone caves
        FOSSILIZED_ANGELFISH = registerFish("fossilized_angelfish", new FishItem());
        DRIPFIN = registerFish("dripfin", new FishItem());
        YELLOWSTONE_FISH = registerFish("yellowstone_fish", new FishItem());

        // Lush caves
        LUSH_PIKE = registerFish("lush_pike", new FishItem());
        VIVID_MOSS = registerFish("vivid_moss", new FishItem());
        THE_QUARRISH = registerFish("the_quarrish", new FishItem());

        // Deepslate
        GHOSTLY_PIKE = registerFish("ghostly_pike", new FishItem());
        AQUAMARINE_PIKE = registerFish("aquamarine_pike", new FishItem());
        GARNET_MACKEREL = registerFish("garnet_mackerel", new FishItem());
        BRIGHT_AMETHYST_SNAPPER = registerFish("bright_amethyst_snapper", new FishItem());
        DARK_AMETHYST_SNAPPER = registerFish("dark_amethyst_snapper", new FishItem());
        DEEPSLATEFISH = registerFish("deepslatefish", new FishItem());

        // Deep dark
        SCULKFISH = registerFish("sculkfish", new FishItem());
        WARD = registerFish("ward", new FishItem());
        GLOWING_DARK = registerFish("glowing_dark", new FishItem());

        // Overworld surface lava
        SUNEATER = registerFish("suneater", new FireResistantBasicItem());
        PYROTROUT = registerFish("pyrotrout", new FireResistantBasicItem());
        OBSIDIAN_EEL = registerFish("obsidian_eel", new FireResistantBasicItem());

        // Overworld underground lava
        MOLTEN_SHRIMP = registerFish("molten_shrimp", new FireResistantBasicItem());
        OBSIDIAN_CRAB = registerFish("obsidian_crab", new FireResistantBasicItem());

        // Overworld deepslate lava
        SCORCHED_BLOODSUCKER = registerFish("scorched_bloodsucker", new FireResistantBasicItem());
        MOLTEN_DEEPSLATE_CRAB = registerFish("molten_deepslate_crab", new FireResistantBasicItem());

        // Nether
        EMBERGILL = registerFish("embergill", new FireResistantBasicItem());
        SCALDING_PIKE = registerFish("scalding_pike", new FireResistantBasicItem());
        CINDER_SQUID = registerFish("cinder_squid", new FireResistantBasicItem());
        LAVA_CRAB = registerFish("lava_crab", new FireResistantBasicItem());
        MAGMA_FISH = registerFish("magma_fish", new FireResistantBasicItem());
        GLOWSTONE_SEEKER = registerFish("glowstone_seeker", new FireResistantBasicItem());
        GLOWSTONE_PUFFERFISH = registerFish("glowstone_pufferfish", new FireResistantBasicItem());
        WILLISH = registerFish("willish", new FireResistantBasicItem());
        CERBERAY = registerFish("cerberay", new FireResistantBasicItem());
        LAVA_CRAB_CLAW = registerTrash("lava_crab_claw", new FireResistantBasicItem());

        // The End
        CHARFISH = registerFish("charfish", new FishItem());
        CHORUS_CRAB = registerFish("chorus_crab", new FishItem());
        END_GLOW = registerFish("end_glow", new FishItem());
        VOIDBITER = registerFish("voidbiter", new FishItem());
    }

    // =================== HELPER METHODS ===================

    private static Item registerItem(String id, Item item) {
        Item registered = Registry.register(BuiltInRegistries.ITEM, Starcatcher.id(id), item);
        ALL_ITEMS.add(registered);
        return registered;
    }

    private static Item registerRod(String id, Item item) {
        Item registered = Registry.register(BuiltInRegistries.ITEM, Starcatcher.id(id), item);
        ALL_ITEMS.add(registered);
        RODS.add(registered);
        return registered;
    }

    private static Item registerBait(String id, Item item) {
        Item registered = Registry.register(BuiltInRegistries.ITEM, Starcatcher.id(id), item);
        ALL_ITEMS.add(registered);
        BAITS.add(registered);
        return registered;
    }

    private static Item registerHook(String id, Item item) {
        Item registered = Registry.register(BuiltInRegistries.ITEM, Starcatcher.id(id), item);
        ALL_ITEMS.add(registered);
        HOOKS.add(registered);
        return registered;
    }

    private static Item registerBobber(String id, Item item) {
        Item registered = Registry.register(BuiltInRegistries.ITEM, Starcatcher.id(id), item);
        ALL_ITEMS.add(registered);
        BOBBERS.add(registered);
        return registered;
    }

    private static Item registerTemplate(String id, Item item) {
        Item registered = Registry.register(BuiltInRegistries.ITEM, Starcatcher.id(id), item);
        ALL_ITEMS.add(registered);
        TEMPLATES.add(registered);
        return registered;
    }

    private static Item registerFish(String id, Item item) {
        Item registered = Registry.register(BuiltInRegistries.ITEM, Starcatcher.id(id), item);
        ALL_ITEMS.add(registered);
        FISH.add(registered);
        return registered;
    }

    private static Item registerTrash(String id, Item item) {
        Item registered = Registry.register(BuiltInRegistries.ITEM, Starcatcher.id(id), item);
        ALL_ITEMS.add(registered);
        TRASH.add(registered);
        return registered;
    }

    private static Item registerDev(String id, Item item) {
        Item registered = Registry.register(BuiltInRegistries.ITEM, Starcatcher.id(id), item);
        ALL_ITEMS.add(registered);
        DEV_ITEMS.add(registered);
        return registered;
    }

    /**
     * Check if a mod is loaded (for compatibility)
     */
    public static boolean isModLoaded(String modId) {
        return FabricLoader.getInstance().isModLoaded(modId);
    }

    // =================== CATEGORY GETTERS ===================

    public static List<Item> getGeneralItems() {
        return List.of(
            GUIDE, FISH_RADAR, STARCATCHER_TWINE,
            SECRET_NOTE, BROKEN_BOTTLE,
            DRIFTING_WATERLOGGED_BOTTLE, SCALDING_BOTTLE, BURNING_BOTTLE,
            HOPEFUL_BOTTLE, HOPELESS_BOTTLE, TRUE_BLUE_BOTTLE, WITHERED_BOTTLE,
            WATERLOGGED_SATCHEL, FISH_BONES, STARCAUGHT_BUCKET
        );
    }

    public static List<Item> getHookItems() {
        return HOOKS;
    }

    public static List<Item> getBaitItems() {
        return BAITS;
    }

    public static List<Item> getTemplateItems() {
        return TEMPLATES;
    }

    public static List<Item> getRodItems() {
        return RODS;
    }

    public static List<Item> getBobberItems() {
        return BOBBERS;
    }

    public static List<Item> getFishItems() {
        return FISH;
    }

    public static List<Item> getKindaFishItems() {
        // Items that are "kinda" fish (trash items that are fish-like)
        return List.of(DRIED_SEAWEED);
    }

    public static List<Item> getTrashItems() {
        return TRASH;
    }

    public static List<Item> getDevItems() {
        return DEV_ITEMS;
    }
}
