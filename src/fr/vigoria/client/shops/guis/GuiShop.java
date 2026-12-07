package fr.vigoria.client.shops.guis;

import fr.vigoria.client.guis.elements.ElementItem;
import fr.vigoria.client.guis.elements.actions.ActionCloseInterface;
import fr.vigoria.client.guis.elements.actions.ActionLastPage;
import fr.vigoria.client.guis.elements.actions.ActionNextPage;
import fr.vigoria.client.guis.elements.buttons.ElementButtonQuantity;
import fr.vigoria.client.guis.elements.buttons.ElementTexturedButton;
import fr.vigoria.client.guis.elements.texts.ElementText;
import fr.vigoria.client.guis.screens.Unsized;
import fr.vigoria.client.guis.screens.paginations.GuiPagination;
import fr.vigoria.client.resources.Resource;
import fr.vigoria.client.shops.Shop;
import fr.vigoria.client.shops.ShopItem;
import fr.vigoria.client.shops.ShopManager;
import fr.vigoria.client.shops.guis.actions.*;
import fr.vigoria.client.utils.Colors;
import fr.vigoria.client.utils.Utils;
import lombok.Getter;
import lombok.Setter;
import net.minecraft.item.ItemStack;

import java.util.List;

@Getter @Setter
public class GuiShop extends GuiPagination implements Unsized {

	private ShopManager shopManager = ShopManager.getInstance();
	private Shop shop = shopManager.getShop();
	private List<ShopItem> items = shop.getItems();
	private ShopItem current;

	private ElementButtonQuantity amount;
	private int quantity;
	
	@Override
	public void initInterface() {
		this.quantity = 1;
		
		this.initPagination("items", this.items, 8);

		ElementTexturedButton close = new ElementTexturedButton(new ActionCloseInterface(), Resource.BUTTON_CLOSE, this.getSplitWidth() + 134, this.getSplitHeight() - 91, 18, 18);
		close.setHoverResource(Resource.BUTTON_CLOSE_HOVER);
		this.addElement("close", close);

		ElementTexturedButton back = new ElementTexturedButton(new ActionLastPage(this), Resource.BUTTON_LEFT, this.getSplitWidth() - 190, this.getSplitHeight() + 104, 20, 25);
		back.setHoverResource(Resource.BUTTON_LEFT_HOVER);
		this.addElement("page-back", back);

		ElementTexturedButton next = new ElementTexturedButton(new ActionNextPage(this), Resource.BUTTON_RIGHT, this.getSplitWidth() - 120, this.getSplitHeight() + 104, 20, 25);
		next.setHoverResource(Resource.BUTTON_RIGHT_HOVER);
		this.addElement("page-next", next);

		this.amount = new ElementButtonQuantity(null, "x", this.getSplitWidth() + 12, this.getSplitHeight() + 42, 50, 15);
		this.amount.setAction(new ActionSelectQuantity(this, this.amount));
		this.amount.setVisible(false);
		this.amount.setPriority(true);
		this.addElement(this.amount);
	}
	
	@Override
	public void updateInterface() {}
	
	@Override
	public void contentPage() {
		ShopItem item = this.items.get(this.getCurrentObject());
		int widthModifier = this.getSplitWidth() - 105;
		int heightModifier = this.getSplitHeight() - 45 + (this.getCurrentData() * 32);
		if (this.getCurrentData() >= 4) {
			widthModifier = this.getSplitWidth() + 15;
			heightModifier = this.getSplitHeight() - 45 + ((this.getCurrentData() - 4) * 32);
		}
		ElementShopItem itemStand = new ElementShopItem(new ActionSelectItem(this, item), item, widthModifier, heightModifier, 105, 26);
		if(this.getCurrentData() == this.getMaximumData()) {
			itemStand.setSide(false);
		}
		this.addElement(this.getKey() + this.getCurrentObject(), itemStand);
	}
	
