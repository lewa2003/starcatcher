package com.wdiscute.starcatcher.tournament;

import com.wdiscute.starcatcher.registry.ModMenuTypes;
import com.wdiscute.starcatcher.registry.blocks.ModBlocks;
import com.wdiscute.starcatcher.registry.blocks.StandBlockEntity;
import com.wdiscute.starcatcher.io.SingleStackContainer;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;

import java.util.List;
import java.util.UUID;
import java.util.function.Predicate;

public class StandMenu extends AbstractContainerMenu
{
    public final StandBlockEntity sbe;
    public final Level level;

    @SuppressWarnings("unchecked")
    public static final net.minecraft.network.codec.StreamCodec<net.minecraft.network.RegistryFriendlyByteBuf, net.minecraft.core.BlockPos> DATA_CODEC =
            (net.minecraft.network.codec.StreamCodec<net.minecraft.network.RegistryFriendlyByteBuf, net.minecraft.core.BlockPos>)
            (net.minecraft.network.codec.StreamCodec<?, ?>) net.minecraft.core.BlockPos.STREAM_CODEC;

    public StandMenu(int syncId, Inventory inv, BlockEntity blockEntity)
    {
        super(ModMenuTypes.STAND_MENU, syncId);
        sbe = ((StandBlockEntity) blockEntity);
        level = inv.player.level();

        for (int i = 0; i < 9; i++)
        {
            int slotId = i;
            this.addSlot(new Slot(sbe.entryCost, slotId, 210 + slotId * 16, 157)
            {
                @Override
                public boolean mayPickup(Player player)
                {
                    if (level.isClientSide()) return false;

                    sbe.entryCost.setItem(slotId, ItemStack.EMPTY);
                    sbe.tournament.settings.entryCost = SingleStackContainer.fromInventory(sbe.entryCost);
                    return false;
                }

                @Override
                public boolean mayPlace(ItemStack stack)
                {
                    if (level.isClientSide()) return false;

                    sbe.entryCost.setItem(slotId, stack.copy());
                    sbe.tournament.settings.entryCost = SingleStackContainer.fromInventory(sbe.entryCost);
                    return false;
                }
            });
        }
    }

    public StandMenu(int syncId, Inventory inv, FriendlyByteBuf extraData)
    {
        this(syncId, inv, inv.player.level().getBlockEntity(extraData.readBlockPos()));
    }

    @Override
    public boolean clickMenuButton(Player player, int id)
    {
        if (level.isClientSide()) return false;

        if (sbe.tournament.status == Tournament.Status.SETUP)
        {
            // Duration -
            if (id == 101)
            {
                if (sbe.tournament.settings.durationInTicks > 1200)
                {
                    sbe.tournament.settings.durationInTicks -= 1200;
                }
            }

            // Duration --
            if (id == 102)
            {
                if (sbe.tournament.settings.durationInTicks > 12000)
                {
                    sbe.tournament.settings.durationInTicks -= 12000;
                }
            }

            // Duration +
            if (id == 103)
            {
                sbe.tournament.settings.durationInTicks += 1200;
            }

            // Duration ++
            if (id == 104)
            {
                sbe.tournament.settings.durationInTicks += 12000;
            }

            // Start
            if (id == 68)
            {
                if (player.getUUID().equals(sbe.tournament.owner) && sbe.tournament.status.equals(Tournament.Status.SETUP))
                {
                    TournamentHandler.startTournament(player, sbe.tournament);
                }
            }

            // Signup
            if (id == 67)
            {
                // If player has the items to signup and is not already signed up
                if (sbe.tournament.settings.canSignUp(player) && sbe.tournament.playerScores.stream().noneMatch(t -> t.playerUUID.equals(player.getUUID())))
                {
                    // Sign up player with empty score
                    sbe.tournament.playerScores.add(TournamentPlayerScore.empty(player.getUUID()));

                    List<SingleStackContainer> entryCost = sbe.tournament.settings.entryCost;

                    if (!entryCost.isEmpty())
                    {
                        for (SingleStackContainer ssc : entryCost)
                        {
                            Predicate<ItemStack> predicate = (is) -> is.is(ssc.stack().getItem()) && is.getCount() >= ssc.stack().getCount();

                            for (int i = 0; i < player.getInventory().getContainerSize(); ++i)
                            {
                                ItemStack is = player.getInventory().getItem(i);
                                if (predicate.test(is))
                                {
                                    is.shrink(ssc.stack().getCount());
                                    break;
                                }
                            }
                        }
                    }
                }
            }
        }

        // Cancel
        if (id == 69)
        {
            if (player.getUUID().equals(sbe.tournament.owner) && sbe.tournament.status.equals(Tournament.Status.ACTIVE))
            {
                TournamentHandler.cancelTournament(level, sbe.tournament);
            }
        }

        // Wipe a finished/canceled tournament
        if (id == 53 && sbe.tournament.status.isDone())
        {
            Tournament tournamentOld = sbe.tournament;
            sbe.setUuid(UUID.randomUUID());
            sbe.tournament = null;
            sbe.tournament = sbe.makeOrGetTournament().setOwner(tournamentOld.owner);
        }

        sbe.sync();
        return super.clickMenuButton(player, id);
    }

    private static final int HOTBAR_SLOT_COUNT = 9;
    private static final int PLAYER_INVENTORY_ROW_COUNT = 3;
    private static final int PLAYER_INVENTORY_COLUMN_COUNT = 9;
    private static final int PLAYER_INVENTORY_SLOT_COUNT = PLAYER_INVENTORY_COLUMN_COUNT * PLAYER_INVENTORY_ROW_COUNT;
    private static final int VANILLA_SLOT_COUNT = HOTBAR_SLOT_COUNT + PLAYER_INVENTORY_SLOT_COUNT;
    private static final int VANILLA_FIRST_SLOT_INDEX = 0;
    private static final int TE_INVENTORY_FIRST_SLOT_INDEX = VANILLA_FIRST_SLOT_INDEX + VANILLA_SLOT_COUNT;
    private static final int TE_INVENTORY_SLOT_COUNT = 0;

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
        return stillValid(
                ContainerLevelAccess.create(level, sbe.getBlockPos()),
                player, ModBlocks.STAND);
    }
}
