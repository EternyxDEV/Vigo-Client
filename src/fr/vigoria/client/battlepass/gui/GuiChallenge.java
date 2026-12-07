package fr.vigoria.client.battlepass.gui;

import java.util.List;

import com.google.common.collect.Lists;

import fr.vigoria.client.Vigoria;
import fr.vigoria.client.battlepass.object.PlayerChallenge;
import fr.vigoria.client.battlepass.utils.ClientUtils;
import fr.vigoria.client.battlepass.utils.ColorsReferency;
import fr.vigoria.client.elements.ArrowButton;
import fr.vigoria.client.guis.old.added.HScreen;
import fr.vigoria.client.guis.elements.texts.TextSize;
import fr.vigoria.client.resources.Resource;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.util.ResourceLocation;

public class GuiChallenge extends HScreen {

	private int GUI_WIDTH = 420;
	private int GUI_HEIGHT = 170;
	private int QUEST_PER_PAGE = 7;

	private int MARGIN = 2;
	private int QUEST_WIDTH = GUI_WIDTH - MARGIN * 2 - 252;

	private int widthModifier;

	private int guiX;
	private int guiY;
	private int currentPage;

	private List<PlayerChallenge> questList, quests, premiumQuests;
	private String weeks, palier, stars;
	private boolean isPremium;

	public GuiChallenge(String weeks, String palier, String stars, boolean isPremium) {
		this.weeks = weeks;
		this.palier = palier;
		this.stars = stars;
		this.isPremium = isPremium;
		this.questList = Vigoria.getInstance().getClientProfile().questArray;

		//TODO Quests
		this.quests = Lists.newArrayList();
		this.premiumQuests = Lists.newArrayList();

		if(!this.questList.isEmpty()) {
			for(PlayerChallenge challenges : questList) {
				if(challenges.getQuest().getQuestType().isPremium()) {
					premiumQuests.add(challenges);
				} else {
					if(!challenges.getQuest().getQuestType().isDaily()) {
						quests.add(challenges);
					}
				}
			}
		}
	}

	@Override
	public void initGui() {
		super.initGui();
		this.guiX = this.width / 2 - this.GUI_WIDTH / 2;
		this.guiY = this.height / 2 - this.GUI_HEIGHT / 2;
		this.currentPage = 0;
		this.buttonList.clear();

		this.buttonList.add(new ArrowButton(1, this.getSplitWidth() + 178, this.getSplitHeight() - 80, 25, 25, "", "right-arrow.png", "right-arrow-hover.png"));
		this.buttonList.add(new ArrowButton(2, this.getSplitWidth() - 200, this.getSplitHeight() - 80, 25, 25, "", "left-arrow.png", "left-arrow-hover.png"));

		String[] hovered = isPremium ? new String[] {"§eAccéder à la §6boutique", "§epour acheter des §c§lpaliers"} : new String[] {"§eAccéder à la §6boutique", "§epour acheter §c§ll'HPass"};

		this.buttonList.add(new GuiButton(3, this.getSplitWidth() - 170, this.getSplitHeight() + 98, 60, 18, "§e§lAcheter"));

		this.openPage(this.currentPage);
	}

	@Override
	protected void actionPerformed(GuiButton button) {
		switch (button.id) {
			case 1:
				openNextPage();
				break;
			case 2:
				openPreviousPage();
				break;
		}
	}

	public void drawScreen(int p_73863_1_, int p_73863_2_, float p_73863_3_) {
		this.drawDefaultBackground();

		int widthModifier = (this.getSplitWidth() - 254);
		drawIcon(Resource.BATTLEPASS_BACKGROUNS, widthModifier + 40, getSplitHeight() - 125, 430, 250);
		if(!this.isPremium) {
			this.drawIcon(new ResourceLocation("textures/client/battlepass/icones/locked-not-premium.png"), this.widthModifier + 120, getSplitHeight() + 28, 12, 12);
			ClientUtils.drawCenteredSizedString("§fAchetez le §c§lVigoriaPass §fafin d'obtenir la totalité des défis de la §6semaine §f!", this.getSplitWidth() + 53, this.getSplitHeight() + 104, true, TextSize.DEMI_SMALL.getSize());
		} else {
			ClientUtils.drawCenteredSizedString("§fAcheter des §c§lpaliers §fafin §ad'obtenir §fde nouvelles §6récompenses !", this.getSplitWidth() + 50, this.getSplitHeight() + 104, true, TextSize.DEMI_SMALL.getSize());
		}

		ClientUtils.drawCenteredSizedString("§fBonjour §c" + mc.getMinecraft().getSession().getUsername() + "§f, voici les défis du passe de combat.", this.getSplitWidth(), this.getSplitHeight() - 83, true, TextSize.DEMI_DEFAULT.getSize());
		ClientUtils.drawSizedString("§f§lSEMAINE §6§l" + (this.currentPage + 1), this.getSplitWidth() + 108, this.getSplitHeight() - 74, true, TextSize.DEMI_LARGE.getSize());

		int paliersResult = Integer.parseInt(palier);

		String colorCode = "§b";
		if (paliersResult <= 9) {
			colorCode = "§b";
		} else if (paliersResult <= 50) {
			colorCode = "§3";
		} else if (paliersResult <= 99) {
			colorCode = "§6";
		} else {
			colorCode = "§c";
		}

		ClientUtils.drawCenteredSizedString(colorCode + paliersResult, this.getSplitWidth() - 137, this.getSplitHeight() - 85, true, TextSize.EXTRA_LARGE.getSize());

		int starsResult = Integer.parseInt(stars);
		ClientUtils.drawSizedString("§7" + starsResult + " étoiles", this.getSplitWidth() - 153, this.getSplitHeight() - 66, true, TextSize.DEMI_SMALL.getSize());

		int max_free = 3;
		int max_premium = 4;
		for (int index = 0; index < max_free; index++) {
			PlayerChallenge quest = this.getQuest(this.currentPage, index, false);

			if (quest != null && !quest.getQuest().getQuestType().isDaily()) {
				this.drawChallenge(quest, index);
			}
		}

		for (int index = 0; index < max_premium; index++) {
			PlayerChallenge quest = this.getQuest(this.currentPage, index, true);

			if (quest != null && !quest.getQuest().getQuestType().isDaily()) {
				this.drawPremiumChallenge(quest, index);
			}
		}
		super.drawScreen(p_73863_1_, p_73863_2_, p_73863_3_);
	}

