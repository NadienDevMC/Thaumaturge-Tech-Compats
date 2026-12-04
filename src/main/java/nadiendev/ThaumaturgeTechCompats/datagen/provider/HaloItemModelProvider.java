package nadiendev.ThaumaturgeTechCompats.datagen.provider;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import nadiendev.ThaumaturgeTechCompats.ThaumaturgeTechCompats;
import nadiendev.ThaumaturgeTechCompats.tiercontent.ContentJson;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class HaloItemModelProvider implements DataProvider {
    private static final int NEUTRONIUM_HALO_COLOR = -1711276033;
    private static final int INFINITY_HALO_COLOR = -872415232;
    private static final List<String> INFINITY_ITEMS = List.of("infinity_plate", "infinity_scribing_tools", "infinity_focus", "infinity_wand_cap");
    private static final List<String> NEUTRONIUM_ITEMS = List.of("neutronium_plate", "neutronium_scribing_tools", "neutronium_wand_rod", "neutronium_wand_cap");

    private final PackOutput output;

    public HaloItemModelProvider(PackOutput output) {
        this.output = output;
    }

    @Override
    public CompletableFuture<?> run(CachedOutput cache) {
        List<CompletableFuture<?>> tasks = new ArrayList<>();
        tasks.add(save(cache, "extremely_primordial_pearl", "minecraft:item/generated", 0xFFC8A0FF, 4, true));
        tasks.add(save(cache, "akashic_record", "minecraft:item/generated", 0xFFA0E0FF, 3, false));
        for (String infinityItem : INFINITY_ITEMS) {
            tasks.add(save(cache, infinityItem, "minecraft:item/generated", INFINITY_HALO_COLOR, 6, false));
        }
        for (String neutroniumItem : NEUTRONIUM_ITEMS) {
            tasks.add(save(cache, neutroniumItem, neutroniumItem.endsWith("_rod") ? "minecraft:item/handheld" : "minecraft:item/generated", NEUTRONIUM_HALO_COLOR, 6, false, "avaritia:misc/halo_noise"));
        }
        tasks.add(haloModel(cache, 3));
        tasks.add(haloModel(cache, 4));
        return CompletableFuture.allOf(tasks.toArray(CompletableFuture[]::new));
    }

    @Override
    public String getName() {
        return "Thaumaturge Tech Compats halo item models";
    }

    /** Our halo, drawn size pixels past each side of the item, behind it. */
    private CompletableFuture<?> haloModel(CachedOutput cache, int size) {
        JsonObject textures = new JsonObject();
        textures.addProperty("layer0", ThaumaturgeTechCompats.MOD_ID + ":item/halo/halo");

        float scale = (16 + 2 * size) / 16.0F;
        JsonObject gui = new JsonObject();
        gui.add("translation", vector(0, 0, -2));
        gui.add("scale", vector(scale, scale, scale));
        JsonObject display = new JsonObject();
        display.add("gui", gui);

        JsonObject model = new JsonObject();
        model.addProperty("parent", "minecraft:item/generated");
        model.add("textures", textures);
        model.add("display", display);
        return DataProvider.saveStable(cache, model, output.getOutputFolder()
                .resolve("assets/" + ThaumaturgeTechCompats.MOD_ID + "/models/item/halo/halo_" + size + ".json"));
    }

    private static JsonArray vector(float x, float y, float z) {
        JsonArray array = new JsonArray();
        array.add(x);
        array.add(y);
        array.add(z);
        return array;
    }

    private CompletableFuture<?> save(CachedOutput cache, String item, String parent, int color, int size, boolean pulse) {
        return save(cache, item, parent, color, size, pulse, "avaritia:misc/halo");
    }

    private CompletableFuture<?> save(CachedOutput cache, String item, String parent, int color, int size, boolean pulse, String haloTexture) {
        JsonObject textures = new JsonObject();
        textures.addProperty("layer0", ThaumaturgeTechCompats.MOD_ID + ":item/" + item);

        JsonObject model = new JsonObject();
        model.addProperty("parent", parent);
        model.add("textures", textures);

        JsonObject definition = ContentJson.haloDefinition(item, color, size, pulse, haloTexture);

        Path assets = output.getOutputFolder().resolve("assets/" + ThaumaturgeTechCompats.MOD_ID);
        return CompletableFuture.allOf(
                DataProvider.saveStable(cache, model, assets.resolve("models/item/" + item + ".json")),
                DataProvider.saveStable(cache, definition, assets.resolve("items/" + item + ".json")));
    }
}
