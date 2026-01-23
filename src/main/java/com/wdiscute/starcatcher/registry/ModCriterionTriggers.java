package com.wdiscute.starcatcher.registry;

import com.wdiscute.starcatcher.Starcatcher;
import com.wdiscute.starcatcher.advancement.MinigameCompletedTrigger;
import net.minecraft.advancements.CriteriaTriggers;

import java.util.function.Supplier;

public interface ModCriterionTriggers {
    MinigameCompletedTrigger MINIGAME_COMPLETED_INSTANCE = CriteriaTriggers.register(Starcatcher.MOD_ID + ":minigame_completed", new MinigameCompletedTrigger());
    Supplier<MinigameCompletedTrigger> MINIGAME_COMPLETED = () -> MINIGAME_COMPLETED_INSTANCE;

    static void register()
    {
        // Triggers are registered via CriteriaTriggers.register in field initializers
    }
}
