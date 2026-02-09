package ovo.yiran.geotetraitem.item;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import net.minecraft.world.item.ItemStack;
import ovo.yiran.geotetraitem.data.TetraItemData;
import se.mickelus.tetra.gui.GuiModuleOffsets;
import se.mickelus.tetra.module.SchematicRegistry;
import se.mickelus.tetra.module.schematic.RepairSchematic;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.renderer.GeoItemRenderer;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.List;
import java.util.concurrent.TimeUnit;

public class ConfigGeoModularItem extends BaseGeoModularItem {
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    public Cache<String, List<GeoItemRenderer<ConfigGeoModularItem>>> rendererCache;
    public GuiModuleOffsets majorOffsets;
    public GuiModuleOffsets minorOffsets;

    public ConfigGeoModularItem(TetraItemData data) {
        this.majorModuleKeys = data.getMajorModuleKeys();
        this.minorModuleKeys = data.getMinorModuleKeys();
        this.requiredModules = data.getRequiredModuleKeys();
        this.majorOffsets = data.getMajorOffsets();
        this.minorOffsets = data.getMinorOffsets();
        this.canHone = data.canHone();
        this.updateConfig(data.honeBase(), data.honeMultiplier());
        this.rendererCache = CacheBuilder.newBuilder().maximumSize(1000L).expireAfterWrite(5L, TimeUnit.MINUTES).build();
        SchematicRegistry.instance.registerSchematic(new RepairSchematic(this, data.id().replace(":", "/")));
    }
/*
    public void commonInit(PacketHandler packetHandler) {
        DataManager.instance.synergyData.onReload(() -> this.synergies = DataManager.instance.synergyData.getOrdered("sword/"));
    }
*/

    @Override
    public GuiModuleOffsets getMajorGuiOffsets(ItemStack itemStack) {
        return majorOffsets;
    }

    @Override
    public GuiModuleOffsets getMinorGuiOffsets(ItemStack itemStack) {
        return minorOffsets;
    }
}
