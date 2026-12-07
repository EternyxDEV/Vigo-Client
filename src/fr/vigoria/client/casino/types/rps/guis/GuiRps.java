package fr.vigoria.client.casino.types.rps.guis;

import java.util.List;

import fr.vigoria.client.casino.types.rps.guis.actions.ActionCancelMatch;
import fr.vigoria.client.casino.types.rps.guis.actions.ActionPlayMatch;
import fr.vigoria.client.guis.screens.Unsized;
import lombok.Getter;
import org.lwjgl.opengl.GL11;

import fr.vigoria.client.casino.types.rps.RpsMatch;
import fr.vigoria.client.casino.types.rps.RpsParticipant;
import fr.vigoria.client.casino.types.rps.RpsPlayType;
import fr.vigoria.client.guis.elements.buttons.ElementTexturedButton;
import fr.vigoria.client.guis.elements.texts.ElementText;
import fr.vigoria.client.guis.elements.texts.TextSize;
import fr.vigoria.client.guis.screens.IGuiScreen;
import fr.vigoria.client.resources.Resource;
import fr.vigoria.client.utils.Colors;
import fr.vigoria.client.utils.Utils;
import net.minecraft.client.entity.EntityOtherPlayerMP;

@Getter
public class GuiRps extends IGuiScreen implements Unsized {

	private final RpsMatch match;

	public GuiRps(RpsMatch match) {
		this.match = match;
	}

	@Override
	public void initInterface() {
		this.setCanClose(false);

		ElementTexturedButton close = new ElementTexturedButton(new ActionCancelMatch(), Resource.BUTTON_CLOSE, this.getSplitWidth() + 145, this.getSplitHeight() - 92, 18, 18);
		close.setHoverResource(Resource.BUTTON_CLOSE_HOVER);
		this.addElement("close", close);
	}

	@Override
	public void updateInterface() {}

	@Override
	public void displayObjects() {
		this.displayDefaultBackground();
		Utils.displayIcon(Colors.WHITE.getLightValue(), Resource.BACKGROUND_RPS, this.getSplitWidth() - 250, this.getSplitHeight() - 200, 500, 400);
		
		Utils.displayIcon(Resource.BUTTON, this.getSplitWidth() - 25, this.getSplitHeight() - 50, 60, 24);
		
		String scoreValue = this.match.getScore();
		ElementText score = new ElementText(scoreValue, this.getSplitWidth() + 1 - (Utils.getStringWidth(scoreValue) / 2), this.getSplitHeight() - 44);
		score.setSize(TextSize.LARGE);
		score.display();

		if(this.match.cooldownHasExpired()) {
			this.match.resetRound();
		}
		
		this.clearOld("types");
		String messageValue = "&7Vous pouvez jouer!";
		RpsParticipant participant = this.match.getCurrentParticipant();
		if(participant != null) {
			if(!participant.hasPlayed() && !this.match.isOnCooldown()) {
				for(int count = 0; count < RpsPlayType.values().length; count++) {
					RpsPlayType playType = RpsPlayType.values()[count];
					int widthModifier = this.getSplitWidth() - 57 + (count * 44);
					ElementTexturedButton button = new ElementTexturedButton(new ActionPlayMatch(this.match, playType), playType.getResource(), widthModifier, this.getSplitHeight() - 10, 40, 40);
					button.setHoverResource(playType.getHoverResource());
					button.addLines(playType.getName());
					this.addElement("types-" + count, button);
				}
			} else {
				messageValue = "&cAttente de l'autre joueur...";
			}
		}
		String matchMessage = this.match.getMessage();
		if(matchMessage != null) {
			messageValue = matchMessage;
			String firstOpponentPlayValue = this.match.getParticipants().get(0).getPlayType().getName();
			Utils.displayString(firstOpponentPlayValue, this.getSplitWidth() - 42 - (Utils.getStringWidth(firstOpponentPlayValue) / 2), this.getSplitHeight() + 56);
			String secondOpponentPlayValue = this.match.getParticipants().get(1).getPlayType().getName();
			Utils.displayString(secondOpponentPlayValue, this.getSplitWidth() + 55 - (Utils.getStringWidth(secondOpponentPlayValue) / 2), this.getSplitHeight() + 56);
		}
		Utils.displayString(messageValue, this.getSplitWidth() + 5 - (Utils.getStringWidth(messageValue) / 2), this.getSplitHeight() + 112);
		
		List<RpsParticipant> participants = this.match.getParticipants();
		for(int count = 0; count < participants.size(); count++) {
			RpsParticipant current = participants.get(count);
			int widthModifier = this.getSplitWidth() - 100 + (count * 215);
			EntityOtherPlayerMP entity = current.getEntity();
			RpsPlayType play = current.getPlayType();
			if(play != null) {
				entity.setCurrentItemOrArmor(0, play.getItem());
			}
			GL11.glEnable(GL11.GL_BLEND);
			GL11.glEnable(GL11.GL_DEPTH_TEST);
			Utils.renderLivingEntity(widthModifier, this.getSplitHeight() + 52, 42, entity);
			
			String nameValue = "&7" + current.getName();
			Utils.displayString(nameValue, widthModifier - 1 - (Utils.getStringWidth(nameValue) / 2), this.getSplitHeight() - 45);
		}
	}
}
