package com.wdiscute.starcatcher.registry;

import com.wdiscute.starcatcher.Starcatcher;
import com.wdiscute.starcatcher.brokenbottle.BottleEntity;
import com.wdiscute.starcatcher.fishentity.FishEntity;
import com.wdiscute.starcatcher.bob.FishingBobEntity;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class ModEntities {

    public static final EntityType<FishingBobEntity> FISHING_BOB = register(
            "fishing_bob",
            FabricEntityTypeBuilder.<FishingBobEntity>create(MobCategory.MISC, FishingBobEntity::new)
                    .dimensions(EntityDimensions.fixed(0.3f, 0.3f))
                    .disableSummon()
                    .disableSaving()
                    .build()
    );

    public static final EntityType<FishEntity> FISH = register(
            "fish",
            FabricEntityTypeBuilder.<FishEntity>create(MobCategory.WATER_AMBIENT, FishEntity::new)
                    .dimensions(EntityDimensions.fixed(0.5f, 0.5f))
                    .build()
    );

    public static final EntityType<BottleEntity> BOTTLE = register(
            "bottle",
            FabricEntityTypeBuilder.<BottleEntity>create(MobCategory.MISC, BottleEntity::new)
                    .dimensions(EntityDimensions.fixed(0.25f, 0.25f))
                    .trackRangeChunks(4)
                    .trackedUpdateRate(10)
                    .build()
    );

    private static <T extends Entity> EntityType<T> register(String name, EntityType<T> entityType) {
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, Starcatcher.id(name), entityType);
    }

    public static void register() {
        Starcatcher.LOGGER.info("Registering ModEntities for " + Starcatcher.MOD_ID);
    }
}
