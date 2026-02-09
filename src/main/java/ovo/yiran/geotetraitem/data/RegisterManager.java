package ovo.yiran.geotetraitem.data;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.JsonOps;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.loading.FMLPaths;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import org.slf4j.Logger;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class RegisterManager {
    public static Logger LOGGER = LogUtils.getLogger();
    public static Path directoryPath = FMLPaths.CONFIGDIR.get().resolve("GeoTetraItem");

    public static void init(IEventBus modEventBus) {
        Map<String, DeferredRegister<Item>> registers = new Object2ObjectOpenHashMap<>();
        try {
            checkDirectory();
            var dataFile = findData();
            var data = load(dataFile);
            var itemData = parse(data);
            for (TetraItemData tetraItemData : itemData) {
                var rl = new ResourceLocation(tetraItemData.id()) ;
                if(!registers.containsKey(rl.getNamespace())){
                    registers.put(rl.getNamespace(),DeferredRegister.create(ForgeRegistries.ITEMS,rl.getNamespace()));
                }
                registers.get(rl.getNamespace())
                        .register(rl.getPath(),tetraItemData::create);
            }
        }catch (Exception e) {
            e.printStackTrace();
        }
        registers.values().forEach(deferredRegister -> deferredRegister.register(modEventBus));
    }

    public static void checkDirectory() throws IOException {
        if (!Files.exists(directoryPath)) {
            Files.createDirectories(directoryPath);
        }
    }

    public static List<File> findData() throws IOException {
        try(Stream<Path> paths = Files.walk(directoryPath,3)) {
            return paths.filter(path -> path.toString().endsWith(".json")).map(Path::toFile).collect(Collectors.toList());
        }
    }

    public static List<JsonElement> load(List<File> files) throws FileNotFoundException {
        ObjectArrayList<JsonElement> data = new ObjectArrayList<>();
        for (File file : files) {
            JsonElement element = JsonParser.parseReader(new FileReader(file));
            if (element.isJsonArray()) {
                data.addAll(element.getAsJsonArray().asList());
            } else {
                data.add(element);
            }
        }
        return data;
    }

    public static List<TetraItemData> parse(List<JsonElement> data) {
        ObjectArrayList<TetraItemData> result = new ObjectArrayList<>();
        for (JsonElement element : data) {
            TetraItemData.CODEC.parse(JsonOps.INSTANCE, element)
                    .resultOrPartial(RegisterManager::printError)
                    .ifPresent(result::add);
        }
        return result;
    }

    public static void printError(String message) {
        LOGGER.error("GeoTetraItem load Error {}", message);
    }
}
