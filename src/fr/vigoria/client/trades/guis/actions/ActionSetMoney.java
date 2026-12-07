package fr.vigoria.client.trades.guis.actions;

import com.google.common.primitives.Doubles;
import fr.vigoria.client.guis.elements.ElementTextBox;
import fr.vigoria.client.trades.TradePlayer;

public class ActionSetMoney extends ElementTextBox.TextUpdate {

	private final TradePlayer player;
	private final ElementTextBox field;
	
	public ActionSetMoney(TradePlayer player, ElementTextBox field) {
		this.player = player;
		this.field = field;
	}
	
	@Override
	public void onTextUpdate(String text) {
		if(text.isEmpty()) {
			return;
		}
		Double money = Doubles.tryParse(text);
		if (money == null || money <= 0.0D) {
			this.resetField(0.0D);
			return;
		}
		double maxMoney = this.player.getMaxMoney();
		if(money >= maxMoney) {
			this.resetField(maxMoney);
			return;
		}
	}
	
	public void resetField(double value) {
		this.field.getTextField().setText("" + value);
	}
}
