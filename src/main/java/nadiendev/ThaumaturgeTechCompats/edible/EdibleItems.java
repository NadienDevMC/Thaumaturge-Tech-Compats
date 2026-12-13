package nadiendev.ThaumaturgeTechCompats.edible;

import nadiendev.ThaumaturgeTechCompats.ThaumaturgeTechCompats;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.ArrayList;
import java.util.List;

public final class EdibleItems {
    private static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ThaumaturgeTechCompats.MOD_ID);
    private static final List<DeferredItem<Item>> REGISTERED = new ArrayList<>();

    private EdibleItems() {
    }

    public static void register(IEventBus modBus) {
        for (EdibleEntry entry : EdibleCatalog.entries()) {
            if (!entry.alwaysLoaded() && !ModList.get().isLoaded(entry.original().getNamespace())) {
                continue;
            }
            REGISTERED.add(ITEMS.register(entry.id(), () -> new EdibleItem(entry, new Item.Properties()
                    .stacksTo(entry.kind().stackSize())
                    .food(food(EdibleMeal.of(entry.original().toString()).with(entry.kind().effects(entry.tier())))))));
        }
        ITEMS.register(modBus);
    }

    public static List<Item> items() {
        List<Item> items = new ArrayList<>();
        for (DeferredItem<Item> holder : REGISTERED) {
            items.add(holder.get());
        }
        return items;
    }

    static FoodProperties food(EdibleMeal meal) {
        FoodProperties.Builder builder = new FoodProperties.Builder()
                .nutrition(meal.nutrition())
                // the builder takes a modifier: saturation = nutrition * modifier * 2
                .saturationModifier(meal.saturation() / (meal.nutrition() * 2))
                .alwaysEdible();
        for (MobEffectInstance effect : meal.effects()) {
            builder.effect(() -> new MobEffectInstance(effect), 1.0F);
        }
        return builder.build();
    }
}
