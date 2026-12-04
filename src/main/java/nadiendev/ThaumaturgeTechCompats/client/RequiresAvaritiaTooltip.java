package nadiendev.ThaumaturgeTechCompats.client;

import nadiendev.ThaumaturgeTechCompats.ThaumaturgeTechCompats;
import nadiendev.ThaumaturgeTechCompats.config.AvaritiaContent;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;

@EventBusSubscriber(modid = ThaumaturgeTechCompats.MOD_ID, value = Dist.CLIENT)
public final class RequiresAvaritiaTooltip {
    private RequiresAvaritiaTooltip() {
    }

    @SubscribeEvent
    public static void onTooltip(ItemTooltipEvent event) {
        if (AvaritiaContent.showsRequirement(event.getItemStack())) {
            event.getToolTip().add(Component.translatableWithFallback("tooltip.thaumaturgetechcompats.requires_avaritia", "Requires Re:Avaritia")
                    .withStyle(ChatFormatting.RED));
        }
    }
}
