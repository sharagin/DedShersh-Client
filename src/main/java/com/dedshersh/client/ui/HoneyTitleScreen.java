package com.dedshersh.client.ui;

import com.dedshersh.client.DedShershClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.client.gui.screen.world.SelectWorldScreen;
import net.minecraft.text.Text;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class HoneyTitleScreen extends Screen {
    private final List<HoneyButton> buttons = new ArrayList<>();
    private final List<HoneyDrop> drops = new ArrayList<>();
    private final Random random = new Random();

    public HoneyTitleScreen() {
        super(Text.literal(DedShershClient.NAME));
    }

    @Override
    protected void init() {
        buttons.clear();
        int btnW = 190;
        int btnH = 24;
        int cx = this.width / 2 - btnW / 2;
        int startY = this.height / 2 + 2;

        buttons.add(new HoneyButton("Одиночная игра", cx, startY, btnW, btnH,
                () -> this.client.setScreen(new SelectWorldScreen(this))));
        buttons.add(new HoneyButton("Сетевая игра", cx, startY + 30, btnW, btnH,
                () -> this.client.setScreen(new MultiplayerScreen(this))));
        buttons.add(new HoneyButton("Настройки", cx, startY + 60, btnW / 2 - 4, btnH,
                () -> this.client.setScreen(new OptionsScreen(this, this.client.options))));
        buttons.add(new HoneyButton("Выйти", cx + btnW / 2 + 4, startY + 60, btnW / 2 - 4, btnH,
                () -> this.client.scheduleStop()));

        if (drops.isEmpty()) {
            for (int i = 0; i < 32; i++) {
                drops.add(new HoneyDrop(
                        random.nextFloat() * Math.max(1, this.width),
                        random.nextFloat() * Math.max(1, this.height),
                        0.2f + random.nextFloat() * 0.6f,
                        2 + random.nextInt(4)
                ));
            }
        }
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        // Warm deep honey gradient background
        ctx.fillGradient(0, 0, this.width, this.height, 0xFF1A1004, 0xFF331E06);

        // Floating golden honey drops
        for (HoneyDrop drop : drops) {
            drop.y += drop.speed;
            if (drop.y > this.height + 10) {
                drop.y = -10;
                drop.x = random.nextFloat() * this.width;
            }
            int dx = (int) drop.x;
            int dy = (int) drop.y;
            ctx.fill(dx, dy, dx + drop.size, dy + drop.size, 0x44FFB703);
        }

        // Center Glass Card
        int cardW = 230;
        int cardH = 200;
        int cardX = this.width / 2 - cardW / 2;
        int cardY = this.height / 2 - 96;
        HoneyTheme.drawGlassPanel(ctx, cardX, cardY, cardW, cardH, HoneyTheme.PANEL_BG, HoneyTheme.BORDER_GLASS);

        // Logo + Title
        int logoSize = 54;
        HoneyTheme.drawLogo(ctx, DedShershClient.LOGO_TEXTURE, this.width / 2 - logoSize / 2, cardY + 14, logoSize);
        HoneyTheme.drawCenteredText(ctx, this.textRenderer, DedShershClient.NAME, this.width / 2, cardY + 74, HoneyTheme.getAnimatedHoneyColor(0));
        HoneyTheme.drawCenteredText(ctx, this.textRenderer, DedShershClient.VERSION + " • MC 1.21.11", this.width / 2, cardY + 86, HoneyTheme.TEXT_MUTED);

        // Buttons
        for (HoneyButton btn : buttons) {
            btn.render(ctx, mouseX, mouseY);
        }

        // Footer
        HoneyTheme.drawText(ctx, this.textRenderer, "DedShershClient " + DedShershClient.VERSION + " (1.21.11)", 8, this.height - 14, HoneyTheme.TEXT_MUTED);
        String right = "ClickGUI: Right Shift";
        HoneyTheme.drawText(ctx, this.textRenderer, right, this.width - HoneyTheme.width(this.textRenderer, right) - 8, this.height - 14, HoneyTheme.HONEY_GOLD);

        super.render(ctx, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        if (click.button() == 0) {
            for (HoneyButton btn : buttons) {
                if (btn.isHovered(click.x(), click.y())) {
                    btn.action.run();
                    return true;
                }
            }
        }
        return super.mouseClicked(click, doubled);
    }

    @Override
    public boolean shouldCloseOnEsc() {
        return false;
    }

    private class HoneyButton {
        final String label;
        final int x, y, w, h;
        final Runnable action;

        HoneyButton(String label, int x, int y, int w, int h, Runnable action) {
            this.label = label;
            this.x = x;
            this.y = y;
            this.w = w;
            this.h = h;
            this.action = action;
        }

        boolean isHovered(double mx, double my) {
            return mx >= x && mx <= x + w && my >= y && my <= y + h;
        }

        void render(DrawContext ctx, int mouseX, int mouseY) {
            boolean hovered = isHovered(mouseX, mouseY);
            int bg = hovered ? HoneyTheme.MODULE_ACTIVE_BG : HoneyTheme.MODULE_IDLE_BG;
            int border = hovered ? HoneyTheme.HONEY_NECTAR : HoneyTheme.BORDER_GLASS;
            HoneyTheme.drawGlassPanel(ctx, x, y, w, h, bg, border);
            int color = hovered ? HoneyTheme.HONEY_NECTAR : HoneyTheme.TEXT_PRIMARY;
            HoneyTheme.drawCenteredText(ctx, textRenderer, label, x + w / 2, y + (h - 8) / 2, color);
        }
    }

    private static class HoneyDrop {
        float x, y, speed;
        int size;

        HoneyDrop(float x, float y, float speed, int size) {
            this.x = x;
            this.y = y;
            this.speed = speed;
            this.size = size;
        }
    }
}
