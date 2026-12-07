package fr.vigoria.client.auctions.guis;

import fr.vigoria.client.auctions.AuctionItem;
import fr.vigoria.client.guis.elements.ElementItem;
import fr.vigoria.client.guis.elements.actions.Action;
import fr.vigoria.client.guis.elements.buttons.ElementTexturedButton;
import fr.vigoria.client.guis.elements.texts.ElementText;
import fr.vigoria.client.utils.Colors;
import fr.vigoria.client.utils.DurationFormatter;
import fr.vigoria.client.utils.Utils;
import fr.vigoria.client.resources.Resource;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class ElementAuctionItem extends ElementTexturedButton {

	private AuctionItem item;
	private ElementItem stand;
	private String priceValue;
	
	public ElementAuctionItem(Action action, AuctionItem item, int posX, int posY, int width, int height) {
		super(action, Resource.AUCTION_ITEM_STAND, posX, posY, width, height);
		this.item = item;
		this.setSecondColor(Colors.WHITE);
		String separator = "&7&m------------------------";
		this.priceValue = "&f" + Utils.formatValue(item.getPrice()) + "&a$";
		this.addLines(separator, 
				"&aPrix&7: &f" + priceValue,
				"&aVendeur&7: " + this.item.getOwner(),
				"&aExpiration&7: &6" + DurationFormatter.getRemaining(this.item.getExpirationMillis() - System.currentTimeMillis(), false),
				separator);
		this.stand = new ElementItem(this.item.getItem(), this.getPosX() + 5, this.getPosY() + 5);
	}

	@Override
	public void display() {	
		super.display();
	    //Items
		this.stand.setSide(this.isSide());
		this.stand.display();
	}

	public void modifiers() {
		if(this.stand.isHovered()) {
			this.setCancel(true);
		}
		String priceFormat = Utils.ellipsis(this.priceValue, 14);
		ElementText price = new ElementText(priceFormat,this.getPosX() + 64 - (Utils.getStringWidth(priceFormat) / 2), this.getPosY() + 10);
		price.display();	
	}
}
