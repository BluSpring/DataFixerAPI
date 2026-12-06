package xyz.bluspring.datafixerapi.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.mojang.serialization.Dynamic;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import xyz.bluspring.datafixerapi.dfu.DataFixersImpl;

import net.minecraft.util.datafix.DataFixTypes;

@Mixin(DataFixTypes.class)
public abstract class DataFixTypesMixin {
    @ModifyReturnValue(method = "updateToCurrentVersion(Lcom/mojang/datafixers/DataFixer;Lcom/mojang/serialization/Dynamic;I)Lcom/mojang/serialization/Dynamic;", at = @At("RETURN"))
    private <T> Dynamic<T> datafixerapi$updateAllModFixersToCurrent(Dynamic<T> original) {
        return DataFixersImpl.updateWithAllFixers((DataFixTypes) (Object) this, original);
    }
}
