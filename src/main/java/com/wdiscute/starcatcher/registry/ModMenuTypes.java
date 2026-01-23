package com.wdiscute.starcatcher.registry;

import com.wdiscute.starcatcher.Starcatcher;
import com.wdiscute.starcatcher.rod.FishingRodMenu;
import com.wdiscute.starcatcher.tournament.StandMenu;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerType;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.inventory.MenuType;

public class ModMenuTypes {

    public static final MenuType<FishingRodMenu> FISHING_ROD_MENU =
            Registry.register(BuiltInRegistries.MENU,
                    Starcatcher.id("fishing_rod_menu"),
                    new ExtendedScreenHandlerType<>(FishingRodMenu::new, FishingRodMenu.DATA_CODEC));

    public static final MenuType<StandMenu> STAND_MENU =
            Registry.register(BuiltInRegistries.MENU,
                    Starcatcher.id("stand_menu"),
                    new ExtendedScreenHandlerType<>((syncId, inv, pos) -> new StandMenu(syncId, inv, inv.player.level().getBlockEntity(pos)), StandMenu.DATA_CODEC));

    public static void register() {
        Starcatcher.LOGGER.info("Registering ModMenuTypes for " + Starcatcher.MOD_ID);
    }
}
