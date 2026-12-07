package fr.vigoria.client.cosmetics.gui;

import java.awt.Color;
import java.util.Arrays;

import org.lwjgl.input.Keyboard;

import fr.vigoria.client.battlepass.utils.ClientUtils;
import fr.vigoria.client.configs.Config;
import fr.vigoria.client.configs.ConfigManager;
import fr.vigoria.client.cosmetics.cosmetics.CosmeticType;
import fr.vigoria.client.elements.EmoticonButton;
import fr.vigoria.client.guis.old.added.HScreen;
import fr.vigoria.client.guis.elements.texts.TextSize;
import fr.vigoria.client.utils.Colors;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.entity.player.EntityPlayer;

public class GuiEmoticonsWheel extends HScreen {

	private Config config;

	private String firstEmote, secondEmote, thirdEmote, fourthEmote;

	public GuiEmoticonsWheel() {
		this.config = ConfigManager.getInstance().getConfig();

		this.firstEmote = validEmote(this.config.getFirstEmote());
		this.secondEmote = validEmote(this.config.getSecondEmote());
		this.thirdEmote = validEmote(this.config.getThirdEmote());
		this.fourthEmote = validEmote(this.config.getFourthEmote());
	}

	private static String validEmote(String name) {
		CosmeticType type = CosmeticType.getCosmeticByName(name);
		return type != null && type.getModel() == fr.vigoria.client.cosmetics.cosmetics.CosmeticModel.EMOTE ? name : "default";
	}

	public void updateScreen() {		
		super.updateScreen();
	}

	public void initGui() {
		this.buttonList.add(new EmoticonButton(1, this.getSplitWidth(), this.getSplitHeight() - 80, 80, 80, new Color(27, 26, 26, 185).getRGB(), 1, Arrays.asList(new String[] {"§eEmote §6" + CosmeticType.getCosmeticByName(secondEmote).getCasierName() + " §f(" + CosmeticType.getCosmeticByName(secondEmote).getRarety().getRaretyName() + ")", "", "§7§oSneak + click pour modifier l'emote."})));
		this.buttonList.add(new EmoticonButton(0, this.getSplitWidth() - 80, this.getSplitHeight() - 80, 80, 80, new Color(27, 26, 26, 185).getRGB(), 0, Arrays.asList(new String[] {"§eEmote §6" + CosmeticType.getCosmeticByName(firstEmote).getCasierName() + " §f(" + CosmeticType.getCosmeticByName(firstEmote).getRarety().getRaretyName() + ")", "", "§7§oSneak + click pour modifier l'emote."})));
		this.buttonList.add(new EmoticonButton(3, this.getSplitWidth(), this.getSplitHeight(), 80, 80, new Color(27, 26, 26, 185).getRGB(), 3, Arrays.asList(new String[] {"§eEmote §6" + CosmeticType.getCosmeticByName(fourthEmote).getCasierName() + " §f(" + CosmeticType.getCosmeticByName(fourthEmote).getRarety().getRaretyName() + ")", "", "§7§oSneak + click pour modifier l'emote."})));
		this.buttonList.add(new EmoticonButton(2, this.getSplitWidth() - 80, this.getSplitHeight(), 80, 80, new Color(27, 26, 26, 185).getRGB(), 2, Arrays.asList(new String[] {"§eEmote §6" + CosmeticType.getCosmeticByName(thirdEmote).getCasierName() + " §f(" + CosmeticType.getCosmeticByName(thirdEmote).getRarety().getRaretyName() + ")", "", "§7§oSneak + click pour modifier l'emote."})));
		super.initGui();
	}

	protected void actionPerformed(GuiButton button) {
		EntityPlayer player = this.mc.thePlayer;

		boolean needEdit = Keyboard.isKeyDown(this.mc.gameSettings.keyBindSneak.getKeyCode());
		if(needEdit && button instanceof EmoticonButton) {
			this.mc.displayGuiScreen(new GuiEditEmoticon(button.id));
			return;
		}

		double dist = Math.abs(player.motionX + player.motionZ);
		switch (button.id) {
		case 0:
			if (player.onGround && dist < 0.05) this.mc.thePlayer.sendChatMessage("/emote active " + this.firstEmote);
			break;
		case 1:
			if (player.onGround && dist < 0.05) this.mc.thePlayer.sendChatMessage("/emote active " + this.secondEmote);
			break;
		case 2:
			if (player.onGround && dist < 0.05) this.mc.thePlayer.sendChatMessage("/emote active " + this.thirdEmote);
			break;
		case 3:
			if (player.onGround && dist < 0.05) this.mc.thePlayer.sendChatMessage("/emote active " + this.fourthEmote);
			break;
		default:
			break;
		}
		//this.mc.displayGuiScreen((GuiScreen)null);
		//this.mc.setIngameFocus();
	}

	public void drawScreen(int p_73863_1_, int p_73863_2_, float p_73863_3_) {
		// DRAW ROUNDED BACK (OLD)
		//RoundedRect.drawQuartersCircle(this.getSplitWidth() - 80, this.getSplitHeight() - 80, this.getSplitWidth() + 80, this.getSplitHeight() + 80, 80, new Color(27, 26, 26, 185).getRGB());
		//RoundedRect.drawCircle(this.getSplitWidth() - 80, this.getSplitHeight() - 80, 80, new Color(27, 26, 26, 185).getRGB());
		//RoundedRect.drawBorderedCircle(this.getSplitWidth(), this.getSplitHeight(), 80, new Color(27, 26, 26, 185).getRGB(), 3, Colors.BLACK.getDarkValue());

		ClientUtils.drawCenteredSizedString("§cSNEAK + CLICK sur un bouton pour modifier l'emote contenu dedans.", this.getSplitWidth(), this.getSplitHeight() - 100, true, TextSize.DEMI_DEFAULT.getSize());

		// RESOURCES
		ClientUtils.setGlColor(Colors.WHITE.getLightValue(), 150);
		GuiScreen.drawIcon(CosmeticType.getCosmeticByName(this.firstEmote).getResource(), this.getSplitWidth() - 65, this.getSplitHeight() - 65, 60, 60);
		GuiScreen.drawIcon(CosmeticType.getCosmeticByName(this.secondEmote).getResource(), this.getSplitWidth(), this.getSplitHeight() - 65, 60, 60);
		GuiScreen.drawIcon(CosmeticType.getCosmeticByName(this.thirdEmote).getResource(), this.getSplitWidth() - 65, this.getSplitHeight(), 60, 60);
		GuiScreen.drawIcon(CosmeticType.getCosmeticByName(this.fourthEmote).getResource(), this.getSplitWidth(), this.getSplitHeight(), 60, 60);

		// DRAW LINES
		this.drawRect(this.getSplitWidth(), this.getSplitHeight() - 75, this.getSplitWidth() + 1, this.getSplitHeight() - 15, Colors.WHITE.getLightValue());
		this.drawRect(this.getSplitWidth(), this.getSplitHeight() + 10, this.getSplitWidth() + 1, this.getSplitHeight() + 75, Colors.WHITE.getLightValue());
		this.drawRect(this.getSplitWidth() - 75, this.getSplitHeight() - 1, this.getSplitWidth() - 15, this.getSplitHeight(), Colors.WHITE.getLightValue());
		this.drawRect(this.getSplitWidth() + 15, this.getSplitHeight() - 1, this.getSplitWidth() + 75, this.getSplitHeight(), Colors.WHITE.getLightValue());

		super.drawScreen(p_73863_1_, p_73863_2_, p_73863_3_);
	}
}
