package fr.vigoria.client.crates.guis;

import fr.vigoria.client.crates.CrateItem;
import fr.vigoria.client.crates.CratePacket;
import fr.vigoria.client.crates.CratePacketAction;
import fr.vigoria.client.guis.elements.ElementItem;
import fr.vigoria.client.guis.elements.actions.ActionCloseInterface;
import fr.vigoria.client.guis.elements.actions.ActionLastPage;
import fr.vigoria.client.guis.elements.actions.ActionNextPage;
import fr.vigoria.client.guis.elements.buttons.ElementTexturedButton;
import fr.vigoria.client.guis.screens.paginations.GuiPagination;
import fr.vigoria.client.resources.Resource;
import fr.vigoria.client.utils.Colors;
import fr.vigoria.client.utils.PacketUtils;
import fr.vigoria.client.utils.Utils;
import java.util.List;

/**
 * @Author DreaMzy
 * @create 01/03/2024
 */
public class GuiCrate extends GuiPagination {

    private final String crateDisplayName;
    private final List<CrateItem> items;
    private final List<CrateItem> selectedItems;
    private final int index;
    private ElementCrateSpin crateSpinElement;
    private boolean ended;

    public GuiCrate(String crateDisplayName, List<CrateItem> items, List<CrateItem> selectedItems, int index) {
        this.crateDisplayName = crateDisplayName;
        this.items = items;
        this.selectedItems = selectedItems;
        this.index = index;
        this.ended = false;

        this.initPagination("available-item", items, 39);
    }

    @Override
    public void initInterface() {
        ElementTexturedButton close = new ElementTexturedButton(new ActionCloseInterface(), Resource.BUTTON_CLOSE, this.getSplitWidth() + 128, this.getSplitHeight() - 65, 18, 18);
        close.setHoverResource(Resource.BUTTON_CLOSE_HOVER);
        this.addElement("close", close);

        ElementTexturedButton back = new ElementTexturedButton(new ActionLastPage(this), Resource.BUTTON_LEFT, this.getSplitWidth() - 80, this.getSplitHeight() + 10, 16, 16);
        this.addElement("page-back", back);

        ElementTexturedButton next = new ElementTexturedButton(new ActionNextPage(this), Resource.BUTTON_RIGHT, this.getSplitWidth() + 62, this.getSplitHeight() + 10, 16, 16);
        this.addElement("page-next", next);

        CrateItem result = this.selectedItems.get(this.index);

        this.crateSpinElement = new ElementCrateSpin(this.getSplitWidth() - 158, this.getSplitHeight() - 63, 292, 20, this.selectedItems, result.getItem(), 23.65F);
        this.addElement("crate-spin", this.crateSpinElement);
    }

    @Override
    public void updateInterface() {
        if(this.crateSpinElement != null) {
            this.crateSpinElement.updateSpin();
            if(this.crateSpinElement.isSpinFinished() && !this.ended) {
                CratePacket packet = new CratePacket(CratePacketAction.FINISH);
                PacketUtils.sendPacket(packet);
                this.ended = true;
            }
        }
    }

    @Override
    public void contentPage() {
        final CrateItem item = this.items.get(this.getCurrentObject());
        if(item != null) {
            int itemWidthModifier = (int) (this.getSplitWidth() - 142 + (this.getCurrentData() * 22.3));
            int itemHeightModifier = this.getSplitHeight() + 31;
            if(this.getCurrentData() >= 13 && this.getCurrentData() <= 25) {
                itemWidthModifier = (int) (this.getSplitWidth() - 142 + ((this.getCurrentData() - 13) * 22.3));
                itemHeightModifier = this.getSplitHeight() + 54;
            } else if(this.getCurrentData() >= 26) {
                itemWidthModifier = (int) (this.getSplitWidth() - 142 + ((this.getCurrentData() - 26) * 22.3));
                itemHeightModifier = this.getSplitHeight() + 77;
            }
            ElementItem elementItem = new ElementItem(item.getItem(), itemWidthModifier, itemHeightModifier);
            elementItem.setHoveredInformations(false);
            if(this.getCurrentData() == this.getMaximumData()) {
                elementItem.setSide(false);
            }
            this.addElement("available-item-" + this.getCurrentObject(), elementItem);
        }
    }

    @Override
    public void displayObjects() {
        this.displayDefaultBackground();
        Utils.displayIcon(Colors.WHITE.getLightValue(), Resource.BACKGROUND_CRATE, this.getSplitWidth() - 155, this.getSplitHeight() - 107, 312, 214);
        this.displayPage();

        String crateName = "&6&lCaisse &f" + this.crateDisplayName;
        Utils.displayString(crateName, this.getSplitWidth() - (Utils.getStringWidth(crateName) / 2), this.getSplitHeight() - 65);
    }
}
