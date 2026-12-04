package nadiendev.ThaumaturgeTechCompats.config;

import nadiendev.ThaumaturgeTechCompats.ThaumaturgeTechCompats;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.neoforged.fml.loading.LoadingModList;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public final class AvaritiaContent {
    public static final String MOD_ID = "avaritia";

    // Same rule as gradle/avaritia-gate.gradle
    private static final Pattern VARIANT = Pattern.compile("(^|_)(matrix|neutronium|neutron|infinity|blaze_cube|cosmic_meatballs|ultimate_stew|akashic_record|extremely_primordial_pearl|environmental_charger|planetary_endest_pearl|star_crucifix)(_|$)");
    private static final String NOT_VARIANT = "magical_infinity_drill";
    private static final Pattern MATERIAL_TIER = Pattern.compile("(^|_)(matrix|neutronium|infinity|blaze_cube)(_|$)");
    private static final Set<String> REQUIRES = readList("/thaumaturgetechcompats.requires_avaritia.txt");

    private AvaritiaContent() {
    }

    public static boolean loaded() {
        return LoadingModList.get().getModFileById(MOD_ID) != null;
    }

    public static boolean isVariant(String path) {
        return !path.equals(NOT_VARIANT) && VARIANT.matcher(path).find();
    }

    /** Items of a material tier of Re:Avaritia; only these keep its halo. */
    public static boolean isMaterialTier(String path) {
        return MATERIAL_TIER.matcher(path).find();
    }

    public static boolean isHidden(ItemStack stack) {
        if (loaded()) {
            return false;
        }
        ResourceLocation id = BuiltInRegistries.ITEM.getKey(stack.getItem());
        return id.getNamespace().equals(ThaumaturgeTechCompats.MOD_ID) && isVariant(id.getPath());
    }

    /** True for a visible item whose only recipes need Re:Avaritia content. */
    public static boolean showsRequirement(ItemStack stack) {
        return !loaded() && REQUIRES.contains(BuiltInRegistries.ITEM.getKey(stack.getItem()).toString());
    }

    private static Set<String> readList(String resource) {
        InputStream stream = AvaritiaContent.class.getResourceAsStream(resource);
        if (stream == null) {
            return Set.of();
        }
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(stream, StandardCharsets.UTF_8))) {
            return reader.lines().filter(line -> !line.isBlank()).collect(Collectors.toUnmodifiableSet());
        } catch (IOException exception) {
            throw new UncheckedIOException(exception);
        }
    }
}
