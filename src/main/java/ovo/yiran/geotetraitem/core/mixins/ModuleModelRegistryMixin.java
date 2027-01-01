package ovo.yiran.geotetraitem.core.mixins;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import se.mickelus.tetra.module.model.GridTextureModelData;
import se.mickelus.tetra.module.model.IModuleModel;
import se.mickelus.tetra.module.model.ModuleModelRegistry;

import java.lang.reflect.Type;

@Mixin(value = ModuleModelRegistry.Deserializer.class, remap = false)
public class ModuleModelRegistryMixin {

    // 仅在 Tetra 未注册该类型时，按原来的 gecko 前缀解析模型。
    @Inject(method = "deserialize(Lcom/google/gson/JsonElement;Ljava/lang/reflect/Type;Lcom/google/gson/JsonDeserializationContext;)Lse/mickelus/tetra/module/model/IModuleModel;", at = @At(value = "NEW", target = "com/google/gson/JsonParseException"), cancellable = true)
    private void gti$deserialize(JsonElement json, Type type, JsonDeserializationContext context, CallbackInfoReturnable<IModuleModel> cir) {
        if (json.getAsJsonObject().get("type").getAsString().startsWith("gecko")) {
            cir.setReturnValue(context.deserialize(json, GridTextureModelData.class));
        }
    }
}
