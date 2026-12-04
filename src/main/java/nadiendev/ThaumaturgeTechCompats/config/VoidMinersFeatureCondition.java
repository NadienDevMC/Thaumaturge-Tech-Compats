package nadiendev.ThaumaturgeTechCompats.config;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import nadiendev.ThaumaturgeTechCompats.compats.voidminers.VoidMinersMagicalIntegration;
import nadiendev.voidminersremastered.config.FeatureConfig;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.common.conditions.ICondition;

public record VoidMinersFeatureCondition(String feature) implements ICondition {
    public static final MapCodec<VoidMinersFeatureCondition> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            Codec.STRING.fieldOf("feature").forGetter(VoidMinersFeatureCondition::feature)
    ).apply(instance, VoidMinersFeatureCondition::new));

    @Override
    public boolean test(IContext context) {
        return ModList.get().isLoaded(VoidMinersMagicalIntegration.MOD_ID) && FeatureConfig.isEnabled(feature);
    }

    @Override
    public MapCodec<? extends ICondition> codec() {
        return CODEC;
    }
}
