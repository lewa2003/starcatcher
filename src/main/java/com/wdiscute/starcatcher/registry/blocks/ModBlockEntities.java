package com.wdiscute.starcatcher.registry.blocks;

import com.wdiscute.starcatcher.Starcatcher;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;

public class ModBlockEntities {

    public static final BlockEntityType<TrophyBlockEntity> TROPHY = Registry.register(
            Registries.BLOCK_ENTITY_TYPE,
            ResourceLocation.of(Starcatcher.MOD_ID, "trophy"),
            FabricBlockEntityTypeBuilder.create(TrophyBlockEntity::new,
                    ModBlocks.TROPHY_GOLD,
                    ModBlocks.TROPHY_SILVER,
                    ModBlocks.TROPHY_BRONZE
            ).build()
    );

    public static final BlockEntityType<StandBlockEntity> STAND = Registry.register(
            Registries.BLOCK_ENTITY_TYPE,
            ResourceLocation.of(Starcatcher.MOD_ID, "stand"),
            FabricBlockEntityTypeBuilder.create(StandBlockEntity::new,
                    ModBlocks.STAND
            ).build()
    );

    public static void register() {
        Starcatcher.LOGGER.info("Registering ModBlockEntities for " + Starcatcher.MOD_ID);
    }
}
