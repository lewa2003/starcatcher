package com.wdiscute.starcatcher.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricAdvancementProvider;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public class ModAdvancementProvider extends FabricAdvancementProvider
{
    public ModAdvancementProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registryLookup)
    {
        super(output, registryLookup);
    }

    @Override
    public void generateAdvancement(HolderLookup.Provider wrapperLookup, Consumer<AdvancementHolder> consumer)
    {
        // Advancements can be generated here
        // Example:
        // consumer.accept(Advancement.Builder.create()
        //         .display(
        //                 ModItems.AURORA,
        //                 Text.translatable("advancements.husbandry.starcatcher.fisherman.title"),
        //                 Text.translatable("advancements.husbandry.starcatcher.fisherman.description"),
        //                 null,
        //                 AdvancementFrame.CHALLENGE,
        //                 true,
        //                 true,
        //                 false
        //         )
        //         .criterion("perfect_catch", ...)
        //         .parent(ResourceLocation.ofVanilla("husbandry/fishy_business"))
        //         .build(consumer, Starcatcher.id("husbandry/fisherman").toString()));
    }
}
