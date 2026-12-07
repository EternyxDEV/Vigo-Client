package fr.vigoria.client.cosmetics.gui;

import fr.vigoria.client.Vigoria;
import fr.vigoria.client.battlepass.utils.ClientProfile;
import fr.vigoria.client.configs.Config;
import fr.vigoria.client.configs.ConfigManager;
import fr.vigoria.client.cosmetics.cosmetics.CosmeticModel;
import fr.vigoria.client.cosmetics.cosmetics.CosmeticType;
import fr.vigoria.client.cosmetics.emoticons.AnimatedEntity;
import fr.vigoria.client.cosmetics.emoticons.common.emotes.Emote;
import fr.vigoria.client.cosmetics.emoticons.common.emotes.Emotes;
import fr.vigoria.client.cosmetics.profile.CosmeticProfile;
import fr.vigoria.client.cosmetics.profile.CosmeticsManager;
import fr.vigoria.client.guis.VigoriaMenuStyle;
import fr.vigoria.client.guis.old.added.HScreen;
import fr.vigoria.client.resources.Resource;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** Cosmetics catalogue using the same dark, rounded panels as Vigoria's options. */
public final class GuiCosmetics extends HScreen {
    private static final CosmeticModel[] CATEGORIES = {CosmeticModel.HEAD, CosmeticModel.WINGS, CosmeticModel.EMOTE};
    private static final String[] CATEGORY_NAMES = {"Chapeaux", "Dos et ailes", "Émotes"};
    private static final String[] CATEGORY_SHORT = {"Tête", "Dos", "Émotes"};
    private static final ResourceLocation[] CATEGORY_ICONS = {
            new ResourceLocation("textures/vigoria/cosmetics/ui/category_hat.png"),
            new ResourceLocation("textures/vigoria/cosmetics/ui/category_wings.png"),
            new ResourceLocation("textures/vigoria/cosmetics/ui/category_emote.png")
    };

    private final CosmeticsManager cosmeticsManager;
    private CosmeticProfile cosmeticProfile;
    private int category;
    private int page;
    private CosmeticType selected;
    private CosmeticType previewType;
    private AnimatedEntity previewEmote;
    private int previewTicks;
    private boolean previewUnavailable;

    private int panelX, panelY, panelW, panelH, sidebarW, previewW;
    private float rotation = 20.0F;
    private boolean autoRotate = true;
    private boolean draggingPreview;
    private boolean choosingEmoteSlot;
    private int dragX;
    private long lastFrameMillis = System.currentTimeMillis();
    private String notice = "";
    private long noticeUntil;

    public GuiCosmetics(int initialPage) {
        this.cosmeticsManager = Vigoria.getInstance().getCosmeticsManager();
        this.cosmeticProfile = cosmeticsManager.getProfileByName(mc.getSession().getUsername());
        if (this.cosmeticProfile == null) this.cosmeticProfile = new CosmeticProfile(mc.getSession().getUsername());
        this.page = Math.max(0, initialPage - 1);
    }

    @Override
    public void initGui() {
        panelW = Math.min(width - 24, Math.min(900, Math.max(340, (int) (width * 0.90F))));
        panelH = Math.min(height - 20, Math.min(490, Math.max(210, (int) (height * 0.84F))));
        panelX = (width - panelW) / 2;
        panelY = (height - panelH) / 2;
        sidebarW = panelW >= 590 ? 110 : 73;
        previewW = panelW >= 720 ? 205 : panelW >= 530 ? 165 : 116;
        buttonList.clear();
        keepSelection();
    }

    private List<CosmeticType> items() {
        List<CosmeticType> result = new ArrayList<CosmeticType>();
        for (CosmeticType type : CosmeticType.values()) {
            if (type != CosmeticType.NULL && type.getModel() == CATEGORIES[category]) result.add(type);
        }
        return result;
    }

    private void keepSelection() {
        List<CosmeticType> list = items();
        if (list.isEmpty()) { select(null); page = 0; return; }
        if (!list.contains(selected)) select(list.get(0));
        page = Math.max(0, Math.min(page, maxPage(list) - 1));
    }

    private void select(CosmeticType type) {
        if (selected == type) return;
        selected = type;
        previewType = null;
        previewEmote = null;
        previewTicks = 0;
        previewUnavailable = false;
        choosingEmoteSlot = false;
    }

