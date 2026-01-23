package com.wdiscute.libtooltips;

import net.minecraft.client.resources.language.I18n;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;

import java.awt.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Tooltips
{
    public static float hue = 0;

    private static final Pattern GRADIENT_PATTERN = Pattern.compile("<gradient-(\\d+)>(.*?)</gradient-(\\d+)>");
    private static final Pattern RGB_PATTERN = Pattern.compile("<rgb>(.*?)</rgb>");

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
        String translated = I18n.get(key);
        return decodeString(translated);
    }

    public static MutableComponent decodeString(String text)
    {
        MutableComponent result = Component.empty();
        int lastEnd = 0;

        // Process all tags in order
        Matcher gradientMatcher = GRADIENT_PATTERN.matcher(text);
        Matcher rgbMatcher = RGB_PATTERN.matcher(text);

        // Collect all matches with their positions
        java.util.List<int[]> matches = new java.util.ArrayList<>();
        // int[] = {start, end, type, startHue, endHue}
        // type: 0 = gradient, 1 = rgb

        while (gradientMatcher.find())
        {
            int startHue = Integer.parseInt(gradientMatcher.group(1));
            int endHue = Integer.parseInt(gradientMatcher.group(3));
            matches.add(new int[]{gradientMatcher.start(), gradientMatcher.end(), 0, startHue, endHue});
        }

        while (rgbMatcher.find())
        {
            matches.add(new int[]{rgbMatcher.start(), rgbMatcher.end(), 1, 0, 0});
        }

        // Sort by position
        matches.sort((a, b) -> Integer.compare(a[0], b[0]));

        for (int[] match : matches)
        {
            // Add literal text before this match
            if (match[0] > lastEnd)
            {
                result.append(Component.literal(text.substring(lastEnd, match[0])));
            }

            String matchedText = text.substring(match[0], match[1]);

            if (match[2] == 0)
            {
                // Gradient
                Matcher m = GRADIENT_PATTERN.matcher(matchedText);
                if (m.matches())
                {
                    String innerText = m.group(2);
                    float startHue = match[3] / 100f;
                    float endHue = match[4] / 100f;
                    result.append(gradientText(innerText, startHue, endHue));
                }
            }
            else
            {
                // RGB
                Matcher m = RGB_PATTERN.matcher(matchedText);
                if (m.matches())
                {
                    String innerText = m.group(1);
                    result.append(RGBEachLetter(innerText));
                }
            }

            lastEnd = match[1];
        }

        // Add remaining text
        if (lastEnd < text.length())
        {
            result.append(Component.literal(text.substring(lastEnd)));
        }

        return result;
    }

    public static MutableComponent gradientText(String text, float startHue, float endHue)
    {
        MutableComponent result = Component.empty();
        for (int i = 0; i < text.length(); i++)
        {
            float t = text.length() > 1 ? (float) i / (text.length() - 1) : 0;
            float h = startHue + (endHue - startHue) * t;
            int color = Color.HSBtoRGB(h, 0.8f, 1f);
            result.append(Component.literal(String.valueOf(text.charAt(i))).setStyle(Style.EMPTY.withColor(color)));
        }
        return result;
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
