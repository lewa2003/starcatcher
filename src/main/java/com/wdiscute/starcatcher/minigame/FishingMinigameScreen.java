package com.wdiscute.starcatcher.minigame;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.logging.LogUtils;
import com.wdiscute.starcatcher.Config;
import com.wdiscute.starcatcher.Starcatcher;
import com.wdiscute.starcatcher.StarcatcherTags;
import com.wdiscute.starcatcher.U;
import com.wdiscute.starcatcher.io.ModDataComponents;
import com.wdiscute.starcatcher.io.network.FishingCompletedPayload;
import com.wdiscute.starcatcher.io.network.ModNetworking;
import com.wdiscute.starcatcher.registry.custom.minigamemodifiers.BaseModifier;
import com.wdiscute.starcatcher.registry.ModItems;
import com.wdiscute.starcatcher.registry.ModKeymappings;
import com.wdiscute.starcatcher.registry.custom.minigamemodifiers.AbstractMinigameModifier;
import com.wdiscute.starcatcher.registry.custom.tackleskin.AbstractTackleSkin;
import com.wdiscute.starcatcher.registry.custom.tackleskin.BaseTackleSkin;
import com.wdiscute.starcatcher.storage.FishProperties;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundSource;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.core.registries.BuiltInRegistries;
import com.mojang.math.Axis;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.Level;
import com.mojang.blaze3d.vertex.PoseStack;
import org.joml.Quaternionf;
import org.joml.Vector2d;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;

public class FishingMinigameScreen extends Screen
{
    public static final ResourceLocation TEXTURE = Starcatcher.rl("textures/gui/minigame/minigame.png");
    private static final ResourceLocation NETHER = Starcatcher.rl("textures/gui/minigame/nether.png");
    private static final ResourceLocation CAVE = Starcatcher.rl("textures/gui/minigame/cave.png");
    private static final ResourceLocation SURFACE = Starcatcher.rl("textures/gui/minigame/surface.png");
    public ResourceLocation tankTexture = SURFACE;

    public final FishProperties fishProperties;
    public FishProperties.Difficulty difficulty;

    public final ItemStack itemBeingFished;
    public final ItemStack bobber;
    public final ItemStack bait;
    public final ItemStack hook;
    public final ItemStack treasureIS;

    public final AbstractTackleSkin tackleSkin;

    public final InteractionHand handToSwing;

    public int penalty;
    public float decay;

    public float kimbeMarkerPos = 0;
    public float kimbeMarkerAlpha = 0;
    public int kimbeMarkerColor = 0x00ff00;

    public int gracePeriod = 80;
    //todo do this smiley face :)
    public boolean minigameStarted;

    public float pointerSpeed;
    public float pointerBaseSpeed;

    public int tickCount = 0;
    public int pointerPos = 0;
    public int currentRotation = 1;
    public float partial;
    public float hitDelay;

    public float progress = 20;
    public int progressSmooth = 20;

    public boolean perfectCatch = true;
    public int consecutiveHits = 0;

    public boolean treasureActive;
    public int treasureProgress = 0;
    public int treasureProgressSmooth = 0;

    List<HitFakeParticle> hitParticles = new ArrayList<>();



    // Nikdo53 values, these are mine dont steal them
    public final int holdingDelay = 6;
    public int holdingTicks = 0;
    protected boolean isHoldingKey = false;
    protected boolean isHoldingMouse = false;

    public float renderScale;

    protected final List<ActiveSweetSpot> activeSweetSpots = new ArrayList<>();
    protected final List<AbstractMinigameModifier> modifiers = new ArrayList<>();

