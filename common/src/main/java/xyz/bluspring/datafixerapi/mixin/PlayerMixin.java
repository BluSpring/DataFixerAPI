package xyz.bluspring.datafixerapi.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xyz.bluspring.datafixerapi.dfu.DataFixersImpl;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;

@Mixin(Player.class)
public abstract class PlayerMixin {
    @Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
    private void datafixerapi$attachModDataVersions(CompoundTag compound, CallbackInfo ci) {
        DataFixersImpl.attachModDataVersions(compound);
    }
}
