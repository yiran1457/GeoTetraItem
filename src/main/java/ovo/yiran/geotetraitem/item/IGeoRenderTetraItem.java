package ovo.yiran.geotetraitem.item;

import com.google.common.cache.Cache;
import com.google.common.collect.ImmutableList;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import ovo.yiran.geotetraitem.gecko.GeoTetraItemRenderer;
import se.mickelus.tetra.items.modular.IModularItem;
import se.mickelus.tetra.module.ItemModule;
import se.mickelus.tetra.module.model.AbstractTextureModelData;
import se.mickelus.tetra.module.model.IModuleModel;
import software.bernie.geckolib.animatable.GeoAnimatable;
import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.animatable.client.GeoRenderProvider;

import javax.annotation.Nullable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.stream.Collectors;

public interface IGeoRenderTetraItem<T extends Item & GeoAnimatable> extends IModularItem , GeoItem {

    Cache<String, List<GeoTetraItemRenderer<T>>> getRendererCache();

    @Override
    default void createGeoRenderer(Consumer<GeoRenderProvider> consumer) {
        consumer.accept(GeoTetraItemRenderer.Renderer.INSTANCE);
    }

    static boolean modelIsGecko(IModuleModel moduleModel) {
        var type = moduleModel.getType();
        return moduleModel instanceof AbstractTextureModelData && (type.getNamespace().startsWith("gecko")
                || type.getNamespace().equals("minecraft") && type.getPath().startsWith("gecko"));
    }

    default ImmutableList<AbstractTextureModelData> getGecModels(ItemStack itemStack, @Nullable LivingEntity entity) {
        return this.getAllModules(itemStack)
                .stream()
                .sorted(Comparator.comparing(ItemModule::getRenderLayer))
                .flatMap((itemModule) -> Arrays.stream(itemModule.getModels(itemStack)))
                .filter(Objects::nonNull)
                .filter(IGeoRenderTetraItem::modelIsGecko)
                .map(AbstractTextureModelData.class::cast)
                .sorted(Comparator.comparing(IModuleModel::getRenderLayer))
                .collect(Collectors.collectingAndThen(Collectors.toList(), ImmutableList::copyOf));
    }

    default List<GeoTetraItemRenderer<T>> geoRenderers(ItemStack itemStack, @Nullable LivingEntity entity) {
        try {
            return getRendererCache().get(this.getModelCacheKey(itemStack, entity), () ->
                    this.getGecModels(itemStack, entity).stream()
                            .map(GeoTetraItemRenderer<T>::new)
                            .collect(Collectors.toList()));
        } catch (Exception e) {
            e.printStackTrace();
            return ImmutableList.of();
        }
    }
}
