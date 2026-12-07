package fr.vigoria.client.casino.types.dogfight.guis.actions;

import com.google.common.primitives.Doubles;
import fr.vigoria.client.casino.types.dogfight.DogFightBet;
import fr.vigoria.client.guis.elements.ElementTextBox;
import fr.vigoria.client.trades.TradePlayer;

public class ActionSetFirstDogMoney extends ElementTextBox.TextUpdate {

	private final DogFightBet bet;
	private final ElementTextBox field;

	public ActionSetFirstDogMoney(DogFightBet bet, ElementTextBox field) {
		this.bet = bet;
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
		double maxMoney = Math.min(this.bet.getMoney(), this.bet.getBetLimit());
		if(money >= maxMoney) {
			this.resetField(maxMoney);
			return;
		}
	}
	
	public void resetField(double value) {
		this.field.getTextField().setText("" + value);
	}
}
