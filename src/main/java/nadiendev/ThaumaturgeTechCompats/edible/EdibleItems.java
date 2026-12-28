package nadiendev.ThaumaturgeTechCompats.edible;

import nadiendev.ThaumaturgeTechCompats.ThaumaturgeTechCompats;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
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
            EdibleMeal meal = EdibleMeal.of(entry.original().toString()).with(entry.kind().effects(entry.tier()));
            REGISTERED.add(ITEMS.registerItem(entry.id(), properties -> {
                properties.stacksTo(entry.kind().stackSize()).food(food(meal), consumable(meal.effects()));
                if (entry.sharesModel()) {
                    // Drawn by code in vanilla (the chest): the copy uses the item definition of the original
                    properties.component(DataComponents.ITEM_MODEL, entry.original());
                }
                return new EdibleItem(entry, properties);
            }));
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

    /** FoodProperties takes saturation points, not the modifier of the old builder. */
    static FoodProperties food(EdibleMeal meal) {
        return new FoodProperties(meal.nutrition(), meal.saturation(), true);
    }

    static Consumable consumable(List<MobEffectInstance> effects) {
        Consumable base = Consumables.DEFAULT_FOOD;
        return new Consumable(base.consumeSeconds(), base.animation(), base.sound(), base.hasConsumeParticles(),
                List.of(new ApplyStatusEffectsConsumeEffect(effects, 1.0F)));
    }
}
