package ovo.yiran.geotetraitem.item;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import ovo.yiran.geotetraitem.gecko.GeoTetraItemRenderer;
import se.mickelus.tetra.items.modular.ItemModularHandheld;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.List;
import java.util.concurrent.TimeUnit;

public class BaseGeoModularItem extends ItemModularHandheld implements IGeoRenderTetraItem<BaseGeoModularItem> {
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    public Cache<String, List<GeoTetraItemRenderer<BaseGeoModularItem>>> rendererCache = CacheBuilder.newBuilder().maximumSize(1000L).expireAfterWrite(10L, TimeUnit.MINUTES).build();

    public BaseGeoModularItem() {
        super((new Properties()).stacksTo(1).fireResistant());
    }

    public void updateConfig(int honeBase, int honeIntegrityMultiplier) {
        this.honeBase = honeBase;
        this.honeIntegrityMultiplier = honeIntegrityMultiplier;
    }


    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllerRegistrar) {

    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }

    @Override
    public Cache<String, List<GeoTetraItemRenderer<BaseGeoModularItem>>> getRendererCache() {
        return rendererCache;
    }
}
