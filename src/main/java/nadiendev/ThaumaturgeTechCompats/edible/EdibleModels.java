package nadiendev.ThaumaturgeTechCompats.edible;

import nadiendev.ThaumaturgeTechCompats.ThaumaturgeTechCompats;
import net.minecraft.client.color.item.ItemColors;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;

/** The generated copies look like their originals. */
@EventBusSubscriber(modid = ThaumaturgeTechCompats.MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class EdibleModels {
    private EdibleModels() {
    }

    @SubscribeEvent
    public static void onBaked(ModelEvent.ModifyBakingResult event) {
        EdibleEverything.copies().forEach((original, copy) -> {
            BakedModel model = event.getModels().get(inventory(original));
            if (model != null) {
                event.getModels().put(inventory(copy), model);
            }
        });
    }

    /** Tinted originals (spawn eggs, leaves, potions...) keep their color. */
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onItemColors(RegisterColorHandlersEvent.Item event) {
        ItemColors colors = event.getItemColors();
        EdibleEverything.copies().forEach((original, copy) ->
                event.register((stack, tint) -> colors.getColor(new ItemStack(original), tint), copy));
    }

    @SubscribeEvent
    public static void onClientExtensions(RegisterClientExtensionsEvent event) {
        EdibleEverything.copies().forEach((original, copy) -> event.registerItem(new IClientItemExtensions() {
            private BlockEntityWithoutLevelRenderer renderer;

            @Override
            public BlockEntityWithoutLevelRenderer getCustomRenderer() {
                if (renderer == null) {
                    renderer = new EdibleRenderer(original);
                }
                return renderer;
            }
        }, copy));
        // The chest of the catalog is drawn in code too, but it is not one of the generated copies
        Item chest = BuiltInRegistries.ITEM.get(EdibleCatalog.CHEST);
        Item chestCopy = BuiltInRegistries.ITEM.get(ThaumaturgeTechCompats.id("edible_" + EdibleCatalog.CHEST.getPath()));
        if (chest != Items.AIR && chestCopy != Items.AIR) {
            event.registerItem(new IClientItemExtensions() {
                private BlockEntityWithoutLevelRenderer renderer;

                @Override
                public BlockEntityWithoutLevelRenderer getCustomRenderer() {
                    if (renderer == null) {
                        renderer = new EdibleRenderer(chest);
                    }
                    return renderer;
                }
            }, chestCopy);
        }
    }

    private static ModelResourceLocation inventory(Item item) {
        return ModelResourceLocation.inventory(BuiltInRegistries.ITEM.getKey(item));
    }
}
