package nadiendev.ThaumaturgeTechCompats.edible;

import nadiendev.ThaumaturgeTechCompats.ThaumaturgeTechCompats;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.event.ModifyDefaultComponentsEvent;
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
        Set<Identifier> listed = EdibleCatalog.entries().stream().map(EdibleEntry::original).collect(Collectors.toSet());
        List<Identifier> originals = BuiltInRegistries.ITEM.keySet().stream()
                .filter(id -> namespaces.contains(id.getNamespace()) && !listed.contains(id))
                .sorted()
                .toList();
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
    }

    /** The copies look like their originals: same item model, so same colors and special renderers. */
    static void modifyComponents(ModifyDefaultComponentsEvent event) {
        COPIES.forEach((original, copy) -> event.modify(copy, builder ->
                builder.set(DataComponents.ITEM_MODEL, BuiltInRegistries.ITEM.getKey(original))));
    }

    /** Only usable once components are bound: originals that are food already get no copy. */
    public static Item copyOf(Item original) {
        return original.components().has(DataComponents.FOOD) ? null : COPIES.get(original);
    }

    public static List<Item> visibleCopies() {
        return COPIES.keySet().stream().map(EdibleEverything::copyOf).filter(copy -> copy != null).toList();
    }
}
