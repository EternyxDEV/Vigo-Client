package fr.vigoria.client.cosmetics.gui;

import java.awt.Color;
import java.util.Arrays;
import java.util.List;

import com.google.common.collect.Lists;

import fr.vigoria.client.Vigoria;
import fr.vigoria.client.battlepass.utils.ClientUtils;
import fr.vigoria.client.battlepass.utils.ColorsReferency;
import fr.vigoria.client.configs.Config;
import fr.vigoria.client.configs.ConfigManager;
import fr.vigoria.client.cosmetics.cosmetics.CosmeticModel;
import fr.vigoria.client.cosmetics.cosmetics.CosmeticType;
import fr.vigoria.client.cosmetics.profile.CosmeticProfile;
import fr.vigoria.client.cosmetics.profile.CosmeticsManager;
import fr.vigoria.client.elements.DrawCasierButton;
import fr.vigoria.client.elements.HPagination;
import fr.vigoria.client.guis.elements.texts.TextSize;
import lombok.Getter;
import lombok.Setter;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;

@Getter @Setter
public class GuiEditEmoticon extends HPagination {

	private Config config;
	
	private CosmeticsManager cosmeticManager;
	private CosmeticProfile cosmeticProfile;

	private CosmeticType selectionnedType;
	private int slot;
	private List<CosmeticType> cosmetics;

	public GuiEditEmoticon(int slot) {
		this.config = ConfigManager.getInstance().getConfig();
		
		this.cosmeticManager = Vigoria.getInstance().getCosmeticsManager();
		this.cosmeticProfile = cosmeticManager.getProfileByName(mc.getSession().getUsername());
		if (this.cosmeticProfile == null) this.cosmeticProfile = new CosmeticProfile(mc.getSession().getUsername());
		this.slot = slot;

		this.cosmetics = Lists.newArrayList();
		for(CosmeticType cosmeticType : CosmeticType.values()) {
			if(cosmeticType.getModel() == CosmeticModel.EMOTE) {
				this.cosmetics.add(cosmeticType);
			}
		}
	}

	public void initGui() {
		this.buttonList.clear();

		this.initPagination(this.cosmetics, 10);

		this.buttonList.add(new GuiButton(1051, this.getSplitWidth() - 110, this.getSplitHeight() + 90, 90, 15, "Sauvegarder"));
		this.buttonList.add(new GuiButton(1052, this.getSplitWidth() - 15, this.getSplitHeight() + 90, 50, 15, "Annuler"));

		this.buttonList.add(new GuiButton(1053, this.getSplitWidth() + 75, this.getSplitHeight() + 90, 15, 15, "§c§l←"));
		this.buttonList.add(new GuiButton(1054, this.getSplitWidth() + 95, this.getSplitHeight() + 90, 15, 15, "§a§l→"));

		this.displayPage();
	}

	public void actionPerformed(GuiButton button) {
		if(button.id != 1050 && button.id != 1051 && button.id != 1052 && button.id != 1053 && button.id != 1054 && button.id != 1055 && button.id != 1056) {
			CosmeticType cosmeticType = this.cosmetics.get(button.id);
			if (!this.cosmeticProfile.isUnlocked(cosmeticType)) return;
			this.setSelectionnedType(cosmeticType);
			System.out.println(this.getSelectionnedType());
		}

		if (button.id == 1051) {
			if(this.getSelectionnedType() == null) {
				this.mc.displayGuiScreen((GuiScreen)null);
				this.mc.setIngameFocus();
				return;
			}
			
			String emoteName = String.valueOf(this.getSelectionnedType()).toLowerCase();
			switch (this.slot) {
			case 0:
				this.config.setFirstEmote(emoteName);
				break;
			case 1:
				this.config.setSecondEmote(emoteName);
				break;
			case 2:
				this.config.setThirdEmote(emoteName);
				break;
			case 3:
				this.config.setFourthEmote(emoteName);
				break;
			default:
				break;
			}
			ConfigManager.getInstance().saveOptions();
			this.mc.displayGuiScreen((GuiScreen)null);
			this.mc.setIngameFocus();
		}

		if (button.id == 1052) {
			/*this.mc.displayGuiScreen((GuiScreen)null);
			this.mc.setIngameFocus();*/
			this.mc.refreshCurrentScreen();
		}

		if(button.id == 1053) {
			int page = this.getPage();
			if (page <= 1) return;
			page -= 1;
			this.setPage(page);
			this.displayPage();
		}

		if(button.id == 1054) {
			int page = this.getPage();
			if (page == this.getMaxPages()) return;
			page += 1;
			this.setPage(page);
			this.displayPage();
		}
	}

