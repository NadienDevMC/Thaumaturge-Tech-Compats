package nadiendev.ThaumaturgeTechCompats.edible;

import nadiendev.ThaumaturgeTechCompats.ThaumaturgeTechCompats;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ConsumeEffect;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;

/**
 * Lost and Found: three edible items and an edible chest crafted into a snack (quick, small) or, with a bowl, into a meal
 * (slower to eat, fills much more, longer effects, gives the bowl back). Like a suspicious stew made of lost items.
 * The food and its effects are stored in the food and consumable components of each stack; the contents component only
 * lists the items.
 */
public final class LostAndFound {
    public static final String SNACK_NAME = "lost_and_found_snack";
    public static final String MEAL_NAME = "lost_and_found_meal";

    /** Eating time in seconds: the snack is fast (vanilla dried kelp), the meal is slower than a stew (1.6 s). */
    public static final float SNACK_EAT_SECONDS = 0.8F;
    public static final float MEAL_EAT_SECONDS = 2.4F;

    private static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ThaumaturgeTechCompats.MOD_ID);
    private static final DeferredRegister.DataComponents COMPONENTS = DeferredRegister.createDataComponents(Registries.DATA_COMPONENT_TYPE, ThaumaturgeTechCompats.MOD_ID);

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<LostAndFoundContents>> CONTENTS =
            COMPONENTS.registerComponentType("lost_and_found_contents",
                    builder -> builder.persistent(LostAndFoundContents.CODEC).networkSynchronized(LostAndFoundContents.STREAM_CODEC));

    public static final DeferredItem<Item> SNACK = ITEMS.registerItem(SNACK_NAME,
            properties -> new LostAndFoundItem(properties.stacksTo(16)
                    .food(food(2, 1.0F), consumable(false, List.of()))));
    public static final DeferredItem<Item> MEAL = ITEMS.registerItem(MEAL_NAME,
            properties -> new LostAndFoundItem(properties.stacksTo(1).usingConvertsTo(Items.BOWL)
                    .food(food(6, 6.0F), consumable(true, List.of()))));

    private LostAndFound() {
    }

    public static void register(IEventBus modBus) {
        COMPONENTS.register(modBus);
        ITEMS.register(modBus);
    }

    public static List<Item> items() {
        return List.of(SNACK.get(), MEAL.get());
    }

    /** Always edible, like a suspicious stew. */
    static FoodProperties food(int nutrition, float saturation) {
        return new FoodProperties(nutrition, saturation, true);
    }

    /** The snack is eaten fast and the meal slowly; the effects are the ones of the ingredients. */
    static Consumable consumable(boolean meal, List<ConsumeEffect> effects) {
        Consumable base = Consumables.DEFAULT_FOOD;
        return new Consumable(meal ? MEAL_EAT_SECONDS : SNACK_EAT_SECONDS, base.animation(), base.sound(),
                base.hasConsumeParticles(), effects);
    }
}
