package nadiendev.ThaumaturgeTechCompats.edible;

import nadiendev.ThaumaturgeTechCompats.ThaumaturgeTechCompats;
import net.neoforged.neoforge.common.ModConfigSpec;

import java.util.List;

public final class EdibleConfig {
    public static final String FILE_NAME = ThaumaturgeTechCompats.MOD_ID + "-edible.toml";
    public static final ModConfigSpec SPEC;

    private static final ModConfigSpec.ConfigValue<List<? extends String>> EXTRA_ITEMS;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();
        builder.push("edible");
        EXTRA_ITEMS = builder.comment("Items that get an edible copy (craft the item with sugar), written as item ids like \"minecraft:stick\". "
                        + "Used while edible_everything is off in the compats config; with edible_everything on, every item gets a copy and this list is not needed. "
                        + "Unknown ids, items that are already food and air are ignored with a warning in the log. Needs a game restart.")
                .defineListAllowEmpty("extra_items", List.of(), () -> "minecraft:stick", EdibleConfig::validId);
        builder.pop();
        SPEC = builder.build();
    }

    private EdibleConfig() {
    }

    /** Any string is accepted so the file is never rewritten; bad ids are skipped with a warning when registering. */
    private static boolean validId(Object value) {
        return value instanceof String;
    }

    /** Raw strings of the list; empty while the config is not loaded yet. */
    public static List<? extends String> extraItems() {
        return SPEC.isLoaded() ? EXTRA_ITEMS.get() : EXTRA_ITEMS.getDefault();
    }
}
