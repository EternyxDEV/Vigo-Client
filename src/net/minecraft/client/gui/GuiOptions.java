package net.minecraft.client.gui;

import fr.vigoria.client.guis.VigoriaMenuStyle;
import fr.vigoria.client.configs.ConfigManager;
import fr.vigoria.client.settings.Settings;
import fr.vigoria.client.settings.SettingsManager;
import fr.vigoria.client.settings.guis.GuiMovingModule;
import fr.vigoria.client.settings.guis.GuiSettings;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.SoundCategory;
import net.minecraft.src.Lang;
import org.lwjgl.input.Keyboard;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/** Options menu with a compact navigation rail and in-place key bindings. */
public class GuiOptions extends GuiScreen {
    private static final String[] SIDE = {
            "Général", "Interfaces", "Keystrokes", "Macros",
            "Graphismes", "Musiques & Sons", "Contrôles", "Langue", "Chat", "Packs de textures"
    };
    private static final String[] TABS = {
            "Général", "Gameplay", "Inventaire", "Mouvements", "Multijoueur", "Vigoria"
    };
    private static final String[] SHORT_TABS = {
            "Gén.", "Jeu", "Inv.", "Mouv.", "Multi", "Vigo."
    };
    private static final String[] VIDEO_CATEGORIES = {"Vidéo", "Détails", "Qualité", "Performance", "Animations", "Autres"};
    private static final GameSettings.Options[][] VIDEO_OPTIONS = {
            {GameSettings.Options.GRAPHICS, GameSettings.Options.RENDER_DISTANCE, GameSettings.Options.AMBIENT_OCCLUSION,
                    GameSettings.Options.FRAMERATE_LIMIT, GameSettings.Options.AO_LEVEL, GameSettings.Options.VIEW_BOBBING,
                    GameSettings.Options.GUI_SCALE, GameSettings.Options.ADVANCED_OPENGL, GameSettings.Options.GAMMA,
                    GameSettings.Options.CHUNK_LOADING, GameSettings.Options.FOG_FANCY, GameSettings.Options.FOG_START},
            {GameSettings.Options.CLOUDS, GameSettings.Options.CLOUD_HEIGHT, GameSettings.Options.TREES, GameSettings.Options.GRASS,
                    GameSettings.Options.WATER, GameSettings.Options.RAIN, GameSettings.Options.SKY, GameSettings.Options.STARS,
                    GameSettings.Options.SUN_MOON, GameSettings.Options.SHOW_CAPES, GameSettings.Options.DEPTH_FOG,
                    GameSettings.Options.HELD_ITEM_TOOLTIPS, GameSettings.Options.TRANSLUCENT_BLOCKS,
                    GameSettings.Options.DROPPED_ITEMS, GameSettings.Options.VIGNETTE, GameSettings.Options.DYNAMIC_FOV},
            {GameSettings.Options.MIPMAP_LEVELS, GameSettings.Options.MIPMAP_TYPE, GameSettings.Options.ANISOTROPIC_FILTERING,
                    GameSettings.Options.AA_LEVEL, GameSettings.Options.CLEAR_WATER, GameSettings.Options.RANDOM_MOBS,
                    GameSettings.Options.BETTER_GRASS, GameSettings.Options.BETTER_SNOW, GameSettings.Options.CUSTOM_FONTS,
                    GameSettings.Options.CUSTOM_COLORS, GameSettings.Options.SWAMP_COLORS, GameSettings.Options.SMOOTH_BIOMES,
                    GameSettings.Options.CONNECTED_TEXTURES, GameSettings.Options.NATURAL_TEXTURES, GameSettings.Options.CUSTOM_SKY,
                    GameSettings.Options.DYNAMIC_LIGHTS},
            {GameSettings.Options.SMOOTH_FPS, GameSettings.Options.SMOOTH_WORLD, GameSettings.Options.LOAD_FAR,
                    GameSettings.Options.PRELOADED_CHUNKS, GameSettings.Options.CHUNK_UPDATES,
                    GameSettings.Options.CHUNK_UPDATES_DYNAMIC, GameSettings.Options.FAST_MATH,
                    GameSettings.Options.LAZY_CHUNK_LOADING, GameSettings.Options.FAST_RENDER},
            {GameSettings.Options.ANIMATED_WATER, GameSettings.Options.ANIMATED_LAVA, GameSettings.Options.ANIMATED_FIRE,
                    GameSettings.Options.ANIMATED_PORTAL, GameSettings.Options.ANIMATED_REDSTONE,
                    GameSettings.Options.ANIMATED_EXPLOSION, GameSettings.Options.ANIMATED_FLAME,
                    GameSettings.Options.ANIMATED_SMOKE, GameSettings.Options.VOID_PARTICLES,
                    GameSettings.Options.WATER_PARTICLES, GameSettings.Options.RAIN_SPLASH,
                    GameSettings.Options.PORTAL_PARTICLES, GameSettings.Options.POTION_PARTICLES,
                    GameSettings.Options.DRIPPING_WATER_LAVA, GameSettings.Options.ANIMATED_TERRAIN,
                    GameSettings.Options.ANIMATED_ITEMS, GameSettings.Options.ANIMATED_TEXTURES, GameSettings.Options.PARTICLES},
            {GameSettings.Options.LAGOMETER, GameSettings.Options.PROFILER, GameSettings.Options.WEATHER,
                    GameSettings.Options.TIME, GameSettings.Options.USE_FULLSCREEN, GameSettings.Options.FULLSCREEN_MODE,
                    GameSettings.Options.SHOW_FPS, GameSettings.Options.AUTOSAVE_TICKS, GameSettings.Options.ANAGLYPH}
    };

