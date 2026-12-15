package nadiendev.ThaumaturgeTechCompats.auraconverter;

import nadiendev.ThaumaturgeTechCompats.config.ConfigFiles;
import nadiendev.ThaumaturgeTechCompats.registry.TierOrder;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.List;

public final class AuraConverterIntegration {
    private AuraConverterIntegration() {
    }

    public static void register(IEventBus modBus, ModContainer container) {
        AuraConverterRegistry.BLOCKS.register(modBus);
        AuraConverterRegistry.ITEMS.register(modBus);
        AuraConverterRegistry.BLOCK_ENTITIES.register(modBus);
        AuraConverterRegistry.MENUS.register(modBus);
        modBus.addListener(AuraConverterIntegration::registerCapabilities);
        container.registerConfig(ModConfig.Type.COMMON, AuraConverterConfig.SPEC, ConfigFiles.path(AuraConverterConfig.FILE_NAME));
    }

    public static List<Block> blocks() {
        return AuraConverterRegistry.blocks();
    }

    public static void fillCreativeTab(CreativeModeTab.Output output) {
        for (AuraConverterTier tier : TierOrder.display(AuraConverterTier.values())) {
            if (AuraConverterConfig.enabled(tier)) {
                output.accept(AuraConverterRegistry.item(tier).get());
            }
        }
    }

    public static void addProviders(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();

        generator.addProvider(event instanceof GatherDataEvent.Client, new AuraConverterBlockStates(output));
        generator.addProvider(event instanceof GatherDataEvent.Client, new AuraConverterItemModels(output));
        generator.addProvider(event instanceof GatherDataEvent.Server, new AuraConverterContent(output));
    }

    private static void registerCapabilities(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(Capabilities.Energy.BLOCK, AuraConverterRegistry.ENTITY.get(), (converter, side) -> converter.energyStorage());
    }
}
