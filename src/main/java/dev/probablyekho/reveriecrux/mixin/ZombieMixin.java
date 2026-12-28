package dev.probablyekho.reveriecrux.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.monster.Zombie;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
// joinked from dzurchick
@Mixin(Zombie.class)
public class ZombieMixin {
    @Unique
    Zombie zombie = (Zombie) (Object) this;
    @ModifyReturnValue(method = "convertsInWater", at = @At("RETURN"))
    private boolean fuckYouDrowned(boolean original) {
        return false;
    }
    @Inject(method = "registerGoals", at = @At("TAIL"))
    private void swimGoal(CallbackInfo ci) {
        zombie.goalSelector.addGoal(0, new FloatGoal(zombie));
    }
}
