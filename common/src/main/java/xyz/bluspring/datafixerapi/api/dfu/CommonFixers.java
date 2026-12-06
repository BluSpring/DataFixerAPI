package xyz.bluspring.datafixerapi.api.dfu;

import java.util.Map;
import java.util.Objects;

import com.google.common.collect.ImmutableMap;
import com.mojang.datafixers.DataFixerBuilder;
import com.mojang.datafixers.schemas.Schema;
import xyz.bluspring.datafixerapi.dfu.fixers.BiomeRenameFix;

import net.minecraft.util.datafix.fixes.BlockEntityRenameFix;
import net.minecraft.util.datafix.fixes.BlockRenameFix;
import net.minecraft.util.datafix.fixes.ItemRenameFix;
import net.minecraft.util.datafix.schemas.NamespacedSchema;

public class CommonFixers {
    private CommonFixers() {
        throw new UnsupportedOperationException();
    }

    public static void renameBlock(DataFixerBuilder builder, String name, String oldId, String newId, Schema schema) {
        builder.addFixer(BlockRenameFix.create(schema, name, input ->
            Objects.equals(NamespacedSchema.ensureNamespaced(input), oldId) ? newId : input));
    }

    public static void renameItem(DataFixerBuilder builder, String name, String oldId, String newId, Schema schema) {
        builder.addFixer(ItemRenameFix.create(schema, name, input ->
            Objects.equals(NamespacedSchema.ensureNamespaced(input), oldId) ? newId : input));
    }

    public static void renameBlockEntity(DataFixerBuilder builder, String name, String oldId, String newId, Schema schema) {
        builder.addFixer(BlockEntityRenameFix.create(schema, name, input ->
            Objects.equals(NamespacedSchema.ensureNamespaced(input), oldId) ? newId : input));
    }

    public static void renameBiome(DataFixerBuilder builder, String name, Map<String, String> oldToNewIdMap, Schema schema) {
        builder.addFixer(new BiomeRenameFix(schema, false, name, ImmutableMap.copyOf(oldToNewIdMap)));
    }
}
