package xyz.kohara.khbestiary.client.handlers;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import xyz.kohara.khbestiary.KHBestiary;
import xyz.kohara.khbestiary.client.Keybinds;

@Mod.EventBusSubscriber(value = Dist.CLIENT, modid = KHBestiary.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ClientModEvents {

    @SubscribeEvent
    public static void registerKeys(RegisterKeyMappingsEvent event) {
        event.register(Keybinds.INSTANCE.OPEN_BESTIARY);
    }
}
