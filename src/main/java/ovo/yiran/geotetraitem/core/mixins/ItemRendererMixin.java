package ovo.yiran.geotetraitem.core.mixins;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ItemModelShaper;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.client.ForgeHooksClient;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ovo.yiran.geotetraitem.gecko.GeoTetraItemRenderer;
import ovo.yiran.geotetraitem.item.BaseGeoModularItem;
import ovo.yiran.geotetraitem.item.IGeoRenderTetraItem;
import software.bernie.geckolib.renderer.GeoItemRenderer;

@Mixin(ItemRenderer.class)
public class ItemRendererMixin {
    @Shadow @Final private ItemModelShaper itemModelShaper;

    @Shadow @Final private static ModelResourceLocation TRIDENT_MODEL;

    @Shadow @Final private static ModelResourceLocation SPYGLASS_MODEL;

    @Inject(method = "render",at = @At("HEAD"), cancellable = true)
    private void gti$render(ItemStack itemStack, ItemDisplayContext displayContext, boolean leftHand, PoseStack poseStack, MultiBufferSource buffer, int combinedLight, int combinedOverlay, BakedModel p_model, CallbackInfo ci){
        if(itemStack.getItem() instanceof IGeoRenderTetraItem<?> iGeoRenderTetraItem){
            for (GeoTetraItemRenderer<?> renderer : iGeoRenderTetraItem.geoRenderers(itemStack, Minecraft.getInstance().player)) {
                poseStack.pushPose();
                boolean flag = displayContext == ItemDisplayContext.GUI || displayContext == ItemDisplayContext.GROUND || displayContext == ItemDisplayContext.FIXED;
                if (flag) {
                    if (itemStack.is(Items.TRIDENT)) {
                        p_model = this.itemModelShaper.getModelManager().getModel(TRIDENT_MODEL);
                    } else if (itemStack.is(Items.SPYGLASS)) {
                        p_model = this.itemModelShaper.getModelManager().getModel(SPYGLASS_MODEL);
                    }
                }

                p_model = ForgeHooksClient.handleCameraTransforms(poseStack, p_model, displayContext, leftHand);
                poseStack.translate(-0.5F, -0.5F, -0.5F);

                renderer.renderByItem(itemStack, displayContext, poseStack, buffer, combinedLight, combinedOverlay);
                poseStack.popPose();
            }
            ci.cancel();
        }
    }
}
