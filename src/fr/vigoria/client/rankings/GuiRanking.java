package fr.vigoria.client.rankings;

import java.util.List;

import fr.vigoria.client.guis.elements.actions.ActionCloseInterface;
import fr.vigoria.client.guis.elements.buttons.ElementTexturedButton;
import fr.vigoria.client.guis.elements.texts.ElementText;
import fr.vigoria.client.guis.elements.texts.TextSize;
import fr.vigoria.client.guis.screens.IGuiScreen;
import fr.vigoria.client.guis.screens.Unsized;
import fr.vigoria.client.rankings.datas.RankingFarmer;
import fr.vigoria.client.rankings.datas.RankingFighter;
import fr.vigoria.client.resources.Resource;
import fr.vigoria.client.utils.Colors;
import fr.vigoria.client.utils.Utils;
import lombok.Getter;

@Getter
public class GuiRanking extends IGuiScreen implements Unsized {
	
	private final RankingManager rankingManager = RankingManager.getInstance();
	
	@Override
	public void initInterface() {
		ElementTexturedButton close = new ElementTexturedButton(new ActionCloseInterface(), Resource.BUTTON_CLOSE, this.getSplitWidth() + 145, this.getSplitHeight() - 92, 18, 18);
		close.setHoverResource(Resource.BUTTON_CLOSE_HOVER);
		this.addElement("close", close);
		
		ElementTexturedButton rankingPvp = new ElementTexturedButton(new RankingRequestAction(RankingPacketAction.OPEN_FIGHTER), Resource.BUTTON_PVP, this.getSplitWidth() - 48, this.getSplitHeight() + 103, 50, 25);
		this.addElement("rankingPvp", rankingPvp);
		
		ElementTexturedButton rankingFarm = new ElementTexturedButton(new RankingRequestAction(RankingPacketAction.OPEN_FARMER), Resource.BUTTON_FARM, this.getSplitWidth() + 13, this.getSplitHeight() + 103, 50, 25);
		this.addElement("rankingFarm", rankingFarm);
	}

	@Override
	public void updateInterface() {}

	@Override
	public void displayObjects() {
		this.displayDefaultBackground();
		Utils.displayIcon(Colors.WHITE.getLightValue(), Resource.BACKGROUND_RANKING, this.getSplitWidth() - 250, this.getSplitHeight() - 200, 500, 400);
		
		this.clearOld("data");	
		
		String message = "&aClassement selectionné : " + this.rankingManager.getActions().getName();
		ElementText informations = new ElementText(message, this.getSplitWidth() + 16 - (int)((Utils.getStringWidth(message) / 2) * 0.8f), this.getSplitHeight() - 53);
		informations.setSize(TextSize.SMALL);
		informations.display();

		if(this.rankingManager.getActions().equals(RankingPacketAction.OPEN_FIGHTER)) {
			List<RankingFighter> fighters = this.rankingManager.getRankingFighters();
			for(int count = 0; count < fighters.size(); count++) {
				RankingFighter data = fighters.get(count);
				int widthModifier = this.getSplitWidth() - 90;
				int heightModifier = this.getSplitHeight() - 40 + (count * 25);
				if(count > 4) {
					widthModifier = this.getSplitWidth() + 25;
					heightModifier = this.getSplitHeight() - 40 + ((count - 5) * 25);
				}
				ElementRankingButton button = new ElementRankingButton(null, data.getTagName(), data.getBadge(), widthModifier, heightModifier, 80, 18);
				button.addLines(data.getLines());
				this.addElement("data-" + count, button);
			}
		}

		if(this.rankingManager.getActions().equals(RankingPacketAction.OPEN_FARMER)) {
			List<RankingFarmer> farmers = this.rankingManager.getRankingFarmers();
			for(int count = 0; count < farmers.size(); count++) {
				RankingFarmer data = farmers.get(count);
				int widthModifier = this.getSplitWidth() - 90;
				int heightModifier = this.getSplitHeight() - 40 + (count * 25);
				if(count > 4) {
					widthModifier = this.getSplitWidth() + 25;
					heightModifier = this.getSplitHeight() - 40 + ((count - 5) * 25);
				}
				ElementRankingButton button = new ElementRankingButton(null, data.getTagName(), data.getBadge(), widthModifier, heightModifier, 80, 18);
				button.addLines(data.getLines());
				this.addElement("data-" + count, button);
			}
		}
	}
}