    private final GuiScreen previous;
    private final GameSettings settings;
    private int panelX, panelY, panelW, panelH, sidebarW;
    private int selectedTab = 3;
    private int selectedSide = 6;
    private int videoCategory;
    private int keyPage;
    private boolean generalPage;
    private int generalPageNumber;
    private KeyBinding editing;
    private GuiTextField[] macroFields;
    private SoundCategory draggingSound;

    public GuiOptions(GuiScreen previous, GameSettings settings) {
        this.previous = previous;
        this.settings = settings;
    }

    @Override
    public void initGui() {
        panelW = Math.min(width - 32, Math.min(740, Math.max(300, (int)(width * 0.82F))));
        panelH = Math.min(height - 32, Math.min(440, Math.max(178, (int)(height * 0.78F))));
        panelX = (width - panelW) / 2;
        panelY = (height - panelH) / 2;
        sidebarW = Math.min(190, Math.max(100, panelW / 4));
        initializeMacroFields();
    }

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

    private int contentX() { return panelX + sidebarW + 22; }
    private int contentW() { return panelW - sidebarW - 44; }
    private int tabY() { return panelY + 51; }
    private int tabW() { return Math.max(25, (contentW() - 15) / TABS.length); }
    private int rowY() { return panelY + 82; }
    private int generalRowY() { return panelY + 95; }
    private int rowStep() { return Math.max(18, Math.min(29, (panelH - 128) / 5)); }
    private int colW() { return (contentW() - 7) / 2; }

    private KeyBinding[] keys() {
        switch (selectedTab) {
            case 0:
                return new KeyBinding[] {settings.keyBindScreenshot, settings.keyBindTogglePerspective, settings.keyBindSmoothCamera};
            case 1:
                return new KeyBinding[] {settings.keyBindAttack, settings.keyBindUseItem, settings.keyBindDrop,
                        settings.keyBindPickBlock, settings.keyBindSprint};
            case 2:
                KeyBinding[] inventory = new KeyBinding[1 + settings.keyBindsHotbar.length];
                inventory[0] = settings.keyBindInventory;
                System.arraycopy(settings.keyBindsHotbar, 0, inventory, 1, settings.keyBindsHotbar.length);
                return inventory;
            case 3:
                return new KeyBinding[] {settings.keyBindRight, settings.keyBindLeft, settings.keyBindForward,
                        settings.keyBindBack, settings.keyBindSneak, settings.keyBindJump};
            case 4:
                return new KeyBinding[] {settings.keyBindChat, settings.keyBindPlayerList, settings.keyBindCommand};
            default:
                return new KeyBinding[] {settings.keyBindToggleSprint, settings.keyBingToggleSneak,
                        settings.keyBindMacroCus1, settings.keyBindMacroCus2, settings.keyBindMacroCus3,
                        settings.openEmoteWheel};
        }
    }

