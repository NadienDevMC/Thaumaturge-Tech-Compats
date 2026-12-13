package nadiendev.ThaumaturgeTechCompats.edible;

import nadiendev.ThaumaturgeTechCompats.ThaumaturgeTechCompats;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.registries.RegisterEvent;
import net.neoforged.neoforgespi.language.IModInfo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/** Edible copies of every other item of Minecraft and of the mods this one has compat with. */
public final class EdibleEverything {
    private static final Set<String> SKIPPED_MODS = Set.of("neoforge", "jei", "jade", ThaumaturgeTechCompats.MOD_ID);
    private static final Map<Item, Item> COPIES = new LinkedHashMap<>();

    private EdibleEverything() {
    }

    /** Runs at the lowest priority so that the items of every other mod are already registered. */
    static void register(RegisterEvent event) {
        if (!event.getRegistryKey().equals(Registries.ITEM)) {
            return;
        }
        Set<String> namespaces = ModList.get().getModContainerById(ThaumaturgeTechCompats.MOD_ID).orElseThrow()
                .getModInfo().getDependencies().stream()
                .map(IModInfo.ModVersion::getModId)
                .filter(id -> !SKIPPED_MODS.contains(id))
                .collect(Collectors.toSet());
        Set<ResourceLocation> listed = EdibleCatalog.entries().stream().map(EdibleEntry::original).collect(Collectors.toSet());
        List<ResourceLocation> originals = BuiltInRegistries.ITEM.keySet().stream()
                .filter(id -> namespaces.contains(id.getNamespace()) && !listed.contains(id))
                .sorted()
                .toList();
        for (ResourceLocation id : originals) {
            Item original = BuiltInRegistries.ITEM.get(id);
            if (original == Items.AIR || original.components().has(DataComponents.FOOD)) {
                continue;
            }
            EdibleEntry entry = new EdibleEntry(id, EdibleKind.OTHER, 0);
                        Item copy = new EdibleItem(entry, new Item.Properties().food(EdibleItems.food(EdibleMeal.of(id.toString()))));
            event.register(Registries.ITEM, ThaumaturgeTechCompats.id("edible_" + id.getNamespace() + "_" + id.getPath().replace('/', '_')), () -> copy);
            COPIES.put(original, copy);
        }
    }

    public static Map<Item, Item> copies() {
        return COPIES;
    }
}