    public FishingMinigameScreen(FishProperties fp, ItemStack rod)
    {
        super(Component.empty());

        handToSwing = Minecraft.getInstance().player.getMainHandItem().is(StarcatcherTags.RODS) ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND;

        renderScale = Config.MINIGAME_RENDER_SCALE.get().floatValue();
        hitDelay = Config.HIT_DELAY.get().floatValue();

        this.fishProperties = fp;
        this.difficulty = fp.dif();

        //if override is not missingno (default) then use the override item set
        if (!fp.catchInfo().overrideMinigameWith().is(BuiltInRegistries.ITEM.getKey(ModItems.MISSINGNO)))
            this.itemBeingFished = new ItemStack(fp.catchInfo().overrideMinigameWith());
        else
            this.itemBeingFished = new ItemStack(fp.catchInfo().fish());

        this.bobber = ModDataComponents.get(rod, ModDataComponents.BOBBER).stack().copy();
        this.bait = ModDataComponents.get(rod, ModDataComponents.BAIT).stack().copy();
        this.hook = ModDataComponents.get(rod, ModDataComponents.HOOK).stack().copy();

        this.treasureIS = new ItemStack(fp.catchInfo().treasure());

        if (ModDataComponents.has(rod, ModDataComponents.TACKLE_SKIN))
        {
            ResourceLocation rl = ModDataComponents.get(rod, ModDataComponents.TACKLE_SKIN);

            Optional<Supplier<AbstractTackleSkin>> optional = Minecraft.getInstance().level.registryAccess().registryOrThrow(Starcatcher.TACKLE_SKIN).getOptional(rl);
            if (optional.isPresent())
                this.tackleSkin = optional.get().get();
            else
                this.tackleSkin = new BaseTackleSkin();
        }
        else
        {
            this.tackleSkin = new BaseTackleSkin();
        }


        //tank texture change
        ClientLevel world = Minecraft.getInstance().level;
        ResourceKey<Level> dim = world.dimension();
        var player = Minecraft.getInstance().player;
        if (player.getY() < 50 && dim.equals(Level.OVERWORLD))
            tankTexture = CAVE;

        if (dim.equals(Level.NETHER))
            tankTexture = NETHER;

        //base - a lot of these are now hitZone-based
        this.pointerSpeed = difficulty.speed();
        this.pointerBaseSpeed = difficulty.speed();
        this.penalty = difficulty.penalty();
        this.decay = difficulty.decay();

        //add base modifier for kimbe before other modifiers so they can override kimbe if needed
        addModifier(new BaseModifier());

        //add every modifier from fp json which is registered
        for (ResourceLocation rl : fp.dif().modifiers())
        {
            Optional<Supplier<AbstractMinigameModifier>> newModifier = world.registryAccess().registryOrThrow(Starcatcher.MINIGAME_MODIFIERS).getOptional(rl);
            newModifier.ifPresent(mod -> addModifier(mod.get()));
        }

        //cycle through all the items to check for modifiers
        //todo improve this to check things dynamically, look into baubles compat & armor slots (not inventory otherwise people could offhand modifiers)
        List<ItemStack> allItems = List.of(bobber, rod, bait, hook);
        for (ItemStack is : allItems)
            if (ModDataComponents.has(is, ModDataComponents.MINIGAME_MODIFIERS))
                for (ResourceLocation rl : Objects.requireNonNull(ModDataComponents.get(is, ModDataComponents.MINIGAME_MODIFIERS)))
                {
                    Optional<Supplier<AbstractMinigameModifier>> newModifier = world.registryAccess().registryOrThrow(Starcatcher.MINIGAME_MODIFIERS).getOptional(rl);
                    newModifier.ifPresent(mod -> addModifier(mod.get()));
                }


        //add every sweet spot from fp json which is registered
        for (FishProperties.SweetSpot ss : fp.dif().sweetSpots())
        {
            var newSweetSpot = new ActiveSweetSpot(this, ss, bobber, bait, hook);
            addSweetSpot(newSweetSpot);
        }

    }

    public void addModifier(AbstractMinigameModifier mod)
    {
        mod.onAdd(this);
        if (!mod.removed) this.modifiers.add(mod);
    }

    public void addUniqueModifier(AbstractMinigameModifier mod)
    {
        //only adds if theres not a modifier of the same class already present
        if (modifiers.stream().noneMatch(m -> m.getClass() == mod.getClass()))
        {
            mod.onAdd(this);
            if (!mod.removed) this.modifiers.add(mod);
        }
    }

    public void addSweetSpot(ActiveSweetSpot ass)
    {
        ass.behaviour.onAdd(this, ass);

        for (AbstractMinigameModifier modifier : modifiers)
        {
            ass = modifier.onSpotAdded(ass);
        }

        if (!ass.removed) this.activeSweetSpots.add(ass);
    }

    public int getRandomFreePosition(int sizeOfTheSweetspotToPlace)
    {
        int posBeingChecked = U.r.nextInt(360);

        //find the closest available pos
        for (int i = 0; i < 180; i++)
        {

            //check left and right
            for (int j = 1; j > -2; j -= 2)
            {

                int checkPos = clampPos(posBeingChecked + (i * j));

                if (activeSweetSpots.stream().noneMatch(s -> doDegreesOverlapWithLeeway(checkPos, s.pos, (s.thickness + sizeOfTheSweetspotToPlace) / 2)
                ))
                {
                    return checkPos;
                }
            }
        }

        LogUtils.getLogger().warn("Starcatcher's minigame couldn't find a non-overlapping free position! Consider not having so many active sweet spots");
        return U.r.nextInt(360);
    }

