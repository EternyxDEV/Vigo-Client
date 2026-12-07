package net.minecraft.client.gui;

import fr.vigoria.client.guis.VigoriaMenuStyle;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.GameSettings;

/** Chat settings with the same panel and controls as Vigoria Options. */
public class ScreenChatOptions extends VigoriaOptionsPage {
    private static final GameSettings.Options[] OPTIONS = {
            GameSettings.Options.CHAT_VISIBILITY, GameSettings.Options.CHAT_COLOR,
            GameSettings.Options.CHAT_LINKS, GameSettings.Options.CHAT_OPACITY,
            GameSettings.Options.CHAT_LINKS_PROMPT, GameSettings.Options.CHAT_SCALE,
            GameSettings.Options.CHAT_HEIGHT_FOCUSED, GameSettings.Options.CHAT_HEIGHT_UNFOCUSED,
            GameSettings.Options.CHAT_WIDTH, GameSettings.Options.SHOW_CAPE
    };

    private final GameSettings settings;
    private int page;
    private GameSettings.Options dragging;

    public ScreenChatOptions(GuiScreen previous, GameSettings settings) {
        super(previous);
        this.settings = settings;
    }

    @Override protected int section() { return 8; }
    @Override protected String pageTitle() { return I18n.format("options.chat.title", new Object[0]); }

    private int columns() { return contentW() >= 330 ? 2 : 1; }
    private int rows() { return Math.max(2, (panelH - 92) / 30); }
    private int pageSize() { return columns() * rows(); }
    private int pages() { return Math.max(1, (OPTIONS.length + pageSize() - 1) / pageSize()); }
    private int colW() { return (contentW() - (columns() - 1) * 8) / columns(); }
    private int rowX(int index) { return contentX() + (index % columns()) * (colW() + 8); }
    private int rowY(int index) { return panelY + 53 + (index / columns()) * 30; }

    @Override
    public void drawScreen(int mouseX, int mouseY, float ticks) {
        drawChrome(mouseX, mouseY);
        page = Math.min(page, pages() - 1);
        int first = page * pageSize();
        int end = Math.min(OPTIONS.length, first + pageSize());
        for (int i = first; i < end; i++) {
            int position = i - first;
            int x = rowX(position);
            int y = rowY(position);
            int w = colW();
            GameSettings.Options option = OPTIONS[i];
            boolean hovered = VigoriaMenuStyle.inside(mouseX, mouseY, x, y, w, 26);
            VigoriaMenuStyle.rounded(x, y, w, 26, hovered ? 0xA13D2929 : 0x81201B1B);
            String label = settings.getKeyBinding(option);
            int separator = label.lastIndexOf(": ");
            String name = separator >= 0 ? label.substring(0, separator) : label;
            String value = separator >= 0
                    ? fontRendererObj.trimStringToWidth(label.substring(separator + 2), w - 14) : "";
            int valueWidth = fontRendererObj.getStringWidth(value);
            int textY = y + (option.getEnumFloat() ? 3 : 9);
            int nameWidth = Math.max(0, w - 20 - valueWidth);
            fontRendererObj.drawStringWithShadow(fontRendererObj.trimStringToWidth(name, nameWidth),
                    x + 7, textY, VigoriaMenuStyle.TEXT);
            fontRendererObj.drawStringWithShadow(value, x + w - 7 - valueWidth,
                    textY, VigoriaMenuStyle.MUTED);
            if (option.getEnumFloat()) {
                float fraction = option.normalizeValue(settings.getOptionFloatValue(option));
                Gui.drawRect(x + 7, y + 20, x + w - 7, y + 23, 0xFF3B3231);
                int fill = x + 7 + (int) ((w - 14) * fraction);
                Gui.drawRect(x + 7, y + 20, fill, y + 23, VigoriaMenuStyle.ACCENT);
                VigoriaMenuStyle.rounded(fill - 2, y + 18, 5, 7, VigoriaMenuStyle.TEXT);
            }
        }
        if (pages() > 1) {
            int y = panelY + panelH - 30;
            VigoriaMenuStyle.button(fontRendererObj, "<", contentX(), y, 22, 18,
                    VigoriaMenuStyle.inside(mouseX, mouseY, contentX(), y, 22, 18), false, false);
            fontRendererObj.drawStringWithShadow((page + 1) + "/" + pages(), contentX() + 30, y + 5,
                    VigoriaMenuStyle.MUTED);
            VigoriaMenuStyle.button(fontRendererObj, ">", contentX() + 58, y, 22, 18,
                    VigoriaMenuStyle.inside(mouseX, mouseY, contentX() + 58, y, 22, 18), false, false);
        }
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int button) {
        if (clickChrome(mouseX, mouseY, button) || button != 0) return;
        if (pages() > 1) {
            int y = panelY + panelH - 30;
            if (VigoriaMenuStyle.inside(mouseX, mouseY, contentX(), y, 22, 18)) {
                page = Math.max(0, page - 1);
                return;
            }
            if (VigoriaMenuStyle.inside(mouseX, mouseY, contentX() + 58, y, 22, 18)) {
                page = Math.min(pages() - 1, page + 1);
                return;
            }
        }
        int first = page * pageSize();
        int end = Math.min(OPTIONS.length, first + pageSize());
        for (int i = first; i < end; i++) {
            int position = i - first;
            int x = rowX(position);
            int y = rowY(position);
            if (!VigoriaMenuStyle.inside(mouseX, mouseY, x, y, colW(), 26)) continue;
            GameSettings.Options option = OPTIONS[i];
            if (option.getEnumFloat()) {
                dragging = option;
                setSlider(option, mouseX, x);
            } else {
                settings.setOptionValue(option, 1);
            }
            return;
        }
    }

    private void setSlider(GameSettings.Options option, int mouseX, int x) {
        float fraction = (float) (mouseX - x - 7) / Math.max(1, colW() - 14);
        fraction = Math.max(0.0F, Math.min(1.0F, fraction));
        settings.setOptionFloatValue(option, option.denormalizeValue(fraction));
    }

    @Override
    protected void mouseClickMove(int mouseX, int mouseY, int button, long elapsed) {
        if (button != 0 || dragging == null) return;
        int first = page * pageSize();
        for (int i = first; i < Math.min(OPTIONS.length, first + pageSize()); i++) {
            if (OPTIONS[i] == dragging) {
                setSlider(dragging, mouseX, rowX(i - first));
                return;
            }
        }
    }

    @Override protected void mouseMovedOrUp(int mouseX, int mouseY, int button) { dragging = null; }
    @Override protected void saveAndApply() { settings.saveOptions(); }
}
