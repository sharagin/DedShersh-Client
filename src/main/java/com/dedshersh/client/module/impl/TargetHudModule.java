package com.dedshersh.client.module.impl;

import com.dedshersh.client.module.Category;
import com.dedshersh.client.module.Module;
import org.lwjgl.glfw.GLFW;

public class TargetHudModule extends Module {
    public TargetHudModule() {
        super("TargetHUD", "Показывает карточку цели (HP и дистанцию)", Category.RENDER, GLFW.GLFW_KEY_UNKNOWN);
        setEnabled(true);
    }
}
