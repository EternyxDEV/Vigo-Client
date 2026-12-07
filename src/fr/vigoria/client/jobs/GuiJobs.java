package fr.vigoria.client.jobs;

import com.google.common.collect.Lists;
import fr.vigoria.client.battlepass.utils.ClientUtils;
import fr.vigoria.client.guis.elements.ElementBlock;
import fr.vigoria.client.guis.elements.ElementItem;
import fr.vigoria.client.guis.elements.actions.ActionCloseInterface;
import fr.vigoria.client.guis.elements.buttons.ElementButton;
import fr.vigoria.client.guis.elements.buttons.ElementIndicatorButton;
import fr.vigoria.client.guis.elements.buttons.ElementTexturedButton;
import fr.vigoria.client.guis.elements.texts.ElementText;
import fr.vigoria.client.guis.screens.IGuiScreen;
import fr.vigoria.client.guis.screens.Unsized;
import fr.vigoria.client.jobs.actions.ActionCancelShowJob;
import fr.vigoria.client.jobs.actions.ActionCancelShowJobLevel;
import fr.vigoria.client.jobs.actions.ActionSelectJob;
import fr.vigoria.client.jobs.actions.ActionSelectJobLevel;
import fr.vigoria.client.resources.Resource;
import fr.vigoria.client.utils.Colors;
import fr.vigoria.client.utils.Utils;
import lombok.Setter;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

import java.util.List;

/**
 * @Author DreaMzy
 * @create 08/11/2021
 */
public class GuiJobs extends IGuiScreen implements Unsized {

	private final List<Job> jobs;
	private @Setter Job current;
	private @Setter JobLevel currentLevel;

	public GuiJobs(List<Job> jobs) {
		this.jobs = jobs;
	}

	@Override
	public void initInterface() {
		ElementTexturedButton close = new ElementTexturedButton(new ActionCloseInterface(), Resource.BUTTON_CLOSE, this.getSplitWidth() + 145, this.getSplitHeight() - 92, 18, 18);
		close.setHoverResource(Resource.BUTTON_CLOSE_HOVER);
		this.addElement("close", close);

		for(int count = 0; count < this.jobs.size(); count++) {
			Job job = this.jobs.get(count);
			JobType type = job.getType();
			int widthModifier = this.getSplitWidth() - 100 + (count * 58);
			ElementTexturedButton jobButton = new ElementTexturedButton(new ActionSelectJob(this, job), type.getResource(), widthModifier, this.getSplitHeight() - 15, 45, 60);
			jobButton.addLines(
					"&f&l» &6&l" + type.getName(),
					"",
					"&7&oCliquez-ici pour voir votre",
					"&6progression &7&oet les &frécompenses",
					"&7&oobtenables pour ce métier!",
					"",
					"&6Niveau&7: &f" + job.getCurrentLevel() + " &7- &8(&f" + (int) job.getExperience() + "&7/" + (int) job.getNeededExperience() + " &aEXP&8)"
			);
			jobButton.setHoverResource(type.getHoverResource());
			this.addElement("job-" + count, jobButton);
		}
	}

	@Override
	public void updateInterface() {}

	@Override
	public void displayObjects() {
		this.displayDefaultBackground();
		Utils.displayIcon(Colors.WHITE.getLightValue(), Resource.BACKGROUND_JOBS, this.getSplitWidth() - 250, this.getSplitHeight() - 200, 500, 400);
	}

	public void activeElements(boolean value) {
		this.setElementsStatus("close", value);
		this.setElementsStatus("job", value);

		boolean hideSelected = this.currentLevel == null;
		this.setElementsStatus("selected", hideSelected);
		this.setElementsVisibility("selected-level", hideSelected);
		this.setElementsVisibility("selected-how-to-exp", hideSelected);
	}

	public void hoveredObjects() {
		if (this.current != null) {
			this.displayCurrentJobSubGui();
		}
		if(this.currentLevel != null) {
			this.displayCurrentLevelSubGui();
		}
	}

