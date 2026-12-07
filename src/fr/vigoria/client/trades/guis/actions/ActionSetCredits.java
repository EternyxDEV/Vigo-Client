package fr.vigoria.client.trades.guis.actions;

import com.google.common.primitives.Ints;
import fr.vigoria.client.guis.elements.ElementTextBox;
import fr.vigoria.client.trades.TradePlayer;

public class ActionSetCredits extends ElementTextBox.TextUpdate {

	private final TradePlayer player;
	private final ElementTextBox field;
	
	public ActionSetCredits(TradePlayer player, ElementTextBox field) {
		this.player = player;
		this.field = field;
	}
	
	@Override
	public void onTextUpdate(String text) {
		if(text.isEmpty()) {
			return;
		}
		Integer credits = Ints.tryParse(text);
		if (credits == null || credits <= 0) {
			this.resetField(0);
			return;
		}
		int maxCredits = this.player.getMaxCredits();
		if(credits >= maxCredits) {
			this.resetField(maxCredits);
			return;
		}
	}
	
	public void resetField(int value) {
		this.field.getTextField().setText("" + value);
	}
}
