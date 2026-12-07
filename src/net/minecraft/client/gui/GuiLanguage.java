package net.minecraft.client.gui;

import fr.vigoria.client.guis.VigoriaMenuStyle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.resources.Language;
import net.minecraft.client.resources.LanguageManager;
import net.minecraft.client.settings.GameSettings;
import org.lwjgl.input.Mouse;

/** Language picker inside the Vigoria Options layout. */
public class GuiLanguage extends VigoriaOptionsPage {
    private final GameSettings settings;
    private final LanguageManager languageManager;
    private final List<Language> languages = new ArrayList<Language>();
    private int scroll;

    public GuiLanguage(GuiScreen previous, GameSettings settings, LanguageManager languageManager) {
        super(previous);
        this.settings = settings;
        this.languageManager = languageManager;
    }

    @Override protected int section() { return 7; }
    @Override protected String pageTitle() { return I18n.format("options.language", new Object[0]); }

    @Override
    public void initGui() {
        super.initGui();
        languages.clear();
        languages.addAll(languageManager.getLanguages());
        Collections.sort(languages, new Comparator<Language>() {
            @Override public int compare(Language first, Language second) {
                return first.toString().compareToIgnoreCase(second.toString());
            }
        });
        clampScroll();
    }

    private int listTop() { return panelY + 47; }
    private int listBottom() { return panelY + panelH - 66; }
    private int visibleRows() { return Math.max(1, (listBottom() - listTop()) / 18); }
    private void clampScroll() { scroll = Math.max(0, Math.min(scroll, Math.max(0, languages.size() - visibleRows()))); }

    @Override
    public void drawScreen(int mouseX, int mouseY, float ticks) {
        drawChrome(mouseX, mouseY);
        int x = contentX();
        int w = contentW();
        int end = Math.min(languages.size(), scroll + visibleRows());
        for (int i = scroll; i < end; i++) {
            Language language = languages.get(i);
            int y = listTop() + (i - scroll) * 18;
            boolean selected = language.getLanguageCode().equals(languageManager.getCurrentLanguage().getLanguageCode());
            boolean hovered = VigoriaMenuStyle.inside(mouseX, mouseY, x, y, w - 9, 16);
            VigoriaMenuStyle.rounded(x, y, w - 9, 16,
                    selected ? 0xA0493333 : hovered ? 0xA13D3030 : 0x81201B1B);
            if (selected) Gui.drawRect(x, y + 2, x + 2, y + 14, VigoriaMenuStyle.ACCENT);
            fontRendererObj.setBidiFlag(true);
            fontRendererObj.drawStringWithShadow(fontRendererObj.trimStringToWidth(language.toString(), w - 22),
                    x + 8, y + 4, selected ? VigoriaMenuStyle.TEXT : VigoriaMenuStyle.MUTED);
            fontRendererObj.setBidiFlag(languageManager.getCurrentLanguage().isBidirectional());
        }
        if (languages.size() > visibleRows()) {
            int barX = x + w - 5;
            int trackH = visibleRows() * 18;
            Gui.drawRect(barX, listTop(), barX + 3, listTop() + trackH, 0x70483A39);
            int thumbH = Math.max(12, trackH * visibleRows() / languages.size());
            int thumbY = listTop() + (trackH - thumbH) * scroll / Math.max(1, languages.size() - visibleRows());
            Gui.drawRect(barX, thumbY, barX + 3, thumbY + thumbH, VigoriaMenuStyle.ACCENT);
        }
        String warning = "(" + I18n.format("options.languageWarning", new Object[0]) + ")";
        fontRendererObj.drawStringWithShadow(fontRendererObj.trimStringToWidth(warning, w), x,
                panelY + panelH - 61, VigoriaMenuStyle.MUTED);
        int unicodeY = panelY + panelH - 43;
        VigoriaMenuStyle.button(fontRendererObj, settings.getKeyBinding(GameSettings.Options.FORCE_UNICODE_FONT),
                x, unicodeY, Math.min(w, 200), 20,
                VigoriaMenuStyle.inside(mouseX, mouseY, x, unicodeY, Math.min(w, 200), 20), false, false);
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int button) {
        if (clickChrome(mouseX, mouseY, button) || button != 0) return;
        int x = contentX();
        int unicodeY = panelY + panelH - 43;
        if (VigoriaMenuStyle.inside(mouseX, mouseY, x, unicodeY, Math.min(contentW(), 200), 20)) {
            settings.setOptionValue(GameSettings.Options.FORCE_UNICODE_FONT, 1);
            settings.saveOptions();
            ScaledResolution resolution = new ScaledResolution(mc, mc.displayWidth, mc.displayHeight);
            setWorldAndResolution(mc, resolution.getScaledWidth(), resolution.getScaledHeight());
            return;
        }
        if (!VigoriaMenuStyle.inside(mouseX, mouseY, x, listTop(), contentW() - 9, visibleRows() * 18)) return;
        int index = scroll + (mouseY - listTop()) / 18;
        if (index >= languages.size()) return;
        Language language = languages.get(index);
        languageManager.setCurrentLanguage(language);
        settings.language = language.getLanguageCode();
        mc.refreshResources();
        fontRendererObj.setUnicodeFlag(languageManager.isCurrentLocaleUnicode() || settings.forceUnicodeFont);
        fontRendererObj.setBidiFlag(languageManager.isCurrentLanguageBidirectional());
        settings.saveOptions();
    }

    @Override
    public void handleMouseInput() {
        super.handleMouseInput();
        int wheel = Mouse.getEventDWheel();
        if (wheel != 0) {
            scroll += wheel < 0 ? 1 : -1;
            clampScroll();
        }
    }

    @Override protected void saveAndApply() { settings.saveOptions(); }
}
