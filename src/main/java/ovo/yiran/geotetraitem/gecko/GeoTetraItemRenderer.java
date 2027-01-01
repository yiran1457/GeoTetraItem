package ovo.yiran.geotetraitem.gecko;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import ovo.yiran.geotetraitem.GeoTetraItem;
import ovo.yiran.geotetraitem.item.IGeoRenderTetraItem;
import se.mickelus.tetra.module.model.AbstractTextureModelData;
import software.bernie.geckolib.animatable.GeoAnimatable;
import software.bernie.geckolib.animatable.client.GeoRenderProvider;
import software.bernie.geckolib.renderer.GeoItemRenderer;
import software.bernie.geckolib.util.Color;

@EventBusSubscriber(modid = GeoTetraItem.MODID, value = Dist.CLIENT)
public class GeoTetraItemRenderer<T extends Item & GeoAnimatable> extends GeoItemRenderer<T> {
    public Color color;

    public GeoTetraItemRenderer(AbstractTextureModelData moduleModel) {
        super(new ModularItemModel<>(moduleModel));
        color = new Color((moduleModel.getTint().getRaw() & 0x00FFFFFF) | 0xFF000000);
    }

    @Override
    public Color getRenderColor(T animatable, float partialTick, int packedLight) {
        return color;
    }

    @SubscribeEvent
    public static void registerClientExtensions(RegisterClientExtensionsEvent event) {
        for (Item item : BuiltInRegistries.ITEM) {
            if (item instanceof IGeoRenderTetraItem<?> && !event.isItemRegistered(item)) {
                event.registerItem(Renderer.INSTANCE, item);
            }
        }
    }

    public static class Renderer extends BlockEntityWithoutLevelRenderer implements IClientItemExtensions, GeoRenderProvider {
        public static final Renderer INSTANCE = new Renderer();

        private Renderer() {
            super(Minecraft.getInstance().getBlockEntityRenderDispatcher(), Minecraft.getInstance().getEntityModels());
        }

        @Override
        public BlockEntityWithoutLevelRenderer getCustomRenderer() {
            return this;
        }

        @Override
        public BlockEntityWithoutLevelRenderer getGeoItemRenderer() {
            return this;
        }

        @Override
        public void renderByItem(ItemStack itemStack, ItemDisplayContext displayContext, PoseStack poseStack, MultiBufferSource buffer, int combinedLight, int combinedOverlay) {
            IGeoRenderTetraItem<?> item = (IGeoRenderTetraItem<?>) itemStack.getItem();
            for (GeoTetraItemRenderer<?> renderer : item.geoRenderers(itemStack, Minecraft.getInstance().player)) {
                renderer.renderByItem(itemStack, displayContext, poseStack, buffer, combinedLight, combinedOverlay);
            }
        }
    }
}
