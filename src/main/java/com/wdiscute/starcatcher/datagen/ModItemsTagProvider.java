package com.wdiscute.starcatcher.datagen;

import com.wdiscute.starcatcher.StarcatcherTags;
import com.wdiscute.starcatcher.registry.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.ItemTags;
import net.minecraft.resources.ResourceLocation;

import java.util.concurrent.CompletableFuture;

public class ModItemsTagProvider extends FabricTagProvider.ItemTagProvider
{
    public ModItemsTagProvider(FabricDataOutput output,
                               CompletableFuture<HolderLookup.Provider> completableFuture,
                               FabricTagProvider.BlockTagProvider blockTagProvider)
    {
        super(output, completableFuture, blockTagProvider);
    }

    @Override
    protected void addTags(HolderLookup.Provider wrapperLookup)
    {
        // Fishes, cat_food, foods/raw_fish
        for (Item item : ModItems.getFishItems())
        {
            getOrCreateTagBuilder(ItemTags.FISHES).add(item);
            getOrCreateTagBuilder(ItemTags.CAT_FOOD).add(item);
            getOrCreateTagBuilder(ConventionalItemTags.RAW_FISH_FOODS).add(item);
            getOrCreateTagBuilder(StarcatcherTags.BUCKETABLE_FISHES).add(item);
        }

        // Baits tag
        for (Item item : ModItems.getBaitItems())
        {
            getOrCreateTagBuilder(StarcatcherTags.BAITS).add(item);
        }

        // Templates tag
        for (Item item : ModItems.getTemplateItems())
        {
            getOrCreateTagBuilder(StarcatcherTags.TEMPLATES).add(item);
        }

        // Equipment tag
        for (Item item : ModItems.getRodItems())
        {
            if (item != ModItems.ROD)
            {
                getOrCreateTagBuilder(StarcatcherTags.EQUIPMENTS).add(item);
            }
        }

        // Gadgets
        getOrCreateTagBuilder(StarcatcherTags.GADGETS).add(ModItems.FISH_RADAR);

        // Extra baits
        getOrCreateTagBuilder(StarcatcherTags.BAITS).add(Items.BUCKET);
        getOrCreateTagBuilder(StarcatcherTags.BAITS).add(Items.WITHER_SKELETON_SKULL);

        getOrCreateTagBuilder(StarcatcherTags.BAITS).addOptional(ResourceLocation.fromNamespaceAndPath("fishofthieves", "earthworms"));
        getOrCreateTagBuilder(StarcatcherTags.BAITS).addOptional(ResourceLocation.fromNamespaceAndPath("fishofthieves", "grubs"));
        getOrCreateTagBuilder(StarcatcherTags.BAITS).addOptional(ResourceLocation.fromNamespaceAndPath("fishofthieves", "leeches"));

        getOrCreateTagBuilder(StarcatcherTags.BAITS).addOptional(ResourceLocation.fromNamespaceAndPath("tfc", "food/bluegill"));
        getOrCreateTagBuilder(StarcatcherTags.BAITS).addOptional(ResourceLocation.fromNamespaceAndPath("tfc", "food/cod"));
        getOrCreateTagBuilder(StarcatcherTags.BAITS).addOptional(ResourceLocation.fromNamespaceAndPath("tfc", "food/salmon"));
        getOrCreateTagBuilder(StarcatcherTags.BAITS).addOptional(ResourceLocation.fromNamespaceAndPath("tfc", "food/tropical_fish"));

        // Hooks tag
        for (Item item : ModItems.getHookItems())
        {
            getOrCreateTagBuilder(StarcatcherTags.HOOKS).add(item);
        }

        // Bobbers tag
        for (Item item : ModItems.getBobberItems())
        {
            getOrCreateTagBuilder(StarcatcherTags.BOBBERS).add(item);
        }

        // Rods and tools/fishing_rod
        for (Item item : ModItems.getRodItems())
        {
            getOrCreateTagBuilder(ConventionalItemTags.FISHING_ROD_TOOLS).add(item);
            getOrCreateTagBuilder(StarcatcherTags.RODS).add(item);
        }
    }
}
