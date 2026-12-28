package nadiendev.ThaumaturgeTechCompats.pack16x;

import nadiendev.ThaumaturgeTechCompats.ThaumaturgeTechCompats;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.AddPackFindersEvent;

/** Optional built-in resource pack with the 16x version of the textures; the player turns it on in the resource packs screen. */
public final class Textures16xIntegration {
    public static final String PACK_PATH = "resourcepacks/textures_16x";

    private Textures16xIntegration() {
    }

    public static void register(IEventBus modBus) {
        modBus.addListener(Textures16xIntegration::addPacks);
    }

    private static void addPacks(AddPackFindersEvent event) {
        event.addPackFinders(
                ResourceLocation.fromNamespaceAndPath(ThaumaturgeTechCompats.MOD_ID, PACK_PATH),
                PackType.CLIENT_RESOURCES,
                Component.literal("Thaumaturge Tech Compats 16x textures"),
                PackSource.BUILT_IN,
                false,
                Pack.Position.TOP);
    }
}