    @Override
    public void renderBackground(GuiGraphics context, int mouseX, int mouseY, float delta)
    {
        super.renderBackground(context, mouseX, mouseY, delta);

        final float partialTick = Config.VANILLA_PARTIAL_TICK.get() ? delta : PartialTickHelper.INSTANCE.getPartialTicks(minecraft.level);

        PoseStack matrices = context.pose();
        partial = partialTick;

        matrices.pushPose();
        matrices.translate(width >> 1, height >> 1, 0);
        matrices.scale(renderScale, renderScale, 1);
        matrices.translate( -width >> 1, -height >> 1, 0);

        //render modifiers background
        modifiers.forEach(modifier -> modifier.renderBackground(context, partialTick, width, height));

        if (treasureActive) renderTreasure(context);

        //render tank background
        context.blit(tankTexture, width / 2 - 42 - 100, height / 2 - 48, 0, 0, 85, 97, 85, 97);

        //render wheel background
        context.blit(TEXTURE, width / 2 - 32, height / 2 - 32, 0, 192, 64, 64, 256, 256);

        //render spacebar
        context.blit(TEXTURE, width / 2 - 16, height / 2 + 40, isHoldingKey ? 48 : 0, 112, 32, 16, 256, 256);

        //render all sweet spots
        activeSweetSpots.forEach(ass -> renderSweetSpot(ass, context, partialTick, matrices));

        //render wheel second layer
        context.blit(TEXTURE, width / 2 - 32, height / 2 - 32, 64, 192, 64, 64, 256, 256);

        //render pointer
        renderPointer(context, matrices, partialTick);

        //render kimbe marker
        renderKimbeMarker(context);

        //silver thing on top
        context.blit(TEXTURE, width / 2 - 16, height / 2 - 16, 208, 208, 32, 32, 256, 256);

        //fishing rod
        context.blit(TEXTURE, width / 2 - 32 - 70, height / 2 - 24 - 57, 192, 0, 64, 48, 256, 256);

        //fishing line
        context.blit(
                TEXTURE, width / 2 - 6 - 102, height / 2 - 56 - 18,
                176, progressSmooth,
                16, 112 - progressSmooth,
                256, 256);

        //item being fished
        context.renderItem(itemBeingFished, width / 2 - 8 - 100, height / 2 - 8 + 35 - progressSmooth);

        //render sweet spots foreground
        activeSweetSpots.forEach(sweetspot -> sweetspot.behaviour.renderForeground(context, partialTick, width, height));

        //render modifiers foreground
        modifiers.forEach(modifier -> modifier.renderForeground(context, partialTick, width, height));

        //render particles
        hitParticles.forEach(p -> p.render(context, width, height));

        matrices.popPose();
    }

    public void renderSweetSpot(ActiveSweetSpot ass, GuiGraphics context, float partialTick, PoseStack matrices)
    {
        float centerX = width / 2f;
        float centerY = height / 2f;

        matrices.pushPose();

        matrices.translate(centerX, centerY, 0);

        matrices.mulPose(Axis.ZP.rotationDegrees(ass.pos + partialTick * ass.movingRate));

        boolean isDisabled = modifiers.stream().anyMatch(mod -> mod.disableSweetSpotRendering(ass));
        if (!isDisabled)
            ass.behaviour.render(context, matrices, partialTick);

        modifiers.forEach(mod -> mod.renderOnSweetSpot(context, matrices, ass, partialTick));

        matrices.popPose();
    }

    public void renderTreasure(GuiGraphics context)
    {
        //treasure bar
        context.blit(
                TEXTURE, width / 2 - 158, height / 2 - 42 + (int) (64 - (64f * treasureProgressSmooth) / 100),
                141, (int) (6 + 64 - (float) (64 * treasureProgressSmooth) / 100),
                5, 64 * treasureProgressSmooth / 100,
                256, 256);

        //treasure chest
        context.blit(TEXTURE, width / 2 - 16 - 155, height / 2 - 48, 96, 0, 32, 96, 256, 256);

        //render treasure on top of bar
        context.renderItem(treasureIS, width / 2 - 163, ((int) ((float) height / 2 - (64f * treasureProgressSmooth) / 100) + 15));

        //outline when treasure complete
        if (treasureProgress > 99)
            context.blit(
                    TEXTURE, width / 2 - 16 - 155, height / 2 - 48,
                    64, 0, 32, 96, 256, 256);
    }

