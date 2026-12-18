package com.dedshersh.client.ui;

import com.dedshersh.client.DedShershClient;
import com.dedshersh.client.module.impl.HudModule;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.StyleSpriteSource;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public final class HoneyTheme {
    private HoneyTheme() {}

    // Translucent Honey Glass Backgrounds (ARGB)
    public static final int SCREEN_TINT      = 0x551A1003;
    public static final int PANEL_BG         = 0xA81B1105;
    public static final int HEADER_BG        = 0xD82C1B05;
    public static final int MODULE_IDLE_BG   = 0x55241708;
    public static final int MODULE_HOVER_BG  = 0x8E4E310A;
    public static final int MODULE_ACTIVE_BG = 0xB0633C08;
    public static final int SETTING_BG       = 0x80150D04;

    // Rich Honey Accents
    public static final int HONEY_NECTAR     = 0xFFFFE066;
    public static final int HONEY_GOLD       = 0xFFFFB703;
    public static final int HONEY_AMBER      = 0xFFFB8500;
    public static final int BORDER_GLASS     = 0xBBFFB703;
    public static final int BORDER_SUBTLE    = 0x66FFE066;

    // Text Colors
    public static final int TEXT_PRIMARY     = 0xFFFFF8E7;
    public static final int TEXT_MUTED       = 0xFFD9BE94;

    public static Text styled(String raw) {
        MutableText text = Text.literal(raw);
        if (useCustomFont()) {
            text.setStyle(Style.EMPTY.withFont(new StyleSpriteSource.Font(DedShershClient.HONEY_FONT)));
        }
        return text;
    }

    private static boolean useCustomFont() {
        if (DedShershClient.MODULE_MANAGER == null) return true;
        HudModule hud = DedShershClient.MODULE_MANAGER.getModule(HudModule.class);
        return hud == null || hud.customFont.getValue();
    }

    public static int width(TextRenderer tr, String raw) {
        return tr.getWidth(styled(raw));
    }

    public static void drawText(DrawContext ctx, TextRenderer tr, String raw, int x, int y, int color) {
        ctx.drawTextWithShadow(tr, styled(raw), x, y, color);
    }

    public static void drawCenteredText(DrawContext ctx, TextRenderer tr, String raw, int centerX, int y, int color) {
        int w = width(tr, raw);
        ctx.drawTextWithShadow(tr, styled(raw), centerX - w / 2, y, color);
    }

    public static void drawGlassPanel(DrawContext ctx, int x, int y, int width, int height, int bgColor, int borderColor) {
        ctx.fill(x, y, x + width, y + height, bgColor);
        ctx.fill(x, y, x + width, y + 1, borderColor);
        ctx.fill(x, y + height - 1, x + width, y + height, (borderColor & 0x00FFFFFF) | 0x66000000);
        ctx.fill(x, y, x + 1, y + height, (borderColor & 0x00FFFFFF) | 0x88000000);
        ctx.fill(x + width - 1, y, x + width, y + height, (borderColor & 0x00FFFFFF) | 0x88000000);
    }

    public static void drawLogo(DrawContext ctx, Identifier texture, int x, int y, int size) {
        ctx.drawTexture(RenderPipelines.GUI_TEXTURED, texture, x, y, 0.0f, 0.0f, size, size, size, size);
    }

    public static int getAnimatedHoneyColor(int indexOffset) {
        double time = (System.currentTimeMillis() % 4200L) / 4200.0;
        double phase = (time + indexOffset * 0.08) % 1.0;

        int c1, c2;
        double t;
        if (phase < 0.333) {
            c1 = HONEY_NECTAR;
            c2 = HONEY_GOLD;
            t = phase / 0.333;
        } else if (phase < 0.666) {
            c1 = HONEY_GOLD;
            c2 = HONEY_AMBER;
            t = (phase - 0.333) / 0.333;
        } else {
            c1 = HONEY_AMBER;
            c2 = HONEY_NECTAR;
            t = (phase - 0.666) / 0.334;
        }

        return lerpColor(c1, c2, (float) t);
    }

    private static int lerpColor(int a, int b, float t) {
        int r1 = (a >> 16) & 0xFF, g1 = (a >> 8) & 0xFF, b1 = a & 0xFF;
        int r2 = (b >> 16) & 0xFF, g2 = (b >> 8) & 0xFF, b2 = b & 0xFF;
        int r = (int) (r1 + (r2 - r1) * t);
        int g = (int) (g1 + (g2 - g1) * t);
        int bl = (int) (b1 + (b2 - b1) * t);
        return 0xFF000000 | (r << 16) | (g << 8) | bl;
    }
}
