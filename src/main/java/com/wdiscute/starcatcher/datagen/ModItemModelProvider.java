package com.wdiscute.starcatcher.datagen;

import com.wdiscute.starcatcher.Starcatcher;
import com.wdiscute.starcatcher.registry.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.models.BlockModelGenerators;
import net.minecraft.data.models.ItemModelGenerators;
import net.minecraft.data.models.model.ModelTemplates;
import net.minecraft.world.item.Item;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;

public class ModItemModelProvider extends FabricModelProvider
{
    public ModItemModelProvider(FabricDataOutput output)
    {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockStateModelGenerator)
    {
        // Block models generated here if needed
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerator)
    {
        // Generate simple item models for all registered items
        for (Item item : ModItems.getGeneralItems())
        {
            itemModelGenerator.register(item, ModelTemplates.FLAT_ITEM);
        }

        for (Item item : ModItems.getHookItems())
        {
            itemModelGenerator.register(item, ModelTemplates.FLAT_ITEM);
        }

        for (Item item : ModItems.getBaitItems())
        {
            itemModelGenerator.register(item, ModelTemplates.FLAT_ITEM);
        }

        for (Item item : ModItems.getBobberItems())
        {
            itemModelGenerator.register(item, ModelTemplates.FLAT_ITEM);
        }

        for (Item item : ModItems.getTemplateItems())
        {
            itemModelGenerator.register(item, ModelTemplates.FLAT_ITEM);
        }

        for (Item item : ModItems.getDevItems())
        {
            itemModelGenerator.register(item, ModelTemplates.FLAT_ITEM);
        }

        for (Item item : ModItems.getFishItems())
        {
            itemModelGenerator.register(item, ModelTemplates.FLAT_ITEM);
        }

        for (Item item : ModItems.getKindaFishItems())
        {
            itemModelGenerator.register(item, ModelTemplates.FLAT_ITEM);
        }

        for (Item item : ModItems.getTrashItems())
        {
            itemModelGenerator.register(item, ModelTemplates.FLAT_ITEM);
        }
    }
}
