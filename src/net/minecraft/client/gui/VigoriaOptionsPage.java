package net.minecraft.client.gui;

import fr.vigoria.client.guis.VigoriaMenuStyle;
import org.lwjgl.input.Keyboard;

/** Shared Options chrome for the language, chat and resource-pack pages. */
abstract class VigoriaOptionsPage extends GuiScreen {
    private static final String[] SIDE = {
            "Général", "Interfaces", "Keystrokes", "Macros",
            "Graphismes", "Musiques & Sons", "Contrôles", "Langue", "Chat", "Packs de textures"
    };

    protected final GuiScreen previous;
    protected int panelX, panelY, panelW, panelH, sidebarW;

    protected VigoriaOptionsPage(GuiScreen previous) {
        this.previous = previous;
    }

    protected abstract int section();
    protected abstract String pageTitle();

    protected void saveAndApply() {}

    @Override
    public void initGui() {
        panelW = Math.min(width - 32, Math.min(740, Math.max(300, (int) (width * 0.82F))));
        panelH = Math.min(height - 32, Math.min(440, Math.max(178, (int) (height * 0.78F))));
        panelX = (width - panelW) / 2;
        panelY = (height - panelH) / 2;
        sidebarW = Math.min(190, Math.max(100, panelW / 4));
    }

    protected final int contentX() { return panelX + sidebarW + 22; }
    protected final int contentW() { return panelW - sidebarW - 44; }

    private int sideStep() {
        if (panelH < 210) return 10;
        if (panelH < 250) return 11;
        return Math.max(12, Math.min(24, (panelH - 110) / 10));
    }

    private int sideY(int index) {
        if (panelH < 210) return panelY + 35 + index * sideStep() + (index >= 4 ? 4 : 0);
        if (panelH < 250) return panelY + 39 + index * sideStep() + (index >= 4 ? 5 : 0);
        return panelY + 53 + index * sideStep() + (index >= 4 ? 15 : 0);
    }

    protected final void drawChrome(int mouseX, int mouseY) {
        drawGradientRect(0, 0, width, height, 0x99000000, 0xB8000000);
        VigoriaMenuStyle.frame(panelX, panelY, panelW, panelH, sidebarW);
        fontRendererObj.drawStringWithShadow("Options", panelX + 16, panelY + 18, VigoriaMenuStyle.TEXT);
        fontRendererObj.drawStringWithShadow(pageTitle(), contentX(), panelY + 18, VigoriaMenuStyle.TEXT);
        fontRendererObj.drawStringWithShadow("×", panelX + panelW - 20, panelY + 17, VigoriaMenuStyle.MUTED);
        if (panelH >= 250) {
            fontRendererObj.drawStringWithShadow("Vigoria", panelX + 15, sideY(0) - 13, VigoriaMenuStyle.MUTED);
            fontRendererObj.drawStringWithShadow("Minecraft", panelX + 15, sideY(4) - 13, VigoriaMenuStyle.MUTED);
        }
        for (int i = 0; i < SIDE.length; i++) {
            int y = sideY(i);
            boolean hover = VigoriaMenuStyle.inside(mouseX, mouseY, panelX + 9, y, sidebarW - 18, sideStep() - 2);
            VigoriaMenuStyle.row(fontRendererObj, SIDE[i], panelX + 9, y, sidebarW - 18,
                    sideStep() - 2, hover, i == section());
        }
        int doneY = panelY + panelH - 33;
        VigoriaMenuStyle.button(fontRendererObj, "Terminé", panelX + 10, doneY, sidebarW - 20, 23,
                VigoriaMenuStyle.inside(mouseX, mouseY, panelX + 10, doneY, sidebarW - 20, 23), false, true);
    }

    protected final boolean clickChrome(int mouseX, int mouseY, int button) {
        if (button != 0) return false;
        if (VigoriaMenuStyle.inside(mouseX, mouseY, panelX + panelW - 27, panelY + 9, 22, 23)
                || VigoriaMenuStyle.inside(mouseX, mouseY, panelX + 10, panelY + panelH - 33, sidebarW - 20, 23)) {
            close();
            return true;
        }
        for (int i = 0; i < SIDE.length; i++) {
            if (!VigoriaMenuStyle.inside(mouseX, mouseY, panelX + 9, sideY(i), sidebarW - 18, sideStep() - 2)) continue;
            if (i != section()) {
                saveAndApply();
                if (previous instanceof GuiOptions) {
                    GuiOptions options = (GuiOptions) previous;
                    mc.displayGuiScreen(options);
                    options.openSide(i);
                } else {
                    GuiOptions options = new GuiOptions(previous, mc.gameSettings);
                    mc.displayGuiScreen(options);
                    options.openSide(i);
                }
            }
            return true;
        }
        return false;
    }

    protected final void close() {
        saveAndApply();
        mc.displayGuiScreen(previous);
    }

    @Override
    protected void keyTyped(char character, int code) {
        if (code == Keyboard.KEY_ESCAPE) close();
    }
}
