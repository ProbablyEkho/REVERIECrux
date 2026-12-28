package dev.probablyekho.reveriecrux.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Pseudo
@Mixin(targets = "net.caffeinemc.mods.sodium.client.model.light.smooth.SmoothLightPipeline", remap = false)
public abstract class SmoothPipelineMixin {
    @ModifyVariable(method = "calculate", at = @At(value = "STORE"), ordinal = 0)
    private int forceFullFaceShading(int flags) {
        return (flags & ~1) | 4;
    }
}
