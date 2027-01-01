package ovo.yiran.geotetraitem.gecko;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import se.mickelus.tetra.module.model.AbstractTextureModelData;
import software.bernie.geckolib.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;

public class ModularItemModel<T extends Item & GeoAnimatable> extends GeoModel<T> {
    private ResourceLocation modelPath;
    private ResourceLocation texturePath;
    private ResourceLocation animationsPath;

    public ModularItemModel(AbstractTextureModelData moduleModel) {
        modelPath = buildFormattedModelPath(moduleModel.getLocation());
        texturePath = buildFormattedTexturePath(moduleModel.getLocation());
        animationsPath = buildFormattedAnimationPath(moduleModel.getLocation());
    }

    @Override
    public ResourceLocation getModelResource(T t) {
        return modelPath;
    }

    @Override
    public ResourceLocation getTextureResource(T t) {
        return texturePath;
    }

    @Override
    public ResourceLocation getAnimationResource(T t) {
        return animationsPath;
    }

    public ResourceLocation buildFormattedModelPath(ResourceLocation basePath) {
        return ResourceLocation.fromNamespaceAndPath(basePath.getNamespace(), "geo/" + basePath.getPath() + ".geo.json");
    }

    public ResourceLocation buildFormattedAnimationPath(ResourceLocation basePath) {
        return ResourceLocation.fromNamespaceAndPath(basePath.getNamespace(), "animations/" + basePath.getPath() + ".animation.json");
    }

    public ResourceLocation buildFormattedTexturePath(ResourceLocation basePath) {
        return ResourceLocation.fromNamespaceAndPath(basePath.getNamespace(), "textures/" + basePath.getPath() + ".png");
    }

}
