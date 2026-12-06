package xyz.bluspring.datafixerapi.dfu.fixers;

import java.util.Map;
import java.util.Objects;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.datafixers.util.Pair;

import net.minecraft.util.datafix.fixes.References;
import net.minecraft.util.datafix.schemas.NamespacedSchema;

public class BiomeRenameFix extends DataFix {
    private final String name;
    private final Map<String, String> biomes;

    public BiomeRenameFix(Schema schema, boolean changesType, String name, Map<String, String> biomes) {
        super(schema, changesType);
        this.biomes = biomes;
        this.name = name;
    }

    @Override
    protected TypeRewriteRule makeRule() {
        Type<Pair<String, String>> biomeType = DSL.named(References.BIOME.typeName(), NamespacedSchema.namespacedString());
        if (!Objects.equals(biomeType, this.getInputSchema().getType(References.BIOME))) {
            throw new IllegalStateException("Biome type is not what was expected.");
        } else {
            return this.fixTypeEverywhere(this.name, biomeType, ops ->
                inputType -> inputType.mapSecond(inputId -> this.biomes.getOrDefault(inputId, inputId)));
        }
    }
}
