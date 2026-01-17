package com.wdiscute.starcatcher.datagen;

import com.wdiscute.starcatcher.Starcatcher;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

public class DataGenerators implements DataGeneratorEntrypoint
{
    @Override
    public void onInitializeDataGenerator(FabricDataGenerator generator)
    {
        FabricDataGenerator.Pack pack = generator.createPack();

        // Registry providers (fish properties, trophy properties)
        pack.addProvider(ModRegistryProvider::new);
        pack.addProvider(FishingPropertiesProvider::new);

        // Model providers
        pack.addProvider(ModItemModelProvider::new);

        // Tag providers
        ModBlocksTagProvider blockTags = pack.addProvider(ModBlocksTagProvider::new);
        pack.addProvider((output, registries) -> new ModItemsTagProvider(output, registries, blockTags));

        // Advancement provider
        pack.addProvider(ModAdvancementProvider::new);
    }

    @Override
    public String getEffectiveModId()
    {
        return Starcatcher.MOD_ID;
    }
}
