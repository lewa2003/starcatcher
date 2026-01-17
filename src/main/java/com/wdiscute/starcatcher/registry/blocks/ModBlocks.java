package com.wdiscute.starcatcher.registry.blocks;

import com.wdiscute.starcatcher.Starcatcher;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import java.util.function.Supplier;

public class ModBlocks {

    // Trophy blocks
    public static final Block TROPHY_GOLD = registerBlock("trophy_gold", TrophyBlock::new);
    public static final Block TROPHY_SILVER = registerBlock("trophy_silver", TrophyBlock::new);
    public static final Block TROPHY_BRONZE = registerBlock("trophy_bronze", TrophyBlock::new);

    // Stand block
    public static final Block STAND = registerStand("tournament_stand", StandBlock::new);

    // Helper methods for registration
    private static <T extends Block> T registerStand(String name, Supplier<T> block) {
        T b = block.get();
        Registry.register(BuiltInRegistries.BLOCK, Starcatcher.id(name), b);
        Registry.register(BuiltInRegistries.ITEM, Starcatcher.id(name), new StandBlockItem(b));
        return b;
    }

    private static <T extends Block> T registerBlock(String name, Supplier<T> block) {
        T b = block.get();
        Registry.register(BuiltInRegistries.BLOCK, Starcatcher.id(name), b);
        registerBlockItem(name, b);
        return b;
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(BuiltInRegistries.ITEM, Starcatcher.id(name),
                new BlockItem(block, new Item.Properties()));
    }

    public static void register() {
        Starcatcher.LOGGER.info("Registering ModBlocks for " + Starcatcher.MOD_ID);
    }
}