    private String keyName(KeyBinding binding) {
        if (binding == settings.keyBindRight) return "Aller à droite";
        if (binding == settings.keyBindLeft) return "Aller à gauche";
        if (binding == settings.keyBindForward) return "Avancer";
        if (binding == settings.keyBindBack) return "Reculer";
        if (binding == settings.keyBindSneak) return "S'accroupir";
        if (binding == settings.keyBindJump) return "Sauter";
        return I18n.format(binding.getKeyDescription(), new Object[0]);
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float ticks) {
        drawGradientRect(0, 0, width, height, 0x99000000, 0xB8000000);
        VigoriaMenuStyle.frame(panelX, panelY, panelW, panelH, sidebarW);
        fontRendererObj.drawStringWithShadow("Options", panelX + 16, panelY + 18, VigoriaMenuStyle.TEXT);
        fontRendererObj.drawStringWithShadow(generalPage ? "Général" : selectedSide == 3 ? "Macros"
                        : selectedSide == 4 ? "Graphismes" : selectedSide == 5 ? "Musiques & Sons" : "Contrôles",
                contentX(), panelY + 18, VigoriaMenuStyle.TEXT);
        fontRendererObj.drawStringWithShadow("×", panelX + panelW - 20, panelY + 17, VigoriaMenuStyle.MUTED);

        if (panelH >= 250) {
            fontRendererObj.drawStringWithShadow("Vigoria", panelX + 15, sideY(0) - 13, VigoriaMenuStyle.MUTED);
            fontRendererObj.drawStringWithShadow("Minecraft", panelX + 15, sideY(4) - 13, VigoriaMenuStyle.MUTED);
        }
        for (int i = 0; i < SIDE.length; i++) {
            int y = sideY(i);
            VigoriaMenuStyle.row(fontRendererObj, SIDE[i], panelX + 9, y, sidebarW - 18,
                    sideStep() - 2, VigoriaMenuStyle.inside(mouseX, mouseY, panelX + 9, y, sidebarW - 18, sideStep() - 2),
                    i == (generalPage ? 0 : selectedSide));
        }
        int doneY = panelY + panelH - 33;
        VigoriaMenuStyle.button(fontRendererObj, "Terminé", panelX + 10, doneY, sidebarW - 20, 23,
                VigoriaMenuStyle.inside(mouseX, mouseY, panelX + 10, doneY, sidebarW - 20, 23), false, true);

        if (generalPage) {
            drawGeneral(mouseX, mouseY);
            return;
        }

        if (selectedSide == 3) { drawMacros(mouseX, mouseY); return; }
        if (selectedSide == 4) { drawGraphics(mouseX, mouseY); return; }
        if (selectedSide == 5) { drawSounds(mouseX, mouseY); return; }

        for (int i = 0; i < TABS.length; i++) {
            int x = contentX() + i * (tabW() + 3);
            VigoriaMenuStyle.button(fontRendererObj, tabW() < 65 ? SHORT_TABS[i] : TABS[i],
                    x, tabY(), tabW(), 19, VigoriaMenuStyle.inside(mouseX, mouseY, x, tabY(), tabW(), 19),
                    selectedTab == i, false);
        }

        KeyBinding[] bindings = keys();
        int maxRows = Math.max(1, (doneY - rowY() - 9) / rowStep());
        int pageSize = maxRows * 2;
        int pages = Math.max(1, (bindings.length + pageSize - 1) / pageSize);
        keyPage = Math.min(keyPage, pages - 1);
        int shown = Math.min(pageSize, bindings.length - keyPage * pageSize);
        for (int i = 0; i < shown; i++) {
            KeyBinding key = bindings[keyPage * pageSize + i];
            if (key == null) continue;
            int x = contentX() + (i % 2) * (colW() + 7);
            int y = rowY() + (i / 2) * rowStep();
            int h = rowStep() - 4;
            int keyW = Math.min(65, Math.max(30, colW() / 3));
            int keyX = x + colW() - keyW - 22;
            int resetX = x + colW() - 18;
            VigoriaMenuStyle.rounded(x, y, colW(), h,
                    VigoriaMenuStyle.inside(mouseX, mouseY, x, y, colW(), h) ? 0xA13D2929 : 0x81201B1B);
            String label = fontRendererObj.trimStringToWidth(keyName(key), Math.max(12, keyX - x - 12));
            fontRendererObj.drawStringWithShadow(label, x + 8, y + (h - fontRendererObj.FONT_HEIGHT) / 2,
                    VigoriaMenuStyle.TEXT);
            VigoriaMenuStyle.button(fontRendererObj,
                    editing == key ? "..." : GameSettings.getKeyDisplayString(key.getKeyCode()),
                    keyX, y + 2, keyW, h - 4,
                    VigoriaMenuStyle.inside(mouseX, mouseY, keyX, y + 2, keyW, h - 4), editing == key, false);
            if (key.getKeyCode() != key.getKeyCodeDefault()) {
                fontRendererObj.drawStringWithShadow("R", resetX + 3, y + (h - fontRendererObj.FONT_HEIGHT) / 2,
                        VigoriaMenuStyle.MUTED);
            }
        }
        int resetY = rowY() + Math.min(maxRows, (shown + 1) / 2) * rowStep() + 5;
        if (resetY + 20 >= doneY) resetY = panelY + panelH - 28;
        int resetW = Math.min(pages > 1 ? contentW() - 70 : contentW(), 180);
        if (resetW > 40) {
            VigoriaMenuStyle.button(fontRendererObj, "Réinitialiser les touches", contentX(), resetY,
                    resetW, 19, VigoriaMenuStyle.inside(mouseX, mouseY, contentX(), resetY, resetW, 19),
                    false, false);
        }
        if (pages > 1) {
            int navX = contentX() + contentW() - 67;
            int navY = panelY + panelH - 28;
            VigoriaMenuStyle.button(fontRendererObj, "<", navX, navY, 20, 19,
                    VigoriaMenuStyle.inside(mouseX, mouseY, navX, navY, 20, 19), false, false);
            fontRendererObj.drawStringWithShadow((keyPage + 1) + "/" + pages, navX + 23, navY + 5,
                    VigoriaMenuStyle.MUTED);
            VigoriaMenuStyle.button(fontRendererObj, ">", navX + 47, navY, 20, 19,
                    VigoriaMenuStyle.inside(mouseX, mouseY, navX + 47, navY, 20, 19), false, false);
        }
    }

