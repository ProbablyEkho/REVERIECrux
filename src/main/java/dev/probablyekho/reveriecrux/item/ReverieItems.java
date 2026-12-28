package dev.probablyekho.reveriecrux.item;

import dev.probablyekho.reveriecrux.REVERIECrux;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ReverieItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(REVERIECrux.MODID);

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
