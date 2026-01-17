package com.wdiscute.starcatcher.event;

import com.wdiscute.starcatcher.Config;
import com.wdiscute.starcatcher.Starcatcher;
import com.wdiscute.starcatcher.commands.ModCommands;
import com.wdiscute.starcatcher.fishentity.FishEntity;
import com.wdiscute.starcatcher.io.TournamentSavedData;
import com.wdiscute.starcatcher.io.components.FishingGuideComponent;
import com.wdiscute.starcatcher.io.components.ModComponents;
import com.wdiscute.starcatcher.registry.ModEntities;
import com.wdiscute.starcatcher.registry.ModItems;
import com.wdiscute.starcatcher.tournament.TournamentHandler;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionResult;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.FarmBlock;

/**
 * Server-side event registration for Fabric
 */
public class ModEvents {

    public static void register() {
        Starcatcher.LOGGER.info("Registering server events");

        // Register entity attributes
        FabricDefaultAttributeRegistry.register(ModEntities.FISH, FishEntity.createAttributes());

        // Server lifecycle events
        ServerLifecycleEvents.SERVER_STARTED.register(server -> {
            TournamentHandler.setAll(TournamentSavedData.get(server.getOverworld()).getTournaments());
        });

        ServerLifecycleEvents.SERVER_STOPPING.register(server -> {
            TournamentSavedData.get(server.getOverworld()).setTournaments(TournamentHandler.getAll());
        });

        // Server tick
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            TournamentHandler.tick(server);
        });

        // Player login events
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            ServerPlayer player = handler.getPlayer();

            // Tournament sync
            var tournament = TournamentHandler.getTournamentForPlayer(player);
            if (tournament != null) {
                TournamentHandler.sendActiveTournamentUpdateToClient(player, tournament);
            } else {
                TournamentHandler.clearTournamentToClient(player);
            }

            // Fishing guide handling
            FishingGuideComponent guideComponent = ModComponents.FISHING_GUIDE.get(player);

            if (FishingGuideComponent.hasLegacyData(player)) {
                guideComponent.loadFromLegacy(player);
                guideComponent.sync();
            }

            if (Config.GIVE_GUIDE.get() && !guideComponent.receivedGuide) {
                player.getInventory().insertStack(new ItemStack(ModItems.GUIDE));
                guideComponent.receivedGuide = true;
            }
        });

        // Command registration
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            ModCommands.register(dispatcher, registryAccess);
        });

        // Bonemeal on farmland for worms
        UseBlockCallback.EVENT.register((player, world, hand, hitResult) -> {
            ItemStack stack = player.getStackInHand(hand);
            BlockPos pos = hitResult.getBlockPos();

            if (stack.isOf(Items.BONE_MEAL) && world.getBlockState(pos).getBlock() instanceof FarmBlock) {
                if (!world.isClientSide && Config.ENABLE_BONE_MEAL_ON_FARMLAND_FOR_WORMS.get()) {
                    ItemStack wormStack;
                    float chance = world.getRandom().nextFloat();
                    if (chance < 0.8f) {
                        wormStack = new ItemStack(ModItems.WORM);
                    } else if (chance < 0.9f) {
                        wormStack = new ItemStack(ModItems.ALMIGHTY_WORM);
                    } else {
                        wormStack = new ItemStack(ModItems.SEEKING_WORM);
                    }

                    Vec3 vec3 = Vec3.ofBottomCenter(pos).add(0, 1.01, 0).addRandom(world.random, 0.7F);
                    ItemEntity itemEntity = new ItemEntity(world, vec3.x, vec3.y, vec3.z, wormStack);
                    itemEntity.setPickupDelay(10);
                    world.spawnEntity(itemEntity);

                    world.playSound(null, pos, SoundEvents.BLOCK_COMPOSTER_EMPTY, SoundSource.BLOCKS, 1.0F, 1.0F);

                    if (player instanceof ServerPlayer serverPlayer) {
                        serverPlayer.swingHand(hand, true);
                        if (!serverPlayer.isCreative()) {
                            stack.decrement(1);
                        }
                    }
                }
            }

            return ActionResult.PASS;
        });
    }
}