	public PlayerChallenge getQuest(int currentPage, int index, boolean premium) {
		List<PlayerChallenge> list = premium ? this.premiumQuests : this.quests;
		int questLimit = premium ? 4 : 3;
		int pos = currentPage * questLimit + index;

		if (pos < list.size()) {
			return list.get(pos);
		}
		return null;
	}

	public int getYInScreen(int index, boolean premium) {
		PlayerChallenge quest = this.getQuest(this.currentPage, index, premium);
		int questHeight = premium ? 15 : 18;
		int firstQuestY = premium ? 104 : 25;
		return premium ? this.guiY + firstQuestY + index * (questHeight + this.MARGIN) : this.guiY + firstQuestY + index * (questHeight + this.MARGIN);
	}

	public void drawChallenge(PlayerChallenge quest, int index) {
		//TODO Interface var
		int y = this.getYInScreen(index, false);
		int xMin = this.guiX + this.GUI_WIDTH / 2 - this.QUEST_WIDTH / 2;
		int xMax = this.guiX + this.GUI_WIDTH / 2 + this.QUEST_WIDTH / 2;

		int actualWeek = Integer.parseInt(this.weeks);

		//TODO Quest vars
		String questName = actualWeek >= quest.getQuest().getQuestType().getWeek() ? "§f" + quest.getQuest().getQuestType().getGoalCaption() + "§r" + (quest.getQuest().getQuestType().isHard() ? " §c(HARD)" : "") : "§f???????????????";
		String starsName = actualWeek >= quest.getQuest().getQuestType().getWeek() ? "§7" + quest.getQuest().getQuestType().getStarsReward() : "§7?";
		Resource stars = quest.getSuccessNumber() != 1 ? Resource.STARS_OFF : Resource.STARS;
		int starsWidth = quest.getQuest().getQuestType().getStarsReward() != 5 ? xMin + 201 : xMin + 205;
		int starsTextWidth = quest.getQuest().getQuestType().getStarsReward() != 5 ? xMin + 215 : xMin + 220;
		int starsHeight = y + 8;
		int checkHeightCorrection = index == 0 ? 1 : 0;

		//TODO Draw quest
		if(quest.getSuccessNumber() == 1) {
			questName = actualWeek >= quest.getQuest().getQuestType().getWeek() ? "§7§m" + quest.getQuest().getQuestType().getGoalCaption() + "§r" + (quest.getQuest().getQuestType().isHard() ? " §c(HARD)" : "") : "§f???????????????";
			starsName = actualWeek >= quest.getQuest().getQuestType().getWeek() ? "§e" + quest.getQuest().getQuestType().getStarsReward() : "§7?";
			drawIcon(Resource.CHECK, xMin + 233, y + 5 + checkHeightCorrection, 16, 17);
		}
		ClientUtils.drawSizedString(questName, xMin + 12, y + 8, true, TextSize.SMALL.getSize());
		ClientUtils.drawSizedString(starsName, starsTextWidth, y + 11, true, TextSize.DEFAULT.getSize());
		drawIcon(stars, starsWidth, starsHeight, 14, 12);

		//TODO Progress bar var
		String progress = "§6" + quest.getProgress() + "/" + quest.getQuest().getQuestType().getGoal();
		int color = ColorsReferency.WHITE.getMin();
		int completionRatio = this.getSplitWidth() - 70 + quest.getProgress() * 100 / quest.getQuest().getQuestType().getGoal();
		int heightCorrection = index == 3 ? - 2 : 0;
		int height = y + 18;

		//TODO Progress bar
		if (index == 1) {
			heightCorrection = + 1;
		} else if (index == 2) {
			heightCorrection = 0;
		} else if (index == 3) {
			heightCorrection = -1;
		}

		if(quest.getSuccessNumber() == 1) {
			completionRatio = xMax - 46;
			progress = "§6" + quest.getQuest().getQuestType().getGoal() + "/" + quest.getQuest().getQuestType().getGoal();
		}

		drawHorizontalLine(this.getSplitWidth() - 70, completionRatio, height + heightCorrection, color);
		ClientUtils.drawSizedString(progress, xMax - 42, y + 16, true, TextSize.DEMI_SMALL.getSize());
	}

