package net.grid.vampiresdelight.client.event;

import net.grid.vampiresdelight.VampiresDelight;
import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = VampiresDelight.MODID, value = Dist.CLIENT)
public class PourableBottleInputHandler {

    private static boolean waitingForRelease = false;

    public static void waitForUseKeyRelease() {
        waitingForRelease = true;
    }

    @SubscribeEvent
    public static void onUseKeyTriggered(InputEvent.InteractionKeyMappingTriggered event) {
        if (waitingForRelease && event.isUseItem()) {
            event.setSwingHand(false);
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.START && !Minecraft.getInstance().options.keyUse.isDown()) {
            waitingForRelease = false;
        }
    }
}
