package dev.probablyekho.reveriecrux.mixin;

import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SimpleSoundInstance.class)
public class SimpleSoundInstanceMixin {
    @ModifyArg(method = "forAmbientMood", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/resources/sounds/SimpleSoundInstance;<init>(Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFLnet/minecraft/util/RandomSource;ZILnet/minecraft/client/resources/sounds/SoundInstance$Attenuation;DDD)V"), index = 1)
    private static SoundSource forRecordsMood(SoundSource source) {
        return SoundSource.RECORDS;
    }
    @Inject(method = "forMusic", at = @At("RETURN"), cancellable = true)
    private static void randomMusicPitch(SoundEvent sound, CallbackInfoReturnable<SimpleSoundInstance> cir) {
        cir.setReturnValue(new SimpleSoundInstance(sound.getLocation(), SoundSource.MUSIC, 1.0F, 0.8F + SoundInstance.createUnseededRandom().nextFloat() * 0.4F, SoundInstance.createUnseededRandom(), false, 0, SoundInstance.Attenuation.NONE, 0.0F, 0.0F, 0.0F, true));
    }
}
