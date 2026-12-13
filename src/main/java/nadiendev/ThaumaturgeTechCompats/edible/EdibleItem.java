package nadiendev.ThaumaturgeTechCompats.edible;

import nadiendev.ThaumaturgeTechCompats.ThaumaturgeTechCompats;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.neoforged.fml.ModList;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

import java.text.DecimalFormat;
import java.util.List;
import java.util.function.Consumer;

public class EdibleItem extends Item {
    public static final String NAME_KEY = "item." + ThaumaturgeTechCompats.MOD_ID + ".edible";
    public static final String EATING_KEY = NAME_KEY + ".eating";
    public static final String EFFECT_KEY = NAME_KEY + ".effect";
    public static final String FOOD_KEY = NAME_KEY + ".food";
    public static final String FOOD_ONE_KEY = NAME_KEY + ".food_one";
    public static final String SATURATION_KEY = NAME_KEY + ".saturation";

    private static final String APPLESKIN = "appleskin";

    private final EdibleEntry entry;

    public EdibleItem(EdibleEntry entry, Properties properties) {
        super(properties);
        this.entry = entry;
    }

    @Override
    public Component getName(ItemStack stack) {
        Component original = BuiltInRegistries.ITEM.getOptional(entry.original())
                .map(item -> new ItemStack(item).getHoverName())
                .orElseGet(() -> Component.translatable(entry.original().toLanguageKey("item")));
        return Component.translatable(NAME_KEY, original);
    }

    /** Food value and effects with their seconds, since vanilla food tooltips show neither. */
    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay display,
                                Consumer<Component> tooltip, TooltipFlag flag) {
        FoodProperties food = stack.get(DataComponents.FOOD);
        if (food == null) {
            return;
        }
        // AppleSkin draws drumsticks and saturation itself
        if (!ModList.get().isLoaded(APPLESKIN)) {
            int drumsticks = food.nutrition() / 2;
            tooltip.accept((drumsticks == 1 ? Component.translatable(FOOD_ONE_KEY) : Component.translatable(FOOD_KEY, drumsticks))
                    .withStyle(ChatFormatting.GOLD));
            tooltip.accept(Component.translatable(SATURATION_KEY, new DecimalFormat("0.#").format(food.saturation()))
                    .withStyle(ChatFormatting.GOLD));
        }
        Consumable consumable = stack.get(DataComponents.CONSUMABLE);
        if (consumable == null) {
            return;
        }
        List<MobEffectInstance> effects = consumable.onConsumeEffects().stream()
                .filter(ApplyStatusEffectsConsumeEffect.class::isInstance)
                .flatMap(consume -> ((ApplyStatusEffectsConsumeEffect) consume).effects().stream())
                .toList();
        if (effects.isEmpty()) {
            return;
        }
        tooltip.accept(Component.translatable(EATING_KEY).withStyle(ChatFormatting.DARK_PURPLE));
        for (MobEffectInstance effect : effects) {
            MutableComponent name = Component.translatable(effect.getDescriptionId());
            if (effect.getAmplifier() > 0) {
                name = Component.translatable("potion.withAmplifier", name,
                        Component.translatable("potion.potency." + effect.getAmplifier()));
            }
            tooltip.accept(Component.translatable(EFFECT_KEY, name, effect.getDuration() / 20)
                    .withStyle(effect.getEffect().value().getCategory().getTooltipFormatting()));
        }
    }
}
