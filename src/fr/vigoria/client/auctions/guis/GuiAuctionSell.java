package fr.vigoria.client.auctions.guis;

import fr.vigoria.client.auctions.AuctionManager;
import fr.vigoria.client.auctions.guis.actions.ActionSellItem;
import fr.vigoria.client.auctions.guis.actions.ActionSetPrice;
import fr.vigoria.client.guis.elements.buttons.ElementTexturedButton;
import fr.vigoria.client.guis.screens.IGuiScreen;
import fr.vigoria.client.guis.screens.Unsized;
import fr.vigoria.client.guis.elements.ElementItem;
import fr.vigoria.client.guis.elements.ElementTextBox;
import fr.vigoria.client.guis.elements.actions.ActionCloseInterface;
import fr.vigoria.client.resources.Resource;
import fr.vigoria.client.utils.Utils;
import lombok.Getter;
import lombok.Setter;
import net.minecraft.item.ItemStack;

@Getter
public class GuiAuctionSell extends IGuiScreen implements Unsized {

	private final AuctionManager auctionManager = AuctionManager.getInstance();
	private final ItemStack item;
	private @Setter double price;

	public GuiAuctionSell(ItemStack item) {
		this.item = item;
		this.price = 1.0D;
	}
	
	@Override
	public void initInterface() {
		ElementTexturedButton close = new ElementTexturedButton(new ActionCloseInterface(), Resource.BUTTON_CLOSE, this.getSplitWidth() + 85, this.getSplitHeight() - 80, 18, 18);
		this.addElement("close", close);

		ElementTexturedButton sell = new ElementTexturedButton(new ActionSellItem(this), Resource.BUTTON_AUCTION_SELL, this.getSplitWidth() - 38, this.getSplitHeight() + 80, 76, 18);
		this.addElement(sell);

		ElementTextBox field = new ElementTextBox("0", 32, false, this.getSplitWidth() - 25, this.getSplitHeight() + 37, 45, 12, new ActionSetPrice(this));
		field.setDigitOnly(true);
		this.addElement(field);
	}
	
	@Override
	public void updateInterface() {}

	@Override
	public void displayObjects() {
		this.displayDefaultBackground();
		Utils.displayIcon(Resource.BACKGROUND_AUCTION_SELL, this.getSplitWidth() - 170, this.getSplitHeight() - 163, 340, 326);

		/*
		String quantityValue = "&f&lx" + this.item.stackSize;
		ElementText quantity = new ElementText(quantityValue, (int) (this.getSplitWidth() + 65 - (Utils.getStringWidth(quantityValue) / 2.4)), this.getSplitHeight() + 16);
		quantity.setSize(TextSize.SMALL);
		quantity.display();
		*/

		ElementItem itemStand = new ElementItem(this.item, this.getSplitWidth() - 4, this.getSplitHeight() - 23);
		itemStand.display();
	}
}
