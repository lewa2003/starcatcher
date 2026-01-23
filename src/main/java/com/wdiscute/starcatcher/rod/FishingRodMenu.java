package com.wdiscute.starcatcher.rod;

import com.mojang.datafixers.util.Pair;
import com.wdiscute.starcatcher.Starcatcher;
import com.wdiscute.starcatcher.StarcatcherTags;
import com.wdiscute.starcatcher.io.ModDataAttachments;
import com.wdiscute.starcatcher.io.ModDataComponents;
import com.wdiscute.starcatcher.io.SingleStackContainer;
import com.wdiscute.starcatcher.registry.ModMenuTypes;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

public class FishingRodMenu extends AbstractContainerMenu
{
    private static final ResourceLocation BACKGROUND_BOBBER = Starcatcher.id("item/background/bobber");
    private static final ResourceLocation BACKGROUND_BAIT = Starcatcher.id("item/background/bait");
    private static final ResourceLocation BACKGROUND_HOOK = Starcatcher.id("item/background/hook");

    public final SimpleContainer inventory = new SimpleContainer(3) {
        @Override
        public int getMaxStackSize() {
            return 64;
        }
    };

    public final ItemStack is;

    public static final net.minecraft.network.codec.StreamCodec<net.minecraft.network.RegistryFriendlyByteBuf, ItemStack> DATA_CODEC = ItemStack.STREAM_CODEC;

    public FishingRodMenu(int syncId, Inventory inv, FriendlyByteBuf extraData)
    {
        this(syncId, inv, inv.player.getMainHandItem().is(StarcatcherTags.RODS) ? inv.player.getMainHandItem() : inv.player.getOffhandItem());
    }

    public FishingRodMenu(int syncId, Inventory inv, ItemStack itemStack)
    {
        super(ModMenuTypes.FISHING_ROD_MENU, syncId);

        is = itemStack;

        // Player inventory
        for (int i = 0; i < 3; ++i)
        {
            for (int l = 0; l < 9; ++l)
            {
                this.addSlot(new Slot(inv, l + i * 9 + 9, 8 + l * 18, 84 + i * 18));
            }
        }
        // Hotbar
        for (int i = 0; i < 9; ++i)
        {
            this.addSlot(new Slot(inv, i, 8 + i * 18, 142));
        }

        inventory.setItem(0, ModDataComponents.get(is, ModDataComponents.BOBBER).stack().copy());
        inventory.setItem(1, ModDataComponents.get(is, ModDataComponents.BAIT).stack().copy());
        inventory.setItem(2, ModDataComponents.get(is, ModDataComponents.HOOK).stack().copy());

        // Bobber slot
        this.addSlot(new Slot(inventory, 0, 50, 35)
        {
            @Override
            public boolean mayPlace(ItemStack stack)
            {
                return stack.is(StarcatcherTags.BOBBERS);
            }

            @Override
            public @Nullable Pair<ResourceLocation, ResourceLocation> getNoItemIcon()
            {
                return Pair.of(InventoryMenu.BLOCK_ATLAS, BACKGROUND_BOBBER);
            }
        });

        // Bait slot
        this.addSlot(new Slot(inventory, 1, 80, 35)
        {
            @Override
            public boolean mayPlace(ItemStack stack)
            {
                return stack.is(StarcatcherTags.BAITS);
            }

            @Override
            public @Nullable Pair<ResourceLocation, ResourceLocation> getNoItemIcon()
            {
                return Pair.of(InventoryMenu.BLOCK_ATLAS, BACKGROUND_BAIT);
            }
        });

        // Hook slot
        this.addSlot(new Slot(inventory, 2, 110, 35)
        {
            @Override
            public boolean mayPlace(ItemStack stack)
            {
                return stack.is(StarcatcherTags.HOOKS);
            }

            @Override
            public @Nullable Pair<ResourceLocation, ResourceLocation> getNoItemIcon()
            {
                return Pair.of(InventoryMenu.BLOCK_ATLAS, BACKGROUND_HOOK);
            }
        });
    }

