package com.wdiscute.starcatcher.registry.custom.sweetspotbehaviour;

import com.wdiscute.starcatcher.Starcatcher;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;

import java.util.function.Supplier;

public class ModSweetSpotsBehaviour {

    public static final ResourceLocation NORMAL = registerSweetspot("normal", () -> NormalSweetSpotBehaviour::new);
    public static final ResourceLocation FROZEN = registerSweetspot("freeze", () -> FreezeSweetSpotBehaviour::new);
    public static final ResourceLocation TREASURE = registerSweetspot("treasure", () -> TreasureSweetSpotBehaviour::new);
    public static final ResourceLocation TNT = registerSweetspot("tnt", () -> TntSweetSpotBehaviour::new);
    public static final ResourceLocation AQUA = registerSweetspot("aqua", () -> AquaSweetSpot::new);

    private static ResourceLocation registerSweetspot(String name, Supplier<? extends AbstractSweetSpotBehaviour> supplier) {
        ResourceLocation id = Starcatcher.id(name);
        Registry.register(Starcatcher.SWEET_SPOT_BEHAVIOUR_REGISTRY, id, supplier);
        return id;
    }

    public static void register() {
        Starcatcher.LOGGER.info("Registering ModSweetSpotsBehaviour for " + Starcatcher.MOD_ID);
    }
}
