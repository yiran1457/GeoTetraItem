package ovo.yiran.geotetraitem.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import ovo.yiran.geotetraitem.item.ConfigGeoModularItem;
import se.mickelus.tetra.gui.GuiModuleOffsets;

import java.util.List;
import java.util.stream.IntStream;

public record TetraItemData(List<TetraSlotData> slots, String id, boolean canHone, int honeBase, int honeMultiplier) {
    public static Codec<TetraItemData> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            TetraSlotData.CODEC.listOf().fieldOf("slots").forGetter(TetraItemData::slots),
            Codec.STRING.fieldOf("id").forGetter(TetraItemData::id),
            Codec.BOOL.fieldOf("canHone").forGetter(TetraItemData::canHone),
            Codec.INT.optionalFieldOf("honeBase", 200).forGetter(TetraItemData::honeBase),
            Codec.INT.optionalFieldOf("honeMultiplier", 450).forGetter(TetraItemData::honeMultiplier)
    ).apply(instance, TetraItemData::new));

    public ConfigGeoModularItem create() {
        return new ConfigGeoModularItem(this);
    }

    public String[] getMajorModuleKeys() {
        return slots.stream()
                .filter(TetraSlotData::isMajor)
                .map(TetraSlotData::name)
                .toArray(String[]::new);
    }

    public String[] getMinorModuleKeys() {
        return slots.stream()
                .filter(TetraSlotData::isMinor)
                .map(TetraSlotData::name)
                .toArray(String[]::new);
    }

    public String[] getRequiredModuleKeys() {
        return slots.stream()
                .filter(TetraSlotData::required)
                .map(TetraSlotData::name)
                .toArray(String[]::new);
    }

    public GuiModuleOffsets getMajorOffsets() {
        var offsets = slots.stream()
                .filter(TetraSlotData::isMajor)
                .flatMapToInt(TetraSlotData::offset)
                .toArray();
        return new GuiModuleOffsets(offsets);
    }

    public GuiModuleOffsets getMinorOffsets() {
        var offsets = slots.stream()
                .filter(TetraSlotData::isMinor)
                .flatMapToInt(TetraSlotData::offset)
                .toArray();
        return new GuiModuleOffsets(offsets);
    }
}
