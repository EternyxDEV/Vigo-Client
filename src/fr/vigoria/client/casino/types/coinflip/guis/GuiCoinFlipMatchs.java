package fr.vigoria.client.casino.types.coinflip.guis;

import fr.vigoria.client.casino.types.coinflip.CoinFlipBet;
import fr.vigoria.client.casino.types.coinflip.CoinFlipFace;
import fr.vigoria.client.guis.elements.actions.ActionCloseInterface;
import fr.vigoria.client.guis.elements.actions.ActionLastPage;
import fr.vigoria.client.guis.elements.actions.ActionNextPage;
import fr.vigoria.client.guis.elements.buttons.ElementTexturedButton;
import fr.vigoria.client.guis.elements.texts.ElementText;
import fr.vigoria.client.guis.screens.Unsized;
import fr.vigoria.client.guis.screens.paginations.GuiPagination;
import fr.vigoria.client.resources.Resource;
import fr.vigoria.client.utils.Utils;
import java.util.List;

public class GuiCoinFlipMatchs extends GuiPagination implements Unsized {

	private final List<CoinFlipBet> bets;

	public GuiCoinFlipMatchs(List<CoinFlipBet> bets) {
		this.bets = bets;
	}

	@Override
	public void initInterface() {
		this.initPagination("bets", bets, 4);

		ElementTexturedButton close = new ElementTexturedButton(new ActionCloseInterface(), Resource.BUTTON_CLOSE, this.getSplitWidth() + 145, this.getSplitHeight() - 92, 18, 18);
		close.setHoverResource(Resource.BUTTON_CLOSE_HOVER);
		this.addElement("close", close);

		ElementTexturedButton back = new ElementTexturedButton(new ActionLastPage(this), Resource.BUTTON_LEFT, this.getSplitWidth() - 190, this.getSplitHeight() + 104, 20, 25);
		back.setHoverResource(Resource.BUTTON_LEFT_HOVER);
		this.addElement("page-back", back);

		ElementTexturedButton next = new ElementTexturedButton(new ActionNextPage(this), Resource.BUTTON_RIGHT, this.getSplitWidth() - 120, this.getSplitHeight() + 104, 20, 25);
		next.setHoverResource(Resource.BUTTON_RIGHT_HOVER);
		this.addElement("page-next", next);
	}

	@Override
	public void updateInterface() {}

	@Override
	public void contentPage() {
		CoinFlipBet bet = this.bets.get(this.getCurrentObject());
		if(bet == null) return;
		int heightModifier = this.getSplitHeight() - 45 + (this.getCurrentData() * 40);

		ElementCoinFlipMatch slot = new ElementCoinFlipMatch(bet, this.getSplitWidth() - 100, heightModifier, 216, 35);
		this.addElement(this.getKey() + "-slot-" + this.getCurrentObject(), slot);

		boolean isOwner = bet.isOwner();
		Resource resource = isOwner ? Resource.BUTTON_QUIT : Resource.BUTTON_ACCEPT;
		Resource resourceHover = isOwner ? Resource.BUTTON_QUIT_HOVER : Resource.BUTTON_ACCEPT_HOVER;
		ElementTexturedButton button = new ElementTexturedButton(new ActionSelectMatch(bet), resource, this.getSplitWidth() + 90, heightModifier + 7, 20, 20);
		button.addLines(isOwner ? "&c&lCliquez-ici pour annuler votre match" : "&a&lDéfier ce joueur en &e&lCoinFlip");
		button.setHoverResource(resourceHover);
		this.addElement(this.getKey() + "-" + this.getCurrentObject(), button);
	}
	
	@Override
	public void displayObjects() {
		this.displayDefaultBackground();
		Utils.displayIcon(Resource.BACKGROUND_COINFLIP_MATCHS, this.getSplitWidth() - 250, this.getSplitHeight() - 200, 500, 400);
	
		this.displayPage();

		String pageTitle = "&7" + this.getPage() + "&8/&7" + this.getTotalPages();
		ElementText page = new ElementText(pageTitle, this.getSplitWidth() - 145 - (Utils.getStringWidth(pageTitle) / 2), this.getSplitHeight() + 114);
		page.display();
		
		if(this.bets.isEmpty()) {
			String categoryNone = "&7Aucun &fmatch &7de &6&lCoinFlip &7trouvé!";
			Utils.displayString(categoryNone,  this.getSplitWidth() + 4 - (Utils.getStringWidth(categoryNone) / 2), this.getSplitHeight());
		} 
	}
}
