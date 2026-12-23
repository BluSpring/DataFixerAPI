package xyz.bluspring.datafixerapi.dfu;

import java.lang.reflect.Field;
import java.util.Map;
import java.util.function.Supplier;

import com.google.common.base.Suppliers;
import com.mojang.datafixers.DataFixer;
import com.mojang.datafixers.DataFixerBuilder;
import com.mojang.serialization.Dynamic;
import it.unimi.dsi.fastutil.objects.Object2ReferenceOpenHashMap;
import org.jetbrains.annotations.Nullable;
import xyz.bluspring.datafixerapi.DataFixerMod;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.util.datafix.DataFixTypes;
//? if >= 1.21.8
//import net.minecraft.world.level.storage.ValueOutput;

public class DataFixersImpl {
    public static final String MOD_DATA_VERSIONS_TAG = DataFixerMod.MOD_ID + ":data_versions";
    private static final Map<String, DataFixerEntry> fixers = new Object2ReferenceOpenHashMap<>();

    // can't actually use mixin for this, because the Forges seem to init DFU too early. fun.
    private static final Supplier<Field> BUILDER_DATA_VERSION_FIELD = Suppliers.memoize(() -> {
        try {
            Field field = DataFixerBuilder.class.getDeclaredField("dataVersion");
            field.setAccessible(true);

            return field;
        } catch (NoSuchFieldException e) {
            throw new RuntimeException("Could not initialize DataFixerAPI - Could not get data version field!", e);
        }
    });

    public record DataFixerEntry(DataFixer fixer, int currentVersion) {}

    public static @Nullable DataFixerEntry getFixerEntry(String modId) {
        return fixers.get(modId);
    }

    public static int getBuilderDataVersion(DataFixerBuilder builder) {
        try {
            return BUILDER_DATA_VERSION_FIELD.get().getInt(builder);
        } catch (IllegalAccessException e) {
            return 0;
        }
    }

    public static int getModDataVersion(CompoundTag tag, String modId) {
        //? if >= 1.21.8 {
        /*return tag.getCompound(MOD_DATA_VERSIONS_TAG)
            .flatMap(e -> e.getInt(modId))
            .orElse(0);
        *///? } else {
        if (tag.contains(MOD_DATA_VERSIONS_TAG, CompoundTag.TAG_COMPOUND)) {
            CompoundTag versionsTag = tag.getCompound(MOD_DATA_VERSIONS_TAG);
            return versionsTag.getInt(modId);
        }

        return 0;
        //? }
    }

    public static int getModDataVersion(Dynamic<?> tag, String modId) {
        return tag.get(MOD_DATA_VERSIONS_TAG)
            .get(modId)
            .asInt(0);
    }

    public static void registerFixer(String modId, int currentVersion, DataFixer fixer) {
        if (fixers.put(modId, new DataFixerEntry(fixer, currentVersion)) != null)
            throw new IllegalArgumentException("A fixer for mod ID '" + modId + "' already exists!");
    }

    public static CompoundTag updateWithAllFixers(DataFixTypes dataFixTypes, CompoundTag tag) {
        var current = new Dynamic<>(NbtOps.INSTANCE, tag);
        return (CompoundTag) updateWithAllFixers(dataFixTypes, current).getValue();
    }

    public static <T> Dynamic<T> updateWithAllFixers(DataFixTypes dataFixTypes, Dynamic<T> current) {
        for (Map.Entry<String, DataFixerEntry> entry : fixers.entrySet()) {
            int dataVersion = getModDataVersion(current, entry.getKey());
            DataFixerEntry fixerEntry = entry.getValue();

            current = dataFixTypes.update(fixerEntry.fixer(), current, dataVersion, fixerEntry.currentVersion());
        }

        return current;
    }

    public static void attachModDataVersions(CompoundTag tag) {
        CompoundTag versionsTag = new CompoundTag();

        for (Map.Entry<String, DataFixerEntry> entry : fixers.entrySet()) {
            versionsTag.putInt(entry.getKey(), entry.getValue().currentVersion());
        }

        tag.put(MOD_DATA_VERSIONS_TAG, versionsTag);
    }

    //? if >= 1.21.8 {
    /*public static void attachModDataVersions(ValueOutput output) {
        ValueOutput versionsTag = output.child(MOD_DATA_VERSIONS_TAG);

        for (Map.Entry<String, DataFixerEntry> entry : fixers.entrySet()) {
            versionsTag.putInt(entry.getKey(), entry.getValue().currentVersion());
        }
    }
    *///? }

    public static Dynamic<?> attachModDataVersions(Dynamic<?> tag) {
        Dynamic<?> versionsTag = new Dynamic<>(tag.getOps());

        for (Map.Entry<String, DataFixerEntry> entry : fixers.entrySet()) {
            versionsTag = versionsTag.set(entry.getKey(), versionsTag.createInt(entry.getValue().currentVersion()));
        }

        return tag.set(MOD_DATA_VERSIONS_TAG, versionsTag);
    }
}