	private void displayCurrentJobSubGui() {
		this.displayDefaultBackground();
		this.activeElements(false);
		Utils.displayIcon(Resource.BACKGROUND_JOB_DETAILS, this.getSplitWidth() - 250, this.getSplitHeight() - 200, 500, 400);

		this.clearOld("selected-cancel");
		ElementTexturedButton cancel = new ElementTexturedButton(new ActionCancelShowJob(this), Resource.BUTTON_CLOSE, this.getSplitWidth() + 145, this.getSplitHeight() - 92, 18, 18);
		cancel.setHoverResource(Resource.BUTTON_CLOSE_HOVER);
		cancel.setPriority(true);
		this.addElement("selected-cancel", cancel);

		for(int count = 1; count <= 10; count++) {
			JobLevel jobLevel = this.current.getLevel(count);
			Resource resource = Resource.valueOf("JOB_LEVEL_" + count);
			int widthModifier = this.getSplitWidth() - 110 + (count * 20);

			ElementTexturedButton levelButton = new ElementTexturedButton(new ActionSelectJobLevel(this, jobLevel), resource, widthModifier, this.getSplitHeight() + 47, 17, 17);
			levelButton.addLines(
					"&6Niveau &f" + count + " &7(" + jobLevel.getExperienceNeeded() + " &a&lEXP requis&7)",
					"",
					"&7&oCliquez-ici pour voir les",
					"&7&orécompenses de ce niveau!",
					""
			);
			levelButton.setPriority(true);
			this.addElement("selected-level-" + count, levelButton);
		}

		JobType type = this.current.getType();
		int currentLevel = this.current.getCurrentLevel();
		String nameValue = "&f" + type.getName() + " &7- &7Niveau &6" + currentLevel;
		ElementText name = new ElementText(nameValue, this.getSplitWidth() + 8 - (Utils.getStringWidth(nameValue) / 2), this.getSplitHeight() + 25);
		name.display();

		int experience = (int) this.current.getExperience();
		int neededExperience = (int) this.current.getNeededExperience();

		int maxSize = 193;
		int size = maxSize;
		if(neededExperience > 0) {
			size = (experience * maxSize) / neededExperience;
		}
		Utils.setGlColor(Colors.WHITE.getLightValue());
		Utils.setTexture(Resource.JOB_PROGRESS_BAR.getResource());
		func_146110_a(this.getSplitWidth() - 88, this.getSplitHeight() + 66, 0, 0, size, 8, maxSize, 8);

		String experienceNeededFormat = "&7" + experience + " &eEXP &8/ &7" + neededExperience + " &6EXP";
		ElementText experienceNeeded = new ElementText(experienceNeededFormat, this.getSplitWidth() + 10 - (Utils.getStringWidth(experienceNeededFormat) / 2), this.getSplitHeight() + 112);
		experienceNeeded.display();

		Utils.displayIcon(type.getResource(), this.getSplitWidth() - 17, this.getSplitHeight() - 40, 45, 55);

		List<String> lines = Lists.newArrayList("&2&lComment gagner de l'experience ?", "");
		lines.addAll(Lists.newArrayList(this.current.getType().getDescription()));

		ElementIndicatorButton howToExpButton = new ElementIndicatorButton(this.getSplitWidth() - 50, this.getSplitHeight() - 29, 20, 20, Colors.BLACK);
		howToExpButton.setLines(lines);
		howToExpButton.setPriority(true);
		this.addElement("selected-how-to-exp", howToExpButton);
	}

	private void displayCurrentLevelSubGui() {
		this.displayDefaultBackground();
		this.activeElements(false);
		Utils.displayIcon(Resource.BACKGROUND_JOBS, this.getSplitWidth() - 250, this.getSplitHeight() - 200, 500, 400);

		this.clearOld("level-cancel");
		ElementTexturedButton cancel = new ElementTexturedButton(new ActionCancelShowJobLevel(this), Resource.BUTTON_CLOSE, this.getSplitWidth() + 145, this.getSplitHeight() - 92, 18, 18);
		cancel.setHoverResource(Resource.BUTTON_CLOSE_HOVER);
		cancel.setPriority(true);
		this.addElement("level-cancel", cancel);

		//Récompenses
		String rewardsValue = "&b&lRécompenses&7:";
		ElementBlock rewardsBackground = new ElementBlock(this.getSplitWidth() - 100, this.getSplitHeight() - 28, 200, 70, Colors.BLACK, 0.3F, false);
		rewardsBackground.display();
		Utils.displayString(rewardsValue, this.getSplitWidth() + 2 - (Utils.getStringWidth(rewardsValue) / 2), this.getSplitHeight() - 40);
		List<ItemStack> rewards = this.currentLevel.getRewards();
		for(int count = 0; count < rewards.size(); count++) {
			ItemStack reward = rewards.get(count);
			int widthModifier = this.getSplitWidth() - 94 + (count * 21);
			int heightModifier = this.getSplitHeight() - 25;
			 if(count > 8) {
				 widthModifier = this.getSplitWidth() - 94 + ((count - 9) * 21);
				 heightModifier = this.getSplitHeight() - 5;
			}
			ElementItem lockedRewardStand = new ElementItem(reward, widthModifier, heightModifier);
			lockedRewardStand.display();
		}

		//Crafts
		ElementBlock craftsBackground = new ElementBlock(this.getSplitWidth() - 100, this.getSplitHeight() + 62, 200, 20, Colors.BLACK, 0.3F, false);
		craftsBackground.display();
		String craftsValue = "&a&lCrafts&7:";
		Utils.displayString(craftsValue, this.getSplitWidth() + 2 - (Utils.getStringWidth(craftsValue) / 2), this.getSplitHeight() + 50);
		List<ItemStack> lockedCrafts = this.currentLevel.getLockedCrafts();
		for(int count = 0; count < lockedCrafts.size(); count++) {
			ItemStack lockedCraft = lockedCrafts.get(count);
			int widthModifier = this.getSplitWidth() - 95 + (count * 50);
			ElementItem lockedCraftStand = new ElementItem(lockedCraft, widthModifier, this.getSplitHeight() + 64);
			lockedCraftStand.display();
		}

		//Niveau
		String levelFormat = "&a&l" + this.current.getType().getName() + " &7- &6Niveau&7: &f" + this.currentLevel.getLevel();
		ElementText experienceNeeded = new ElementText(levelFormat, this.getSplitWidth() + 10 - (Utils.getStringWidth(levelFormat) / 2), this.getSplitHeight() + 112);
		experienceNeeded.display();
	}
}
