package com.wdiscute.libtooltips;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;

import java.awt.*;

/**
 * Stub for libtooltips - TODO: Replace with actual Fabric implementation
 */
public class Tooltips
{
    public static float hue = 0;

    static
    {
        // Animate hue for rainbow effect
        new Thread(() -> {
            while (true) {
                hue += 0.001f;
                if (hue > 1) hue = 0;
                try { Thread.sleep(16); } catch (InterruptedException ignored) {}
            }
        }).start();
    }

    public static MutableComponent decodeTranslationKey(String key)
    {
        return Component.translatable(key);
    }

    public static MutableComponent decodeString(String text)
    {
        return Component.literal(text);
    }

    public static MutableComponent RGBEachLetter(String text)
    {
        MutableComponent result = Component.empty();
        for (int i = 0; i < text.length(); i++)
        {
            float h = (hue + (float) i / text.length()) % 1f;
            int color = Color.HSBtoRGB(h, 1f, 1f);
            result.append(Component.literal(String.valueOf(text.charAt(i))).setStyle(Style.EMPTY.withColor(color)));
        }
        return result;
    }
}
