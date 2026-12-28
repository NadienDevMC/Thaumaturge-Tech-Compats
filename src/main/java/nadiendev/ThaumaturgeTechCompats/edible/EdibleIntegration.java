package nadiendev.ThaumaturgeTechCompats.edible;

import nadiendev.ThaumaturgeTechCompats.ThaumaturgeTechCompats;
import nadiendev.ThaumaturgeTechCompats.config.CompatToggles;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.SimpleCraftingRecipeSerializer;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.RegisterEvent;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.data.event.GatherDataEvent;

public final class EdibleIntegration {
    public static final String TOGGLE = "edible_items";

    private static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS =
            DeferredRegister.create(Registries.RECIPE_SERIALIZER, ThaumaturgeTechCompats.MOD_ID);
    public static final DeferredHolder<RecipeSerializer<?>, SimpleCraftingRecipeSerializer<EdibleAnyRecipe>> ANY_RECIPE =
            SERIALIZERS.register("edible_any", () -> new SimpleCraftingRecipeSerializer<>(EdibleAnyRecipe::new));
    public static final DeferredHolder<RecipeSerializer<?>, SimpleCraftingRecipeSerializer<LostAndFoundRecipe>> SNACK_RECIPE =
            SERIALIZERS.register(LostAndFound.SNACK_NAME, () -> new SimpleCraftingRecipeSerializer<LostAndFoundRecipe>(category -> new LostAndFoundRecipe(category, false)));
    public static final DeferredHolder<RecipeSerializer<?>, SimpleCraftingRecipeSerializer<LostAndFoundRecipe>> MEAL_RECIPE =
            SERIALIZERS.register(LostAndFound.MEAL_NAME, () -> new SimpleCraftingRecipeSerializer<LostAndFoundRecipe>(category -> new LostAndFoundRecipe(category, true)));

    private static boolean registered;

    private EdibleIntegration() {
    }

    public static void register(IEventBus modBus, ModContainer container) {
        if (!CompatToggles.enabled(TOGGLE)) {
            return;
        }
        container.registerConfig(ModConfig.Type.COMMON, EdibleConfig.SPEC, nadiendev.ThaumaturgeTechCompats.config.ConfigFiles.path(EdibleConfig.FILE_NAME));
        EdibleItems.register(modBus);
        LostAndFound.register(modBus);
        SERIALIZERS.register(modBus);
        modBus.addListener(EventPriority.LOWEST, RegisterEvent.class, EdibleEverything::register);
        registered = true;
    }

    public static void fillCreativeTab(CreativeModeTab.Output output) {
        if (!registered) {
            return;
        }
        EdibleEverything.copies().values().forEach(output::accept);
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
        generator.addProvider(event.includeClient(), new EdibleAssets(output));
        generator.addProvider(event.includeServer(), new EdibleContent(output));
    }
}