    public void renderKimbeMarker(GuiGraphics context)
    {
        PoseStack matrices = context.pose();
        matrices.pushPose();

        float centerX = width / 2f;
        float centerY = height / 2f;

        matrices.translate(centerX, centerY, 0);
        matrices.mulPose(new Quaternionf().rotateZ((float) Math.toRadians(kimbeMarkerPos)));
        matrices.translate(-centerX, -centerY, 0);

        RenderSystem.setShaderColor(
                (float) U.intToRed(kimbeMarkerColor) / 255,
                (float) U.intToGreen(kimbeMarkerColor) / 255,
                (float) U.intToBlue(kimbeMarkerColor) / 255,
                kimbeMarkerAlpha);
        RenderSystem.enableBlend();

        context.blit(
                TEXTURE, width / 2 - 32, height / 2 - 32 - 16,
                128, 128, 64, 64, 256, 256);

        RenderSystem.setShaderColor(1, 1, 1, 1);
        RenderSystem.disableBlend();

        matrices.popPose();
    }

    public void renderPointer(GuiGraphics context, PoseStack matrices, float partialTick)
    {
        matrices.pushPose();

        float centerX = width / 2f;
        float centerY = height / 2f;

        matrices.translate(centerX, centerY, 0);

        matrices.mulPose(Axis.ZP.rotationDegrees(pointerPos + ((pointerSpeed * partialTick) * currentRotation)));

        matrices.translate(0, -16, 0);

        boolean isDisabled = modifiers.stream().anyMatch(AbstractMinigameModifier::disablePointerRendering);
        if (!isDisabled)
            renderPoseCentered(context, TEXTURE, 64, 64, 128, 192, 256);

        matrices.translate(0, 16, 0);

        modifiers.forEach(mod -> mod.renderOnPointer(context, matrices, partialTick));

        matrices.popPose();
    }

