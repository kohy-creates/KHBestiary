package xyz.kohara.khbestiary.client.handlers;

import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import xyz.kohara.khbestiary.KHBestiary;
import xyz.kohara.khbestiary.client.Keybinds;
import xyz.kohara.khbestiary.client.bestiary.screen.BestiaryScreen;

@Mod.EventBusSubscriber(value = Dist.CLIENT, modid = KHBestiary.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ClientForgeEvents {

    @SubscribeEvent
    public static void clientTick(TickEvent.ClientTickEvent event) {
        Minecraft client = Minecraft.getInstance();
        if (client.player == null) return;

        if (Keybinds.INSTANCE.OPEN_BESTIARY.consumeClick()) {
            client.setScreen(new BestiaryScreen());
        }

    }
}
