package ovo.yiran.geotetraitem.core.mixins;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ovo.yiran.geotetraitem.gecko.GeoTetraItemRenderer;
import ovo.yiran.geotetraitem.item.IGeoRenderTetraItem;

@Mixin(ItemRenderer.class)
public class ItemRendererMixin {

    @Inject(method = "render",at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/PoseStack;translate(FFF)V"), cancellable = true)
    private void gti$render(ItemStack itemStack, ItemDisplayContext displayContext, boolean leftHand, PoseStack poseStack, MultiBufferSource buffer, int combinedLight, int combinedOverlay, BakedModel p_model, CallbackInfo ci){
        if(itemStack.getItem() instanceof IGeoRenderTetraItem<?> iGeoRenderTetraItem){
            poseStack.translate(-0.5F, -0.5F, -0.5F);
            for (GeoTetraItemRenderer<?> renderer : iGeoRenderTetraItem.geoRenderers(itemStack, Minecraft.getInstance().player)) {
                renderer.renderByItem(itemStack, displayContext, poseStack, buffer, combinedLight, combinedOverlay);
            }
            poseStack.popPose();
            ci.cancel();
        }
    }
}
