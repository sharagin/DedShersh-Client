package com.dedshersh.client.module.impl;

import com.dedshersh.client.module.Category;
import com.dedshersh.client.module.Module;
import org.lwjgl.glfw.GLFW;

public class FastPlaceModule extends Module {
    public FastPlaceModule() {
        super("FastPlace", "Убирает задержку установки блоков", Category.PLAYER, GLFW.GLFW_KEY_UNKNOWN);
    }
}
