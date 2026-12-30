package dev.probablyekho.reveriecrux.mixin;

import net.minecraft.world.level.FoliageColor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FoliageColor.class)
public class FoliageColorMixin {
    @Inject(method = "getEvergreenColor", at = @At("HEAD"), cancellable = true)
    private static void untintSpruceLeaves(CallbackInfoReturnable<Integer> cir) {
        cir.setReturnValue(0xffffff);
    }
    @Inject(method = "getBirchColor", at = @At("HEAD"), cancellable = true)
    private static void untintBirchLeaves(CallbackInfoReturnable<Integer> cir) {
        cir.setReturnValue(0xffffff);
    }
}
