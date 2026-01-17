package com.wdiscute.starcatcher.registry;

import com.wdiscute.starcatcher.Starcatcher;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;

public class ModSounds {

    public static final SoundEvent KING_HEHEHA = registerSoundEvent("king_heheha");
    public static final SoundEvent KING_CRY = registerSoundEvent("king_cry");
    public static final SoundEvent KING_GRR = registerSoundEvent("king_grr");

    private static SoundEvent registerSoundEvent(String name) {
        ResourceLocation id = Starcatcher.id(name);
        return Registry.register(BuiltInRegistries.SOUND_EVENT, id, SoundEvent.createVariableRangeEvent(id));
    }

    public static void register() {
        Starcatcher.LOGGER.info("Registering ModSounds for " + Starcatcher.MOD_ID);
    }
}