    private void ensureEmotePreview() {
        if (selected == null || selected.getModel() != CosmeticModel.EMOTE || mc.thePlayer == null) return;
        if (previewType == selected) return;
        previewType = selected;
        previewEmote = null;
        previewTicks = 0;
        previewUnavailable = false;
        Emote emote = Emotes.get(selected.name().toLowerCase(Locale.ROOT));
        if (emote == null) {
            previewUnavailable = true;
            return;
        }
        try {
            previewEmote = new AnimatedEntity(mc.thePlayer.getCommandSenderName(), emote);
            previewUnavailable = previewEmote.emoteAction == null;
        } catch (RuntimeException exception) {
            previewEmote = null;
            previewUnavailable = true;
        }
    }

    private int contentX() { return panelX + sidebarW + 12; }
    private int previewX() { return panelX + panelW - previewW - 11; }
    private int contentW() { return Math.max(80, previewX() - contentX() - 12); }
    private int cardsY() { return panelY + 68; }
    private int cardsH() { return Math.max(65, panelH - 107); }
    private int columns() { return contentW() >= 420 ? 4 : contentW() >= 270 ? 3 : 2; }
    private int rows() { return panelH >= 300 ? 2 : 1; }
    private int pageSize() { return columns() * rows(); }
    private int maxPage(List<CosmeticType> list) { return Math.max(1, (list.size() + pageSize() - 1) / pageSize()); }
    private int cardW() { return (contentW() - (columns() - 1) * 7) / columns(); }
    private int cardH() { return (cardsH() - (rows() - 1) * 7) / rows(); }
    private int cardX(int index) { return contentX() + (index % columns()) * (cardW() + 7); }
    private int cardY(int index) { return cardsY() + (index / columns()) * (cardH() + 7); }

    private boolean isActive(CosmeticType type) {
        if (type.getModel() != CosmeticModel.EMOTE) return cosmeticProfile.isEquipped(type);
        Config config = ConfigManager.getInstance().getConfig();
        String name = type.name();
        return name.equalsIgnoreCase(config.getFirstEmote()) || name.equalsIgnoreCase(config.getSecondEmote())
                || name.equalsIgnoreCase(config.getThirdEmote()) || name.equalsIgnoreCase(config.getFourthEmote());
    }

