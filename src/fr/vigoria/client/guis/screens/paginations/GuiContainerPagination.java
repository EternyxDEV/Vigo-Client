package fr.vigoria.client.guis.screens.paginations;

import com.google.common.collect.Lists;
import fr.vigoria.client.guis.elements.Element;
import fr.vigoria.client.guis.elements.ElementTextBox;
import fr.vigoria.client.guis.elements.actions.Action;
import fr.vigoria.client.guis.elements.buttons.ElementButton;
import lombok.Getter;
import lombok.Setter;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.inventory.Container;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.input.Keyboard;

import java.util.List;

/** Container screen with the same custom element and pagination behavior used by Vigoria menus. */
@Getter @Setter
public abstract class GuiContainerPagination extends GuiContainer implements Pagination {
    private final List<Element> elements = Lists.newArrayList();
    private ElementButton currentButton;
    private int[] datas;
    private int page = 1;
    private int maxItemPerPage = 1;
    private int currentData;
    private int currentObject;
    private int maximumData;
    private String key;
    private List content;

    public GuiContainerPagination(Container container) {
        super(container);
    }

    public void initPagination(String key, List content, int maxItemPerPage) {
        this.key = key;
        this.content = content;
        this.maxItemPerPage = maxItemPerPage;
    }

    public abstract void contentPage();
    public abstract void initInterface();
    public abstract void updateInterface();
    public abstract void displayObjects();

    public void preDisplay() {}

    public void clearOld() {
        if (this.key == null || this.elements.isEmpty()) return;
        List<Element> removed = Lists.newArrayList();
        for (Element element : this.elements) {
            if (element.getUniqueId() != null && element.getUniqueId().startsWith(this.key)) removed.add(element);
        }
        this.elements.removeAll(removed);
    }

    public void addElement(Element element) { this.addElement(element.toString(), element); }
    public void addElement(String key, Element element) {
        for (Element current : this.elements) if (key.equalsIgnoreCase(current.getUniqueId())) return;
        element.setUniqueId(key);
        this.elements.add(element);
    }

    public void displayPage() {
        this.preDisplay();
        if (this.content == null || this.content.isEmpty()) return;
        int totalPages = this.getTotalPages();
        if (this.page > totalPages) this.page = totalPages;
        this.clearOld();
        if (this.currentObject >= this.content.size()) this.currentObject = this.content.size() - 1;
        this.datas = this.createPageData(this.content.size(), this.maxItemPerPage, this.page);
        int objects = 0;
        for (int count = this.datas[0]; count < this.datas[1]; count++) {
            this.currentObject = count;
            this.currentData = objects++;
            this.contentPage();
        }
        this.maximumData = objects == this.maxItemPerPage ? this.maxItemPerPage : objects;
    }

    public int[] createPageData(int contentSize, int maxPerPage, int currentPage) {
        return new int[] { currentPage == 1 ? 0 : maxPerPage * (currentPage - 1), Math.min(contentSize, maxPerPage * currentPage) };
    }

    @Override
    public int getTotalPages() {
        if (this.content == null || this.content.isEmpty()) return 1;
        return Math.max(1, (int)Math.ceil((float)this.content.size() / this.maxItemPerPage));
    }

    @Override
    public void initGui() {
        this.elements.clear();
        Keyboard.enableRepeatEvents(true);
        super.initGui();
        this.initInterface();
    }

    @Override
    public void updateScreen() {
        super.updateScreen();
        for (Element element : Lists.newArrayList(this.elements)) {
            if (element instanceof ElementTextBox) ((ElementTextBox)element).getTextField().updateCursorCounter();
        }
        this.updateInterface();
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        super.drawScreen(mouseX, mouseY, partialTicks);
        this.displayObjects();
        for (Element element : Lists.newArrayList(this.elements)) if (element.isVisible() && !element.isPriority()) element.display();
        for (Element element : Lists.newArrayList(this.elements)) if (element.isVisible() && element.isPriority()) element.display();
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int button) {
        super.mouseClicked(mouseX, mouseY, button);
        for (Element element : Lists.newArrayList(this.elements)) {
            if (element.isActive() && element.isVisible() && element instanceof ElementButton && element.isPressed()) {
                ElementButton clicked = (ElementButton)element;
                this.currentButton = clicked;
                this.mc.getSoundHandler().playSound(PositionedSoundRecord.func_147674_a(new ResourceLocation("gui.button.press"), 1.0F));
                Action action = button == 0 ? clicked.getAction() : (button == 1 ? clicked.getOtherAction() : null);
                if (action != null) action.execute();
            }
        }
    }

    @Override
    public void mouseMovedOrUp(int mouseX, int mouseY, int state) {
        if (this.currentButton != null && state == 0) this.currentButton = null;
        super.mouseMovedOrUp(mouseX, mouseY, state);
    }

    @Override
    public void onGuiClosed() {
        Keyboard.enableRepeatEvents(false);
        super.onGuiClosed();
    }
}
