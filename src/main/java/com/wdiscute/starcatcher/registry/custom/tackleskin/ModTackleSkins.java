package com.wdiscute.starcatcher.registry.custom.tackleskin;

import com.wdiscute.starcatcher.Starcatcher;
import com.wdiscute.starcatcher.io.ModDataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;

import java.util.Optional;
import java.util.function.Supplier;

public class ModTackleSkins {

    // base
    public static final ResourceLocation BASE_TACKLE_SKIN = registerTackleSkin("base", BaseTackleSkin::new);

    // pearl
    public static final ResourceLocation PEARL_TACKLE_SKIN = registerTackleSkin("pearl", PearlTackleSkin::new);

    // kimbe
    public static final ResourceLocation KIMBE_TACKLE_SKIN = registerTackleSkin("kimbe", KimbeTackleSkin::new);

    // frog
    public static final ResourceLocation FROG_TACKLE_SKIN = registerTackleSkin("frog", FrogTackleSkin::new);

    // colorful
    public static final ResourceLocation COLORFUL_TACKLE_SKIN = registerTackleSkin("colorful", ColorfulTackleSkin::new);

    // clear
    public static final ResourceLocation CLEAR_TACKLE_SKIN = registerTackleSkin("clear", ClearTackleSkin::new);

    // king
    public static final ResourceLocation KING_TACKLE_SKIN = registerTackleSkin("king", KingTackleSkin::new);

    private static ResourceLocation registerTackleSkin(String name, Supplier<AbstractTackleSkin> sup) {
        ResourceLocation id = Starcatcher.id(name);
        Registry.register(Starcatcher.TACKLE_SKIN_REGISTRY, id, sup);
        return id;
    }

    public static void register() {
        Starcatcher.LOGGER.info("Registering ModTackleSkins for " + Starcatcher.MOD_ID);
    }

    public static AbstractTackleSkin get(Level level, ItemStack itemInHand) {
        if (ModDataComponents.has(itemInHand, ModDataComponents.TACKLE_SKIN)) {
            ResourceLocation rl = ModDataComponents.get(itemInHand, ModDataComponents.TACKLE_SKIN);

            Optional<Supplier<AbstractTackleSkin>> optional =
                    level.registryAccess().lookup(Starcatcher.TACKLE_SKIN).flatMap(reg -> reg.get(rl)).map(h -> h.value());
            if (optional.isPresent()) return optional.get().get();
        }
        return new BaseTackleSkin();
    }
}
