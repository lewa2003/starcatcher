package com.wdiscute.starcatcher.datagen;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.JsonOps;
import com.wdiscute.starcatcher.Starcatcher;
import com.wdiscute.starcatcher.registry.fishing.FishingPropertiesRegistry;
import com.wdiscute.starcatcher.storage.FishProperties;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceCondition;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceConditions;
import net.minecraft.data.PackOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.CachedOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.RegistryOps;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.ResourceLocation;

import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class FishingPropertiesProvider implements DataProvider
{
    private final FabricDataOutput output;
    private final CompletableFuture<HolderLookup.Provider> registriesFuture;

    static
    {
        FishingPropertiesRegistry.register(); // Register all entries before anything else
    }

    public FishingPropertiesProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture)
    {
        this.output = output;
        this.registriesFuture = registriesFuture;
    }

    @Override
    public CompletableFuture<?> run(CachedOutput writer)
    {
        return registriesFuture.thenCompose(registries ->
        {
            // Collect conditions
            Map<ResourceKey<?>, ResourceCondition> conditions = new HashMap<>();
            FishingPropertiesRegistry.registerConditions(conditions::put);

            DynamicOps<JsonElement> ops = RegistryOps.create(JsonOps.INSTANCE, registries);

            return CompletableFuture.allOf(
                    registries.lookup(Starcatcher.FISH_REGISTRY_KEY)
                            .stream()
                            .flatMap(reg -> reg.listElements())
                            .map(entry ->
                            {
                                ResourceKey<FishProperties> key = entry.key();

                                FishProperties value = entry.value();
                                ResourceLocation id = key.location();

                                Path path = output.getOutputFolder(PackOutput.Target.DATA_PACK)
                                        .resolve(id.getNamespace())
                                        .resolve(Starcatcher.FISH_REGISTRY_KEY.location().getPath())
                                        .resolve(id.getPath() + ".json");

                                JsonElement json = FishProperties.CODEC.encodeStart(ops, value)
                                        .getOrThrow(s -> new RuntimeException("Failed to encode " + id + ": " + s));

                                // Add condition if present
                                ResourceCondition condition = conditions.get(key);
                                if (condition != null && json.isJsonObject())
                                {
                                    JsonObject obj = json.getAsJsonObject();
                                    JsonArray conditionsArray = new JsonArray();
                                    ResourceCondition.CODEC.encodeStart(com.mojang.serialization.JsonOps.INSTANCE, condition)
                                            .result().ifPresent(conditionsArray::add);
                                    obj.add("fabric:load_conditions", conditionsArray);
                                }

                                return DataProvider.saveStable(writer, json, path);
                            })
                            .toArray(CompletableFuture[]::new)
            );
        });
    }

    @Override
    public String getName()
    {
        return "FishingProperties";
    }
}
