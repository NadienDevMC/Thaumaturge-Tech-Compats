package nadiendev.ThaumaturgeTechCompats.edible;

import com.electronwill.nightconfig.core.file.FileConfig;
import nadiendev.ThaumaturgeTechCompats.ThaumaturgeTechCompats;
import nadiendev.ThaumaturgeTechCompats.config.ConfigFiles;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.neoforge.common.ModConfigSpec;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public final class EdibleConfig {
    public static final String FILE_NAME = ThaumaturgeTechCompats.MOD_ID + "-edible.toml";
    public static final ModConfigSpec SPEC;

    private static final String SECTION = "edible";
    private static final String EXTRA_ITEMS_PATH = "extra_items";
    private static final ModConfigSpec.ConfigValue<List<? extends String>> EXTRA_ITEMS;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();
        builder.push(SECTION);
        EXTRA_ITEMS = builder.comment("Items that get an edible copy (crafted with sugar) while edible_everything is off in config/ThaumaturgeTechCompats/thaumaturgetechcompats-compats.toml, for example \"minecraft:stick\". "
                        + "Ids of items that do not exist, that are already edible or that are air are ignored with a warning. Needs a game restart.")
                .defineListAllowEmpty(EXTRA_ITEMS_PATH, List.of(), () -> "minecraft:stick", EdibleConfig::validId);
        builder.pop();
        SPEC = builder.build();
    }

    private EdibleConfig() {
    }

    private static boolean validId(Object value) {
        return value instanceof String text && ResourceLocation.tryParse(text) != null;
    }

    /** The ids of the extra items. The registry runs before the config may have been loaded, so the file is read directly if needed. */
    public static List<String> extraItems() {
        if (SPEC.isLoaded()) {
            return List.copyOf(EXTRA_ITEMS.get());
        }
        Path path = ConfigFiles.file(FILE_NAME);
        if (!Files.isRegularFile(path)) {
            path = FMLPaths.CONFIGDIR.get().resolve(FILE_NAME);
        }
        if (!Files.isRegularFile(path)) {
            return List.of();
        }
        try (FileConfig config = FileConfig.of(path)) {
            config.load();
            Object found = config.get(SECTION + "." + EXTRA_ITEMS_PATH);
            if (found instanceof List<?> list) {
                return list.stream().filter(String.class::isInstance).map(String.class::cast).toList();
            }
        } catch (RuntimeException exception) {
            return List.of();
        }
        return List.of();
    }
}
