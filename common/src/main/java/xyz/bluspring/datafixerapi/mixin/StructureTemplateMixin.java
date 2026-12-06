package xyz.bluspring.datafixerapi.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import xyz.bluspring.datafixerapi.dfu.DataFixersImpl;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;

@Mixin(StructureTemplate.class)
public abstract class StructureTemplateMixin {
    @ModifyReturnValue(method = "save", at = @At("TAIL"))
    private CompoundTag datafixerapi$attachModDataVersions(CompoundTag original) {
        DataFixersImpl.attachModDataVersions(original);
        return original;
    }
}
