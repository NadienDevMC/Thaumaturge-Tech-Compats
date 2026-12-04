package nadiendev.ThaumaturgeTechCompats.registry;

import com.mojang.serialization.MapCodec;
import nadiendev.ThaumaturgeTechCompats.ThaumaturgeTechCompats;
import nadiendev.ThaumaturgeTechCompats.config.FeatureCondition;
import nadiendev.ThaumaturgeTechCompats.config.VoidMinersFeatureCondition;
import net.neoforged.neoforge.common.conditions.ICondition;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

public final class ModConditions {
    public static final DeferredRegister<MapCodec<? extends ICondition>> CONDITIONS = DeferredRegister.create(NeoForgeRegistries.Keys.CONDITION_CODECS, ThaumaturgeTechCompats.MOD_ID);

    public static final Supplier<MapCodec<FeatureCondition>> FEATURE_ENABLED = CONDITIONS.register("feature_enabled", () -> FeatureCondition.CODEC);

    public static final Supplier<MapCodec<VoidMinersFeatureCondition>> VOIDMINERS_FEATURE_ENABLED = CONDITIONS.register("voidminers_feature_enabled", () -> VoidMinersFeatureCondition.CODEC);

    private ModConditions() {
    }
}