    private void drawGeneral(int mouseX, int mouseY) {
        SettingsManager manager = SettingsManager.getInstance();
        if (manager == null) return;
        List<Settings> entries = manager.getSettings();
        int rows = Math.max(1, (panelY + panelH - 43 - generalRowY()) / rowStep());
        int pageSize = rows * 2;
        int pages = Math.max(1, (entries.size() + pageSize - 1) / pageSize);
        generalPageNumber = Math.min(generalPageNumber, pages - 1);
        fontRendererObj.drawStringWithShadow("Minecraft", contentX(), panelY + 45, VigoriaMenuStyle.MUTED);
        int optionsY = panelY + 62;
        VigoriaMenuStyle.button(fontRendererObj, "FOV -", contentX(), optionsY, 43, 19,
                VigoriaMenuStyle.inside(mouseX, mouseY, contentX(), optionsY, 43, 19), false, false);
        fontRendererObj.drawStringWithShadow(String.valueOf((int)settings.fovSetting), contentX() + 49,
                optionsY + 6, VigoriaMenuStyle.TEXT);
        VigoriaMenuStyle.button(fontRendererObj, "FOV +", contentX() + 70, optionsY, 43, 19,
                VigoriaMenuStyle.inside(mouseX, mouseY, contentX() + 70, optionsY, 43, 19), false, false);
        if (contentW() > 230) {
            VigoriaMenuStyle.button(fontRendererObj, settings.getKeyBinding(GameSettings.Options.DIFFICULTY),
                    contentX() + 120, optionsY, contentW() - 120, 19,
                    VigoriaMenuStyle.inside(mouseX, mouseY, contentX() + 120, optionsY, contentW() - 120, 19),
                    false, false);
        }
        for (int i = 0; i < pageSize && generalPageNumber * pageSize + i < entries.size(); i++) {
            Settings entry = entries.get(generalPageNumber * pageSize + i);
            int x = contentX() + (i % 2) * (colW() + 7);
            int y = generalRowY() + (i / 2) * rowStep();
            int h = rowStep() - 4;
            VigoriaMenuStyle.rounded(x, y, colW(), h,
                    VigoriaMenuStyle.inside(mouseX, mouseY, x, y, colW(), h) ? 0xA13D2929 : 0x81201B1B);
            String name = fontRendererObj.trimStringToWidth(entry.getName().replace('&', '§'), colW() - 45);
            fontRendererObj.drawStringWithShadow(name, x + 7, y + (h - fontRendererObj.FONT_HEIGHT) / 2,
                    VigoriaMenuStyle.TEXT);
            VigoriaMenuStyle.button(fontRendererObj, entry.active() ? "Oui" : "Non",
                    x + colW() - 36, y + 2, 32, h - 4,
                    VigoriaMenuStyle.inside(mouseX, mouseY, x + colW() - 36, y + 2, 32, h - 4),
                    entry.active(), false);
        }
        if (pages > 1) {
            int navY = panelY + panelH - 28;
            VigoriaMenuStyle.button(fontRendererObj, "<", contentX(), navY, 20, 17,
                    VigoriaMenuStyle.inside(mouseX, mouseY, contentX(), navY, 20, 17), false, false);
            fontRendererObj.drawStringWithShadow((generalPageNumber + 1) + "/" + pages,
                    contentX() + 27, navY + 4, VigoriaMenuStyle.MUTED);
            VigoriaMenuStyle.button(fontRendererObj, ">", contentX() + 53, navY, 20, 17,
                    VigoriaMenuStyle.inside(mouseX, mouseY, contentX() + 53, navY, 20, 17), false, false);
        }
    }

    private void drawGraphics(int mouseX, int mouseY) {
        int tabY = panelY + 45;
        int tabW = (contentW() - 15) / VIDEO_CATEGORIES.length;
        for (int i = 0; i < VIDEO_CATEGORIES.length; i++) {
            int x = contentX() + i * (tabW + 3);
            String label = panelW < 520 ? new String[] {"Vid.", "Dét.", "Qual.", "Perf.", "Anim.", "Autres"}[i]
                    : VIDEO_CATEGORIES[i];
            VigoriaMenuStyle.button(fontRendererObj, label, x, tabY, tabW, 19,
                    VigoriaMenuStyle.inside(mouseX, mouseY, x, tabY, tabW, 19), videoCategory == i, false);
        }
        drawVideoOptions(VIDEO_OPTIONS[videoCategory], mouseX, mouseY, panelY + 75);
        if (videoCategory == 4) {
            int y = panelY + panelH - 59;
            VigoriaMenuStyle.button(fontRendererObj, "Tout activer", contentX(), y, 100, 19,
                    VigoriaMenuStyle.inside(mouseX, mouseY, contentX(), y, 100, 19), false, false);
            VigoriaMenuStyle.button(fontRendererObj, "Tout désactiver", contentX() + 106, y, 112, 19,
                    VigoriaMenuStyle.inside(mouseX, mouseY, contentX() + 106, y, 112, 19), false, false);
        }
        if (videoCategory == 0) {
            int x = contentX() + contentW() - 86;
            int y = panelY + panelH - 59;
            VigoriaMenuStyle.button(fontRendererObj, Lang.get("of.options.shaders"), x, y, 86, 19,
                    VigoriaMenuStyle.inside(mouseX, mouseY, x, y, 86, 19), false, false);
        }
    }

