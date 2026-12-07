package fr.vigoria.client.auctions.guis;

import fr.vigoria.client.auctions.AuctionFilter;
import fr.vigoria.client.auctions.AuctionItem;
import fr.vigoria.client.auctions.AuctionManager;
import fr.vigoria.client.auctions.AuctionUtils;
import fr.vigoria.client.auctions.guis.actions.*;
import fr.vigoria.client.guis.elements.actions.ActionExecuteCommand;
import fr.vigoria.client.guis.elements.buttons.ElementTexturedButton;
import fr.vigoria.client.guis.screens.Unsized;
import fr.vigoria.client.guis.elements.ElementItem;
import fr.vigoria.client.guis.elements.ElementTextBox;
import fr.vigoria.client.guis.elements.actions.ActionCloseInterface;
import fr.vigoria.client.guis.elements.actions.ActionLastPage;
import fr.vigoria.client.guis.elements.actions.ActionNextPage;
import fr.vigoria.client.guis.elements.texts.ElementText;
import fr.vigoria.client.guis.screens.paginations.GuiPagination;
import fr.vigoria.client.resources.Resource;
import fr.vigoria.client.utils.Colors;
import fr.vigoria.client.utils.Utils;
import lombok.Getter;
import lombok.Setter;
import net.minecraft.item.ItemStack;

import java.util.Collections;
import java.util.List;

@Getter @Setter
public class GuiAuction extends GuiPagination implements Unsized {
 
	private AuctionManager auctionManager = AuctionManager.getInstance();
	private List<AuctionItem> currentItems, items;
	private AuctionItem current;
	private ElementTextBox textBox;
	private AuctionFilter currentFilter;
	private boolean showOwnItem;
	private String searchValue;
	private long nextUpdateMillis;
    private ElementTexturedButton filter;
   
    @Override
    public void initInterface() {
        this.updateItems();
       
        this.initPagination("items", this.items, 8);
        
		ElementTexturedButton close = new ElementTexturedButton(new ActionCloseInterface(), Resource.BUTTON_CLOSE, this.getSplitWidth() + 145, this.getSplitHeight() - 92, 18, 18);
		close.setHoverResource(Resource.BUTTON_CLOSE_HOVER);
		this.addElement("close", close);
		
		ElementTexturedButton back = new ElementTexturedButton(new ActionLastPage(this), Resource.BUTTON_LEFT, this.getSplitWidth() - 190, this.getSplitHeight() + 104, 20, 25);
        back.setHoverResource(Resource.BUTTON_LEFT_HOVER);
		this.addElement("page-back", back);
		
		ElementTexturedButton next = new ElementTexturedButton(new ActionNextPage(this), Resource.BUTTON_RIGHT, this.getSplitWidth() - 120, this.getSplitHeight() + 104, 20, 25);
        next.setHoverResource(Resource.BUTTON_RIGHT_HOVER);
		this.addElement("page-next", next);

		/*
        ElementTexturedButton refresh = new ElementTexturedButton(new ActionRefresh(), Resource.BUTTON_AUCTION_REFRESH, this.getSplitWidth() + 76, this.getSplitHeight() + 118, 25, 25);
        this.addElement("refresh", refresh);
        */

        ElementTexturedButton expiredItems = new ElementTexturedButton(new ActionExecuteCommand("/box"), Resource.BUTTON_AUCTION_EXPIRED_ITEMS, this.getSplitWidth() + 130, this.getSplitHeight() + 102, 25, 25);
        expiredItems.setHoverResource(Resource.BUTTON_AUCTION_EXPIRED_ITEMS_HOVER);
        expiredItems.addLines("&eObjets expirés");
        this.addElement("expired-items", expiredItems);

        this.textBox = new ElementTextBox("...", 25, false, this.getSplitWidth() - 60, this.getSplitHeight() + 110, 66, 12, new ActionSearchItem(this));
        this.addElement("search", this.textBox);

        this.resetInformations();
        this.resetTime();
    }
 
    @Override
    public void updateInterface() {
        this.clearOld("action-my-items");
        ElementTexturedButton myItems = new ElementTexturedButton(new ActionShowMyItems(this), Resource.BUTTON_AUCTION_MY_ITEMS, this.getSplitWidth() + 170, this.getSplitHeight() + 102, 25, 25);
        myItems.setHoverResource(Resource.BUTTON_AUCTION_MY_ITEMS_HOVER);
        myItems.addLines("&eMes Objets &7: " + (this.showOwnItem ? "&a&lActivé" : "&c&lDésactivé"));
        this.addElement("action-my-items", myItems);
    }
   
    public void updateItems() {
        this.items = this.auctionManager.getItems();
    }
   
    public void resetTime() {
        this.nextUpdateMillis = System.currentTimeMillis() + AuctionUtils.UPDATE_INTERVAL;
    }
    
