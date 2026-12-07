package fr.vigoria.client.rewards.guis;

import java.util.List;
import com.google.common.collect.Lists;
import fr.vigoria.client.guis.elements.actions.ActionCloseInterface;
import fr.vigoria.client.guis.elements.buttons.ElementTexturedButton;
import fr.vigoria.client.guis.elements.texts.ElementText;
import fr.vigoria.client.guis.elements.texts.TextSize;
import fr.vigoria.client.guis.screens.IGuiScreen;
import fr.vigoria.client.guis.screens.Unsized;
import fr.vigoria.client.resources.Resource;
import fr.vigoria.client.rewards.guis.actions.ActionClaimReward;
import fr.vigoria.client.utils.Colors;
import fr.vigoria.client.utils.DurationFormatter;
import fr.vigoria.client.utils.Utils;
import fr.vigoria.client.rewards.Reward;
import fr.vigoria.client.rewards.RewardManager;
import fr.vigoria.client.rewards.RewardProfile;

public class GuiReward extends IGuiScreen implements Unsized {

	private Reward current;
	
	@Override
	public void initInterface() {
		ElementTexturedButton close = new ElementTexturedButton(new ActionCloseInterface(), Resource.BUTTON_CLOSE, this.getSplitWidth() + 155, this.getSplitHeight() - 95, 18, 18);
		close.setHoverResource(Resource.BUTTON_CLOSE_HOVER);
		this.addElement("close", close);
	}

	@Override
	public void updateInterface() {}

	@Override
	public void displayObjects() {
		this.displayDefaultBackground();

		Utils.displayIcon(Colors.WHITE.getLightValue(), Resource.BACKGROUND_REWARDS, this.getSplitWidth() - 250, this.getSplitHeight() - 200, 500, 400);

		this.clearOld("reward");

		List<Reward> rewards = RewardManager.getInstance().getRewards();

		for(int count = 0; count < rewards.size(); count++) {
			Reward reward = rewards.get(count);
			if(reward != null) {
				int widthModifier = this.getSplitWidth() - 123 + (count * 30);
				int heightModifier = this.getSplitHeight() - 43;
				if (count > 8) {
					widthModifier = this.getSplitWidth() - 123 + ((count - 9) * 30);
					heightModifier = this.getSplitHeight() - 7;
				}
				if (count > 17) {
					widthModifier = this.getSplitWidth() - 123 + ((count - 18) * 30);
					heightModifier = this.getSplitHeight() + 29;
				}
				if (count > 26) {
					widthModifier = this.getSplitWidth() - 33 + ((count - 27) * 30);
					heightModifier = this.getSplitHeight() + 60;
				}
				int day = reward.getDay();
				boolean hasClaimReward = RewardManager.getInstance().getProfile().hasClaimReward(day);
				String dayValue = "&6Récompense &fdu jour &a#" + day;

				Resource resource = Resource.REWARDS_LOCKED_OVERLAY;

				List<String> lines = Lists.newArrayList(dayValue, "", "&eVous pouvez &6récupérer", "&ecette &6récompense &e!");
				if (hasClaimReward) {
					lines = Lists.newArrayList(dayValue, "", "&cVous avez déjà &crécupéré", "&ccette récompense &c!");
					resource = Resource.REWARDS_UNLOCKED_OVERLAY;
				} else if (RewardManager.getInstance().getProfile().isCurrentReward(day)) {
					lines = Lists.newArrayList(dayValue, "", "&cVous devez d'abord &crécupérer", "&cla récompense &cdu jour &c#" + (day - 1) + " &c!");
					resource = Resource.REWARDS_LOCKED_OVERLAY;
				} else if (RewardManager.getInstance().getProfile().canClaimReward()) {
					String remaining = "&c" + DurationFormatter.getRemaining(RewardManager.getInstance().getProfile().getRemaining(), true);
					lines = Lists.newArrayList(dayValue, "&a", remaining + " &eavant de pouvoir", "&6récupérer &ecette &6recompense &e!");
					resource = Resource.REWARDS_NEXT_OVERLAY;
				}

				ElementRewardItem rewardSlot = new ElementRewardItem(new ActionClaimReward(reward.getDay()), reward, resource, widthModifier, heightModifier, 26, 26);
				rewardSlot.addLines(lines);
				rewardSlot.setPriority(true);
				this.addElement("reward-" + count, rewardSlot);
			}
		}
		
		String remaining = "&c" + DurationFormatter.getRemaining(RewardManager.getInstance().getProfile().getRemaining(), true);
		String value = RewardManager.getInstance().getProfile().canClaimReward() ? "&bDispo &fdans &c" + remaining + " &f!"
				: "&fRécompense &a#" + RewardManager.getInstance().getProfile().getCurrentReward() + " &bdisponible &f!";
		ElementText information = new ElementText(value, this.getSplitWidth() + 5 - (int)((Utils.getStringWidth(value) / 2) * 0.8f), this.getSplitHeight() + 105);
		information.setSize(TextSize.SMALL);
		information.display();
		
		String dayValue = "&a" + RewardManager.getInstance().getRewards().size() + " gains au total";
		ElementText dayInformation = new ElementText(dayValue, this.getSplitWidth() + 5 - (int)((Utils.getStringWidth(dayValue) / 2) * 0.8f), this.getSplitHeight() + 115);
		dayInformation.setSize(TextSize.SMALL);
		dayInformation.display();
	}
}
