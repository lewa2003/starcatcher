package com.wdiscute.starcatcher.registry;

import com.wdiscute.starcatcher.Starcatcher;
import com.wdiscute.starcatcher.io.ModDataAttachments;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.world.item.Item;

public class ModItemProperties
{

    public static void addCustomItemProperties()
    {

        for (Item item : ModItems.getRodItems())
        {
            ItemProperties.register(
                    item,
                    Starcatcher.id("cast"),
                    (stack, level, entity, seed) ->
                    {
                        if(entity == null) return 0.0f;
                        return !ModDataAttachments.get(entity, ModDataAttachments.FISHING_BOB).isEmpty() && (entity.getMainHandItem() == stack || (entity.getOffhandItem() == stack)) ? 1.0f : 0.0f;
                    }
            );
        }

    }
}
