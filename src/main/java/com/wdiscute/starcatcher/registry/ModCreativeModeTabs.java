package com.wdiscute.starcatcher.registry;

import com.wdiscute.starcatcher.Starcatcher;
import com.wdiscute.starcatcher.registry.blocks.ModBlocks;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class ModCreativeModeTabs {

    public static final CreativeModeTab STARCATCHER = Registry.register(
            BuiltInRegistries.CREATIVE_MODE_TAB,
            Starcatcher.id("starcatcher"),
            FabricItemGroup.builder()
                    .icon(() -> new ItemStack(ModItems.ROD))
                    .title(Component.translatable("creativetab.starcatcher.starcatcher"))
                    .displayItems((displayContext, entries) -> {
                        // Add rod first
                        entries.accept(ModItems.ROD);

                        // Add all items (except ROD which we already added)
                        for (Item item : ModItems.ALL_ITEMS) {
                            if (item != ModItems.ROD) {
                                entries.accept(item);
                            }
                        }

                        // Add blocks
                        entries.accept(ModBlocks.TROPHY_GOLD);
                        entries.accept(ModBlocks.TROPHY_SILVER);
                        entries.accept(ModBlocks.TROPHY_BRONZE);
                        entries.accept(ModBlocks.STAND);

                        // Add bobbers
                        for (Item item : ModItems.BOBBERS) {
                            entries.accept(item);
                        }

                        // Add hooks
                        for (Item item : ModItems.HOOKS) {
                            entries.accept(item);
                        }

                        // Add baits
                        for (Item item : ModItems.BAITS) {
                            entries.accept(item);
                        }

                        // Add templates
                        for (Item item : ModItems.TEMPLATES) {
                            entries.accept(item);
                        }

                        // Add rods (except default which we already added)
                        for (Item item : ModItems.RODS) {
                            if (item != ModItems.ROD) {
                                entries.accept(item);
                            }
                        }

                        // Add fish
                        for (Item item : ModItems.FISH) {
                            entries.accept(item);
                        }

                        // Add trash
                        for (Item item : ModItems.TRASH) {
                            entries.accept(item);
                        }

                        // Add dev items (except special ones)
                        for (Item item : ModItems.DEV_ITEMS) {
                            if (item != ModItems.SETTINGS && item != ModItems.UNKNOWN_FISH && item != ModItems.MISSINGNO) {
                                entries.accept(item);
                            }
                        }
                    })
                    .build()
    );

    public static void register() {
        Starcatcher.LOGGER.info("Registering ModCreativeModeTabs for " + Starcatcher.MOD_ID);
    }
}
