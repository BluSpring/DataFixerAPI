package xyz.bluspring.datafixerapi.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import xyz.bluspring.datafixerapi.dfu.DataFixersImpl;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;

//? if >= 1.21.8 {
/*import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import net.minecraft.world.level.storage.ValueOutput;
*///? }

@Mixin(NbtUtils.class)
public abstract class NbtUtilsMixin {
    @ModifyReturnValue(method = "addCurrentDataVersion(Lnet/minecraft/nbt/CompoundTag;)Lnet/minecraft/nbt/CompoundTag;", at = @At("RETURN"))
    private static CompoundTag datafixerapi$attachModDataVersions(CompoundTag original) {
        DataFixersImpl.attachModDataVersions(original);
        return original;
    }

    //? if >= 1.21.8 {
    /*@Inject(method = "addCurrentDataVersion(Lnet/minecraft/world/level/storage/ValueOutput;)V", at = @At("RETURN"))
    private static void datafixerapi$attachModDataVersions(ValueOutput output, CallbackInfo ci) {
        DataFixersImpl.attachModDataVersions(output);
    }
    *///? }
}
