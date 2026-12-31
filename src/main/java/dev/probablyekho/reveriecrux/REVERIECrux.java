package dev.probablyekho.reveriecrux;

import dev.probablyekho.reveriecrux.block.ReverieBlocks;
import dev.probablyekho.reveriecrux.config.FlowerMixConfig;
import dev.probablyekho.reveriecrux.item.ReverieItems;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;

@Mod(REVERIECrux.MODID)
public class REVERIECrux {
    public static final String MODID = "reveriecrux";
    public static final Logger LOGGER = LogUtils.getLogger();

    public REVERIECrux(IEventBus modEventBus, ModContainer modContainer) {
        ReverieBlocks.register(modEventBus);
        ReverieItems.register(modEventBus);

        FlowerMixConfig.load();

        modEventBus.addListener(this::addCreative);
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.NATURAL_BLOCKS) {
            event.accept(ReverieBlocks.CLAY);
            event.accept(ReverieBlocks.SPROUTS);
            event.accept(ReverieBlocks.RED_POPPY);
            event.accept(ReverieBlocks.ORANGE_MARIGOLD);
            event.accept(ReverieBlocks.YELLOW_BUTTERCUP);
            event.accept(ReverieBlocks.GREEN_DAHLIA);
            event.accept(ReverieBlocks.CYAN_ROSE);
            event.accept(ReverieBlocks.BLUE_AMSONIA);
            event.accept(ReverieBlocks.OURPLE_LAVENDER);
            event.accept(ReverieBlocks.PINK_PEONY);
        }
    }
}
