package nadiendev.ThaumaturgeTechCompats.edible;

import nadiendev.ThaumaturgeTechCompats.ThaumaturgeTechCompats;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;
import java.util.Optional;

/**
 * Lost and Found: three edible items and an edible chest crafted into a snack (quick, small) or, with a bowl, into a meal
 * (slower to eat, fills much more, longer effects, gives the bowl back). Like a suspicious stew made of lost items.
 * The food and its effects are stored in the vanilla food component of each stack; the contents component only lists the items.
 */
public final class LostAndFound {
    public static final String SNACK_NAME = "lost_and_found_snack";
    public static final String MEAL_NAME = "lost_and_found_meal";

    /** Eating time in seconds: the snack is fast (vanilla dried kelp), the meal is slower than a stew (1.6 s). */
    public static final float SNACK_EAT_SECONDS = 0.8F;
    public static final float MEAL_EAT_SECONDS = 2.4F;

    private static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ThaumaturgeTechCompats.MOD_ID);
    private static final DeferredRegister.DataComponents COMPONENTS = DeferredRegister.createDataComponents(ThaumaturgeTechCompats.MOD_ID);

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<LostAndFoundContents>> CONTENTS =
            COMPONENTS.registerComponentType("lost_and_found_contents",
                    builder -> builder.persistent(LostAndFoundContents.CODEC).networkSynchronized(LostAndFoundContents.STREAM_CODEC));

    public static final DeferredItem<Item> SNACK = ITEMS.register(SNACK_NAME,
            () -> new LostAndFoundItem(new Item.Properties().stacksTo(16).food(food(false, 2, 1.0F, List.of()))));
    public static final DeferredItem<Item> MEAL = ITEMS.register(MEAL_NAME,
            () -> new LostAndFoundItem(new Item.Properties().stacksTo(1).food(food(true, 6, 6.0F, List.of()))));

    private LostAndFound() {
    }

    public static void register(IEventBus modBus) {
        COMPONENTS.register(modBus);
        ITEMS.register(modBus);
    }

    public static List<Item> items() {
        return List.of(SNACK.get(), MEAL.get());
    }

    /** The food of a snack or a meal. Always edible, like a suspicious stew; the meal gives the bowl back. */
    static FoodProperties food(boolean meal, int nutrition, float saturation, List<FoodProperties.PossibleEffect> effects) {
        return new FoodProperties(nutrition, saturation, true, meal ? MEAL_EAT_SECONDS : SNACK_EAT_SECONDS,
                meal ? Optional.of(new ItemStack(Items.BOWL)) : Optional.empty(), effects);
    }
}
