package dev.probablyekho.reveriecrux.event;

import dev.probablyekho.reveriecrux.config.FlowerMixConfig;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.AddReloadListenerEvent;

@EventBusSubscriber
public class ReloadEvent {
    @SubscribeEvent
    public static void addReloadListener(AddReloadListenerEvent event) {
        FlowerMixConfig.load();
    }
}
