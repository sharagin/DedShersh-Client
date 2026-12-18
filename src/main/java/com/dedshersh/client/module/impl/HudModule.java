package com.dedshersh.client.module.impl;

import com.dedshersh.client.module.Category;
import com.dedshersh.client.module.Module;
import com.dedshersh.client.module.setting.BooleanSetting;
import org.lwjgl.glfw.GLFW;

public class HudModule extends Module {
    public final BooleanSetting showLogo = addSetting(new BooleanSetting("Logo", true));
    public final BooleanSetting showCoords = addSetting(new BooleanSetting("Coords", true));
    public final BooleanSetting showFps = addSetting(new BooleanSetting("FPS", true));
    public final BooleanSetting showArrayList = addSetting(new BooleanSetting("ArrayList", true));
    public final BooleanSetting showArmor = addSetting(new BooleanSetting("ArmorHUD", true));
    public final BooleanSetting customFont = addSetting(new BooleanSetting("CustomFont", true));

    public HudModule() {
        super("HoneyHUD", "Медовый HUD, Watermark, лого и ArrayList", Category.RENDER, GLFW.GLFW_KEY_UNKNOWN);
        setEnabled(true);
    }
}
