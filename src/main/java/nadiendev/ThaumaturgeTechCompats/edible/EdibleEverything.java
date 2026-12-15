package nadiendev.ThaumaturgeTechCompats.edible;

import com.mojang.logging.LogUtils;
import nadiendev.ThaumaturgeTechCompats.ThaumaturgeTechCompats;
import nadiendev.ThaumaturgeTechCompats.config.CompatToggles;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.registries.RegisterEvent;
import net.neoforged.neoforgespi.language.IModInfo;
import org.slf4j.Logger;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Edible copies of other items. Only the items of the extra_items list of the edible config get one, unless edible_everything is on:
 * then every item of Minecraft and of the mods this one has compat with does.
 */
public final class EdibleEverything {
    private static final Logger LOGGER = LogUtils.getLogger();
    private static final Set<String> SKIPPED_MODS = Set.of("neoforge", "jei", "jade", ThaumaturgeTechCompats.MOD_ID);
    private static final Map<Item, Item> COPIES = new LinkedHashMap<>();

    private EdibleEverything() {
    }

    /** Runs at the lowest priority so that the items of every other mod are already registered. */
    static void register(RegisterEvent event) {
        if (!event.getRegistryKey().equals(Registries.ITEM)) {
            return;
        }
        long start = System.nanoTime();
        Set<ResourceLocation> listed = EdibleCatalog.entries().stream().map(EdibleEntry::original).collect(Collectors.toSet());
        List<ResourceLocation> originals = CompatToggles.enabled(CompatToggles.EDIBLE_EVERYTHING) ? everything(listed) : extras(listed);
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
        LOGGER.info("Edible copies: registered {} items in {} ms", COPIES.size(), (System.nanoTime() - start) / 1_000_000L);
    }

    private static List<ResourceLocation> everything(Set<ResourceLocation> listed) {
        Set<String> namespaces = ModList.get().getModContainerById(ThaumaturgeTechCompats.MOD_ID).orElseThrow()
                .getModInfo().getDependencies().stream()
                .map(IModInfo.ModVersion::getModId)
                .filter(id -> !SKIPPED_MODS.contains(id))
                .collect(Collectors.toSet());
        return BuiltInRegistries.ITEM.keySet().stream()
                .filter(id -> namespaces.contains(id.getNamespace()) && !listed.contains(id))
                .sorted()
                .toList();
    }

    /** The valid items of the extra_items list; the others are skipped with a warning. */
    private static List<ResourceLocation> extras(Set<ResourceLocation> listed) {
        Set<ResourceLocation> found = new LinkedHashSet<>();
        for (String text : EdibleConfig.extraItems()) {
            ResourceLocation id = ResourceLocation.tryParse(text);
            if (id == null || !BuiltInRegistries.ITEM.containsKey(id)) {
                LOGGER.warn("Edible extra_items: \"{}\" is not an existing item, skipped", text);
                continue;
            }
            Item item = BuiltInRegistries.ITEM.get(id);
            if (item == Items.AIR || item instanceof EdibleItem) {
                LOGGER.warn("Edible extra_items: \"{}\" cannot be made edible, skipped", text);
            } else if (item.components().has(DataComponents.FOOD) || listed.contains(id)) {
                LOGGER.warn("Edible extra_items: \"{}\" is already edible, skipped", text);
            } else {
                found.add(id);
            }
        }
        return List.copyOf(found);
    }

    public static Map<Item, Item> copies() {
        return COPIES;
    }
}
