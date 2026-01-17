package com.wdiscute.starcatcher.io.attachments;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.codec.ByteBufCodecs;

import java.util.UUID;

/**
 * Data holder for fishing bob attachment.
 * Used as a data transfer object between the component system and the rest of the mod.
 */
public class FishingBobAttachment
{
    private String uuid;

    public FishingBobAttachment(String uuid)
    {
        this.uuid = uuid;
    }

    public static final Codec<FishingBobAttachment> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    Codec.STRING.fieldOf("uuid").forGetter(data -> data.uuid)
            ).apply(instance, FishingBobAttachment::new)
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, FishingBobAttachment> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.STRING_UTF8, data -> data.uuid,
            FishingBobAttachment::new
    );

    public boolean isEmpty()
    {
        return uuid == null || uuid.isEmpty();
    }

    public void setUuid(UUID uuid) {
        this.uuid = uuid != null ? uuid.toString() : "";
    }

    public String getUuidString() {
        return uuid;
    }

    public UUID getUuid()
    {
        if (uuid == null || uuid.isEmpty()) return UUID.randomUUID();
        return UUID.fromString(uuid);
    }
}
