package nadiendev.ThaumaturgeTechCompats.edible;

import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;

/** One shapeless recipe for all the generated copies: original item + sugar. */
public class EdibleAnyRecipe extends CustomRecipe {
    public EdibleAnyRecipe(CraftingBookCategory category) {
        super(category);
    }

    @Override
    public boolean matches(CraftingInput input, Level level) {
        return !result(input).isEmpty();
    }

    @Override
    public ItemStack assemble(CraftingInput input, HolderLookup.Provider registries) {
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
        if (!sugar && other.isEmpty()) {
            return ItemStack.EMPTY;
        }
        Item copy = sugar ? EdibleEverything.copies().get(other.getItem()) : null;
        return copy == null ? ItemStack.EMPTY : new ItemStack(copy);
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return width * height >= 2;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return EdibleIntegration.ANY_RECIPE.get();
    }
}