	@Override
	public void displayObjects() {
		this.displayDefaultBackground();
		Utils.displayIcon(Colors.WHITE.getLightValue(), Resource.BACKGROUND_SHOP, this.getSplitWidth() - 250, this.getSplitHeight() - 200, 500, 400);
		
		this.displayPage();

		String pageTitle = "&7" + this.getPage() + "&8/&7" + this.getTotalPages();
		ElementText page = new ElementText(pageTitle, this.getSplitWidth() - 145 - (Utils.getStringWidth(pageTitle) / 2), this.getSplitHeight() + 114);
		page.display();

		if(this.items.isEmpty()) {
			String informationsValue = "&7Il n'y à aucuns &fobjets &7dans &7cette &6Boutique &f" + this.shop.getName() + "&7!";
			List<String> lines = Utils.truncateText(informationsValue, 35);
			for(int count = 0; count < lines.size(); count++) {
				String line = "&e" + lines.get(count);
				int heightModifier = this.getSplitHeight() + 10 + (count * 10);
				ElementText information = new ElementText(line, this.getSplitWidth() + 7 - (Utils.getStringWidth(line) / 2), heightModifier);
				information.display();
			}
		}
	}

	public void resetInformations() {
		this.current = null;
		//this.displayPage();
		this.clearOld("action");
	}

	public void activeElements(boolean value) {
		this.setElementsStatus("close", value);
		this.setElementsStatus("items", value);
		this.setElementsStatus("page", value);
		this.amount.setVisible(!value);
	}

	public void hoveredObjects() {
		if (this.current != null) {
			this.displayDefaultBackground();
			this.activeElements(false);

			Utils.displayIcon(Resource.BACKGROUND_SHOP_DETAILS, this.getSplitWidth() - 170, this.getSplitHeight() - 163, 340, 326);

			this.clearOld("action");

			ElementTexturedButton cancel = new ElementTexturedButton(new ActionCancelBuy(this), Resource.BUTTON_CLOSE, this.getSplitWidth() + 85, this.getSplitHeight() - 80, 18, 18);
			cancel.setHoverResource(Resource.BUTTON_CLOSE_HOVER);
			cancel.setPriority(true);
			this.addElement("action-cancel", cancel);

			ElementTexturedButton buy = new ElementTexturedButton(new ActionBuyItem(this), Resource.BUTTON_SHOP_BUY, this.getSplitWidth() - 62, this.getSplitHeight() + 13, 57, 24);
			buy.setHoverResource(Resource.BUTTON_SHOP_BUY_HOVER);
			buy.setPriority(true);
			this.addElement("action-buy", buy);

			ElementTexturedButton sell = new ElementTexturedButton(new ActionSellItem(this), Resource.BUTTON_SHOP_SELL, this.getSplitWidth() + 9, this.getSplitHeight() + 13, 57, 24);
			sell.setHoverResource(Resource.BUTTON_SHOP_SELL_HOVER);
			sell.setPriority(true);
			this.addElement("action-sell", sell);

			ElementTexturedButton sellAll = new ElementTexturedButton(new ActionSellAllItem(this), Resource.BUTTON_SHOP_SELL_ALL, this.getSplitWidth() - 62, this.getSplitHeight() + 39, 57, 24);
			sellAll.setHoverResource(Resource.BUTTON_SHOP_SELL_ALL_HOVER);
			sellAll.setPriority(true);
			this.addElement("action-all", sellAll);

			ItemStack item = this.current.getItem();
			ElementItem stand = new ElementItem(item, this.getSplitWidth() - 6, this.getSplitHeight() - 30);
			stand.setSide(false);
			stand.display();

			String buyableValue = "&cNon/u";
			if (this.current.isBuyable()) {
				if (this.quantity == 1) {
					buyableValue = "&7" + this.current.getPrice() + "&6$&7/&eu";
				} else {
					buyableValue = "&7" + this.quantity * this.current.getPrice() + "&6$";
				}
			}
			ElementText buyable = new ElementText(buyableValue, this.getSplitWidth() - 32 - (Utils.getStringWidth(buyableValue) / 2), this.getSplitHeight() + 1);
			buyable.display();

			String sellableValue = "&cNon/u";
			if (this.current.isSellable()) {
				if (this.quantity == 1) {
					sellableValue = "&7" + this.current.getSellPrice() + "&6$&7/&eu";
				} else {
					sellableValue = "&7" + this.quantity * this.current.getSellPrice() + "&6$";
				}
			}
			ElementText sellable = new ElementText(sellableValue, this.getSplitWidth() + 38 - (Utils.getStringWidth(sellableValue) / 2), this.getSplitHeight() + 1);
			sellable.display();
		}
	}
}