    @Override
    public void clicked(int slotIndex, int button, ClickType actionType, Player player)
    {
        if (slotIndex >= 0 && this.getSlot(slotIndex).getItem().equals(is)) return;

        if (actionType == ClickType.SWAP)
        {
            int hotbarSlotId = 2 + 3 * 9 + button;
            if (slotIndex == hotbarSlotId)
            {
                return;
            }
        }

        super.clicked(slotIndex, button, actionType, player);
    }

    @Override
    public void removed(Player player)
    {
        super.removed(player);

        if (!player.level().isClientSide())
        {
            ModDataComponents.set(is, ModDataComponents.BOBBER, new SingleStackContainer(inventory.getItem(0)));
            ModDataComponents.set(is, ModDataComponents.BAIT, new SingleStackContainer(inventory.getItem(1)));
            ModDataComponents.set(is, ModDataComponents.HOOK, new SingleStackContainer(inventory.getItem(2)));
        }
    }

    // Slot transfer logic
    private static final int HOTBAR_SLOT_COUNT = 9;
    private static final int PLAYER_INVENTORY_ROW_COUNT = 3;
    private static final int PLAYER_INVENTORY_COLUMN_COUNT = 9;
    private static final int PLAYER_INVENTORY_SLOT_COUNT = PLAYER_INVENTORY_COLUMN_COUNT * PLAYER_INVENTORY_ROW_COUNT;
    private static final int VANILLA_SLOT_COUNT = HOTBAR_SLOT_COUNT + PLAYER_INVENTORY_SLOT_COUNT;
    private static final int VANILLA_FIRST_SLOT_INDEX = 0;
    private static final int TE_INVENTORY_FIRST_SLOT_INDEX = VANILLA_FIRST_SLOT_INDEX + VANILLA_SLOT_COUNT;
    private static final int TE_INVENTORY_SLOT_COUNT = 3;

    @Override
    public ItemStack quickMoveStack(Player player, int index)
    {
        Slot sourceSlot = slots.get(index);
        if (!sourceSlot.hasItem()) return ItemStack.EMPTY;
        ItemStack sourceStack = sourceSlot.getItem();
        ItemStack copyOfSourceStack = sourceStack.copy();

        if (index < VANILLA_FIRST_SLOT_INDEX + VANILLA_SLOT_COUNT)
        {
            if (!moveItemStackTo(sourceStack, TE_INVENTORY_FIRST_SLOT_INDEX, TE_INVENTORY_FIRST_SLOT_INDEX + TE_INVENTORY_SLOT_COUNT, false))
            {
                return ItemStack.EMPTY;
            }
        }
        else if (index < TE_INVENTORY_FIRST_SLOT_INDEX + TE_INVENTORY_SLOT_COUNT)
        {
            if (!moveItemStackTo(sourceStack, VANILLA_FIRST_SLOT_INDEX, VANILLA_FIRST_SLOT_INDEX + VANILLA_SLOT_COUNT, false))
            {
                return ItemStack.EMPTY;
            }
        }
        else
        {
            return ItemStack.EMPTY;
        }

        if (sourceStack.isEmpty())
        {
            sourceSlot.setByPlayer(ItemStack.EMPTY);
        }
        else
        {
            sourceSlot.setChanged();
        }
        sourceSlot.onTake(player, sourceStack);
        return copyOfSourceStack;
    }

    @Override
    public boolean stillValid(Player player)
    {
        return (player.getMainHandItem().is(StarcatcherTags.RODS) && ModDataAttachments.get(player, ModDataAttachments.FISHING_BOB).isEmpty()) ||
                (player.getOffhandItem().is(StarcatcherTags.RODS) && ModDataAttachments.get(player, ModDataAttachments.FISHING_BOB).isEmpty());
    }
}
