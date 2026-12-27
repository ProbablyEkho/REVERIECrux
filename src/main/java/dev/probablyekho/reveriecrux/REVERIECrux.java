package dev.probablyekho.reveriecrux;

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
    }
}
