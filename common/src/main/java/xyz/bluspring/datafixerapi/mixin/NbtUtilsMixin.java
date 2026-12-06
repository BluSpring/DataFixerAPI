package xyz.bluspring.datafixerapi.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import xyz.bluspring.datafixerapi.dfu.DataFixersImpl;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;

@Mixin(NbtUtils.class)
public abstract class NbtUtilsMixin {
    @ModifyReturnValue(method = "addCurrentDataVersion", at = @At("RETURN"))
    private static CompoundTag datafixerapi$attachModDataVersions(CompoundTag original) {
        DataFixersImpl.attachModDataVersions(original);
        return original;
    }
}
