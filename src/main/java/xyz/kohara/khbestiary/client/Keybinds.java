package xyz.kohara.khbestiary.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraftforge.client.settings.KeyConflictContext;
import xyz.kohara.khbestiary.KHBestiary;

public class Keybinds {

    public static final Keybinds INSTANCE = new Keybinds();

    private Keybinds() {
    }

    private static final String CATEGORY = "key.categories." + KHBestiary.MOD_ID;

    public final KeyMapping OPEN_BESTIARY = new KeyMapping(
            KHBestiary.MOD_ID + ".open_bestiary",
            KeyConflictContext.IN_GAME,
            InputConstants.getKey(InputConstants.KEY_B, -1),
            CATEGORY
    );
}
