package xyz.bluspring.datafixerapi.api.dsl

import com.mojang.datafixers.DataFix
import com.mojang.datafixers.DataFixerBuilder
import com.mojang.datafixers.schemas.Schema
import xyz.bluspring.datafixerapi.api.DataFixerApi
import com.mojang.datafixers.DataFixer

class DataFixerBuilderDsl(version: Int) {
    internal val builder = DataFixerBuilder(version)

    fun fix(fix: DataFix) = this.builder.addFixer(fix)
    fun schema(version: Int, subVersion: Int = 0, factory: (Int, Schema) -> Schema): Schema = this.builder.addSchema(version, subVersion, factory)
    fun schema(schema: Schema) = this.builder.addSchema(schema)
}

fun createFixer(modId: String, version: Int, builder: DataFixerBuilderDsl.() -> Unit)
    //? if >= 1.21.1 {
    : DataFixerBuilder.Result
    //? } else {
    /*: DataFixer
    *///? }
{
    val fixerBuilder = DataFixerBuilderDsl(version)
    builder(fixerBuilder)
    return DataFixerApi.buildAndRegisterFixers(modId, fixerBuilder.builder)
}
