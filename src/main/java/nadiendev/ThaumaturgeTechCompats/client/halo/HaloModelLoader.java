package nadiendev.ThaumaturgeTechCompats.client.halo;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import nadiendev.ThaumaturgeTechCompats.ThaumaturgeTechCompats;
import net.minecraft.client.resources.model.Material;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.inventory.InventoryMenu;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.neoforged.neoforge.client.model.geometry.IGeometryLoader;

@EventBusSubscriber(modid = ThaumaturgeTechCompats.MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class HaloModelLoader implements IGeometryLoader<HaloGeometry> {
    @SubscribeEvent
    public static void register(ModelEvent.RegisterGeometryLoaders event) {
        event.register(ThaumaturgeTechCompats.id("halo"), new HaloModelLoader());
    }

    @Override
    public HaloGeometry read(JsonObject json, JsonDeserializationContext context) {
        JsonObject halo = GsonHelper.getAsJsonObject(json, "halo");
        ResourceLocation texture = ResourceLocation.parse(GsonHelper.getAsString(GsonHelper.getAsJsonObject(json, "textures"), "halo"));
        return new HaloGeometry(new Material(InventoryMenu.BLOCK_ATLAS, texture), GsonHelper.getAsInt(halo, "color"), GsonHelper.getAsInt(halo, "size"));
    }
}
