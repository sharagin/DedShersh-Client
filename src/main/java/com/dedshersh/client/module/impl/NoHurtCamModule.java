package com.dedshersh.client.module.impl;

import com.dedshersh.client.module.Category;
import com.dedshersh.client.module.Module;
import org.lwjgl.glfw.GLFW;

public class NoHurtCamModule extends Module {
    public NoHurtCamModule() {
        super("NoHurtCam", "Отключает тряску камеры при получении урона", Category.RENDER, GLFW.GLFW_KEY_UNKNOWN);
    }
}
