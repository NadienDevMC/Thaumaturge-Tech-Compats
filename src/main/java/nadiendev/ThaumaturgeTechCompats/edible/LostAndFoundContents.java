package nadiendev.ThaumaturgeTechCompats.edible;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;

import java.util.List;

/** The three items a Lost and Found was made of, sorted by id so that the same recipe always gives the same stack. */
public record LostAndFoundContents(List<ResourceLocation> items) {
    public static final Codec<LostAndFoundContents> CODEC = ResourceLocation.CODEC.listOf()
            .xmap(LostAndFoundContents::new, LostAndFoundContents::items);
    public static final StreamCodec<ByteBuf, LostAndFoundContents> STREAM_CODEC = ResourceLocation.STREAM_CODEC
            .apply(ByteBufCodecs.list())
            .map(LostAndFoundContents::new, LostAndFoundContents::items);

    public LostAndFoundContents {
        items = List.copyOf(items);
    }
}
