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

import java.text.DecimalFormat;
import java.util.List;

public class EdibleItem extends Item {
    public static final String NAME_KEY = "item." + ThaumaturgeTechCompats.MOD_ID + ".edible";
    public static final String EATING_KEY = NAME_KEY + ".eating";
    public static final String EFFECT_KEY = NAME_KEY + ".effect";
    public static final String FOOD_KEY = NAME_KEY + ".food";
    public static final String FOOD_ONE_KEY = NAME_KEY + ".food_one";
    public static final String SATURATION_KEY = NAME_KEY + ".saturation";

    private static final String APPLESKIN = "appleskin";

    /** One format per thread: DecimalFormat is not thread safe and the tooltip can be built off the render thread (JEI, EMI). */
    private static final ThreadLocal<DecimalFormat> SATURATION_FORMAT = ThreadLocal.withInitial(() -> new DecimalFormat("0.#"));

    private final EdibleEntry entry;
    /** The name of the item this one copies. It is a translatable component, so it follows the language; it is only built once. */
    private volatile Component name;

    public EdibleItem(EdibleEntry entry, Properties properties) {
        super(properties);
        this.entry = entry;
    }

    @Override
    public Component getName(ItemStack stack) {
        Component cached = name;
        if (cached == null) {
            Component original = BuiltInRegistries.ITEM.getOptional(entry.original())
                    .map(item -> new ItemStack(item).getHoverName())
                    .orElseGet(() -> Component.translatable(entry.original().toLanguageKey("item")));
            cached = Component.translatable(NAME_KEY, original);
            name = cached;
        }
        return cached;
    }

    /** The item this one copies. */
    public EdibleEntry entry() {
        return entry;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        appendFood(stack, tooltip);
    }

    /** Food value and effects with their seconds, since vanilla food tooltips show neither. Shared with the Lost and Found items. */
    static void appendFood(ItemStack stack, List<Component> tooltip) {
        FoodProperties food = stack.get(DataComponents.FOOD);
        if (food == null) {
            return;
        }
        // AppleSkin draws drumsticks and saturation itself
        if (!ModList.get().isLoaded(APPLESKIN)) {
            int drumsticks = food.nutrition() / 2;
            tooltip.add((drumsticks == 1 ? Component.translatable(FOOD_ONE_KEY) : Component.translatable(FOOD_KEY, drumsticks))
                    .withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable(SATURATION_KEY, SATURATION_FORMAT.get().format(food.saturation()))
                    .withStyle(ChatFormatting.GOLD));
        }
        if (food.effects().isEmpty()) {
            return;
        }
        tooltip.add(Component.translatable(EATING_KEY).withStyle(ChatFormatting.DARK_PURPLE));
        for (FoodProperties.PossibleEffect possible : food.effects()) {
            MobEffectInstance effect = possible.effect();
            MutableComponent name = Component.translatable(effect.getDescriptionId());
            if (effect.getAmplifier() > 0) {
                name = Component.translatable("potion.withAmplifier", name,
                        Component.translatable("potion.potency." + effect.getAmplifier()));
            }
            tooltip.add(Component.translatable(EFFECT_KEY, name, effect.getDuration() / 20)
                    .withStyle(effect.getEffect().value().getCategory().getTooltipFormatting()));
        }
    }
}
