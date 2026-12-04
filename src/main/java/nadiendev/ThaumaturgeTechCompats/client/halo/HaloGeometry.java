package nadiendev.ThaumaturgeTechCompats.client.halo;

import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.BlockElement;
import net.minecraft.client.renderer.block.model.BlockElementFace;
import net.minecraft.client.renderer.block.model.BlockFaceUV;
import net.minecraft.client.renderer.block.model.ItemOverrides;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.Material;
import net.minecraft.client.resources.model.ModelBaker;
import net.minecraft.client.resources.model.ModelState;
import net.minecraft.core.Direction;
import net.neoforged.neoforge.client.model.geometry.IGeometryBakingContext;
import net.neoforged.neoforge.client.model.geometry.IUnbakedGeometry;
import net.neoforged.neoforge.client.model.geometry.UnbakedGeometryHelper;
import net.neoforged.neoforge.client.model.QuadTransformers;
import org.joml.Vector3f;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/** The layers of a generated item plus a tinted square behind it, drawn only in inventories. */
public record HaloGeometry(Material texture, int color, int size) implements IUnbakedGeometry<HaloGeometry> {
    @Override
    public BakedModel bake(IGeometryBakingContext context, ModelBaker baker, Function<Material, TextureAtlasSprite> sprites,
                           ModelState state, ItemOverrides overrides) {
        List<BakedQuad> item = new ArrayList<>();
        TextureAtlasSprite particle = null;
        for (int layer = 0; context.hasMaterial("layer" + layer); layer++) {
            TextureAtlasSprite sprite = sprites.apply(context.getMaterial("layer" + layer));
            if (particle == null) {
                particle = sprite;
            }
            List<BlockElement> elements = UnbakedGeometryHelper.createUnbakedItemElements(layer, sprite);
            item.addAll(UnbakedGeometryHelper.bakeElements(elements, material -> sprite, state));
        }

        TextureAtlasSprite haloSprite = sprites.apply(texture);
        BlockElementFace face = new BlockElementFace(null, -1, "halo", new BlockFaceUV(new float[]{0, 0, 16, 16}, 0));
        BlockElement square = new BlockElement(new Vector3f(-size, -size, 7.4F), new Vector3f(16 + size, 16 + size, 7.4F),
                Map.of(Direction.SOUTH, face), null, false);
        List<BakedQuad> halo = QuadTransformers.applyingColor(color)
                .andThen(QuadTransformers.settingMaxEmissivity())
                .process(UnbakedGeometryHelper.bakeElements(List.of(square), material -> haloSprite, state));

        return new HaloBakedModel(item, halo, particle == null ? haloSprite : particle, context.getTransforms(), overrides);
    }
}
