package com.wdiscute.starcatcher.mixin;

import com.wdiscute.starcatcher.io.ModDataComponents;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.inventory.ClickAction;
import net.minecraft.world.inventory.AbstractContainerMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Mixin to remove fish size/weight data when stacking fish items.
 * This ensures that fish with different sizes/weights can still stack together.
 */
@Mixin(AbstractContainerMenu.class)
public class RemoveFishSizeAndWeightWhenStacking
{
    @Inject(at = @At("HEAD"), method = "doClick")
    private void onSlotClick(int slotIndex, int button, net.minecraft.world.inventory.ClickType clickType, Player player, CallbackInfo ci)
    {
        AbstractContainerMenu handler = (AbstractContainerMenu) (Object) this;

        if (slotIndex < 0 || slotIndex >= handler.slots.size()) return;

        Slot slot = handler.slots.get(slotIndex);
        ItemStack cursorStack = handler.getCarried();
        ItemStack slotStack = slot.getItem();

        // If combining same items, remove size/weight data
        if (!cursorStack.isEmpty() && !slotStack.isEmpty() && ItemStack.isSameItem(cursorStack, slotStack))
        {
            ModDataComponents.remove(cursorStack, ModDataComponents.SIZE_AND_WEIGHT);
            ModDataComponents.remove(cursorStack, ModDataComponents.FISH_PROPERTIES);
            ModDataComponents.remove(slotStack, ModDataComponents.SIZE_AND_WEIGHT);
            ModDataComponents.remove(slotStack, ModDataComponents.FISH_PROPERTIES);
        }
    }
}
