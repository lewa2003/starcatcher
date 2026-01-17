package com.wdiscute.starcatcher.registry;

import com.wdiscute.starcatcher.Starcatcher;
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;

public class ModParticles {

    public static final SimpleParticleType FISHING_NOTIFICATION = registerParticle("fishing_notification");
    public static final SimpleParticleType FISHING_BITING = registerParticle("fishing_biting");
    public static final SimpleParticleType FISHING_BITING_LAVA = registerParticle("fishing_biting_lava");

    private static SimpleParticleType registerParticle(String name) {
        return Registry.register(BuiltInRegistries.PARTICLE_TYPE, Starcatcher.id(name),
                FabricParticleTypes.simple(true));
    }

    public static void register() {
        Starcatcher.LOGGER.info("Registering ModParticles for " + Starcatcher.MOD_ID);
    }
}
