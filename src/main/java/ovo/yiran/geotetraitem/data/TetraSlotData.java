package ovo.yiran.geotetraitem.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import java.util.stream.IntStream;

public record TetraSlotData(String type, String name, boolean required, int x, int y) {
    public static Codec<TetraSlotData> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.STRING.optionalFieldOf("type", "major").forGetter(TetraSlotData::type),
            Codec.STRING.fieldOf("name").forGetter(TetraSlotData::name),
            Codec.BOOL.optionalFieldOf("required", true).forGetter(TetraSlotData::required),
            Codec.INT.fieldOf("x").forGetter(TetraSlotData::x),
            Codec.INT.fieldOf("y").forGetter(TetraSlotData::y)
    ).apply(instance, TetraSlotData::new));
    public boolean isMajor() {
        return type.equals("major");
    }
    public boolean isMinor() {
        return !isMajor();
    }
    public IntStream offset() {
        return IntStream.of(x, y);
    }
}