	public void updateScreen() {
		super.updateScreen();
	}

	public void onGuiClosed() {
		super.onGuiClosed();
	}

	public void drawScreen(int mouseX, int mouseY, float partialTicks) {
		int widthModifier = getSplitWidth() - 254;

		this.drawDefaultBackground();

		//TODO Background
		drawGradientRect(this.getSplitWidth() + 150, this.getSplitHeight() + 110, this.getSplitWidth() - 150, this.getSplitHeight() - 110, Integer.MIN_VALUE, Integer.MIN_VALUE);

		// LINES
		drawRect(this.getSplitWidth() + 150, this.getSplitHeight() + 109, this.getSplitWidth() - 150, this.getSplitHeight() + 110, ColorsReferency.ORANGE.getMin());
		drawRect(this.getSplitWidth() + 150, this.getSplitHeight() - 109, this.getSplitWidth() - 150, this.getSplitHeight() - 110, ColorsReferency.ORANGE.getMin());
		drawRect(this.getSplitWidth() - 149, this.getSplitHeight() + 110, this.getSplitWidth() - 150, this.getSplitHeight() - 110, ColorsReferency.ORANGE.getMin());
		drawRect(this.getSplitWidth() + 150, this.getSplitHeight() + 110, this.getSplitWidth() + 149, this.getSplitHeight() - 110, ColorsReferency.ORANGE.getMin());

		//TODO Draw informations bar
		this.drawRect(this.getSplitWidth() - 110, this.getSplitHeight() - 90, this.getSplitWidth() + 40, this.getSplitHeight() - 75, new Color(91, 94, 94, 150).getRGB());

		int y = this.getSplitHeight() - 100;

		ClientUtils.drawSizedString("§f§lChoisi ton emote", this.getSplitWidth() - 105, this.getSplitHeight() - 85, true, TextSize.SMALL.getSize());

		/*if(!this.cosmetics.isEmpty() && this.getSelectionnedType() != null) {
			ClientUtils.drawCenteredSizedString("§eCostume séléctionné: §c§l" + this.getSelectionnedType().getName(), this.getSplitWidth() + 120, this.getSplitHeight() + 95, true, TextSize.DEMI_SMALL.getSize());
		}*/

		super.drawScreen(mouseX, mouseY, partialTicks);
	}

	public String toStringCosmeticValue(boolean value, CosmeticType type) {
		String unlocked = "§4Non débloqué";
		boolean isUnlocked = cosmeticProfile.isUnlocked(type);
		return !isUnlocked ? unlocked : value ? "§2Équipé" : "§cNon équipé";
	}

	// PAGE
	public void contentPage() {
		if(this.cosmetics == null || this.cosmetics.isEmpty() || this.cosmetics.size() <= this.getCurrentObject() || this.getCurrentObject() < 0) {
			return;
		}

		final CosmeticType cosmeticType = this.cosmetics.get(this.getCurrentObject());
		if(cosmeticType != null) {
			int widthModifier = this.getSplitWidth() - 110 + (this.getCurrentData() * 45);
			int heightModifier = this.getSplitHeight() - 70;
			if (this.getCurrentData() > 4) {
				widthModifier = this.getSplitWidth() - 200 + ((this.getCurrentData() - 3) * 45);
				heightModifier = this.getSplitHeight() + 10;
			}

			boolean isToggled = cosmeticType.name().equalsIgnoreCase(config.getFirstEmote())
				|| cosmeticType.name().equalsIgnoreCase(config.getSecondEmote())
				|| cosmeticType.name().equalsIgnoreCase(config.getThirdEmote())
				|| cosmeticType.name().equalsIgnoreCase(config.getFourthEmote());
			String[] hoveredDesc = new String[]{"§eEmote §6" + cosmeticType.getName() + " §f(" + cosmeticType.getRarety().getRaretyName() + ")", toStringCosmeticValue(isToggled, cosmeticType)};

			this.buttonList.add(new DrawCasierButton(this.getCurrentObject(), cosmeticType.getCasierName().toUpperCase(), cosmeticType, widthModifier, heightModifier, 40, 75, Arrays.asList(hoveredDesc)));
		}
	}

	public void clearOld() {
		List<GuiButton> deletedElements = Lists.newArrayList();
		List<GuiButton> buttonsList = this.buttonList;
		if(buttonsList.isEmpty()) {
			return;
		}
		for(GuiButton current : buttonsList) {
			if(current instanceof DrawCasierButton) {
				deletedElements.add(current);
			}
		}
		buttonsList.removeAll(deletedElements);
	}
}
