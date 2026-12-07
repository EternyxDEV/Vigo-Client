package fr.vigoria.client.guis;

import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import org.lwjgl.opengl.GL11;

/** Shared dark menu primitives, sized in scaled GUI pixels. */
public final class VigoriaMenuStyle {
    public static final int TEXT = 0xFFEDE9E7;
    public static final int MUTED = 0xFF99918F;
    public static final int ACCENT = 0xFFE33434;

    private VigoriaMenuStyle() {}

    public static boolean inside(int mx, int my, int x, int y, int w, int h) {
        return mx >= x && my >= y && mx < x + w && my < y + h;
    }

    public static void rounded(int x, int y, int w, int h, int color) {
        if (w < 4 || h < 4) return;
        float radius = Math.min(7.0F, Math.min(w, h) / 2.0F);
        float innerRadius = radius - 0.5F;
        float outerRadius = radius + 0.5F;
        float red = (float)(color >> 16 & 255) / 255.0F;
        float green = (float)(color >> 8 & 255) / 255.0F;
        float blue = (float)(color & 255) / 255.0F;
        float alpha = (float)(color >>> 24) / 255.0F;

        GL11.glPushAttrib(GL11.GL_ENABLE_BIT | GL11.GL_COLOR_BUFFER_BIT | GL11.GL_CURRENT_BIT | GL11.GL_LIGHTING_BIT);
        GL11.glDisable(GL11.GL_TEXTURE_2D);
        // The game world can leave face culling enabled; GUI fans must draw from either side.
        GL11.glDisable(GL11.GL_CULL_FACE);
        GL11.glEnable(GL11.GL_BLEND);
        GL11.glBlendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA);
        GL11.glColor4f(red, green, blue, alpha);
        GL11.glBegin(GL11.GL_TRIANGLE_FAN);
        GL11.glVertex2f(x + w / 2.0F, y + h / 2.0F);
        corner(x + w - radius, y + radius, innerRadius, -90);
        corner(x + w - radius, y + h - radius, innerRadius, 0);
        corner(x + radius, y + h - radius, innerRadius, 90);
        corner(x + radius, y + radius, innerRadius, 180);
        GL11.glVertex2f(x + w - radius, y + radius - innerRadius);
        GL11.glEnd();

        GL11.glShadeModel(GL11.GL_SMOOTH);
        GL11.glBegin(GL11.GL_TRIANGLE_STRIP);
        edge(x + w - radius, y + radius, innerRadius, outerRadius, -90, red, green, blue, alpha);
        edge(x + w - radius, y + h - radius, innerRadius, outerRadius, 0, red, green, blue, alpha);
        edge(x + radius, y + h - radius, innerRadius, outerRadius, 90, red, green, blue, alpha);
        edge(x + radius, y + radius, innerRadius, outerRadius, 180, red, green, blue, alpha);
        edge(x + w - radius, y + radius, innerRadius, outerRadius, -90, red, green, blue, alpha);
        GL11.glEnd();
        GL11.glPopAttrib();
    }

    private static void corner(float cx, float cy, float radius, int startDegrees) {
        for (int step = 0; step <= 12; step++) {
            double angle = Math.toRadians(startDegrees + step * 90.0D / 12.0D);
            GL11.glVertex2d(cx + Math.cos(angle) * radius, cy + Math.sin(angle) * radius);
        }
    }

    private static void edge(float cx, float cy, float innerRadius, float outerRadius,
                             int startDegrees, float red, float green, float blue, float alpha) {
        for (int step = 0; step <= 12; step++) {
            double angle = Math.toRadians(startDegrees + step * 90.0D / 12.0D);
            double cosine = Math.cos(angle);
            double sine = Math.sin(angle);
            GL11.glColor4f(red, green, blue, alpha);
            GL11.glVertex2d(cx + cosine * innerRadius, cy + sine * innerRadius);
            GL11.glColor4f(red, green, blue, 0.0F);
            GL11.glVertex2d(cx + cosine * outerRadius, cy + sine * outerRadius);
        }
    }

    public static void frame(int x, int y, int w, int h, int sidebar) {
        rounded(x - 1, y - 1, w + 2, h + 2, 0xAA7D6E6B);
        rounded(x, y, w, h, 0xF3110E0E);
        rounded(x + 1, y + 1, sidebar, h - 2, 0xE8171111);
        Gui.drawRect(x + sidebar - 8, y + 1, x + sidebar + 1, y + h - 1, 0xE8171111);
        rounded(x + sidebar, y + 1, w - sidebar - 1, h - 2, 0xE8241716);
        Gui.drawRect(x + sidebar, y + 1, x + sidebar + 8, y + h - 1, 0xE8241716);
        Gui.drawRect(x + sidebar, y + 1, x + sidebar + 1, y + h - 1, 0x665D4945);
    }

    public static void button(FontRenderer font, String label, int x, int y, int w, int h,
                              boolean hovered, boolean active, boolean danger) {
        int color = danger ? (hovered ? 0xFFF04444 : ACCENT)
                : active ? 0xBB493333 : hovered ? 0xA13D3030 : 0x80201C1C;
        if (active && !danger) {
            rounded(x, y, w, h, ACCENT);
            rounded(x + 1, y + 1, w - 2, h - 2, color);
        } else {
            rounded(x, y, w, h, color);
        }
        String visible = font.trimStringToWidth(label, w - 12);
        font.drawStringWithShadow(visible, x + (w - font.getStringWidth(visible)) / 2,
                y + (h - font.FONT_HEIGHT) / 2, TEXT);
    }

    public static void row(FontRenderer font, String label, int x, int y, int w, int h,
                           boolean hovered, boolean active) {
        int color = active ? 0xA0493333 : hovered ? 0x7F433434 : 0x5E1C1919;
        if (active) {
            rounded(x, y, w, h, ACCENT);
            rounded(x + 1, y + 1, w - 2, h - 2, color);
        } else {
            rounded(x, y, w, h, color);
        }
        font.drawStringWithShadow(font.trimStringToWidth(label, w - 14), x + 9,
                y + (h - font.FONT_HEIGHT) / 2, active ? TEXT : MUTED);
    }
}