    @Override
    public void updateScreen() {
        super.updateScreen();
        CosmeticProfile latest = cosmeticsManager.getProfileByName(mc.getSession().getUsername());
        if (latest != null) cosmeticProfile = latest;
        ensureEmotePreview();
        if (previewEmote != null && !previewUnavailable && mc.thePlayer != null) {
            previewEmote.animator.update(mc.thePlayer);
            previewTicks++;
            if (!previewEmote.getEmoticon().looping && previewEmote.emoteAction != null
                    && previewTicks >= previewEmote.emoteAction.action.getDuration() + 12) {
                previewType = null;
                ensureEmotePreview();
            }
        }
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        keepSelection();
        long now = System.currentTimeMillis();
        if (autoRotate) rotation += Math.min(50L, Math.max(0L, now - lastFrameMillis)) * 0.025F;
        lastFrameMillis = now;

        drawGradientRect(0, 0, width, height, 0x99000000, 0xBE000000);
        VigoriaMenuStyle.frame(panelX, panelY, panelW, panelH, sidebarW);
        VigoriaMenuStyle.rounded(panelX + 5, panelY + 5, panelW - 10, 34, 0xCD100E0E);
        fontRendererObj.drawStringWithShadow("Cosmétiques", panelX + 13, panelY + 17, VigoriaMenuStyle.TEXT);
        fontRendererObj.drawStringWithShadow("×", panelX + panelW - 20, panelY + 17, VigoriaMenuStyle.MUTED);

        drawSidebar(mouseX, mouseY);
        List<CosmeticType> list = items();
        int unlocked = 0;
        for (CosmeticType type : list) if (cosmeticProfile.hasCosmetic(type)) unlocked++;
        String heading = CATEGORY_NAMES[category];
        fontRendererObj.drawStringWithShadow(heading, contentX(), panelY + 51, VigoriaMenuStyle.TEXT);
        String progress = unlocked + " / " + list.size() + " débloqués";
        if (contentW() >= fontRendererObj.getStringWidth(heading) + fontRendererObj.getStringWidth(progress) + 18) {
            fontRendererObj.drawStringWithShadow(progress, contentX() + contentW() - fontRendererObj.getStringWidth(progress),
                    panelY + 51, VigoriaMenuStyle.MUTED);
        }
        drawCards(list, mouseX, mouseY);
        drawPages(list, mouseX, mouseY);
        drawPreview(mouseX, mouseY);
        if (now < noticeUntil) {
            fontRendererObj.drawStringWithShadow(fontRendererObj.trimStringToWidth(notice, contentW()),
                    contentX(), panelY + 30, VigoriaMenuStyle.TEXT);
        }
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    private void drawSidebar(int mouseX, int mouseY) {
        for (int i = 0; i < CATEGORIES.length; i++) {
            int y = panelY + 53 + i * 31;
            String label = sidebarW >= 100 ? CATEGORY_NAMES[i] : CATEGORY_SHORT[i];
            int x = panelX + 7, w = sidebarW - 14;
            boolean hovered = VigoriaMenuStyle.inside(mouseX, mouseY, x, y, w, 25);
            boolean active = category == i;
            if (active) {
                VigoriaMenuStyle.rounded(x, y, w, 25, VigoriaMenuStyle.ACCENT);
                VigoriaMenuStyle.rounded(x + 1, y + 1, w - 2, 23, 0xA0493333);
            } else {
                VigoriaMenuStyle.rounded(x, y, w, 25, hovered ? 0x7F433434 : 0x5E1C1919);
            }
            VigoriaMenuStyle.rounded(x + 4, y + 3, 19, 19, 0xA04B3930);
            drawCosmeticIcon(CATEGORY_ICONS[i], x + 5, y + 4, 17, 17);
            fontRendererObj.drawStringWithShadow(fontRendererObj.trimStringToWidth(label, w - 28),
                    x + 25, y + 8, active ? VigoriaMenuStyle.TEXT : VigoriaMenuStyle.MUTED);
        }
        VigoriaMenuStyle.button(fontRendererObj, "Fermer", panelX + 7, panelY + panelH - 31,
                sidebarW - 14, 23, VigoriaMenuStyle.inside(mouseX, mouseY, panelX + 7,
                        panelY + panelH - 31, sidebarW - 14, 23), false, true);
    }

    private void drawCards(List<CosmeticType> list, int mouseX, int mouseY) {
        int start = page * pageSize();
        int end = Math.min(list.size(), start + pageSize());
        for (int i = start; i < end; i++) {
            CosmeticType type = list.get(i);
            int slot = i - start;
            int x = cardX(slot), y = cardY(slot), w = cardW(), h = cardH();
            boolean hovered = VigoriaMenuStyle.inside(mouseX, mouseY, x, y, w, h);
            boolean active = type == selected;
            VigoriaMenuStyle.rounded(x, y, w, h, active ? VigoriaMenuStyle.ACCENT : hovered ? 0xA97C4844 : 0x785C4440);
            VigoriaMenuStyle.rounded(x + 1, y + 1, w - 2, h - 2, 0xF1131010);
            if (h >= 75) {
                VigoriaMenuStyle.rounded(x + 4, y + 4, w - 8, h - 35, active ? 0xAA3B1A1A : 0x8B281717);
                if (type.getModel() == CosmeticModel.EMOTE && type.getResource() != Resource.EMPTY) {
                    int iconSize = Math.min(56, Math.min(w - 18, h - 43));
                    drawCosmeticIcon(type.getResource().getResource(), x + (w - iconSize) / 2,
                            y + 4 + (h - 35 - iconSize) / 2, iconSize, iconSize);
                } else {
                    String initial = type.name().substring(0, 1);
                    drawLargeText(initial, x + w / 2, y + (h - 34) / 2,
                            cosmeticProfile.hasCosmetic(type) ? 0xFFDEBDB9 : 0xFF756A69);
                }
            }
            String name = fontRendererObj.trimStringToWidth(type.getName(), w - 10);
            int titleY = h >= 75 ? y + h - 30 : y + 10;
            fontRendererObj.drawStringWithShadow(name, x + 5, titleY, VigoriaMenuStyle.TEXT);
            String status = !cosmeticProfile.hasCosmetic(type) ? "Verrouillé"
                    : isActive(type) ? (type.getModel() == CosmeticModel.EMOTE ? "Dans la roue" : "Équipé") : "Débloqué";
            fontRendererObj.drawStringWithShadow(status, x + 5, Math.min(y + h - 14, titleY + 11),
                    !cosmeticProfile.hasCosmetic(type) ? 0xFFAA7774 : isActive(type) ? 0xFF83C789 : VigoriaMenuStyle.MUTED);
        }
    }

    private void drawLargeText(String text, int centerX, int centerY, int color) {
        GL11.glPushMatrix();
        GL11.glScalef(2.2F, 2.2F, 1.0F);
        fontRendererObj.drawStringWithShadow(text,
                (int) (centerX / 2.2F - fontRendererObj.getStringWidth(text) / 2.0F),
                (int) (centerY / 2.2F - fontRendererObj.FONT_HEIGHT / 2.0F), color);
        GL11.glPopMatrix();
    }

    private void drawCosmeticIcon(ResourceLocation texture, int x, int y, int w, int h) {
        GL11.glPushAttrib(GL11.GL_ENABLE_BIT | GL11.GL_COLOR_BUFFER_BIT | GL11.GL_CURRENT_BIT);
        GL11.glEnable(GL11.GL_TEXTURE_2D);
        GL11.glEnable(GL11.GL_BLEND);
        GL11.glDisable(GL11.GL_DEPTH_TEST);
        GL11.glDisable(GL11.GL_CULL_FACE);
        GL11.glDisable(GL11.GL_LIGHTING);
        GL11.glBlendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA);
        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
        mc.getTextureManager().bindTexture(texture);
        drawImageSized(x, y, 0, 0, w, h);
        GL11.glPopAttrib();
    }

