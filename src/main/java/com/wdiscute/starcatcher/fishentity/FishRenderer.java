package com.wdiscute.starcatcher.fishentity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.wdiscute.starcatcher.registry.ModItems;
import com.wdiscute.starcatcher.Starcatcher;
import com.wdiscute.starcatcher.fishentity.fishmodels.*;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;

import java.util.HashMap;
import java.util.Map;

public class FishRenderer extends EntityRenderer<FishEntity>
{
    ItemRenderer itemRenderer;
    Map<Item, EntityModel<FishEntity>> map = new HashMap<>();

    public FishRenderer(EntityRendererProvider.Context context)
    {
        super(context);
        itemRenderer = context.getItemRenderer();
        map.put(ModItems.AGAVE_BREAM, new AgaveBream<>(context.bakeLayer(AgaveBream.LAYER_LOCATION)));
        map.put(ModItems.BIGEYE_TUNA, new BigeyeTuna<>(context.bakeLayer(BigeyeTuna.LAYER_LOCATION)));
        map.put(ModItems.BOREAL, new Boreal<>(context.bakeLayer(Boreal.LAYER_LOCATION)));
        map.put(ModItems.CACTIFISH, new CactiFish<>(context.bakeLayer(CactiFish.LAYER_LOCATION)));
        map.put(ModItems.CHARFISH, new Charfish<>(context.bakeLayer(Charfish.LAYER_LOCATION)));
        map.put(ModItems.CRYSTALBACK_BOREAL, new CrystalbackBoreal<>(context.bakeLayer(CrystalbackBoreal.LAYER_LOCATION)));
        map.put(ModItems.CRYSTALBACK_MINNOW, new CrystalbackMinnow<>(context.bakeLayer(CrystalbackMinnow.LAYER_LOCATION)));
        map.put(ModItems.DEEPJAW_HERRING, new DeepjawHerring<>(context.bakeLayer(DeepjawHerring.LAYER_LOCATION)));
        map.put(ModItems.DOWNFALL_BREAM, new DownfallBream<>(context.bakeLayer(DownfallBream.LAYER_LOCATION)));
        map.put(ModItems.DRIFTFIN, new Driftfin<>(context.bakeLayer(Driftfin.LAYER_LOCATION)));
        map.put(ModItems.DRIFTING_BREAM, new DriftingBream<>(context.bakeLayer(DriftingBream.LAYER_LOCATION)));
        map.put(ModItems.DUSKTAIL_SNAPPER, new DusktailSnapper<>(context.bakeLayer(DusktailSnapper.LAYER_LOCATION)));
        map.put(ModItems.LILY_SNAPPER, new LilySnapper<>(context.bakeLayer(LilySnapper.LAYER_LOCATION)));
        map.put(ModItems.PINK_KOI, new PinkKoi<>(context.bakeLayer(PinkKoi.LAYER_LOCATION)));
        map.put(ModItems.SILVERVEIL_PERCH, new SilverveilPerch<>(context.bakeLayer(SilverveilPerch.LAYER_LOCATION)));
        map.put(ModItems.SLUDGE_CATFISH, new SludgeCatfish<>(context.bakeLayer(SludgeCatfish.LAYER_LOCATION)));
        map.put(ModItems.WHITEVEIL, new Whiteveil<>(context.bakeLayer(Whiteveil.LAYER_LOCATION)));
        map.put(ModItems.WILLOW_BREAM, new WillowBream<>(context.bakeLayer(WillowBream.LAYER_LOCATION)));
        map.put(ModItems.WINTERY_PIKE, new WinteryPike<>(context.bakeLayer(WinteryPike.LAYER_LOCATION)));
        map.put(ModItems.CRYSTALBACK_TROUT, new CrystalbackTrout<>(context.bakeLayer(CrystalbackTrout.LAYER_LOCATION)));
        map.put(ModItems.EMBERGILL, new Embergill<>(context.bakeLayer(Embergill.LAYER_LOCATION)));
        map.put(ModItems.FROSTGILL_CHUB, new FrostgillChub<>(context.bakeLayer(FrostgillChub.LAYER_LOCATION)));
        map.put(ModItems.FROSTJAW_TROUT, new FrostjawTrout<>(context.bakeLayer(FrostjawTrout.LAYER_LOCATION)));
        map.put(ModItems.HOLLOWBELLY_DARTER, new HollowbellyDarter<>(context.bakeLayer(HollowbellyDarter.LAYER_LOCATION)));
        map.put(ModItems.ICETOOTH_STURGEON, new IcetoothSturgeon<>(context.bakeLayer(IcetoothSturgeon.LAYER_LOCATION)));
        map.put(ModItems.MISTBACK_CHUB, new MistbackChub<>(context.bakeLayer(MistbackChub.LAYER_LOCATION)));
    }

    @Override
    public void render(FishEntity fish, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight)
    {
        poseStack.pushPose();
        poseStack.translate(0.0F, 1.3F, 0.0F);
        poseStack.scale(1.0F, -1.0F, -1.0F);

        poseStack.mulPose(Axis.YP.rotationDegrees(entityYaw));

        if (!fish.isInWater())
        {
            float f = 4.3F * Mth.sin(1F * fish.tickCount + partialTicks);
            poseStack.translate(1.1F, 1.4F, -0.1F);
            poseStack.mulPose(Axis.ZP.rotationDegrees(90.0F));
            poseStack.mulPose(Axis.ZP.rotationDegrees(f));
        }

        if (!fish.getBodyArmorItem().isEmpty())
        {
            if (!renderCustomModel(fish.getBodyArmorItem().getItem(), poseStack, buffer, packedLight))
            {
                poseStack.translate(0F, 1F, 0.0F);
                poseStack.mulPose(Axis.YP.rotationDegrees(270.0F));
                poseStack.mulPose(Axis.ZP.rotationDegrees(45.0F));
                this.itemRenderer.renderStatic(
                        fish.getBodyArmorItem(), ItemDisplayContext.FIXED, packedLight,
                        OverlayTexture.NO_OVERLAY, poseStack, buffer, fish.level(), fish.getId());
            }

        }

        poseStack.popPose();
    }

    @Override
    public ResourceLocation getTextureLocation(FishEntity fish)
    {
        return null;
    }


    private boolean renderCustomModel(Item fish, PoseStack poseStack, MultiBufferSource buffer, int packedLight)
    {
        if(map.containsKey(fish))
        {
            renderModel(BuiltInRegistries.ITEM.getKey(fish).getPath(),map.get(fish), buffer, poseStack, packedLight);
            return true;
        }
        return false;
    }

    private void renderModel(String rl, EntityModel<FishEntity> model, MultiBufferSource buffer, PoseStack poseStack, int packedLight)
    {
        VertexConsumer vertexconsumer = buffer.getBuffer(model.renderType(Starcatcher.rl("textures/entity/fishes/" + rl + ".png")));
        model.renderToBuffer(poseStack, vertexconsumer, packedLight, OverlayTexture.NO_OVERLAY);
    }


}
