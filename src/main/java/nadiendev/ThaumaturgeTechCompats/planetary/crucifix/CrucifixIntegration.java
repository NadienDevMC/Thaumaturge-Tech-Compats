package nadiendev.ThaumaturgeTechCompats.planetary.crucifix;

import nadiendev.ThaumaturgeTechCompats.config.ConfigFiles;
import nadiendev.ThaumaturgeTechCompats.registry.TierOrder;
import nadiendev.ThaumaturgeTechCompats.config.CompatToggles;
import nadiendev.ThaumaturgeTechCompats.planetary.PlanetaryTier;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModLoadingContext;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.data.event.GatherDataEvent;

public final class CrucifixIntegration {
    private CrucifixIntegration() {
    }

    public static boolean enabled(PlanetaryTier tier) {
        if (!CompatToggles.enabled(tier.crucifixToggle())) {
            return false;
        }
        if (tier.creative()) {
            return true;
        }
        for (PlanetaryTier step : PlanetaryTier.values()) {
            if (step.creative()) {
                continue;
            }
            if (step.ordinal() < tier.ordinal() && !CompatToggles.enabled(step.crucifixToggle())) {
                return false;
            }
        }
        return true;
    }

    public static void register(IEventBus modBus) {
        CrucifixRegistry.register(modBus);
        modBus.addListener(CrucifixNetwork::register);
        ModLoadingContext.get().getActiveContainer().registerConfig(ModConfig.Type.COMMON, CrucifixConfig.SPEC, ConfigFiles.path(CrucifixConfig.FILE_NAME));
        ModLoadingContext.get().getActiveContainer().registerConfig(ModConfig.Type.CLIENT, CrucifixClientConfig.SPEC, ConfigFiles.path(CrucifixClientConfig.FILE_NAME));
    }

    public static void fillCreativeTab(CreativeModeTab.Output output) {
        for (PlanetaryTier tier : TierOrder.display(PlanetaryTier.values())) {
            if (CrucifixRegistry.has(tier)) {
                output.accept(CrucifixRegistry.item(tier));
            }
        }
    }

    public static void addProviders(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        generator.addProvider(event instanceof GatherDataEvent.Client, new CrucifixAssets(output));
        generator.addProvider(event instanceof GatherDataEvent.Client, new CrucifixSoundProvider(output));
        generator.addProvider(event instanceof GatherDataEvent.Client, new CrucifixParticleProvider(output));
        generator.addProvider(event instanceof GatherDataEvent.Server, new CrucifixContent(output));
    }
}
