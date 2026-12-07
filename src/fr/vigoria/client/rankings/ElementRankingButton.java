package fr.vigoria.client.rankings;

import fr.vigoria.client.guis.elements.actions.Action;
import fr.vigoria.client.guis.elements.texts.ElementText;
import fr.vigoria.client.resources.Resource;
import fr.vigoria.client.utils.Utils;
import fr.vigoria.client.guis.elements.buttons.ElementTexturedButton;

public class ElementRankingButton extends ElementTexturedButton {

	private final String factionName;
	private final RankingBadge badge;
	
	public ElementRankingButton(Action action, String  factionName, RankingBadge badge, int posX, int posY, int width, int height) {
		super(action, Resource.RANKING_RANK_SLOT, posX, posY, width, height);
		this.factionName = factionName;
		this.badge = badge;
	}

	@Override
	public void modifiers() {
		String factionValue = Utils.ellipsis("&f" + this.factionName, 12);
		ElementText faction = new ElementText(factionValue, this.getPosX() + 46 - (Utils.getStringWidth(factionValue) / 2), this.getPosY() + 4);
		faction.display();

		RankingBadge badge = this.badge;
		int size = this.getHeight() + 4;
		int badgeWidth = size;
		int badgeHeight = size;
		int widthModifier = 0;
		int heightModifier = 0;
		if(badge == RankingBadge.CHAMPION) {
			badgeWidth += 8;
			badgeHeight += 4;
			widthModifier = -4;
			heightModifier = -3;
		} else if(badge == RankingBadge.DIAMOND) {
			badgeWidth += 6;
			badgeHeight += 6;
			heightModifier = -4;
			widthModifier = -3;
		}
		Utils.displayIcon(badge.getResource(), this.getPosX() - 5 + widthModifier, this.getPosY() - 2 + heightModifier, badgeWidth, badgeHeight);
	}
	
	@Override
	public void display() {
		super.display();
	}
}
