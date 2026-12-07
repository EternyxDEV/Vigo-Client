package fr.vigoria.client.shops.guis;

import fr.vigoria.client.guis.elements.actions.ActionCloseInterface;
import fr.vigoria.client.guis.elements.actions.ActionLastPage;
import fr.vigoria.client.guis.elements.actions.ActionNextPage;
import fr.vigoria.client.guis.elements.buttons.ElementTexturedButton;
import fr.vigoria.client.guis.elements.texts.ElementText;
import fr.vigoria.client.guis.screens.Unsized;
import fr.vigoria.client.guis.screens.paginations.GuiPagination;
import fr.vigoria.client.resources.Resource;
import fr.vigoria.client.shops.Shop;
import fr.vigoria.client.shops.ShopManager;
import fr.vigoria.client.shops.guis.actions.ActionSelectShop;
import fr.vigoria.client.utils.Colors;
import fr.vigoria.client.utils.Utils;

import java.util.List;

public class GuiShopCategories extends GuiPagination implements Unsized {

	private final ShopManager shopManager = ShopManager.getInstance();
	private final List<Shop> shops = this.shopManager.getShops();
	
	@Override
	public void initInterface() {
		
		this.initPagination("shops", this.shops, 6);
		
		ElementTexturedButton close = new ElementTexturedButton(new ActionCloseInterface(), Resource.BUTTON_CLOSE, this.getSplitWidth() + 110, this.getSplitHeight() - 81, 18, 18);
		close.setHoverResource(Resource.BUTTON_CLOSE_HOVER);
		this.addElement("close", close);
		
		ElementTexturedButton back = new ElementTexturedButton(new ActionLastPage(this), Resource.BUTTON_LEFT, this.getSplitWidth() - 93, this.getSplitHeight() + 87, 20, 25);
		back.setHoverResource(Resource.BUTTON_LEFT_HOVER);
		this.addElement("page-back", back);
		
		ElementTexturedButton next = new ElementTexturedButton(new ActionNextPage(this), Resource.BUTTON_RIGHT, this.getSplitWidth() + 85, this.getSplitHeight() + 87, 20, 25);
		next.setHoverResource(Resource.BUTTON_RIGHT_HOVER);
		this.addElement("page-next", next);
	}

	@Override
	public void updateInterface() {}

	@Override
	public void contentPage() {
		Shop shop = this.shops.get(this.getCurrentObject());
		String shopName = "&c&l" + shop.getName();
		int widthModifier = this.getSplitWidth() - 64 + (this.getCurrentData() * 49);
		int heightModifier = this.getSplitHeight() - 30;

		if(this.getCurrentData() > 2) {
			widthModifier = this.getSplitWidth() - 64 + ((this.getCurrentData() - 3) * 49);
			heightModifier = this.getSplitHeight() + 15;
		}

		boolean isLastElement = this.getCurrentData() == this.getMaximumData();

		ElementShopCategory itemStand = new ElementShopCategory(new ActionSelectShop(shop), shop, isLastElement, widthModifier, heightModifier, 40, 40);
		itemStand.setTitle(shopName);
		itemStand.addLines(shopName);
		if(isLastElement) {
			itemStand.setSide(false);
		}
		this.addElement(this.getKey() + this.getCurrentObject(), itemStand);
	}
	
	@Override
	public void displayObjects() {
		this.displayDefaultBackground();
		Utils.displayIcon(Colors.WHITE.getLightValue(), Resource.BACKGROUND_SHOP_CATEGORIES, this.getSplitWidth() - 200, this.getSplitHeight() - 175, 400, 350);
		
		this.displayPage();
		
		String pageTitle = "&7" + this.getPage() + "&8/&7" + this.getTotalPages();
		ElementText page = new ElementText(pageTitle, this.getSplitWidth() - 85 - (Utils.getStringWidth(pageTitle) / 2), this.getSplitHeight() - 76);
		page.display();

		if(this.shops.isEmpty()) {
			String informationsValue = "&7Aucune catégorie n'a &7été &8trouvée&7!";
			List<String> lines = Utils.truncateText(informationsValue, 25);
			for(int count = 0; count < lines.size(); count++) {
				String line = "&e" + lines.get(count);
				int heightModifier = this.getSplitHeight() - 4 + (count * 10);
				ElementText information = new ElementText(line, this.getSplitWidth() + 7 - (Utils.getStringWidth(line) / 2), heightModifier);
				information.display();
			}
		}
	}
}
