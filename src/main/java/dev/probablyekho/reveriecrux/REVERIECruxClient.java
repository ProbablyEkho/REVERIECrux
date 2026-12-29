package dev.probablyekho.reveriecrux;

import dev.probablyekho.reveriecrux.config.FlowerMixConfig;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(value = REVERIECrux.MODID, dist = Dist.CLIENT)
public class REVERIECruxClient {
    public REVERIECruxClient(IEventBus modEventBus, ModContainer modContainer) {
        FlowerMixConfig.load();
        modContainer.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }
}
