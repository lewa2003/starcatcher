package com.wdiscute.starcatcher.registry;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;

/**
 * Key bindings for Fabric
 */
public class ModKeymappings {
    public static final KeyMapping MINIGAME_HIT = new KeyMapping(
            "key.starcatcher.minigame_hit",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_SPACE,
            "key.category.starcatcher.starcatcher"
    );

    public static final KeyMapping EXPAND_TOURNAMENT = new KeyMapping(
            "key.starcatcher.expand_tournament",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_TAB,
            "key.category.starcatcher.starcatcher"
    );
}
