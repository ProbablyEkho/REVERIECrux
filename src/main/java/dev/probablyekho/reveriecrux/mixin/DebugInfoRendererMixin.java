package dev.probablyekho.reveriecrux.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(targets = "mod.adrenix.nostalgic.helper.candy.debug.DebugInfoRenderer")
public class DebugInfoRendererMixin {
    @ModifyArgs(method = "render", at = @At(value = "INVOKE", target = "Lmod/adrenix/nostalgic/helper/candy/debug/DebugInfoRenderer;drawText(Ljava/lang/String;IIZ)V"))
    private void paddedOutDebug(Args args) {
        args.set(1, args.get(3) ? (int) args.get(1) + 14 : (int) args.get(1) - 14);
        args.set(2, (int) args.get(2) + 14);
    }
}
