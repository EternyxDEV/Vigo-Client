package fr.vigoria.client.trades.guis;

import fr.vigoria.client.guis.elements.ElementItem;
import fr.vigoria.client.guis.elements.ElementTextBox;
import fr.vigoria.client.guis.elements.buttons.ElementTexturedButton;
import fr.vigoria.client.guis.elements.texts.ElementText;
import fr.vigoria.client.guis.screens.IGuiScreen;
import fr.vigoria.client.guis.screens.Unsized;
import fr.vigoria.client.resources.Resource;
import fr.vigoria.client.trades.Trade;
import fr.vigoria.client.trades.TradeManager;
import fr.vigoria.client.trades.TradePlayer;
import fr.vigoria.client.trades.guis.actions.*;
import fr.vigoria.client.utils.Utils;
import lombok.Getter;
import lombok.Setter;
import net.minecraft.item.ItemStack;

public class GuiTrade extends IGuiScreen implements Unsized {

	private final TradeManager tradeManager = TradeManager.getInstance();
	private @Getter
    Trade trade;
	private @Setter @Getter boolean isEditingMoney, isEditingCredits;
	private @Getter
	ElementTextBox moneyField, creditsField;
	
	public GuiTrade() {
		this.updateTrade();
	}
	
	@Override
	public void initInterface() {
		this.setCanClose(false);
		
		ElementTexturedButton close = new ElementTexturedButton(new ActionCancelTrade(), Resource.BUTTON_CLOSE, this.getSplitWidth() - 14, this.getSplitHeight() - 86, 30, 30);
		this.addElement("close", close);
	
		ElementTexturedButton money = new ElementTexturedButton(new ActionEditMoney(this), Resource.BUTTON_EDIT, this.getSplitWidth() - 270, this.getSplitHeight() - 97, 17, 17);
		this.addElement("money", money);
		
		ElementTexturedButton credits = new ElementTexturedButton(new ActionEditCredits(this), Resource.BUTTON_EDIT, this.getSplitWidth() - 35, this.getSplitHeight() - 97, 17, 17);
		this.addElement("credits", credits);
		
		//Objets cliquables
		if(this.trade != null) {
			TradePlayer participant = this.trade.getCurrentData();
			ItemStack[] contents = participant.getContents();
			for(int count = 0; count < contents.length; count++) {
				ItemStack item = contents[count];
				if(item != null) {
					int itemWidthModifier = this.getSplitWidth() - 258 + (count * 26);
					int itemHeightModifier =  this.getSplitHeight() - 71;
					if(count >= 9 && count <= 17) {
						itemWidthModifier = this.getSplitWidth() - 258 + ((count - 9) * 26);
						itemHeightModifier = this.getSplitHeight() - 45;
					} else if(count >= 18 && count <= 26) {
						itemWidthModifier = this.getSplitWidth() - 258 + ((count - 18) * 26);
						itemHeightModifier = this.getSplitHeight() - 20;
					} else if(count >= 27 && count <= 35) {
						itemWidthModifier = this.getSplitWidth() - 258 + ((count - 27) * 26);
						itemHeightModifier = this.getSplitHeight() + 12;
					}
					ElementTradeButton slot = new ElementTradeButton(null, item, itemWidthModifier, itemHeightModifier, 18, 18);
					slot.setAction(new ActionSelectItem(count, slot));
					this.addElement("slot" + count, slot);
				}
			}
			
			this.moneyField = new ElementTextBox("" + participant.getMoney(), this.getSplitWidth() - 25, this.getSplitHeight(), 60, 12, null);
			this.moneyField.setOnTextUpdate(new ActionSetMoney(participant, this.moneyField));
			this.moneyField.setVisible(false);
			this.moneyField.setPriority(true);
			this.moneyField.setDigitOnly(true);
			this.addElement("field-money", this.moneyField);		
			
			this.creditsField = new ElementTextBox("" + participant.getCredits(), this.getSplitWidth() - 25, this.getSplitHeight(), 60, 12, null);
			this.creditsField.setOnTextUpdate(new ActionSetCredits(participant, this.creditsField));
			this.creditsField.setVisible(false);
			this.creditsField.setPriority(true);
			this.creditsField.setDigitOnly(true);
			this.addElement("field-credits", this.creditsField);			
		}
	}

	public void updateTrade() {
		this.trade = this.tradeManager.getTrade();
	}
	
	
	@Override
	public void updateInterface() {
		this.updateTrade();
		if(this.trade != null) {
			TradePlayer participant = this.trade.getCurrentData();
			this.clearOld("update");
			Resource resource = participant.isReady() ? Resource.BUTTON_TRADE_CANCEL : Resource.BUTTON_TRADE_ACCEPT;
			Resource resourceHover = participant.isReady() ? Resource.BUTTON_TRADE_CANCEL_HOVER : Resource.BUTTON_TRADE_ACCEPT_HOVER;
			ElementTexturedButton update = new ElementTexturedButton(new ActionUpdateStatus(participant), resource, this.getSplitWidth() - 179, this.getSplitHeight() - 123, 71, 51);
			update.setHoverResource(resourceHover);
			this.addElement("update", update);
		}
	}
	
