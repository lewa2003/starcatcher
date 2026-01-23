package com.wdiscute.starcatcher.datagen;

import com.wdiscute.starcatcher.Starcatcher;
import com.wdiscute.starcatcher.registry.fishing.DGTrophies;
import com.wdiscute.starcatcher.registry.fishing.FishingPropertiesRegistry;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.core.RegistrySetBuilder;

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
    public void buildRegistry(RegistrySetBuilder registryBuilder)
    {
        registryBuilder.add(Starcatcher.FISH_REGISTRY_KEY, FishingPropertiesRegistry::bootstrap);
        registryBuilder.add(Starcatcher.TROPHY_REGISTRY_KEY, DGTrophies::bootstrap);
    }

    @Override
    public String getEffectiveModId()
    {
        return Starcatcher.MOD_ID;
    }
}
