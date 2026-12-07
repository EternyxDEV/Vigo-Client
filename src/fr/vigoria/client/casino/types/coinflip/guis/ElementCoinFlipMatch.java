package fr.vigoria.client.casino.types.coinflip.guis;

import fr.vigoria.client.casino.types.coinflip.CoinFlipBet;
import fr.vigoria.client.guis.elements.Element;
import fr.vigoria.client.resources.Resource;
import fr.vigoria.client.utils.Colors;
import fr.vigoria.client.utils.Utils;

public class ElementCoinFlipMatch extends Element {

	private final CoinFlipBet bet;

	public ElementCoinFlipMatch(CoinFlipBet bet, int posX, int posY, int width, int height) {
		super(posX, posY, width, height);
		this.bet = bet;
	}

	@Override
	public void display() {
		Utils.displayIcon(Colors.WHITE.getLightValue(), Resource.RPS_MATCH_STAND, this.getPosX(), this.getPosY(), this.getWidth(), this.getHeight());
		String opponentNameValue = "&f" + this.bet.getCreator() + " &7: &e" + this.bet.getFace().getDisplayName() + " &7(&f" + Utils.formatValue(this.bet.getMoney()) + "$&7)";
		Utils.displayString(opponentNameValue, this.getPosX() + 15, this.getPosY() + 13);
	}
}
