package dev.probablyekho.reveriecrux.mixin;

import mod.adrenix.nostalgic.util.common.CalendarUtil;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
// joinked from dzurchick
@Mixin(CalendarUtil.class)
public class CalendarUtilMixin {
    /**
     * @author dzurchick
     * @reason kill the crhistmas chest
     */
    @Overwrite
    public static boolean isChristmasTime() {
        return false;
    }
}
