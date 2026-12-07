package fr.vigoria.client.battlepass.gui;

import java.util.List;

import org.lwjgl.opengl.GL11;

import fr.vigoria.client.battlepass.reward.RewardFree;
import fr.vigoria.client.battlepass.utils.ClientUtils;
import fr.vigoria.client.elements.ArrowButton;
import fr.vigoria.client.elements.RewardButton;
import fr.vigoria.client.guis.old.added.HScreen;
import fr.vigoria.client.guis.elements.texts.TextSize;
import fr.vigoria.client.resources.Resource;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.util.EnumChatFormatting;

public class GuiReward extends HScreen {

	private int page, palier;
	private String playerPalier;
	private int i = 0;
	protected Minecraft mc = Minecraft.getMinecraft();
	private List<RewardFree> rewardFreeList;
	private List<RewardFree> rewardPremiumList;
	private List<RewardFree> rewardPremium2List;
	private boolean playerPremium;

	public GuiReward(int page, String playerPalier, List<RewardFree> rewardFreeList, List<RewardFree> rewardPremiumList, List<RewardFree> rewardPremium2List, boolean isPremium) {
		this.page = page;
		if (page == 1) {
			palier = page;
		} else {
			palier = ((page - 1) * 7) + 1;
		}
		this.playerPalier = playerPalier;
		this.rewardFreeList = rewardFreeList;
		this.rewardPremiumList = rewardPremiumList;
		this.rewardPremium2List = rewardPremium2List;
		this.playerPremium = isPremium;
	}

	@Override
	public void initGui() {
		this.buttonList.clear();
		int paliersResult = Integer.parseInt(this.playerPalier);
		if (page == 15){
			int posx = 54;
			int j = 3;
			int decal = 1;
			int decalpremium = 4;
			for (int k = palier + 1; palier <= k; k -= 1){
				j--;

				for (RewardFree reward : this.rewardPremium2List) {
					if (reward.getPalier() == k) {
						if (j < 5){
							decalpremium = 0;
						}
						if (k == 100){
							this.buttonList.add(new RewardButton(k, this.getSplitWidth() - 83 + 140 + 8, this.getSplitHeight() , 28, 28, reward, reward.getImage(), true, (paliersResult < k), playerPremium));
						} else {
							this.buttonList.add(new RewardButton(k, this.getSplitWidth() - 135 + (posx *j) + decalpremium, this.getSplitHeight() + 52, 28, 28, reward, reward.getImage(), true, (paliersResult < k), playerPremium));
						}

					}
				}
				for (RewardFree reward : this.rewardPremiumList){
					if (reward.getPalier() == k){
						if (j < 5){
							decalpremium = 0;
						}
						if(k == 100){
							this.buttonList.add(new RewardButton(k, this.getSplitWidth() - 83 + 140 - 28, this.getSplitHeight(), 28, 28, reward, reward.getImage(), true, (paliersResult < k), playerPremium));
						}else{
							this.buttonList.add(new RewardButton(k, this.getSplitWidth() - 135 + (posx *j) + decalpremium, this.getSplitHeight() + 22, 28, 28, reward, reward.getImage(), true, (paliersResult < k), playerPremium));
						}

					}
				}

				for (RewardFree reward : this.rewardFreeList){
					if (reward.getPalier() == k){
						if (j < 5){
							decal = 0;
						}
						this.buttonList.add(new RewardButton(k, this.getSplitWidth() - 135 + (posx *j) + decal, this.getSplitHeight() - 30, 28, 28, reward, reward.getImage(), false, (paliersResult < k), true));
					}
				}
			}
		}

		if (page != 15) {
			this.buttonList.add(new ArrowButton(500, this.getSplitWidth() + 175, this.getSplitHeight() - 80, 25, 25, "", "right-arrow.png", "right-arrow-hover.png"));
			int posx = 40;
			int j = 8;
			int decal = -2;
			int decalpremium = -1;
			for (int k = palier + 6; palier <= k; k-=1){
				j--;

				for (RewardFree reward : this.rewardPremium2List){
					if (reward.getPalier() == k){
						if (j < 5){
							decalpremium = 1;
						}
						this.buttonList.add(new RewardButton(k, this.getSplitWidth() - 135 + (posx *j) + decalpremium, this.getSplitHeight() + 47, 28, 28, reward, reward.getImage(), true, (paliersResult < k), playerPremium));

					}
				}
				for (RewardFree reward : this.rewardPremiumList){
					if (reward.getPalier() == k){
						if (j < 5){
							decalpremium = 1;
						}
						this.buttonList.add(new RewardButton(k, this.getSplitWidth() - 135 + (posx * j) + decalpremium, this.getSplitHeight() + 20, 28, 28, reward, reward.getImage(), true, (paliersResult < k), playerPremium));
					}
				}

				for (RewardFree reward : this.rewardFreeList){
					if (reward.getPalier() == k){
						if (j < 5){
							decal = 0;
						}
						this.buttonList.add(new RewardButton(k, this.getSplitWidth() - 134 + (posx * j) + decal, this.getSplitHeight() - 31, 28, 28, reward, reward.getImage(), false, (paliersResult < k), true));
					}
				}
			}
		}
		if (page != 1) {
			this.buttonList.add(new ArrowButton(501, this.getSplitWidth() - 200, this.getSplitHeight() - 80, 25, 25, "", "left-arrow.png", "left-arrow-hover.png"));
		}
		super.initGui();
	}