	public void preDisplay() {
        this.updateItems();
        List<AuctionItem> currentItems = this.items;
        if(this.showOwnItem) {
            currentItems = AuctionManager.getInstance().getPlayerItems();
        } else if(this.searchValue != null && !this.searchValue.isEmpty()) {
            currentItems = AuctionUtils.searchAuctionItems(this.searchValue);
        }
        this.currentItems = currentItems;
        this.initPagination("items", currentItems, 8);
	}
           
    @Override
    public void contentPage() {
        if(currentItems == null || currentItems.isEmpty() || currentItems.size() <= this.getCurrentObject() || this.getCurrentObject() < 0) {
        	return;
        }
        if (this.currentFilter != null) {
            Collections.sort(currentItems, this.currentFilter.getComparator());
        }
		final AuctionItem item = currentItems.get(this.getCurrentObject());
		if (item != null) {
			int widthModifier = this.getSplitWidth() - 105;
			int heightModifier = this.getSplitHeight() - 45 + (this.getCurrentData() * 32);
			if (this.getCurrentData() >= 4) {
				widthModifier = this.getSplitWidth() + 15;
				heightModifier = this.getSplitHeight() - 45 + ((this.getCurrentData() - 4) * 32);
			}
			ElementAuctionItem tab = new ElementAuctionItem(new ActionSelectCurrentItem(this, item), item, widthModifier, heightModifier, 105, 26);
			if(this.getCurrentData() == this.getMaximumData()) {
				tab.setSide(false);
			}
			this.addElement(this.getKey() + this.getCurrentObject(), tab);
		} 
    }
   
    public void resetInformations() {
        this.current = null;
        this.currentFilter = null;
        this.showOwnItem = false;
        //this.displayPage();
        this.clearOld("confirm");
        this.clearOld("cancel");       
    }
   
    public void activeElements(boolean value) {
        this.setElementsStatus("close", value);
        this.setElementsStatus("items", value);
        this.setElementsStatus("search", value);
        this.setElementsStatus("filter", value);
        this.setElementsStatus("page", value);
    }
   
    @Override
    public void displayObjects() {
        this.displayDefaultBackground();
        Utils.displayIcon(Colors.WHITE.getLightValue(), Resource.BACKGROUND_AUCTION, this.getSplitWidth() - 250, this.getSplitHeight() - 200, 500, 400);
 
        this.displayPage();
       
        String pageTitle = "&7" + this.getPage() + "&8/&7" + this.getTotalPages();
        ElementText page = new ElementText(pageTitle, this.getSplitWidth() - 145 - (Utils.getStringWidth(pageTitle) / 2), this.getSplitHeight() + 114);
        page.display();

        if(this.items.isEmpty()) {
            String informationsValue = "&7Il n'y a aucuns &fobjets &7dans l'&6&lHôtel des Ventes&f&7!";
            List<String> lines = Utils.truncateText(informationsValue, 35);
            for(int count = 0; count < lines.size(); count++) {
                String line = "&e" + lines.get(count);
                int heightModifier = this.getSplitHeight() + 10 + (count * 10);
                ElementText information = new ElementText(line, this.getSplitWidth() + 7 - (Utils.getStringWidth(line) / 2), heightModifier);
                information.display();
            }
        }
        //Refresh item
        if (this.nextUpdateMillis - System.currentTimeMillis() <= 0L) {
        this.auctionManager.sendCollectPacket();
        this.resetTime();
        }
    }
       
    public void hoveredObjects() {
        if (this.current != null) {    
            this.displayDefaultBackground();
            this.activeElements(false);    
            Utils.displayIcon(Resource.BACKGROUND_AUCTION_BUY, this.getSplitWidth() - 170, this.getSplitHeight() - 163, 340, 326);
           
            this.clearOld("cancel");
            ElementTexturedButton cancel = new ElementTexturedButton(new ActionCancelBuy(this), Resource.BUTTON_CLOSE, this.getSplitWidth() + 85, this.getSplitHeight() - 80, 18, 18);
            cancel.setPriority(true);
            this.addElement("cancel", cancel);
               
            this.clearOld("confirm");
            Resource resource = this.current.isOwner() ? Resource.BUTTON_AUCTION_RECOVER : Resource.BUTTON_AUCTION_BUY;
            ElementTexturedButton confirm = new ElementTexturedButton(new ActionBuyItem(this.current), resource, this.getSplitWidth() - 38, this.getSplitHeight() + 80, 76, 18);
            confirm.setPriority(true);         
            this.addElement("confirm", confirm);
 
            ItemStack item = this.current.getItem();
            ElementItem itemStand = new ElementItem(item, this.getSplitWidth() - 4, this.getSplitHeight() - 23);
            itemStand.display();   

            /*
            String sellerValue = Utils.ellipsis("&a" + this.current.getOwner(), 12);
            ElementText seller = new ElementText(sellerValue, this.getSplitWidth() + 27, this.getSplitHeight() + 26);
            seller.display();
            */

        	String priceValue = "&f" + this.current.getPrice() + "&a$";
            ElementText price = new ElementText(priceValue, this.getSplitWidth() + 5 - (Utils.getStringWidth(priceValue) / 2), this.getSplitHeight() + 37);
            price.display();
        }
    }
}