	public void drawPremiumChallenge(PlayerChallenge quest, int index) {
		//TODO Interface var
		int y = this.getYInScreen(index, true);
		int xMin = this.guiX + this.GUI_WIDTH / 2 - this.QUEST_WIDTH / 2;
		int xMax = this.guiX + this.GUI_WIDTH / 2 + this.QUEST_WIDTH / 2;

		int actualWeek = Integer.parseInt(this.weeks);

		//TODO Quest vars
		String questName = actualWeek >= quest.getQuest().getQuestType().getWeek() ? "§6" + quest.getQuest().getQuestType().getGoalCaption() + "§r" + (quest.getQuest().getQuestType().isHard() ? " §c(HARD)" : "") : "§f???????????????";
		String starsName = actualWeek >= quest.getQuest().getQuestType().getWeek() ? "§7" + quest.getQuest().getQuestType().getStarsReward() : "§7?";
		Resource stars = quest.getSuccessNumber() != 1 ? Resource.STARS_OFF : Resource.STARS;
		int starsWidth = quest.getQuest().getQuestType().getStarsReward() != 5 ? xMin + 201 : xMin + 205;
		int starsTextWidth = quest.getQuest().getQuestType().getStarsReward() != 5 ? xMin + 215 : xMin + 220;
		int checkHeightCorrection = index == 3 ? - 1 : 0;

		//TODO Draw quest
		if(quest.getSuccessNumber() == 1) {
			questName = actualWeek >= quest.getQuest().getQuestType().getWeek() ? "§7§m" + quest.getQuest().getQuestType().getGoalCaption() + "§r" + (quest.getQuest().getQuestType().isHard() ? " §c(HARD)" : "") : "§f???????????????";
			starsName = actualWeek >= quest.getQuest().getQuestType().getWeek() ? "§e" + quest.getQuest().getQuestType().getStarsReward() : "§7?";
			drawIcon(Resource.CHECK, xMin + 233, y + 3 + checkHeightCorrection, 16, 17);
		}
		ClientUtils.drawSizedString(questName, xMin + 12, y + 8, true, TextSize.SMALL.getSize());
		ClientUtils.drawSizedString(starsName, starsTextWidth, y + 9, true, TextSize.DEFAULT.getSize());
		drawIcon(stars, starsWidth, y + 6, 14, 12);

		//TODO Progress bar var
		String progress = "§6" + quest.getProgress() + "/" + quest.getQuest().getQuestType().getGoal();
		int color = -143570;
		int completionRatio = this.getSplitWidth() - 70 + quest.getProgress() * 100 / quest.getQuest().getQuestType().getGoal();
		int heightCorrection = index == 3 ? - 2 : 0;
		int height = y + 17;

		//TODO Progress bar
		if(quest.getSuccessNumber() == 1) {
			completionRatio = xMax - 46;
			progress = "§6" + quest.getQuest().getQuestType().getGoal() + "/" + quest.getQuest().getQuestType().getGoal();
		}

		drawHorizontalLine(this.getSplitWidth() - 70, completionRatio, height + heightCorrection, color);
		ClientUtils.drawSizedString(progress, xMax - 42, y + 13, true, TextSize.DEMI_SMALL.getSize());
	}

	/*public int getMaxPage() {
		int calcul = (this.questList.size() / this.QUEST_PER_PAGE);
		return calcul == 0 ? 1 : calcul;
	}*/

	/*public int getMaxPage() {
		System.out.println(this.questList.size());
		return (this.questList.size() / this.QUEST_PER_PAGE);
	}*/

	public int getMaxPage() {
		if (this.questList.isEmpty() || this.questList == null) {
			return 1;
		}
		int maxPage = (int) Math.ceil((float) this.questList.size() / this.QUEST_PER_PAGE);
		return maxPage <= 0 ? 1 : maxPage;
	}

	public void openPage(int page) {
		int maxPage = this.getMaxPage();
		//int maxPage = 9;

		System.err.println(maxPage);
		if (page < 0) {
			this.currentPage = 0;
		} else if (page >= maxPage) {
			this.currentPage = maxPage - 1;
		} else {
			this.currentPage = page;
		}
	}

	public void openPreviousPage() {
		this.openPage(this.currentPage - 1);
	}

	public void openNextPage() {
		this.openPage(this.currentPage + 1);
	}
}
