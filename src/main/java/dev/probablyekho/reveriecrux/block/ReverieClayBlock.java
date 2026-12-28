package dev.probablyekho.reveriecrux.block;

import net.minecraft.util.ColorRGBA;
import net.minecraft.world.level.block.ColoredFallingBlock;

public class ReverieClayBlock extends ColoredFallingBlock {
    public ReverieClayBlock(ColorRGBA dustColor, Properties properties) {
        super(dustColor, properties);
    }
    @Override
    protected int getDelayAfterPlace() {
        return 20;
    }
}