    private void drawPages(List<CosmeticType> list, int mouseX, int mouseY) {
        int y = panelY + panelH - 31;
        int center = contentX() + contentW() / 2;
        VigoriaMenuStyle.button(fontRendererObj, "<", center - 48, y, 23, 21,
                VigoriaMenuStyle.inside(mouseX, mouseY, center - 48, y, 23, 21), false, false);
        String label = (page + 1) + " / " + maxPage(list);
        fontRendererObj.drawStringWithShadow(label, center - fontRendererObj.getStringWidth(label) / 2,
                y + 6, VigoriaMenuStyle.MUTED);
        VigoriaMenuStyle.button(fontRendererObj, ">", center + 25, y, 23, 21,
                VigoriaMenuStyle.inside(mouseX, mouseY, center + 25, y, 23, 21), false, false);
    }

    private void drawPreview(int mouseX, int mouseY) {
        int x = previewX(), y = panelY + 47, h = panelH - 59, bottom = y + h;
        VigoriaMenuStyle.rounded(x, y, previewW, h, 0xAA5B4441);
        VigoriaMenuStyle.rounded(x + 1, y + 1, previewW - 2, h - 2, 0xF5141111);
        int controlW = (previewW - 22) / 2;
        boolean emoteSelected = selected != null && selected.getModel() == CosmeticModel.EMOTE;
        VigoriaMenuStyle.button(fontRendererObj, emoteSelected ? "Rejouer" : "Centrer", x + 7, y + 8, controlW, 19,
                VigoriaMenuStyle.inside(mouseX, mouseY, x + 7, y + 8, controlW, 19), false, false);
        VigoriaMenuStyle.button(fontRendererObj, previewW < 170 ? "Auto" : autoRotate ? "Rotation ON" : "Rotation OFF",
                x + 15 + controlW, y + 8, controlW, 19,
                VigoriaMenuStyle.inside(mouseX, mouseY, x + 15 + controlW, y + 8, controlW, 19), autoRotate, false);

        if (mc.thePlayer != null) {
            int scale = Math.min(58, Math.max(18, (h - 90) / 3));
            int playerY = y + h * 3 / 5;
            CosmeticType oldHead = cosmeticProfile.getHead();
            CosmeticType oldWings = cosmeticProfile.getWings();
            ClientProfile clientProfile = ClientProfile.getInstance();
            List<AnimatedEntity> savedAnimations = clientProfile == null ? null
                    : new ArrayList<AnimatedEntity>(clientProfile.getEmoticonsPlayers());
            try {
                cosmeticProfile.setHead(selected != null && selected.getModel() == CosmeticModel.HEAD ? selected : CosmeticType.NULL);
                cosmeticProfile.setWings(selected != null && selected.getModel() == CosmeticModel.WINGS ? selected : CosmeticType.NULL);
                if (clientProfile != null) {
                    for (int i = clientProfile.getEmoticonsPlayers().size() - 1; i >= 0; i--) {
                        if (mc.thePlayer.getCommandSenderName().equals(clientProfile.getEmoticonsPlayers().get(i).getPlayerName())) {
                            clientProfile.getEmoticonsPlayers().remove(i);
                        }
                    }
                }
                if (emoteSelected) {
                    ensureEmotePreview();
                    if (previewEmote != null && !previewUnavailable && clientProfile != null) {
                        clientProfile.getEmoticonsPlayers().add(0, previewEmote);
                    }
                }
                renderPlayerWithRotation(x + previewW / 2, playerY, scale, rotation, mc.thePlayer, false);
            } finally {
                if (clientProfile != null) {
                    clientProfile.getEmoticonsPlayers().clear();
                    clientProfile.getEmoticonsPlayers().addAll(savedAnimations);
                }
                cosmeticProfile.setHead(oldHead);
                cosmeticProfile.setWings(oldWings);
                GL11.glEnable(GL11.GL_TEXTURE_2D);
                GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
            }
            if (emoteSelected && previewUnavailable) {
                String unavailable = "Aperçu indisponible";
                fontRendererObj.drawStringWithShadow(unavailable,
                        x + (previewW - fontRendererObj.getStringWidth(unavailable)) / 2, y + h / 2,
                        VigoriaMenuStyle.MUTED);
            }
        }

        if (selected != null) {
            int textY = h >= 235 ? bottom - 76 : bottom - 59;
            fontRendererObj.drawStringWithShadow(fontRendererObj.trimStringToWidth(selected.getName(), previewW - 14),
                    x + 7, textY, VigoriaMenuStyle.TEXT);
            if (h >= 235) {
                String rarity = selected.getRarety().getRaretyName();
                fontRendererObj.drawStringWithShadow(fontRendererObj.trimStringToWidth(rarity, previewW - 14),
                        x + 7, textY + 12, VigoriaMenuStyle.MUTED);
            }
            String status = !cosmeticProfile.hasCosmetic(selected) ? "Non débloqué"
                    : isActive(selected) ? (selected.getModel() == CosmeticModel.EMOTE ? "Dans la roue" : "Équipé") : "Débloqué";
            fontRendererObj.drawStringWithShadow(status, x + 7, bottom - 48, VigoriaMenuStyle.MUTED);
            String action = !cosmeticProfile.hasCosmetic(selected) ? "VERROUILLÉ"
                    : selected.getModel() == CosmeticModel.EMOTE ? "EMPLACEMENT"
                    : cosmeticProfile.isEquipped(selected) ? "DÉSACTIVER" : "ACTIVER";
            VigoriaMenuStyle.button(fontRendererObj, action, x + 7, bottom - 31, previewW - 14, 23,
                    VigoriaMenuStyle.inside(mouseX, mouseY, x + 7, bottom - 31, previewW - 14, 23),
                    false, cosmeticProfile.hasCosmetic(selected));
        }
        if (choosingEmoteSlot) drawEmoteSlots(mouseX, mouseY);
    }

