package fr.vigoria.client.casino.types.rps.guis;

import fr.vigoria.client.guis.elements.Element;
import fr.vigoria.client.guis.elements.ElementItem;
import fr.vigoria.client.guis.elements.texts.ElementText;
import fr.vigoria.client.resources.Resource;
import fr.vigoria.client.utils.Colors;
import fr.vigoria.client.utils.DurationFormatter;
import fr.vigoria.client.casino.types.rps.RpsBet;
import fr.vigoria.client.casino.types.rps.RpsBetType;
import fr.vigoria.client.utils.Utils;
import net.minecraft.item.ItemStack;

public class ElementRpsMatch extends Element {

	private final RpsBet bet;
	
	public ElementRpsMatch(RpsBet bet, int posX, int posY, int width, int height) {
		super(posX, posY, width, height);
		this.bet = bet;
	}

	@Override
	public void display() {
		Utils.displayIcon(Colors.WHITE.getLightValue(), Resource.RPS_MATCH_STAND, this.getPosX(), this.getPosY(), this.getWidth(), this.getHeight());
		RpsBetType type = bet.getType();
		long remaining = bet.getRemaining();
		String time = "&e" + DurationFormatter.getRemaining(remaining, false);
		if(remaining < 0L) {
			time = "&cExpiré";
		}
		boolean isItem = type == RpsBetType.ITEM;
		String typeValue = isItem ? "&7(Objet)" : "&f" + Utils.formatValue(bet.getMoney()) + "&6$";

		String positionValue = "&f" + time + " &7/ &e" + this.bet.getCreator() + " &7: " + typeValue;
		ElementText position = new ElementText(positionValue, this.getPosX() + 8, this.getPosY() + 13);
		position.display();
		if (isItem) {
			ItemStack item = bet.getItem();
			ElementItem stand = new ElementItem(item, this.getPosX() + this.getWidth() - 55, this.getPosY() + 9);
			stand.display();
		}
	}
}
