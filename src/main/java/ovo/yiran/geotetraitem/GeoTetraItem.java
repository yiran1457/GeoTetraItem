package ovo.yiran.geotetraitem;

import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;
import ovo.yiran.geotetraitem.data.RegisterManager;

@Mod(GeoTetraItem.MODID)
public class GeoTetraItem {
    public static final String MODID = "geotetraitem";
    private static final Logger LOGGER = LogUtils.getLogger();

    public GeoTetraItem(IEventBus modEventBus) {
        RegisterManager.init(modEventBus);
    }

}