    private void drawEmoteSlots(int mouseX, int mouseY) {
        int x = previewX() + 6, y = panelY + 77, w = previewW - 12;
        VigoriaMenuStyle.rounded(x, y, w, 114, 0xF30E0C0C);
        String title = previewW < 170 ? "Emplacement" : "Choisir un emplacement";
        fontRendererObj.drawStringWithShadow(title, x + 6, y + 6, VigoriaMenuStyle.TEXT);
        for (int slot = 0; slot < 4; slot++) {
            int rowY = y + 23 + slot * 21;
            VigoriaMenuStyle.row(fontRendererObj, "Emote " + (slot + 1), x + 5, rowY, w - 10, 18,
                    VigoriaMenuStyle.inside(mouseX, mouseY, x + 5, rowY, w - 10, 18), false);
        }
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int button) {
        if (button != 0) return;
        if (VigoriaMenuStyle.inside(mouseX, mouseY, panelX + panelW - 27, panelY + 8, 24, 28)
                || VigoriaMenuStyle.inside(mouseX, mouseY, panelX + 7, panelY + panelH - 31, sidebarW - 14, 23)) {
            mc.displayGuiScreen((GuiScreen) null);
            mc.setIngameFocus();
            return;
        }
        if (choosingEmoteSlot) {
            int x = previewX() + 11, y = panelY + 100, w = previewW - 22;
            for (int slot = 0; slot < 4; slot++) {
                if (VigoriaMenuStyle.inside(mouseX, mouseY, x, y + slot * 21, w, 18)) {
                    setEmoteSlot(slot);
                    choosingEmoteSlot = false;
                    return;
                }
            }
            choosingEmoteSlot = false;
            return;
        }
        for (int i = 0; i < CATEGORIES.length; i++) {
            int y = panelY + 53 + i * 31;
            if (VigoriaMenuStyle.inside(mouseX, mouseY, panelX + 7, y, sidebarW - 14, 25)) {
                category = i;
                page = 0;
                select(null);
                keepSelection();
                return;
            }
        }
        List<CosmeticType> list = items();
        int start = page * pageSize();
        for (int i = start; i < Math.min(list.size(), start + pageSize()); i++) {
            int slot = i - start;
            if (VigoriaMenuStyle.inside(mouseX, mouseY, cardX(slot), cardY(slot), cardW(), cardH())) {
                select(list.get(i));
                return;
            }
        }
        int center = contentX() + contentW() / 2;
        int navY = panelY + panelH - 31;
        if (VigoriaMenuStyle.inside(mouseX, mouseY, center - 48, navY, 23, 21)) {
            if (page > 0) { page--; select(list.get(page * pageSize())); }
            return;
        }
        if (VigoriaMenuStyle.inside(mouseX, mouseY, center + 25, navY, 23, 21)) {
            if (page + 1 < maxPage(list)) { page++; select(list.get(page * pageSize())); }
            return;
        }
        int x = previewX(), y = panelY + 47, h = panelH - 59, bottom = y + h;
        int controlW = (previewW - 22) / 2;
        if (VigoriaMenuStyle.inside(mouseX, mouseY, x + 7, y + 8, controlW, 19)) {
            if (selected != null && selected.getModel() == CosmeticModel.EMOTE) {
                previewType = null;
                ensureEmotePreview();
            } else rotation = 20.0F;
            return;
        }
        if (VigoriaMenuStyle.inside(mouseX, mouseY, x + 15 + controlW, y + 8, controlW, 19)) {
            autoRotate = !autoRotate;
            return;
        }
        if (VigoriaMenuStyle.inside(mouseX, mouseY, x + 7, bottom - 31, previewW - 14, 23)) {
            activateSelected();
            return;
        }
        if (VigoriaMenuStyle.inside(mouseX, mouseY, x + 3, y + 30, previewW - 6, Math.max(1, h - 110))) {
            draggingPreview = true;
            dragX = mouseX;
            autoRotate = false;
        }
    }

