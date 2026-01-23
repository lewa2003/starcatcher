package com.wdiscute.starcatcher;

import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.item.Item;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.resources.ResourceLocation;

public class StarcatcherTags
{

    public static final ResourceLocation IS_COLD_LAKE = Starcatcher.id("is_cold_lake");
    public static final ResourceLocation IS_COLD_RIVER = Starcatcher.id("is_cold_river");
    public static final ResourceLocation IS_COLD_OCEAN = Starcatcher.id("is_cold_ocean");

    public static final ResourceLocation IS_WARM_LAKE = Starcatcher.id("is_warm");
    public static final ResourceLocation IS_WARM_RIVER = Starcatcher.id("is_warm_river");
    public static final ResourceLocation IS_WARM_OCEAN = Starcatcher.id("is_warm_ocean");

    public static final ResourceLocation IS_OCEAN = Starcatcher.id("is_ocean");
    public static final ResourceLocation IS_DEEP_OCEAN = Starcatcher.id("is_deep_ocean");
    public static final ResourceLocation IS_RIVER = Starcatcher.id("is_river");

    public static final ResourceLocation IS_BEACH = Starcatcher.id("is_beach");
    public static final ResourceLocation IS_SWAMP = Starcatcher.id("is_swamp");
    public static final ResourceLocation IS_CHERRY_GROVE = Starcatcher.id("is_cherry_grove");
    public static final ResourceLocation IS_MUSHROOM_FIELDS = Starcatcher.id("is_mushroom_fields");
    public static final ResourceLocation IS_DARK_FOREST = Starcatcher.id("is_dark_forest");
    public static final ResourceLocation IS_BIRCH_FOREST = Starcatcher.id("is_birch_forest");

    public static final TagKey<Item> HOOKS = TagKey.create(Registries.ITEM, Starcatcher.id("hooks"));
    public static final TagKey<Item> BOBBERS = TagKey.create(Registries.ITEM, Starcatcher.id("bobbers"));
    public static final TagKey<Item> BAITS = TagKey.create(Registries.ITEM, Starcatcher.id("baits"));
    public static final TagKey<Item> TEMPLATES = TagKey.create(Registries.ITEM, Starcatcher.id("templates"));
    public static final TagKey<Item> EQUIPMENTS = TagKey.create(Registries.ITEM, Starcatcher.id("equipments"));
    public static final TagKey<Item> GADGETS = TagKey.create(Registries.ITEM, Starcatcher.id("gadgets"));

    public static final TagKey<Item> RODS = TagKey.create(Registries.ITEM, Starcatcher.id("rods"));

    public static final TagKey<Item> BUCKETABLE_FISHES = TagKey.create(Registries.ITEM, Starcatcher.id("bucketable_fishes"));


    public static final TagKey<Fluid> NETHERITE_UPGRADE_SURVIVES = TagKey.create(Registries.FLUID, Starcatcher.id("netherite_upgrade_survives"));

}
