package dev.probablyekho.reveriecrux.event;

import dev.probablyekho.reveriecrux.REVERIECrux;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;

@EventBusSubscriber
public class ReverieShaderEvent {
    static Minecraft minecraft = Minecraft.getInstance();

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        if (minecraft.level != null) {
            if (minecraft.gameRenderer.currentEffect() == null) {
                minecraft.gameRenderer.loadEffect(ResourceLocation.fromNamespaceAndPath(REVERIECrux.MODID, "shaders/post/regular.json"));
            }
        }
    }
}
