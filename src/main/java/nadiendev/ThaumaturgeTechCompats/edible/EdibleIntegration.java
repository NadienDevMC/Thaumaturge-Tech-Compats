package nadiendev.ThaumaturgeTechCompats.edible;

import nadiendev.ThaumaturgeTechCompats.config.ConfigFiles;
import nadiendev.ThaumaturgeTechCompats.ThaumaturgeTechCompats;
import nadiendev.ThaumaturgeTechCompats.config.CompatToggles;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.fml.ModLoadingContext;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.RegisterEvent;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.data.event.GatherDataEvent;

public final class EdibleIntegration {
    public static final String TOGGLE = "edible_items";
    /** Edible copies of every item of Minecraft and of the compatible mods. Off by default; see EdibleConfig.extraItems. */
    public static final String EVERYTHING_TOGGLE = "edible_everything";

    private static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS =
            DeferredRegister.create(Registries.RECIPE_SERIALIZER, ThaumaturgeTechCompats.MOD_ID);

    static {
        SERIALIZERS.register("edible_any", () -> EdibleAnyRecipe.SERIALIZER);
        SERIALIZERS.register(LostAndFound.SNACK_NAME, () -> LostAndFoundRecipe.SNACK_SERIALIZER);
        SERIALIZERS.register(LostAndFound.MEAL_NAME, () -> LostAndFoundRecipe.MEAL_SERIALIZER);
    }

    private static boolean registered;

    private EdibleIntegration() {
    }

    public static void register(IEventBus modBus) {
        if (!CompatToggles.enabled(TOGGLE)) {
            return;
        }
        ModLoadingContext.get().getActiveContainer().registerConfig(ModConfig.Type.STARTUP, EdibleConfig.SPEC, ConfigFiles.path(EdibleConfig.FILE_NAME));
        EdibleItems.register(modBus);
        LostAndFound.register(modBus);
        SERIALIZERS.register(modBus);
        modBus.addListener(EventPriority.LOWEST, RegisterEvent.class, EdibleEverything::register);
        modBus.addListener(EdibleEverything::modifyComponents);
        modBus.addListener(EdibleEverything::checkExtras);
        registered = true;
    }

    public static void fillCreativeTab(CreativeModeTab.Output output) {
        if (!registered) {
            return;
        }
        EdibleEverything.visibleCopies().forEach(output::accept);
        for (Item item : EdibleItems.items()) {
            output.accept(item);
        }
        for (Item item : LostAndFound.items()) {
            output.accept(item);
        }
    }

    public static void addProviders(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        generator.addProvider(event instanceof GatherDataEvent.Client, new EdibleAssets(output));
        generator.addProvider(event instanceof GatherDataEvent.Server, new EdibleContent(output));
    }
}
