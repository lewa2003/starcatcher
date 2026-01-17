package com.wdiscute.starcatcher.registry.custom.sweetspotbehaviour;

import com.mojang.blaze3d.systems.RenderSystem;
import com.wdiscute.starcatcher.minigame.ActiveSweetSpot;
import com.wdiscute.starcatcher.minigame.FishingMinigameScreen;
import net.minecraft.client.gui.GuiGraphics;
import com.mojang.blaze3d.vertex.PoseStack;

public abstract class AbstractSweetSpotBehaviour
{
    public int ticksActive;
    protected FishingMinigameScreen instance;
    protected ActiveSweetSpot ass;

    public void onAdd(FishingMinigameScreen instance, ActiveSweetSpot ass)
    {
        this.instance = instance;
        this.ass = ass;
        ass.pos = instance.getRandomFreePosition(ass.thickness);
    }

    public void tick()
    {
        ticksActive++;

        ass.pos += ass.movingRate * ass.currentRotation;
        if (ass.pos > 360) ass.pos -= 360;
        if (ass.pos < 0) ass.pos += 360;

        ass.alpha -= ass.vanishingRate;

        if (ass.shouldSudokuOnVanish && ass.alpha <= 0) ass.removed = true;
    }

    public void onHit()
    {
    }

    public void onRemove()
    {
    }

    public void renderForeground(GuiGraphics context, float partialTick, int width, int height)
    {
    }

    public void render(GuiGraphics context, PoseStack matrices, float partialTick)
    {
        if (ass.removed) return;

        // allows modifier to change color
        float[] shaderColor = RenderSystem.getShaderColor();
        RenderSystem.setShaderColor(shaderColor[0], shaderColor[1], shaderColor[2], shaderColor[3] * ass.alpha);

        RenderSystem.enableBlend();

        // Renders the sprite centered to the top-left corner of the screen, to be moved with poseStack
        FishingMinigameScreen.renderPoseCentered(context, ass.texture, 96);

        RenderSystem.disableBlend();
        RenderSystem.setShaderColor(1, 1, 1, 1);
    }
}