    @Override
    public boolean keyReleased(int keyCode, int scanCode, int modifiers)
    {
        if (keyCode == ModKeymappings.MINIGAME_HIT.getDefaultKey().getValue())
        {
            isHoldingKey = false;
            holdingTicks = 0;
        }

        this.modifiers.forEach(mod -> mod.onKeyReleased(keyCode, scanCode, modifiers));

        return super.keyReleased(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button)
    {
        isHoldingMouse = false;
        holdingTicks = 0;
        return super.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button)
    {
        inputPressed();
        isHoldingMouse = true;
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers)
    {
        //closes when pressing E
        if (this.minecraft.options.keyInventory.matches(keyCode, scanCode))
        {
            this.close();
            return true;
        }

        //hit input
        if (ModKeymappings.MINIGAME_HIT.matches(keyCode, scanCode))
        {
            if (!isHoldingKey) inputPressed();

            isHoldingKey = true;
        }

        this.modifiers.forEach(mod -> mod.onKeyPress(keyCode, scanCode, modifiers));

        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    public void inputPressed()
    {
        if (gracePeriod > 0) gracePeriod = 0;

        Minecraft.getInstance().player.swing(handToSwing, true);

        boolean hitSomething = false;

        Vec3 pos = Minecraft.getInstance().player.position();
        ClientLevel world = Minecraft.getInstance().level;

        kimbeMarkerPos = getPointerPosPrecise();


        for (ActiveSweetSpot ass : activeSweetSpots)
        {
            if (doDegreesOverlapWithLeeway(getPointerPosPrecise(), ass.pos, ass.thickness / 2))
            {

                //check if each modifier allows the hit to register
                boolean isCanceled = false;
                for (AbstractMinigameModifier modifier : modifiers)
                {

                    if (modifier.onHit(ass))
                        isCanceled = true;
                }

                if (isCanceled) continue;

                hitSomething = true;
                ass.behaviour.onHit();
                break;
            }
        }


        if (!hitSomething)
        {
            this.modifiers.forEach(AbstractMinigameModifier::onMiss);

            consecutiveHits = 0;
            world.playSound(pos.x, pos.y, pos.z, SoundEvents.BLOCK_COMPARATOR_CLICK, SoundSource.BLOCKS, 1, 1, false);
            progress -= penalty;
        }
    }

    public float getPointerPosPrecise()
    {
        float pointerPosPrecise = (pointerPos + ((pointerSpeed * partial) * currentRotation));

        pointerPosPrecise += hitDelay * pointerSpeed * currentRotation;
        return pointerPosPrecise;
    }

    public static boolean doDegreesOverlapWithLeeway(float degrees1, float degrees2, int leeway)
    {
        boolean b = Math.abs(degrees2 - degrees1) < (float) leeway;
        boolean b2 = Math.abs(degrees2 - degrees1) > 360 - ((float) leeway);
        return b || b2;
    }

    @Override
    public void tick()
    {
        if (isHoldingInput())
        { //mimics the keyboard behavior
            holdingTicks++;
            if (holdingTicks > holdingDelay) inputPressed();
        }

        //tick modifiers
        modifiers.forEach(AbstractMinigameModifier::tick);
        //tick behaviour
        activeSweetSpots.forEach(s -> s.behaviour.tick());

        //remove activeSweetSpots marked for removal
        activeSweetSpots.removeIf(s ->
        {
            if (s.removed) s.behaviour.onRemove();
            return s.removed;
        });

        //remove modifiers marked for removal
        modifiers.removeIf(m ->
        {
            if (m.removed) m.onRemove();
            return m.removed;
        });

        //move pointer
        pointerPos += (int) (pointerSpeed * currentRotation);

        //decrease kimbe markers alpha
        kimbeMarkerAlpha -= 0.1f;

        if (pointerPos > 360) pointerPos -= 360;
        if (pointerPos < 0) pointerPos += 360;

        gracePeriod--;

        tickCount++;

        progressSmooth += (int) Math.signum(progress - progressSmooth);
        progressSmooth += (int) Math.signum(progress - progressSmooth);

        treasureProgressSmooth += (int) Math.signum(treasureProgress - treasureProgressSmooth);

        if (tickCount % 5 == 0 && gracePeriod < 0)
        {
            progress -= decay;
        }

        if (!isSettingsScreen())
        {

            if (progressSmooth < 0)
            {
                this.close();
            }

            if (progressSmooth > 75)
            {
                //if completed treasure minigame, or is a perfect catch with the mossy hook
                boolean awardTreasure = treasureProgress > 100 || modifiers.stream().anyMatch(AbstractMinigameModifier::forceAwardTreasure);

                ClientPlayNetworking.send(new FishingCompletedPayload(tickCount, awardTreasure, perfectCatch, consecutiveHits));
                this.close();
            }
        }

        hitParticles.removeIf(HitFakeParticle::tick);
    }

    @Override
    public void close()
    {
        modifiers.forEach(AbstractMinigameModifier::onRemove);

        ClientPlayNetworking.send(new FishingCompletedPayload(-1, false, false, consecutiveHits));
        this.minecraft.setScreen(null);
    }

    public void addParticles(float posInDegrees, int count, int color)
    {
        int xPos = (int) (30 * Math.cos(Math.toRadians(posInDegrees - 90)));
        int yPos = (int) (30 * Math.sin(Math.toRadians(posInDegrees - 90)));

        for (int i = 0; i < count; i++)
        {
            hitParticles.add(
                    new HitFakeParticle(
                            xPos,
                            yPos,
                            new Vector2d(U.r.nextFloat() * 2 - 1, U.r.nextFloat() * 2 - 1),
                            (float) U.intToRed(color) / 255,
                            (float) U.intToGreen(color) / 255,
                            (float) U.intToBlue(color) / 255,
                            1
                    ));
        }
    }

    /**
     * Renders a texture centered to the top left corner, to be moved with poseStack
     */
    public static void renderPoseCentered(GuiGraphics context, ResourceLocation texture, int spriteSize)
    {
        context.blit(
                texture, -spriteSize >> 1, -spriteSize >> 1,
                0, 0, spriteSize, spriteSize, spriteSize, spriteSize);
    }

    public static void renderPoseCentered(GuiGraphics context, ResourceLocation texture, int spriteWidth, int spriteHeight, int uOffset, int vOffset, int textureSize)
    {
        context.blit(
                texture, -spriteWidth >> 1, -spriteHeight >> 1,
                uOffset, vOffset, spriteWidth, spriteHeight, textureSize, textureSize);
    }


    public boolean isHoldingInput()
    {
        return isHoldingMouse || isHoldingKey;
    }

    public static boolean hasDistantHorizons()
    {
        return FabricLoader.getInstance().isModLoaded("distanthorizons");
    }

    public boolean isSettingsScreen()
    {
        return false;
    }

    public static int clampPos(int pos)
    {
        pos %= 360;
        if (pos < 0)
        {
            pos += 360;
        }
        return pos;
    }

    @Override
    public boolean shouldPause()
    {
        return false;
    }

    public void refreshSweetSpotsAlphas()
    {
        activeSweetSpots.forEach(s -> s.alpha = 1);
    }

    public void removeAllSweetSpots()
    {
        for (var dws : activeSweetSpots)
        {
            dws.removed = true;
        }
    }
}
