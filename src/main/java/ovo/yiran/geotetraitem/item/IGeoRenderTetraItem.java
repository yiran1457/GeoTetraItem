package ovo.yiran.geotetraitem.item;

import com.google.common.cache.Cache;
import com.google.common.collect.ImmutableList;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import ovo.yiran.geotetraitem.gecko.GeoTetraItemRenderer;
import se.mickelus.tetra.items.modular.IModularItem;
import se.mickelus.tetra.module.ItemModule;
import se.mickelus.tetra.module.data.ModuleModel;
import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.core.animatable.GeoAnimatable;

import javax.annotation.Nullable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public interface IGeoRenderTetraItem<T extends Item & GeoAnimatable> extends IModularItem , GeoItem {

    Cache<String, List<GeoTetraItemRenderer<T>>> getRendererCache();

    static boolean modelIsGecko(ModuleModel moduleModel) {
        return moduleModel.type.startsWith("gecko");
    }

    default ImmutableList<ModuleModel> getGecModels(ItemStack itemStack, @Nullable LivingEntity entity) {
        return this.getAllModules(itemStack)
                .stream()
                .sorted(Comparator.comparing(ItemModule::getRenderLayer))
                .flatMap((itemModule) -> Arrays.stream(itemModule.getModels(itemStack)))
                .filter(Objects::nonNull)
                .filter(IGeoRenderTetraItem::modelIsGecko)
                .sorted(Comparator.comparing(ModuleModel::getRenderLayer))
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
