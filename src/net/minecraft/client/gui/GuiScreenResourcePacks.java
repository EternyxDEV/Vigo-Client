package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import fr.vigoria.client.guis.VigoriaMenuStyle;
import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.resources.ResourcePackListEntry;
import net.minecraft.client.resources.ResourcePackListEntryDefault;
import net.minecraft.client.resources.ResourcePackListEntryFound;
import net.minecraft.client.resources.ResourcePackRepository;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.Sys;
import org.lwjgl.input.Mouse;

/** Resource packs in the Vigoria Options layout. */
public class GuiScreenResourcePacks extends VigoriaOptionsPage {
    private static final Logger LOGGER = LogManager.getLogger();
    private final List<ResourcePackListEntry> available = new ArrayList<ResourcePackListEntry>();
    private final List<ResourcePackListEntry> selected = new ArrayList<ResourcePackListEntry>();
    private int availableScroll;
    private int selectedScroll;
    private boolean showSelected;
    private boolean changed;

    public GuiScreenResourcePacks(GuiScreen previous) { super(previous); }

    @Override protected int section() { return 9; }
    @Override protected String pageTitle() { return I18n.format("resourcePack.title", new Object[0]); }

    @Override
    public void initGui() {
        super.initGui();
        available.clear();
        selected.clear();
        ResourcePackRepository repository = mc.getResourcePackRepository();
        repository.updateRepositoryEntriesAll();
        List<ResourcePackRepository.Entry> notSelected = Lists.newArrayList(repository.getRepositoryEntriesAll());
        notSelected.removeAll(repository.getRepositoryEntries());
        for (ResourcePackRepository.Entry entry : notSelected) available.add(new ResourcePackListEntryFound(this, entry));
        for (Object entry : Lists.reverse(repository.getRepositoryEntries())) {
            selected.add(new ResourcePackListEntryFound(this, (ResourcePackRepository.Entry) entry));
        }
        selected.add(new ResourcePackListEntryDefault(this));
        clampScroll();
    }

    // ResourcePackListEntry uses these methods to move and reorder entries.
    public boolean func_146961_a(ResourcePackListEntry entry) { return selected.contains(entry); }
    public List func_146962_b(ResourcePackListEntry entry) { return func_146961_a(entry) ? selected : available; }
    public List func_146964_g() { return available; }
    public List func_146963_h() { return selected; }

    private boolean twoColumns() { return contentW() >= 410; }
    private int listTop() { return panelY + 68; }
    private int visibleRows() { return Math.max(1, (panelH - 115) / 36); }
    private int listW() { return twoColumns() ? (contentW() - 8) / 2 : contentW(); }
    private int listX(boolean isSelected) { return contentX() + (isSelected && twoColumns() ? listW() + 8 : 0); }
    private void clampScroll() {
        availableScroll = Math.max(0, Math.min(availableScroll, Math.max(0, available.size() - visibleRows())));
        selectedScroll = Math.max(0, Math.min(selectedScroll, Math.max(0, selected.size() - visibleRows())));
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float ticks) {
        drawChrome(mouseX, mouseY);
        if (twoColumns()) {
            fontRendererObj.drawStringWithShadow(I18n.format("resourcePack.available.title", new Object[0]),
                    listX(false) + 2, panelY + 49, VigoriaMenuStyle.MUTED);
            fontRendererObj.drawStringWithShadow(I18n.format("resourcePack.selected.title", new Object[0]),
                    listX(true) + 2, panelY + 49, VigoriaMenuStyle.MUTED);
            drawList(available, availableScroll, false, mouseX, mouseY);
            drawList(selected, selectedScroll, true, mouseX, mouseY);
        } else {
            int tabW = (contentW() - 6) / 2;
            VigoriaMenuStyle.button(fontRendererObj, I18n.format("resourcePack.available.title", new Object[0]),
                    contentX(), panelY + 45, tabW, 18,
                    VigoriaMenuStyle.inside(mouseX, mouseY, contentX(), panelY + 45, tabW, 18), !showSelected, false);
            VigoriaMenuStyle.button(fontRendererObj, I18n.format("resourcePack.selected.title", new Object[0]),
                    contentX() + tabW + 6, panelY + 45, tabW, 18,
                    VigoriaMenuStyle.inside(mouseX, mouseY, contentX() + tabW + 6, panelY + 45, tabW, 18),
                    showSelected, false);
            drawList(showSelected ? selected : available, showSelected ? selectedScroll : availableScroll,
                    showSelected, mouseX, mouseY);
        }
        int folderY = panelY + panelH - 30;
        VigoriaMenuStyle.button(fontRendererObj, I18n.format("resourcePack.openFolder", new Object[0]),
                contentX(), folderY, Math.min(contentW(), 185), 19,
                VigoriaMenuStyle.inside(mouseX, mouseY, contentX(), folderY, Math.min(contentW(), 185), 19),
                false, false);
    }

