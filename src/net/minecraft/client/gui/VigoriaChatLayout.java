package net.minecraft.client.gui;

import net.minecraft.client.Minecraft;

/** Positions shared by the open chat screen and its message renderer. */
final class VigoriaChatLayout {
    private static final int OPEN_VERTICAL_OFFSET = 33;
    final int left;
    final int top;
    final int width;
    final int height;

    VigoriaChatLayout(Minecraft mc, int screenWidth, int screenHeight) {
        GuiNewChat chat = mc.ingameGUI.getChatGUI();
        float scale = chat.func_146244_h();
        left = 6;
        width = Math.min(screenWidth - 12, Math.max(250, (int) (chat.func_146228_f() * scale) + 56));
        height = Math.min(screenHeight - 16, Math.max(80, (int) (chat.func_146246_g() * scale) + 60));
        top = Math.max(8, screenHeight - height - 8 - OPEN_VERTICAL_OFFSET);
    }

    int right() { return left + width; }
    int bottom() { return top + height; }
    int inputTop() { return bottom() - 28; }
    int messageX() { return left + 42; }
    int messageTop() { return top + 23; }
    int messageBottom() { return inputTop() - 7; }
    int visibleRows(float scale) { return Math.max(1, (int) ((messageBottom() - messageTop()) / (9.0F * scale))); }
}
