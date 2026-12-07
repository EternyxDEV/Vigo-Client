package fr.vigoria.client.trades.guis.actions;

import com.google.common.primitives.Doubles;
import com.google.common.primitives.Ints;
import fr.vigoria.client.guis.elements.ElementTextBox;
import fr.vigoria.client.guis.elements.actions.Action;
import fr.vigoria.client.trades.guis.GuiTrade;
import fr.vigoria.client.trades.TradeManager;
import net.minecraft.client.gui.GuiTextField;

public class ActionConfirmEdit implements Action {

	private final TradeManager tradeManager = TradeManager.getInstance();
	private final GuiTrade current;
	
	public ActionConfirmEdit(GuiTrade current) {
		this.current = current;
	}
	
	@Override
	public void execute() {
		if(this.current.isEditingMoney()) {
			ElementTextBox moneyField = this.current.getMoneyField();
			GuiTextField textField = moneyField.getTextField();
			String text = textField.getText();
			if(text.isEmpty()) {
				return;
			}
			Double money = Doubles.tryParse(text);
			if(money == null) {
				return;
			}
			if(money <= 0.0D) {
				money = 0.0D;
			}
			this.tradeManager.sendMoneyPacket(money);
		}
		
		if(this.current.isEditingCredits()) {
			ElementTextBox creditsField = this.current.getCreditsField();
			GuiTextField textField = creditsField.getTextField();
			String text = textField.getText();
			if(text.isEmpty()) {
				return;
			}
			Integer credits = Ints.tryParse(text);
			if(credits == null) {
				return;
			}
			if(credits <= 0) {
				credits = 0;
			}
			this.tradeManager.sendCreditsPacket(credits);
		}
		
		this.current.activeElements(true);
		this.current.resetInformations();
	}
}