    private void drawVideoOptions(GameSettings.Options[] options, int mouseX, int mouseY, int firstY) {
        int doneY = panelY + panelH - 33;
        int step = Math.max(24, Math.min(34, (doneY - firstY - 5) / Math.max(1, (options.length + 1) / 2)));
        int cardH = step - 4;
        for (int i = 0; i < options.length; i++) {
            GameSettings.Options option = options[i];
            int x = contentX() + (i % 2) * (colW() + 7);
            int y = firstY + (i / 2) * step;
            if (y + cardH > doneY - (videoCategory == 4 || videoCategory == 0 ? 29 : 0)) break;
            VigoriaMenuStyle.rounded(x, y, colW(), cardH,
                    VigoriaMenuStyle.inside(mouseX, mouseY, x, y, colW(), cardH) ? 0xA13D2929 : 0x81201B1B);
            String full = settings.getKeyBinding(option);
            int split = full.indexOf(':');
            String label = split >= 0 ? full.substring(0, split) : I18n.format(option.getEnumString(), new Object[0]);
            String value = split >= 0 ? full.substring(split + 1).trim() : full;
            int valueW = Math.min(82, colW() / 2);
            fontRendererObj.drawStringWithShadow(fontRendererObj.trimStringToWidth(label, colW() - valueW - 20),
                    x + 8, y + (cardH - fontRendererObj.FONT_HEIGHT) / 2, VigoriaMenuStyle.TEXT);
            fontRendererObj.drawStringWithShadow(fontRendererObj.trimStringToWidth(value, valueW),
                    x + colW() - valueW - 8, y + (cardH - fontRendererObj.FONT_HEIGHT) / 2, VigoriaMenuStyle.MUTED);
            if (option.getEnumFloat()) {
                float valueNow = settings.getOptionFloatValue(option);
                float progress = option.normalizeValue(valueNow);
                int trackX = x + 8, trackY = y + cardH - 4, trackW = colW() - 16;
                VigoriaMenuStyle.rounded(trackX, trackY, trackW, 2, 0xFF40302D);
                VigoriaMenuStyle.rounded(trackX, trackY, Math.max(2, (int)(trackW * Math.max(0, Math.min(1, progress)))), 2, VigoriaMenuStyle.ACCENT);
            }
        }
    }

    private void drawSounds(int mouseX, int mouseY) {
        SoundCategory[] categories = SoundCategory.values();
        int firstY = panelY + 62;
        int step = Math.max(28, Math.min(42, (panelH - 110) / 5));
        int cardH = step - 5;
        for (int i = 0; i < categories.length; i++) {
            SoundCategory category = categories[i];
            int x = category == SoundCategory.MASTER ? contentX() : contentX() + ((i - 1) % 2) * (colW() + 7);
            int y = category == SoundCategory.MASTER ? firstY : firstY + (((i - 1) / 2) + 1) * step;
            int w = category == SoundCategory.MASTER ? contentW() : colW();
            if (y + cardH > panelY + panelH - 38) break;
            VigoriaMenuStyle.rounded(x, y, w, cardH,
                    VigoriaMenuStyle.inside(mouseX, mouseY, x, y, w, cardH) ? 0xA13D2929 : 0x81201B1B);
            String label = I18n.format("soundCategory." + category.getCategoryName(), new Object[0]);
            float value = settings.getSoundLevel(category);
            String percent = value == 0.0F ? I18n.format("options.off", new Object[0]) : (int)(value * 100.0F) + "%";
            fontRendererObj.drawStringWithShadow(fontRendererObj.trimStringToWidth(label, w - 76), x + 8,
                    y + (cardH - fontRendererObj.FONT_HEIGHT) / 2, VigoriaMenuStyle.TEXT);
            fontRendererObj.drawStringWithShadow(percent, x + w - fontRendererObj.getStringWidth(percent) - 8,
                    y + (cardH - fontRendererObj.FONT_HEIGHT) / 2, VigoriaMenuStyle.MUTED);
            int trackX = x + 8, trackY = y + cardH - 4, trackW = w - 16;
            VigoriaMenuStyle.rounded(trackX, trackY, trackW, 2, 0xFF40302D);
            VigoriaMenuStyle.rounded(trackX, trackY, Math.max(2, (int)(trackW * value)), 2, VigoriaMenuStyle.ACCENT);
        }
    }

    private void drawMacros(int mouseX, int mouseY) {
        fontRendererObj.drawStringWithShadow("Écris la commande sans le /, puis enregistre.", contentX(), panelY + 37,
                VigoriaMenuStyle.MUTED);
        if (macroFields == null) initializeMacroFields();
        int step = macroStep();
        int firstY = panelY + 51;
        for (int i = 0; i < macroFields.length; i++) {
            int y = firstY + i * step;
            int h = step - 4;
            VigoriaMenuStyle.rounded(contentX(), y, contentW(), h,
                    VigoriaMenuStyle.inside(mouseX, mouseY, contentX(), y, contentW(), h) ? 0xA13D2929 : 0x81201B1B);
            fontRendererObj.drawStringWithShadow("Macro " + (i + 1), contentX() + 10,
                    y + (h - fontRendererObj.FONT_HEIGHT) / 2, VigoriaMenuStyle.TEXT);
            int fieldX = contentX() + 76, fieldY = y + (h - 16) / 2, fieldW = contentW() - 86;
            VigoriaMenuStyle.rounded(fieldX, fieldY, fieldW, 16, 0xA01A1515);
            GuiTextField field = macroFields[i];
            field.drawTextBox();
        }
        int saveY = panelY + panelH - 31;
        VigoriaMenuStyle.button(fontRendererObj, "Enregistrer les macros", contentX(), saveY, 170, 20,
                VigoriaMenuStyle.inside(mouseX, mouseY, contentX(), saveY, 170, 20), false, false);
    }

