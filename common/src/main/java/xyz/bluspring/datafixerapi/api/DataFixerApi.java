package xyz.bluspring.datafixerapi.api;

import java.util.Optional;
import java.util.function.BiFunction;
import java.util.function.Supplier;

import com.google.common.base.Preconditions;
import com.google.common.base.Suppliers;
import com.mojang.datafixers.DataFixer;
import com.mojang.datafixers.DataFixerBuilder;
import com.mojang.datafixers.schemas.Schema;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.Range;
import xyz.bluspring.datafixerapi.DataFixerMod;
import xyz.bluspring.datafixerapi.api.schema.EmptySchema;
import xyz.bluspring.datafixerapi.dfu.DataFixersImpl;

import net.minecraft.SharedConstants;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.datafix.DataFixers;

public class DataFixerApi {
    private DataFixerApi() {
        throw new UnsupportedOperationException();
    }

    private static final Supplier<@Nullable Schema> LATEST_VANILLA_SCHEMA = Suppliers.memoize(() -> {
        try {
            return DataFixers.getDataFixer().getSchema(SharedConstants.getCurrentVersion().getDataVersion().getVersion());
        } catch (Exception e) {
            DataFixerMod.LOGGER.error("Failed to initialize DataFixerAPI - Could not get latest Vanilla schema, using no-op implementation instead.", e);
            return new EmptySchema(0);
        }
    });

    /**
     * A "base" version schema, for use by all mods. This must be the first schema added!
     * @see DataFixerBuilder#addSchema(int, BiFunction)
     */
    public static final BiFunction<Integer, Schema, Schema> BASE_SCHEMA = (version, parent) -> {
        Preconditions.checkArgument(version == 0, "version must be 0!");
        return new Schema(0, LATEST_VANILLA_SCHEMA.get());
    };

    /**
     * Registers the following mod ID's fixer, so any datafixing can occur for it.
     * Note that only one fixer may be registered at a time per mod ID.
     * @param modId The ID of the mod intended to be fixed. Do note that if you are making an addon mod intended to datafix other mods to use that other mod's ID,
     *              rather than your own, to avoid conflicting with others.
     * @param currentVersion The current mod data version.
     * @param fixer The datafixer for the mod.
     */
    public static void registerFixer(String modId, @Range(from = 0, to = Integer.MAX_VALUE) int currentVersion, DataFixer fixer) {
        Preconditions.checkArgument(currentVersion >= 0, "currentVersion must be positive");

        DataFixersImpl.registerFixer(modId, currentVersion, fixer);
    }

    /**
     * Builds and registers the following mod ID's fixer, so any datafixing can occur for it. I recommend using this to handle the optimize part of DFU.
     * Note that only one fixer may be registered at a time per mod ID.
     *
     * @param modId The ID of the mod intended to be fixed. Do note that if you are making an addon mod intended to datafix other mods to use that other mod's ID,
     *              rather than your own, to avoid conflicting with others.
     * @param fixerBuilder The builder for building a datafixer.
     * @return The builder's result as given by DFU, allows optimizations.
     */
    public static DataFixerBuilder.Result buildAndRegisterFixers(String modId, DataFixerBuilder fixerBuilder) {
        var result = fixerBuilder.build();
        registerFixer(modId, DataFixersImpl.getBuilderDataVersion(fixerBuilder), result.fixer());
        return result;
    }

    /**
     * Checks whether the following mod ID has a fixer for it. Primarily intended for addon mods that want to create their own fixers for other mods.
     * @param modId The mod ID to check for
     * @return Do we have a fixer for this mod ID?
     */
    public static boolean hasFixer(String modId) {
        return DataFixersImpl.getFixerEntry(modId) != null;
    }

    /**
     * Allows getting the attached data fixer of the specified mod.
     * @param modId The mod ID to check for
     * @return The mod's attached datafixer, or empty if none can be found.
     */
    public static Optional<DataFixer> getFixer(String modId) {
        var entry = DataFixersImpl.getFixerEntry(modId);

        if (entry != null)
            return Optional.of(entry.fixer());

        return Optional.empty();
    }

    /**
     * Gets the stored data version of the specified mod ID.
     * @param tag The NBT data tag
     * @param modId The mod ID
     * @return The mod's data version. Returns 0 if none is available.
     */
    public static int getModDataVersion(CompoundTag tag, String modId) {
        return DataFixersImpl.getModDataVersion(tag, modId);
    }
}
