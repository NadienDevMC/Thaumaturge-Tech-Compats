package nadiendev.ThaumaturgeTechCompats.edible;

import com.mojang.logging.LogUtils;
import nadiendev.ThaumaturgeTechCompats.ThaumaturgeTechCompats;
import nadiendev.ThaumaturgeTechCompats.config.CompatToggles;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.fml.ModList;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.event.ModifyDefaultComponentsEvent;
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
 * Edible copies of the items of Minecraft and of the mods this one has compat with. With edible_everything on, every
 * item gets a copy; with it off (the default), only the items of the extra_items list do.
 */
public final class EdibleEverything {
    private static final Logger LOGGER = LogUtils.getLogger();
    private static final Set<String> SKIPPED_MODS = Set.of("neoforge", "jei", "jade", ThaumaturgeTechCompats.MOD_ID);
    private static final Map<Item, Item> COPIES = new LinkedHashMap<>();
    private static final Set<Identifier> EXTRAS = new LinkedHashSet<>();

    private EdibleEverything() {
    }

    /** Runs at the lowest priority so that the items of every other mod are already registered. */
    static void register(RegisterEvent event) {
        if (!event.getRegistryKey().equals(Registries.ITEM)) {
            return;
        }
        long start = System.nanoTime();
        Set<Identifier> listed = EdibleCatalog.entries().stream().map(EdibleEntry::original).collect(Collectors.toSet());
        boolean everything = CompatToggles.enabled(EdibleIntegration.EVERYTHING_TOGGLE);
        List<Identifier> originals = everything ? everyItem(listed) : extraItems(listed);
        for (Identifier id : originals) {
            Item original = BuiltInRegistries.ITEM.getValue(id);
            if (original == Items.AIR) {
                continue;
            }
            Identifier copyId = ThaumaturgeTechCompats.id("edible_" + id.getNamespace() + "_" + id.getPath().replace('/', '_'));
            EdibleMeal meal = EdibleMeal.of(id.toString());
            Item copy = new EdibleItem(new EdibleEntry(id, EdibleKind.OTHER, 0), new Item.Properties()
                    .setId(ResourceKey.create(Registries.ITEM, copyId))
                    .food(EdibleItems.food(meal), EdibleItems.consumable(meal.effects())));
            event.register(Registries.ITEM, copyId, () -> copy);
            COPIES.put(original, copy);
        }
        LOGGER.info("Edible copies: registered {} items in {} ms", COPIES.size(), (System.nanoTime() - start) / 1_000_000L);
    }

    private static List<Identifier> everyItem(Set<Identifier> listed) {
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

    /** The extra_items list: bad entries are skipped with a warning, never an exception. */
    private static List<Identifier> extraItems(Set<Identifier> listed) {
        for (String text : EdibleConfig.extraItems()) {
            Identifier id = text == null ? null : Identifier.tryParse(text.trim());
            if (id == null) {
                LOGGER.warn("Edible extra_items: \"{}\" is not a valid item id, ignored", text);
            } else if (!BuiltInRegistries.ITEM.containsKey(id) || BuiltInRegistries.ITEM.getValue(id) == Items.AIR) {
                LOGGER.warn("Edible extra_items: \"{}\" is not an item (or is air), ignored", id);
            } else if (listed.contains(id)) {
                LOGGER.warn("Edible extra_items: \"{}\" already has an edible version, ignored", id);
            } else {
                EXTRAS.add(id);
            }
        }
        return List.copyOf(EXTRAS);
    }

    /** Components are not bound while registering, so items that are already food are reported here. */
    static void checkExtras(FMLCommonSetupEvent event) {
        for (Identifier id : EXTRAS) {
            Item original = BuiltInRegistries.ITEM.getValue(id);
            if (original.components().has(DataComponents.FOOD)) {
                LOGGER.warn("Edible extra_items: \"{}\" is already food, so its edible copy is hidden and cannot be crafted", id);
            }
        }
    }

    /** The copies look like their originals: same item model, so same colors and special renderers. */
    static void modifyComponents(ModifyDefaultComponentsEvent event) {
        if (COPIES.isEmpty()) {
            return;
        }
        COPIES.forEach((original, copy) -> event.modify(copy, builder ->
                builder.set(DataComponents.ITEM_MODEL, BuiltInRegistries.ITEM.getKey(original))));
    }

    /** Only usable once components are bound: originals that are food already get no copy. */
    public static Item copyOf(Item original) {
        if (COPIES.isEmpty()) {
            return null;
        }
        Item copy = COPIES.get(original);
        return copy == null || original.components().has(DataComponents.FOOD) ? null : copy;
    }

    public static List<Item> visibleCopies() {
        if (COPIES.isEmpty()) {
            return List.of();
        }
        return COPIES.keySet().stream().map(EdibleEverything::copyOf).filter(copy -> copy != null).toList();
    }
}
