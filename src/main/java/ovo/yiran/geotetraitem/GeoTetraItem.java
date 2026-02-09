package ovo.yiran.geotetraitem;

import com.mojang.logging.LogUtils;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import org.slf4j.Logger;
import ovo.yiran.geotetraitem.data.RegisterManager;

@SuppressWarnings("removal")
@Mod(GeoTetraItem.MODID)
public class GeoTetraItem {
    public static final String MODID = "geotetraitem";
    private static final Logger LOGGER = LogUtils.getLogger();
    //public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MODID);
    //public static final RegistryObject<Item> HEAD = ITEMS.register("geo_modular_sword", GeoModularBladedItem::new);
    public GeoTetraItem() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        //ITEMS.register(modEventBus);
        RegisterManager.init(modEventBus);
    }

}
