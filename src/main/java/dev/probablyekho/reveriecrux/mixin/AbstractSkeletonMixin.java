package dev.probablyekho.reveriecrux.mixin;

import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.monster.AbstractSkeleton;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
// joinked from dzurchick
@Mixin(AbstractSkeleton.class)
public class AbstractSkeletonMixin {
    @Unique
    AbstractSkeleton skeleton = (AbstractSkeleton) (Object) this;
    @Inject(method = "registerGoals", at = @At("TAIL"))
    private void swimGoal(CallbackInfo ci) {
        skeleton.goalSelector.addGoal(0, new FloatGoal(skeleton));
    }
}
