package nadiendev.ThaumaturgeTechCompats.edible;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;

/** Beds, banners, shulker boxes, heads, chests... are drawn in code: the copy is drawn as its original. */
public class EdibleRenderer extends BlockEntityWithoutLevelRenderer {
    private final Item original;

    public EdibleRenderer(Item original) {
        super(Minecraft.getInstance().getBlockEntityRenderDispatcher(), Minecraft.getInstance().getEntityModels());
        this.original = original;
    }

    @Override
    public void renderByItem(ItemStack stack, ItemDisplayContext context, PoseStack poseStack, MultiBufferSource buffer,
                             int packedLight, int packedOverlay) {
        ItemStack shown = new ItemStack(original);
        IClientItemExtensions.of(shown).getCustomRenderer().renderByItem(shown, context, poseStack, buffer, packedLight, packedOverlay);
    }
}
