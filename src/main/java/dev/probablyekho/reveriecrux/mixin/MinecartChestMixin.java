package dev.probablyekho.reveriecrux.mixin;

import net.minecraft.world.entity.vehicle.MinecartChest;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
// joinked from dzurchick
@Mixin(MinecartChest.class)
public class MinecartChestMixin {
    /**
     * @author dzurchick
     * @reason fixed chest minecart old chest position
     */
    @Overwrite
    public int getDefaultDisplayOffset() {
        return 6;
    }
}
