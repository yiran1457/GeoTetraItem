package ovo.yiran.geotetraitem.gecko;

import net.minecraft.world.item.Item;
import se.mickelus.tetra.module.data.ModuleModel;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.core.object.Color;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class GeoTetraItemRenderer<T extends Item & GeoAnimatable> extends GeoItemRenderer<T> {
    public Color color;

    public GeoTetraItemRenderer(ModuleModel moduleModel) {
        super(new ModularItemModel<>(moduleModel));
        color = new Color((moduleModel.tint & 0x00FFFFFF) | 0xFF000000);
    }

    @Override
    public Color getRenderColor(Item animatable, float partialTick, int packedLight) {
        return color;
    }

}