    private void drawList(List<ResourcePackListEntry> entries, int scroll, boolean isSelected, int mouseX, int mouseY) {
        int x = listX(isSelected);
        int w = listW();
        int end = Math.min(entries.size(), scroll + visibleRows());
        for (int i = scroll; i < end; i++) {
            int y = listTop() + (i - scroll) * 36;
            boolean hovered = VigoriaMenuStyle.inside(mouseX, mouseY, x, y, w, 34);
            VigoriaMenuStyle.rounded(x, y, w, 34, hovered ? 0xA13D2929 : 0x81201B1B);
            entries.get(i).func_148279_a(i, x + 3, y + 1, w - 8, 32, Tessellator.instance,
                    mouseX, mouseY, hovered);
        }
        if (entries.size() > visibleRows()) {
            int barX = x + w - 4;
            int trackH = visibleRows() * 36;
            Gui.drawRect(barX, listTop(), barX + 3, listTop() + trackH, 0x70483A39);
            int thumbH = Math.max(12, trackH * visibleRows() / entries.size());
            int thumbY = listTop() + (trackH - thumbH) * scroll / Math.max(1, entries.size() - visibleRows());
            Gui.drawRect(barX, thumbY, barX + 3, thumbY + thumbH, VigoriaMenuStyle.ACCENT);
        }
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int button) {
        if (clickChrome(mouseX, mouseY, button) || button != 0) return;
        int folderY = panelY + panelH - 30;
        if (VigoriaMenuStyle.inside(mouseX, mouseY, contentX(), folderY, Math.min(contentW(), 185), 19)) {
            openPackFolder();
            return;
        }
        if (!twoColumns()) {
            int tabW = (contentW() - 6) / 2;
            if (VigoriaMenuStyle.inside(mouseX, mouseY, contentX(), panelY + 45, tabW, 18)) {
                showSelected = false;
                return;
            }
            if (VigoriaMenuStyle.inside(mouseX, mouseY, contentX() + tabW + 6, panelY + 45, tabW, 18)) {
                showSelected = true;
                return;
            }
        }
        if (twoColumns()) {
            if (!clickList(available, availableScroll, false, mouseX, mouseY)) {
                clickList(selected, selectedScroll, true, mouseX, mouseY);
            }
        } else {
            clickList(showSelected ? selected : available, showSelected ? selectedScroll : availableScroll,
                    showSelected, mouseX, mouseY);
        }
    }

    private boolean clickList(List<ResourcePackListEntry> entries, int scroll, boolean isSelected, int mouseX, int mouseY) {
        int x = listX(isSelected);
        int w = listW();
        if (!VigoriaMenuStyle.inside(mouseX, mouseY, x, listTop(), w, visibleRows() * 36)) return false;
        int index = scroll + (mouseY - listTop()) / 36;
        if (index >= entries.size()) return true;
        int y = listTop() + (index - scroll) * 36;
        if (entries.get(index).func_148278_a(index, mouseX, mouseY, 0, mouseX - x - 3, mouseY - y - 1)) {
            changed = true;
            clampScroll();
        }
        return true;
    }

    @Override
    public void handleMouseInput() {
        super.handleMouseInput();
        int wheel = Mouse.getEventDWheel();
        if (wheel == 0) return;
        int mouseX = Mouse.getEventX() * width / mc.displayWidth;
        int mouseY = height - Mouse.getEventY() * height / mc.displayHeight - 1;
        if (!VigoriaMenuStyle.inside(mouseX, mouseY, contentX(), listTop(), contentW(), visibleRows() * 36)) return;
        boolean onSelected = twoColumns()
                ? VigoriaMenuStyle.inside(mouseX, mouseY, listX(true), listTop(), listW(), visibleRows() * 36)
                : showSelected;
        if (onSelected) selectedScroll += wheel < 0 ? 1 : -1;
        else availableScroll += wheel < 0 ? 1 : -1;
        clampScroll();
    }

    private void openPackFolder() {
        File directory = mc.getResourcePackRepository().getDirResourcepacks();
        try {
            if (Desktop.isDesktopSupported()) Desktop.getDesktop().open(directory);
            else Sys.openURL(directory.toURI().toString());
        } catch (IOException exception) {
            LOGGER.error("Could not open resource pack folder", exception);
            Sys.openURL(directory.toURI().toString());
        }
    }

    @Override
    protected void saveAndApply() {
        if (!changed) return;
        List<ResourcePackRepository.Entry> entries = new ArrayList<ResourcePackRepository.Entry>();
        for (ResourcePackListEntry item : selected) {
            if (item instanceof ResourcePackListEntryFound) entries.add(((ResourcePackListEntryFound) item).func_148318_i());
        }
        Collections.reverse(entries);
        mc.getResourcePackRepository().func_148527_a(entries);
        mc.gameSettings.resourcePacks.clear();
        for (ResourcePackRepository.Entry entry : entries) mc.gameSettings.resourcePacks.add(entry.getResourcePackName());
        mc.gameSettings.saveOptions();
        changed = false;
        mc.refreshResources();
    }
}
