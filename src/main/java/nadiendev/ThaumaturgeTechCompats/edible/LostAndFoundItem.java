package nadiendev.ThaumaturgeTechCompats.edible;

import nadiendev.ThaumaturgeTechCompats.ThaumaturgeTechCompats;
import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;

import java.util.function.Consumer;

/** Lost and Found snack or meal: the food and the effects are on each stack, made by {@link LostAndFoundRecipe}. */
public class LostAndFoundItem extends Item {
    public static final String CONTENTS_KEY = "item." + ThaumaturgeTechCompats.MOD_ID + ".lost_and_found.contents";

    public LostAndFoundItem(Properties properties) {
        super(properties);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay display,
                                Consumer<Component> tooltip, TooltipFlag flag) {
        LostAndFoundContents contents = stack.get(LostAndFound.CONTENTS.get());
        if (contents != null && !contents.items().isEmpty()) {
            tooltip.accept(Component.translatable(CONTENTS_KEY).withStyle(ChatFormatting.GRAY));
            for (Identifier id : contents.items()) {
                tooltip.accept(Component.literal("- ").append(name(id)).withStyle(ChatFormatting.DARK_GRAY));
            }
        }
        EdibleItem.appendFood(stack, tooltip);
    }

    private static Component name(Identifier id) {
        return BuiltInRegistries.ITEM.getOptional(id)
                .map(item -> new ItemStack(item).getHoverName())
                .orElseGet(() -> Component.translatable(id.toLanguageKey("item")));
    }
}