    private void initializeMacroFields() {
        if (this.mc == null) return;
        List<String> lines = new ArrayList<String>();
        if (Minecraft.MacroCus != null && Minecraft.MacroCus.isFile()) {
            try { lines = java.nio.file.Files.readAllLines(Minecraft.MacroCus.toPath(), java.nio.charset.Charset.defaultCharset()); }
            catch (IOException ignored) { }
        }
        macroFields = new GuiTextField[3];
        int step = macroStep();
        for (int i = 0; i < macroFields.length; i++) {
            int x = contentX() + 81;
            int y = panelY + 51 + i * step + (step - 16) / 2;
            macroFields[i] = new GuiTextField(fontRendererObj, x, y, contentW() - 96, 12);
            macroFields[i].func_146203_f(100);
            macroFields[i].func_146185_a(false);
            if (i < lines.size()) macroFields[i].setText(lines.get(i));
        }
    }

    private int macroStep() {
        return Math.max(30, Math.min(58, (panelH - 113) / 3));
    }

    private void saveMacros() {
        if (Minecraft.MacroCus == null || macroFields == null) return;
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(Minecraft.MacroCus))) {
            for (GuiTextField field : macroFields) {
                writer.write(field.getText());
                writer.newLine();
            }
            mc.ingameGUI.getChatGUI().func_146227_a(new net.minecraft.util.ChatComponentText("§aMacros enregistrées."));
        } catch (IOException exception) {
            mc.ingameGUI.getChatGUI().func_146227_a(new net.minecraft.util.ChatComponentText("§cImpossible d'enregistrer les macros."));
        }
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int button) {
        if (editing != null) {
            settings.setKeyCodeSave(editing, -100 + button);
            editing = null;
            KeyBinding.resetKeyBindingArrayAndHash();
            return;
        }
        if (button != 0) return;
        if (VigoriaMenuStyle.inside(mouseX, mouseY, panelX + panelW - 27, panelY + 9, 22, 23)
                || VigoriaMenuStyle.inside(mouseX, mouseY, panelX + 10, panelY + panelH - 33, sidebarW - 20, 23)) {
            close();
            return;
        }
        for (int i = 0; i < SIDE.length; i++) {
            if (VigoriaMenuStyle.inside(mouseX, mouseY, panelX + 9, sideY(i), sidebarW - 18, sideStep() - 2)) {
                openSide(i);
                return;
            }
        }
        if (generalPage) {
            clickGeneral(mouseX, mouseY);
            return;
        }
        if (selectedSide == 3 || selectedSide == 4 || selectedSide == 5) {
            clickEmbeddedPage(mouseX, mouseY);
            return;
        }
        for (int i = 0; i < TABS.length; i++) {
            int x = contentX() + i * (tabW() + 3);
            if (VigoriaMenuStyle.inside(mouseX, mouseY, x, tabY(), tabW(), 19)) {
                selectedTab = i;
                keyPage = 0;
                return;
            }
        }
        KeyBinding[] bindings = keys();
        int doneY = panelY + panelH - 33;
        int maxRows = Math.max(1, (doneY - rowY() - 9) / rowStep());
        int pageSize = maxRows * 2;
        int pages = Math.max(1, (bindings.length + pageSize - 1) / pageSize);
        int shown = Math.min(pageSize, bindings.length - keyPage * pageSize);
        for (int i = 0; i < shown; i++) {
            KeyBinding key = bindings[keyPage * pageSize + i];
            if (key == null) continue;
            int x = contentX() + (i % 2) * (colW() + 7);
            int y = rowY() + (i / 2) * rowStep();
            int h = rowStep() - 4;
            int keyW = Math.min(65, Math.max(30, colW() / 3));
            int keyX = x + colW() - keyW - 22;
            if (VigoriaMenuStyle.inside(mouseX, mouseY, keyX, y + 2, keyW, h - 4)) {
                editing = key;
                return;
            }
            if (key.getKeyCode() != key.getKeyCodeDefault()
                    && VigoriaMenuStyle.inside(mouseX, mouseY, x + colW() - 18, y, 18, h)) {
                settings.setKeyCodeSave(key, key.getKeyCodeDefault());
                KeyBinding.resetKeyBindingArrayAndHash();
                return;
            }
        }
        int resetY = rowY() + Math.min(maxRows, (shown + 1) / 2) * rowStep() + 5;
        if (resetY + 20 >= doneY) resetY = panelY + panelH - 28;
        int resetW = Math.min(pages > 1 ? contentW() - 70 : contentW(), 180);
        if (resetW > 40 && VigoriaMenuStyle.inside(mouseX, mouseY, contentX(), resetY, resetW, 19)) {
            for (KeyBinding key : settings.keyBindings) {
                settings.setKeyCodeSave(key, key.getKeyCodeDefault());
            }
            KeyBinding.resetKeyBindingArrayAndHash();
            return;
        }
        if (pages > 1) {
            int navX = contentX() + contentW() - 67;
            int navY = panelY + panelH - 28;
            if (VigoriaMenuStyle.inside(mouseX, mouseY, navX, navY, 20, 19)) keyPage = Math.max(0, keyPage - 1);
            if (VigoriaMenuStyle.inside(mouseX, mouseY, navX + 47, navY, 20, 19)) keyPage = Math.min(pages - 1, keyPage + 1);
        }
    }

    private void clickGeneral(int mouseX, int mouseY) {
        SettingsManager manager = SettingsManager.getInstance();
        if (manager == null) return;
        List<Settings> entries = manager.getSettings();
        int optionsY = panelY + 62;
        if (VigoriaMenuStyle.inside(mouseX, mouseY, contentX(), optionsY, 43, 19)) {
            settings.setOptionFloatValue(GameSettings.Options.FOV, Math.max(30.0F, settings.fovSetting - 10.0F));
            settings.saveOptions();
            return;
        }
        if (VigoriaMenuStyle.inside(mouseX, mouseY, contentX() + 70, optionsY, 43, 19)) {
            settings.setOptionFloatValue(GameSettings.Options.FOV, Math.min(110.0F, settings.fovSetting + 10.0F));
            settings.saveOptions();
            return;
        }
        if (contentW() > 230 && VigoriaMenuStyle.inside(mouseX, mouseY,
                contentX() + 120, optionsY, contentW() - 120, 19)
                && (mc.theWorld == null || !mc.theWorld.getWorldInfo().isHardcoreModeEnabled())) {
            settings.setOptionValue(GameSettings.Options.DIFFICULTY, 1);
            settings.saveOptions();
            return;
        }
        int rows = Math.max(1, (panelY + panelH - 43 - generalRowY()) / rowStep());
        int pageSize = rows * 2;
        int pages = Math.max(1, (entries.size() + pageSize - 1) / pageSize);
        if (pages > 1) {
            int navY = panelY + panelH - 28;
            if (VigoriaMenuStyle.inside(mouseX, mouseY, contentX(), navY, 20, 17)) {
                generalPageNumber = Math.max(0, generalPageNumber - 1);
                return;
            }
            if (VigoriaMenuStyle.inside(mouseX, mouseY, contentX() + 53, navY, 20, 17)) {
                generalPageNumber = Math.min(pages - 1, generalPageNumber + 1);
                return;
            }
        }
        for (int i = 0; i < pageSize && generalPageNumber * pageSize + i < entries.size(); i++) {
            int x = contentX() + (i % 2) * (colW() + 7);
            int y = generalRowY() + (i / 2) * rowStep();
            if (VigoriaMenuStyle.inside(mouseX, mouseY, x, y, colW(), rowStep() - 4)) {
                entries.get(generalPageNumber * pageSize + i).execute();
                ConfigManager.getInstance().saveOptions();
                return;
            }
        }
    }

    private void clickEmbeddedPage(int mouseX, int mouseY) {
        if (selectedSide == 3) {
            if (macroFields == null) initializeMacroFields();
            for (GuiTextField field : macroFields) field.mouseClicked(mouseX, mouseY, 0);
            int saveY = panelY + panelH - 31;
            if (VigoriaMenuStyle.inside(mouseX, mouseY, contentX(), saveY, 170, 20)) saveMacros();
            return;
        }
        if (selectedSide == 4) {
            int tabY = panelY + 45;
            int tabW = (contentW() - 15) / VIDEO_CATEGORIES.length;
            for (int i = 0; i < VIDEO_CATEGORIES.length; i++) {
                int x = contentX() + i * (tabW + 3);
                if (VigoriaMenuStyle.inside(mouseX, mouseY, x, tabY, tabW, 19)) {
                    videoCategory = i;
                    return;
                }
            }
            if (videoCategory == 4) {
                int y = panelY + panelH - 59;
                if (VigoriaMenuStyle.inside(mouseX, mouseY, contentX(), y, 100, 19)) {
                    setAnimations(true);
                    return;
                }
                if (VigoriaMenuStyle.inside(mouseX, mouseY, contentX() + 106, y, 112, 19)) {
                    setAnimations(false);
                    return;
                }
            }
            if (videoCategory == 0) {
                int x = contentX() + contentW() - 86;
                int y = panelY + panelH - 59;
                if (VigoriaMenuStyle.inside(mouseX, mouseY, x, y, 86, 19)) {
                    settings.saveOptions();
                    mc.displayGuiScreen(new shadersmod.client.GuiShaders(this, settings));
                    return;
                }
            }
            GameSettings.Options[] options = VIDEO_OPTIONS[videoCategory];
            int firstY = panelY + 75;
            int doneY = panelY + panelH - 33;
            int step = Math.max(24, Math.min(34, (doneY - firstY - 5) / Math.max(1, (options.length + 1) / 2)));
            int cardH = step - 4;
            for (int i = 0; i < options.length; i++) {
                GameSettings.Options option = options[i];
                int x = contentX() + (i % 2) * (colW() + 7);
                int y = firstY + (i / 2) * step;
                if (y + cardH > doneY - (videoCategory == 4 || videoCategory == 0 ? 29 : 0)) break;
                if (!VigoriaMenuStyle.inside(mouseX, mouseY, x, y, colW(), cardH)) continue;
                if (option.getEnumFloat()) {
                    float progress = Math.max(0.0F, Math.min(1.0F, (mouseX - x - 8.0F) / Math.max(1.0F, colW() - 16.0F)));
                    settings.setOptionFloatValue(option, option.denormalizeValue(progress));
                } else {
                    int oldGuiScale = settings.guiScale;
                    settings.setOptionValue(option, 1);
                    if (oldGuiScale != settings.guiScale) {
                        ScaledResolution resolution = new ScaledResolution(mc, mc.displayWidth, mc.displayHeight);
                        setWorldAndResolution(mc, resolution.getScaledWidth(), resolution.getScaledHeight());
                    }
                }
                settings.saveOptions();
                return;
            }
            return;
        }
        if (selectedSide == 5) {
            for (SoundCategory category : SoundCategory.values()) {
                int[] bounds = soundBounds(category);
                if (!VigoriaMenuStyle.inside(mouseX, mouseY, bounds[0], bounds[1], bounds[2], bounds[3])) continue;
                draggingSound = category;
                setSoundFromMouse(category, mouseX, bounds[0], bounds[2]);
                return;
            }
        }
    }

    private int[] soundBounds(SoundCategory category) {
        SoundCategory[] categories = SoundCategory.values();
        int index = 0;
        for (int i = 0; i < categories.length; i++) if (categories[i] == category) index = i;
        int firstY = panelY + 62;
        int step = Math.max(28, Math.min(42, (panelH - 110) / 5));
        int cardH = step - 5;
        if (category == SoundCategory.MASTER) return new int[] {contentX(), firstY, contentW(), cardH};
        return new int[] {contentX() + ((index - 1) % 2) * (colW() + 7),
                firstY + (((index - 1) / 2) + 1) * step, colW(), cardH};
    }

    private void setSoundFromMouse(SoundCategory category, int mouseX, int x, int w) {
        float value = Math.max(0.0F, Math.min(1.0F, (mouseX - x - 8.0F) / Math.max(1.0F, w - 16.0F)));
        settings.setSoundLevel(category, value);
        settings.saveOptions();
    }

    private void setAnimations(boolean enabled) {
        settings.setAllAnimations(enabled);
    }

    @Override
    protected void mouseClickMove(int mouseX, int mouseY, int button, long timeSinceLastClick) {
        if (selectedSide == 5 && draggingSound != null && button == 0) {
            int[] bounds = soundBounds(draggingSound);
            setSoundFromMouse(draggingSound, mouseX, bounds[0], bounds[2]);
            return;
        }
        if (selectedSide == 4 && videoCategory >= 0) {
            GameSettings.Options[] options = VIDEO_OPTIONS[videoCategory];
            int firstY = panelY + 75;
            int doneY = panelY + panelH - 33;
            int step = Math.max(24, Math.min(34, (doneY - firstY - 5) / Math.max(1, (options.length + 1) / 2)));
            for (int i = 0; i < options.length; i++) {
                GameSettings.Options option = options[i];
                if (!option.getEnumFloat()) continue;
                int x = contentX() + (i % 2) * (colW() + 7);
                int y = firstY + (i / 2) * step;
                if (VigoriaMenuStyle.inside(mouseX, mouseY, x, y, colW(), step - 4)) {
                    float progress = Math.max(0.0F, Math.min(1.0F, (mouseX - x - 8.0F) / Math.max(1.0F, colW() - 16.0F)));
                    settings.setOptionFloatValue(option, option.denormalizeValue(progress));
                    settings.saveOptions();
                    return;
                }
            }
        }
        super.mouseClickMove(mouseX, mouseY, button, timeSinceLastClick);
    }

    @Override
    protected void mouseMovedOrUp(int mouseX, int mouseY, int state) {
        if (state == 0) draggingSound = null;
        super.mouseMovedOrUp(mouseX, mouseY, state);
    }

    void openSide(int index) {
        settings.saveOptions();
        switch (index) {
            case 0: generalPage = true; selectedSide = 0; break;
            case 1: mc.displayGuiScreen(new GuiMovingModule(this)); break;
            case 2:
            case 6: generalPage = false; selectedSide = index; selectedTab = 3; keyPage = 0; break;
            case 3: generalPage = false; selectedSide = 3; initializeMacroFields(); break;
            case 4: generalPage = false; selectedSide = 4; videoCategory = 0; break;
            case 5: generalPage = false; selectedSide = 5; break;
            case 7: mc.displayGuiScreen(new GuiLanguage(this, settings, mc.getLanguageManager())); break;
            case 8: mc.displayGuiScreen(new ScreenChatOptions(this, settings)); break;
            case 9: mc.displayGuiScreen(new GuiScreenResourcePacks(this)); break;
            default: break;
        }
    }

    private void close() {
        settings.saveOptions();
        mc.displayGuiScreen(previous);
    }

    @Override
    protected void keyTyped(char character, int code) {
        if (editing != null) {
            settings.setKeyCodeSave(editing, code == Keyboard.KEY_ESCAPE ? 0 : code);
            editing = null;
            KeyBinding.resetKeyBindingArrayAndHash();
            settings.saveOptions();
        } else if (code == Keyboard.KEY_ESCAPE) {
            close();
        } else if (selectedSide == 3 && macroFields != null) {
            for (GuiTextField field : macroFields) {
                if (field.isFocused()) {
                    field.textboxKeyTyped(character, code);
                    return;
                }
            }
        }
    }

    @Override
    public void updateScreen() {
        if (selectedSide == 3 && macroFields != null) {
            for (GuiTextField field : macroFields) field.updateCursorCounter();
        }
    }

    @Override
    public void onGuiClosed() {
        settings.saveOptions();
        if (ConfigManager.getInstance() != null) ConfigManager.getInstance().saveOptions();
    }
}
