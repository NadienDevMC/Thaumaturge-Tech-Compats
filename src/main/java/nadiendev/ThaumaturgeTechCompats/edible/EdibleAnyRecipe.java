package nadiendev.ThaumaturgeTechCompats.edible;

import com.mojang.serialization.MapCodec;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;

/** One shapeless recipe for all the generated copies: original item + sugar. */
public class EdibleAnyRecipe extends CustomRecipe {
    private static final EdibleAnyRecipe INSTANCE = new EdibleAnyRecipe();

    public static final RecipeSerializer<EdibleAnyRecipe> SERIALIZER =
            new RecipeSerializer<>(MapCodec.unit(INSTANCE), StreamCodec.unit(INSTANCE));

    @Override
    public boolean matches(CraftingInput input, Level level) {
        return !result(input).isEmpty();
    }

    @Override
    public ItemStack assemble(CraftingInput input) {
        return result(input);
    }

    private static ItemStack result(CraftingInput input) {
        if (input.ingredientCount() != 2) {
            return ItemStack.EMPTY;
        }
        boolean sugar = false;
        ItemStack other = ItemStack.EMPTY;
        for (ItemStack stack : input.items()) {
            if (stack.isEmpty()) {
                continue;
            }
            if (!sugar && stack.is(Items.SUGAR)) {
                sugar = true;
            } else {
                other = stack;
            }
        }
        Item copy = sugar && !other.isEmpty() ? EdibleEverything.copyOf(other.getItem()) : null;
        return copy == null ? ItemStack.EMPTY : new ItemStack(copy);
    }

    @Override
    public RecipeSerializer<? extends CustomRecipe> getSerializer() {
        return SERIALIZER;
    }
}
