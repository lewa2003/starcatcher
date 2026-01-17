package com.wdiscute.starcatcher.datagen;

import com.wdiscute.starcatcher.Starcatcher;
import com.wdiscute.starcatcher.registry.fishing.DGTrophies;
import com.wdiscute.starcatcher.storage.TrophyProperties;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

public class ModRegistryProvider extends FabricDynamicRegistryProvider
{
    public ModRegistryProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture)
    {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(HolderLookup.Provider registries, Entries entries)
    {
        // Register trophies
        entries.addAll(registries.registryOrThrow(Starcatcher.TROPHY_REGISTRY_KEY));
    }

    @Override
    public String getName()
    {
        return "Starcatcher Dynamic Registries";
    }
}
