package nadiendev.ThaumaturgeTechCompats.edible;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import net.minecraft.world.item.consume_effects.ConsumeEffect;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Three edible items and an edible chest, in any slot, make a Lost and Found snack; with a bowl as well, a Lost and Found meal.
 * The result does not depend on the slots: the ingredients are sorted by id first.
 * <p>
 * Nutrition and saturation are added with a cap. Effects are merged: when two ingredients give the same effect the higher
 * level stays and the durations are added, up to a cap. The meal fills more, lasts twice as long and gives the bowl back.
 */
public class LostAndFoundRecipe extends CustomRecipe {
    /** Snack: half of the food of the three items (2..8 points) and the effects as they add up, at most 3 minutes. */
    private static final int SNACK_MIN_NUTRITION = 2;
    private static final int SNACK_MAX_NUTRITION = 8;
    private static final float SNACK_MAX_SATURATION = 8.0F;
    private static final int SNACK_MAX_TICKS = 3 * 60 * 20;
    /** Meal: all the food of the three items plus a bowl's worth (6 points), at most a full bar, with doubled effects up to 6 minutes. */
    private static final int MEAL_BASE_NUTRITION = 6;
    private static final float MEAL_BASE_SATURATION = 6.0F;
    private static final int MEAL_MAX_NUTRITION = 20;
    private static final float MEAL_MAX_SATURATION = 20.0F;
    private static final int MEAL_DURATION_FACTOR = 2;
    private static final int MEAL_MAX_TICKS = 6 * 60 * 20;
    /** Level V: no stack of modded items may make an effect absurd. */
    private static final int MAX_AMPLIFIER = 4;

    private static final Comparator<ItemStack> BY_ID = Comparator.comparing(stack -> BuiltInRegistries.ITEM.getKey(stack.getItem()));

    private static final LostAndFoundRecipe SNACK = new LostAndFoundRecipe(false);
    private static final LostAndFoundRecipe MEAL = new LostAndFoundRecipe(true);

    public static final RecipeSerializer<LostAndFoundRecipe> SNACK_SERIALIZER =
            new RecipeSerializer<>(MapCodec.unit(SNACK), StreamCodec.unit(SNACK));
    public static final RecipeSerializer<LostAndFoundRecipe> MEAL_SERIALIZER =
            new RecipeSerializer<>(MapCodec.unit(MEAL), StreamCodec.unit(MEAL));

    private final boolean meal;

    private LostAndFoundRecipe(boolean meal) {
        this.meal = meal;
    }

    @Override
    public boolean matches(CraftingInput input, Level level) {
        return pick(input) != null;
    }

    @Override
    public ItemStack assemble(CraftingInput input) {
        List<ItemStack> three = pick(input);
        if (three == null) {
            return ItemStack.EMPTY;
        }
        int nutrition = 0;
        float saturation = 0;
        Map<Holder<MobEffect>, Merged> merged = new LinkedHashMap<>();
        List<Identifier> ids = new ArrayList<>();
        for (ItemStack stack : three) {
            ids.add(BuiltInRegistries.ITEM.getKey(stack.getItem()));
            FoodProperties food = stack.get(DataComponents.FOOD);
            if (food != null) {
                nutrition += food.nutrition();
                saturation += food.saturation();
            }
            Consumable consumable = stack.get(DataComponents.CONSUMABLE);
            if (consumable == null) {
                continue;
            }
            for (ConsumeEffect consume : consumable.onConsumeEffects()) {
                if (consume instanceof ApplyStatusEffectsConsumeEffect apply) {
                    for (MobEffectInstance effect : apply.effects()) {
                        merged.computeIfAbsent(effect.getEffect(), Merged::new).add(effect, apply.probability());
                    }
                }
            }
        }
        List<ConsumeEffect> effects = new ArrayList<>();
        for (Merged one : merged.values()) {
            effects.add(new ApplyStatusEffectsConsumeEffect(one.build(meal), one.probability));
        }
        ItemStack result = new ItemStack(meal ? LostAndFound.MEAL.get() : LostAndFound.SNACK.get());
        if (meal) {
            result.set(DataComponents.FOOD, LostAndFound.food(Math.min(MEAL_MAX_NUTRITION, nutrition + MEAL_BASE_NUTRITION),
                    Math.min(MEAL_MAX_SATURATION, saturation + MEAL_BASE_SATURATION)));
        } else {
            result.set(DataComponents.FOOD, LostAndFound.food(clamp(Math.round(nutrition / 2.0F), SNACK_MIN_NUTRITION, SNACK_MAX_NUTRITION),
                    Math.min(SNACK_MAX_SATURATION, Math.max(1.0F, saturation / 2.0F))));
        }
        result.set(DataComponents.CONSUMABLE, LostAndFound.consumable(meal, effects));
        result.set(LostAndFound.CONTENTS.get(), new LostAndFoundContents(ids));
        return result;
    }