	@Override
	protected void actionPerformed(GuiButton button) {
		if (button.id == 500) {
			mc.displayGuiScreen(new GuiReward(page + 1, this.playerPalier, this.rewardFreeList, this.rewardPremiumList, this.rewardPremium2List, playerPremium));
		} else if (button.id == 501) {
			mc.displayGuiScreen(new GuiReward(page - 1, this.playerPalier, this.rewardFreeList, this.rewardPremiumList, this.rewardPremium2List, playerPremium));
		}
	}

	public void drawScreen(int p_73863_1_, int p_73863_2_, float p_73863_3_) {
		super.drawScreen(p_73863_1_, p_73863_2_, p_73863_3_);

		this.drawDefaultBackground();

		int widthModifier = (getSplitWidth() - 254);
		GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
		GL11.glDisable(GL11.GL_DEPTH_TEST);
		GL11.glDisable(GL11.GL_ALPHA_TEST);
		GL11.glEnable(GL11.GL_BLEND);
		if (page == 15) {
			drawIcon(Resource.BATTLEPASS_REWARD100, widthModifier + 40, getSplitHeight() - 125, 430, 250);
		} else {
			drawIcon(Resource.BATTLEPASS_REWARD, widthModifier + 40, getSplitHeight() - 125, 430, 250);
		}

		GL11.glEnable(GL11.GL_BLEND);
		GL11.glEnable(GL11.GL_ALPHA_TEST);
		GL11.glEnable(GL11.GL_DEPTH_TEST);


		if (page != 15) {
			ClientUtils.drawSizedString("§fAchetez le §eVigoriaPass §fafin d'obtenir la totalité des §6récompenses §fdu §6passe de combat §f!", this.getSplitWidth() - 165, this.getSplitHeight() + 92, true, TextSize.SMALL.getSize());
			ClientUtils.drawSizedString(EnumChatFormatting.GOLD + Integer.toString(palier), this.getSplitWidth() - 86, this.getSplitHeight() - 48, true, TextSize.DEMI_SMALL.getSize());
			ClientUtils.drawSizedString(EnumChatFormatting.GOLD + Integer.toString(palier + 1), this.getSplitWidth() - 82 + 35, this.getSplitHeight() - 48, true, TextSize.DEMI_SMALL.getSize());
			ClientUtils.drawSizedString(EnumChatFormatting.GOLD + Integer.toString(palier + 2), this.getSplitWidth() - 83 + 75, this.getSplitHeight() - 48, true, TextSize.DEMI_SMALL.getSize());
			ClientUtils.drawSizedString(EnumChatFormatting.GOLD + Integer.toString(palier + 3), this.getSplitWidth() - 82 + 114, this.getSplitHeight() - 48, true, TextSize.DEMI_SMALL.getSize());
			ClientUtils.drawSizedString(EnumChatFormatting.GOLD + Integer.toString(palier + 4), this.getSplitWidth() - 86 + 158, this.getSplitHeight() - 48, true, TextSize.DEMI_SMALL.getSize());
			ClientUtils.drawSizedString(EnumChatFormatting.GOLD + Integer.toString(palier + 5), this.getSplitWidth() - 86 + 197, this.getSplitHeight() - 48, true, TextSize.DEMI_SMALL.getSize());
			ClientUtils.drawSizedString(EnumChatFormatting.GOLD + Integer.toString(palier + 6), this.getSplitWidth() - 86 + 238, this.getSplitHeight() - 48, true, TextSize.DEMI_SMALL.getSize());
		} else if (page == 15) {
			ClientUtils.drawSizedString("§fAchetez le §eVigoriaPass §fafin d'obtenir la totalité des §6récompenses §fdu §6passe de combat §f!", this.getSplitWidth() - 165, this.getSplitHeight() + 96, true, TextSize.SMALL.getSize());
			ClientUtils.drawSizedString(EnumChatFormatting.GOLD + Integer.toString(palier), this.getSplitWidth() - 74, this.getSplitHeight() - 49, true, TextSize.DEMI_SMALL.getSize());
			ClientUtils.drawSizedString(EnumChatFormatting.YELLOW + Integer.toString(palier + 1), this.getSplitWidth() - 83 + 140, this.getSplitHeight() - 49, true, TextSize.DEMI_SMALL.getSize());
		}


		int paliersResult = Integer.parseInt(this.playerPalier);

		if (paliersResult <= 9) {
			ClientUtils.drawSizedString("§b" + paliersResult, this.getSplitWidth() - 143, this.getSplitHeight() - 80, true, TextSize.EXTRA_LARGE.getSize());
		} else if (paliersResult <= 50) {
			ClientUtils.drawSizedString("§3" + paliersResult, this.getSplitWidth() - 150, this.getSplitHeight() - 80, true, TextSize.EXTRA_LARGE.getSize());
		} else if (paliersResult <= 99) {
			ClientUtils.drawSizedString("§6" + paliersResult, this.getSplitWidth() - 150, this.getSplitHeight() - 80, true, TextSize.EXTRA_LARGE.getSize());
		} else {
			ClientUtils.drawSizedString("§c" + paliersResult, this.getSplitWidth() - 155, this.getSplitHeight() - 80, true, TextSize.EXTRA_LARGE.getSize());
		}

		super.drawScreen(p_73863_1_, p_73863_2_, p_73863_3_);

	}

}