    private void activateSelected() {
        if (selected == null || !cosmeticProfile.hasCosmetic(selected)) return;
        if (selected.getModel() == CosmeticModel.EMOTE) {
            choosingEmoteSlot = true;
            return;
        }
        mc.thePlayer.sendChatMessage("/cosmetic toggle " + selected.name());
        notice = "Mise à jour de " + selected.getName() + "...";
        noticeUntil = System.currentTimeMillis() + 1800L;
    }

    private void setEmoteSlot(int slot) {
        if (selected == null || selected.getModel() != CosmeticModel.EMOTE || !cosmeticProfile.hasCosmetic(selected)) return;
        Config config = ConfigManager.getInstance().getConfig();
        String name = selected.name().toLowerCase(java.util.Locale.ROOT);
        switch (slot) {
            case 0: config.setFirstEmote(name); break;
            case 1: config.setSecondEmote(name); break;
            case 2: config.setThirdEmote(name); break;
            case 3: config.setFourthEmote(name); break;
            default: return;
        }
        ConfigManager.getInstance().saveOptions();
        notice = selected.getName() + " ajouté à l'emplacement " + (slot + 1);
        noticeUntil = System.currentTimeMillis() + 2500L;
    }

    @Override
    protected void mouseClickMove(int mouseX, int mouseY, int button, long elapsed) {
        if (draggingPreview && button == 0) {
            rotation += (mouseX - dragX) * 1.5F;
            dragX = mouseX;
        }
    }

    @Override
    protected void mouseMovedOrUp(int mouseX, int mouseY, int button) {
        if (button == 0) draggingPreview = false;
        super.mouseMovedOrUp(mouseX, mouseY, button);
    }

    @Override
    public boolean doesGuiPauseGame() { return false; }

    @Override
    public void onGuiClosed() {
        previewEmote = null;
        previewType = null;
        super.onGuiClosed();
    }
}
