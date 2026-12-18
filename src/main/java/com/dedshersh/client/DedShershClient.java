package com.dedshersh.client;

import com.dedshersh.client.module.ModuleManager;
import com.dedshersh.client.ui.ClickGuiScreen;
import com.dedshersh.client.ui.HudRenderer;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DedShershClient implements ClientModInitializer {
    public static final String MOD_ID = "dedshershclient";
    public static final String NAME = "DedShershClient";
    public static final String VERSION = "1.0-serjant";
    public static final Logger LOGGER = LoggerFactory.getLogger(NAME);
    public static final Identifier LOGO_TEXTURE = Identifier.of(MOD_ID, "textures/logo.png");
    public static final Identifier HONEY_FONT = Identifier.of(MOD_ID, "honey");

    public static ModuleManager MODULE_MANAGER;
    private static KeyBinding openGuiKey;

    @Override
    public void onInitializeClient() {
        LOGGER.info("Initializing {} {} (Honey Edition - MC 1.21.11)", NAME, VERSION);

        MODULE_MANAGER = new ModuleManager();

        openGuiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.dedshershclient.clickgui",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                "category.dedshershclient"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null || client.world == null) return;

            while (openGuiKey.wasPressed()) {
                if (client.currentScreen == null) {
                    client.setScreen(new ClickGuiScreen());
                }
            }

            MODULE_MANAGER.onTick(client);
        });

        HudRenderCallback.EVENT.register((drawContext, tickCounter) -> {
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player != null && !client.options.hudHidden) {
                HudRenderer.render(drawContext, client);
            }
        });
    }
}
