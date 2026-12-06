package xyz.bluspring.datafixerapi.mixin.client;

import com.llamalad7.mixinextras.sugar.Local;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xyz.bluspring.datafixerapi.dfu.DataFixersImpl;

import net.minecraft.client.HotbarManager;
import net.minecraft.nbt.CompoundTag;

@Mixin(HotbarManager.class)
public abstract class HotbarManagerMixin {
    @Inject(method = "save", at = @At(value = "INVOKE", target = "Lnet/minecraft/nbt/NbtIo;write(Lnet/minecraft/nbt/CompoundTag;Ljava/nio/file/Path;)V"))
    private void datafixerapi$attachModDataVersions(CallbackInfo ci, @Local CompoundTag tag) {
        DataFixersImpl.attachModDataVersions(tag);
    }
}
