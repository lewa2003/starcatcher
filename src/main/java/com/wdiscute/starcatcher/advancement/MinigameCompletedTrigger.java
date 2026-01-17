package com.wdiscute.starcatcher.advancement;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.advancements.Criterion;
import net.minecraft.advancements.critereon.SimpleCriterionTrigger;
import net.minecraft.advancements.critereon.MinMaxBounds;
import net.minecraft.advancements.critereon.EntityPredicate;
import net.minecraft.advancements.critereon.ContextAwarePredicate;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.RegistryCodecs;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.Item;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

public class MinigameCompletedTrigger extends SimpleCriterionTrigger<MinigameCompletedTrigger.Conditions> {

    @Override
    public @NotNull Codec<Conditions> codec() {
        return Conditions.CODEC;
    }

    public void trigger(ServerPlayer player, int hits, boolean perfect, boolean completedTreasure, int time, Holder<Item> caught) {
        this.trigger(player, p -> p.test(hits, perfect, completedTreasure, time, caught));
    }

    public Builder builder() {
        return new Builder();
    }

    @SuppressWarnings("OptionalUsedAsFieldOrParameterType")
    public record Conditions(
            Optional<ContextAwarePredicate> player,
            boolean perfect,
            boolean completedTreasure,
            Optional<HolderSet<Item>> caught,
            Optional<MinMaxBounds.Ints> time,
            Optional<MinMaxBounds.Ints> hits
    ) implements SimpleCriterionTrigger.SimpleInstance {
        private static final Codec<Conditions> CODEC = RecordCodecBuilder.create(i -> i.group(
                EntityPredicate.ADVANCEMENT_CODEC.optionalFieldOf("player").forGetter(Conditions::player),
                Codec.BOOL.optionalFieldOf("perfect", false).forGetter(Conditions::perfect),
                Codec.BOOL.optionalFieldOf("treasure", false).forGetter(Conditions::completedTreasure),
                RegistryCodecs.homogeneousList(Registries.ITEM).optionalFieldOf("caught").forGetter(Conditions::caught),
                MinMaxBounds.Ints.CODEC.optionalFieldOf("time").forGetter(Conditions::time),
                MinMaxBounds.Ints.CODEC.optionalFieldOf("hits").forGetter(Conditions::hits)
        ).apply(i, Conditions::new));

        public boolean test(int hits, boolean perfect, boolean completedTreasure, int time, Holder<Item> caught) {
            return !this.perfect || perfect &&
                    !this.completedTreasure || completedTreasure &&
                    this.caught.map(s -> s.contains(caught)).orElse(true) &&
                    this.time.map(i -> i.matches(time)).orElse(true) &&
                    this.hits.map(i -> i.matches(hits)).orElse(true);
        }
    }

    public class Builder {
        private ContextAwarePredicate player;
        private boolean perfect = false,
        treasure = false;
        private HolderSet<Item> caught;
        private MinMaxBounds.Ints time, hits;


        public Builder setPlayer(ContextAwarePredicate player) {
            this.player = player;
            return this;
        }

        public Builder perfect() {
            this.perfect = true;
            return this;
        }

        public Builder treasure() {
            this.treasure = true;
            return this;
        }

        public Builder caught(HolderSet<Item> caught) {
            this.caught = caught;
            return this;
        }

        public Builder time(MinMaxBounds.Ints time) {
            this.time = time;
            return this;
        }

        public Builder hits(MinMaxBounds.Ints hits) {
            this.hits = hits;
            return this;
        }

        public Criterion<Conditions> build() {
            return MinigameCompletedTrigger.this.createCriterion(new Conditions(
                    Optional.ofNullable(this.player),
                    perfect,
                    treasure,
                    Optional.ofNullable(this.caught),
                    Optional.ofNullable(this.time),
                    Optional.ofNullable(this.hits)
            ));
        }
    }
}
