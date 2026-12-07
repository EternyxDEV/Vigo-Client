package fr.vigoria.client.rewards.guis;

import fr.vigoria.client.guis.elements.ElementItem;
import fr.vigoria.client.guis.elements.actions.Action;
import fr.vigoria.client.guis.elements.buttons.ElementTexturedButton;
import fr.vigoria.client.guis.elements.texts.ElementText;
import fr.vigoria.client.guis.elements.texts.TextSize;
import fr.vigoria.client.resources.Resource;
import fr.vigoria.client.rewards.RewardManager;
import fr.vigoria.client.utils.Colors;
import fr.vigoria.client.utils.Utils;
import fr.vigoria.client.rewards.Reward;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class ElementRewardItem extends ElementTexturedButton {
	
	private Reward reward;
	
	public ElementRewardItem(Action action, Reward reward, Resource resource, int posX, int posY, int width, int height) {
		super(action, resource, posX, posY, width, height);
		this.reward = reward;
		this.setSecondColor(Colors.WHITE);
	}

	public void modifiers() {
		String value = (RewardManager.getInstance().getProfile().hasClaimReward(this.reward.getDay()) ? "&a" : "&c") + "#" + this.reward.getDay();
		ElementText name = new ElementText(value, this.getPosX() + 13 - (int)((Utils.getStringWidth(value) / 2) * 0.8f), this.getPosY() + 21);
		name.setSize(TextSize.SMALL);
		name.display();
	}
}