	public void displayContainer(TradePlayer participant) {
		boolean isCurrent = this.trade.isCurrentData(participant);
		int widthPos = isCurrent ? this.getSplitWidth() - 270 : this.getSplitWidth() + 20;
		Utils.displayIcon(Resource.BACKGROUND_TRADE, widthPos, this.getSplitHeight() - 123, 252, 190);

		String statusValue = participant.isReady() ? "&aPrêt" : "&cEn attente";
		String nameValue = "&a&l" + participant.getName() + " &7- " + statusValue;
		ElementText name = new ElementText(nameValue, widthPos + 128 - (Utils.getStringWidth(nameValue) / 2), this.getSplitHeight() + 50);
		name.display();

		String moneyValue = "&7" + Utils.formatValue(participant.getMoney());
		ElementText money = new ElementText(moneyValue, widthPos + 56 - (Utils.getStringWidth(moneyValue) / 2), this.getSplitHeight() - 92);
		money.display();
		
		String creditsValue = "&7" + participant.getCredits();
		ElementText credits = new ElementText(creditsValue, widthPos + 175 - (Utils.getStringWidth(creditsValue) / 2), this.getSplitHeight() - 92);
		credits.display();
		
		if(!isCurrent) {
			ItemStack[] contents = participant.getContents();
			for(int count = 0; count < contents.length; count++) {
				ItemStack item = contents[count];
				if(item != null && participant.hasSelected(count)) {
					int itemWidthModifier = widthPos + 13 + (count * 26);
					int itemHeightModifier =  this.getSplitHeight() - 70;
					if(count >= 9 && count <= 17) {
						itemWidthModifier = widthPos + 13 + ((count - 9) * 26);
						itemHeightModifier = this.getSplitHeight() - 45;
					} else if(count >= 18 && count <= 26) {
						itemWidthModifier = widthPos + 13 + ((count - 18) * 26);
						itemHeightModifier = this.getSplitHeight() - 19;
					} else if(count >= 27 && count <= 35) {
						itemWidthModifier = widthPos + 13 + ((count - 27) * 26);
						itemHeightModifier = this.getSplitHeight() + 12;
					}
					ElementItem stand = new ElementItem(item, itemWidthModifier, itemHeightModifier);
					stand.display();
				}
			}
		}
	}
	
	@Override
	public void displayObjects() {
		this.displayDefaultBackground();
		if(this.trade != null) {
			this.trade.getParticipants().forEach(this::displayContainer);
			String statusValue = this.trade.isReady() ? "&6&l" + this.trade.getRemaining() + ".." : "&c&lEn attente...";
			ElementText status = new ElementText(statusValue, this.getSplitWidth() + 3 - (Utils.getStringWidth(statusValue) / 2), this.getSplitHeight() - 125);
			status.display();
		}
	}
	
	
	public void resetInformations() {
		this.isEditingMoney = false;
		this.isEditingCredits = false;
		this.clearOld("confirm");
		this.clearOld("cancel");
		this.moneyField.setVisible(false);
		this.creditsField.setVisible(false);
	}

	public void activeElements(boolean value) {
		this.setElementsStatus("close", value);
		this.setElementsStatus("money", value);
		this.setElementsStatus("credits", value);
		this.setElementsStatus("slot", value);
	}
	
	public void hoveredObjects() {
		if(this.isEditingMoney || this.isEditingCredits) {
			this.displayDefaultBackground();
			this.activeElements(false);
			Utils.displayIcon(Resource.BACKGROUND_TRADE_EDIT, this.getSplitWidth() - 170, this.getSplitHeight() - 163, 340, 326);

			this.clearOld("cancel");
			ElementTexturedButton cancel = new ElementTexturedButton(new ActionCancelEdit(this), Resource.BUTTON_CLOSE, this.getSplitWidth() + 85, this.getSplitHeight() - 80, 18, 18);
			cancel.setPriority(true);
			this.addElement("cancel", cancel);

			this.clearOld("confirm");
			ElementTexturedButton confirm = new ElementTexturedButton(new ActionConfirmEdit(this), Resource.BUTTON_DUEL_ACCEPT, this.getSplitWidth() - 35, this.getSplitHeight() + 20, 76, 18);
			confirm.setHoverResource(Resource.BUTTON_DUEL_ACCEPT_HOVER);
			confirm.setPriority(true);
			this.addElement("confirm", confirm);
		}
	}
}