    /**
     * The three edible items of the grid, sorted by id, or null if the grid is not a Lost and Found: it must hold exactly
     * the three items, an edible chest (the first one by id when there are more) and, for the meal, one bowl.
     */
    private List<ItemStack> pick(CraftingInput input) {
        if (input.ingredientCount() != (meal ? 5 : 4)) {
            return null;
        }
        List<ItemStack> edibles = new ArrayList<>();
        boolean bowl = false;
        for (ItemStack stack : input.items()) {
            if (stack.isEmpty()) {
                continue;
            }
            if (meal && !bowl && stack.is(Items.BOWL)) {
                bowl = true;
            } else if (isEdible(stack)) {
                edibles.add(stack);
            } else {
                return null;
            }
        }
        if (meal && !bowl || edibles.size() != 4) {
            return null;
        }
        edibles.sort(BY_ID);
        for (int i = 0; i < edibles.size(); i++) {
            if (isEdibleChest(edibles.get(i))) {
                edibles.remove(i);
                return edibles;
            }
        }
        return null;
    }

    /** Anything that is food and can be eaten, the mod's edible items included; a Lost and Found itself is not allowed. */
    private static boolean isEdible(ItemStack stack) {
        return !(stack.getItem() instanceof LostAndFoundItem) && stack.has(DataComponents.FOOD) && stack.has(DataComponents.CONSUMABLE);
    }

    private static boolean isEdibleChest(ItemStack stack) {
        return stack.getItem() instanceof EdibleItem edible && edible.entry().original().equals(EdibleCatalog.CHEST);
    }

    private static int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }

    @Override
    public RecipeSerializer<? extends CustomRecipe> getSerializer() {
        return meal ? MEAL_SERIALIZER : SNACK_SERIALIZER;
    }

    /** One effect as it adds up over the ingredients. */
    private static final class Merged {
        private final Holder<MobEffect> effect;
        private int amplifier;
        private long duration;
        private float probability;
        /** Instant and endless effects are kept as they are: adding their time would mean nothing. */
        private boolean fixed;
        private int fixedDuration;

        private Merged(Holder<MobEffect> effect) {
            this.effect = effect;
        }

        private void add(MobEffectInstance instance, float chance) {
            amplifier = Math.max(amplifier, instance.getAmplifier());
            probability = Math.max(probability, chance);
            if (effect.value().isInstantenous() || instance.isInfiniteDuration()) {
                fixed = true;
                fixedDuration = instance.getDuration();
            } else {
                duration += instance.getDuration();
            }
        }

        private MobEffectInstance build(boolean meal) {
            int level = Math.min(amplifier, MAX_AMPLIFIER);
            if (fixed) {
                return new MobEffectInstance(effect, fixedDuration, level);
            }
            long ticks = meal ? Math.min(duration * MEAL_DURATION_FACTOR, MEAL_MAX_TICKS) : Math.min(duration, SNACK_MAX_TICKS);
            return new MobEffectInstance(effect, (int) ticks, level);
        }
    }
}
