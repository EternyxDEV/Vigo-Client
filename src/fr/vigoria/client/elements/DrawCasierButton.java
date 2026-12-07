package fr.vigoria.client.elements;

import java.awt.Color;
import java.util.List;

import org.lwjgl.opengl.GL11;

import fr.vigoria.client.battlepass.utils.ClientUtils;
import fr.vigoria.client.cosmetics.cosmetics.CosmeticType;
import fr.vigoria.client.guis.elements.texts.TextSize;
import lombok.Getter;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;

@Getter
public class DrawCasierButton extends GuiButton {

	private String title;
	private CosmeticType cosmeticType;
	private List<String> hoveringText = null;

	public DrawCasierButton(int id, String title, CosmeticType cosmeticType, int posX, int posY, int field_146120_f, int field_146121_g, List<String> hoveringText) {
		super(id, posX, posY, field_146120_f, field_146121_g, title);
		this.title = title;
		this.cosmeticType = cosmeticType;
		this.hoveringText = hoveringText;
	}

	public DrawCasierButton(int id, String title, CosmeticType cosmeticType, int posX, int posY, int field_146120_f, int field_146121_g) {
		super(id, posX, posY, field_146120_f, field_146121_g, title);
		this.title = title;
		this.cosmeticType = cosmeticType;
	}

	@Override
	public void drawButton(final Minecraft minecraft, final int mouseX, final int mouseY) {
		final boolean isHovered = mouseX >= this.field_146128_h && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + this.field_146120_f && mouseY < this.field_146129_i + this.field_146121_g;

		//TODO Draw background
		this.drawGradientRect(this.field_146128_h, this.field_146129_i, this.field_146128_h + this.field_146120_f, this.field_146129_i + this.field_146121_g, this.cosmeticType.getRarety().getColors(), cosmeticType.getRarety().getHoveredColor());

		int size = 95;
		int xPos = - 12;
		int yPos = 0;
		int textPosY = 73;
		int textPosYOutfit = 83;
		int articleBarScale = 15;
		float textSize = TextSize.DEFAULT.getSize();
		float textSizeOutfit = 0.48F;
		
		/*if(this.cosmeticType.getOutfitType() != OutfitType.NONE) {
			textPosY = 62;
			articleBarScale = 20;
		}*/
		
		if(this.field_146120_f == 40 && this.field_146121_g == 75) {
			size = 62;
			xPos = - 9;
			yPos = 5;
			textPosY = 60;
			articleBarScale = 12;
			textSize = TextSize.EXTRA_SMALL.getSize();
			
			/*if(this.cosmeticType.getOutfitType() != OutfitType.NONE) {
				textPosY = 52;
				articleBarScale = 15;
				textPosYOutfit = 64;
				textSizeOutfit = 0.4F;
			}*/
		}

		//TODO Draw article resource
		GL11.glPushMatrix();
		GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
		GL11.glDisable(GL11.GL_DEPTH_TEST);
		GL11.glDisable(GL11.GL_ALPHA_TEST);
		GL11.glEnable(GL11.GL_BLEND);
		this.drawIcon(this.cosmeticType.getResource(), this.field_146128_h + xPos, this.field_146129_i + yPos, size, size);
		GL11.glEnable(GL11.GL_BLEND);
		GL11.glEnable(GL11.GL_ALPHA_TEST);
		GL11.glEnable(GL11.GL_DEPTH_TEST);
		GL11.glPopMatrix();
		
		//TODO Draw article bar
		this.drawRect(this.field_146128_h, this.field_146129_i + this.field_146121_g, this.field_146128_h + this.field_146120_f, this.field_146129_i + this.field_146121_g - articleBarScale, Integer.MIN_VALUE);

		//TODO Draw borders
		this.drawGradientRect(this.field_146128_h - 1, this.field_146129_i - 1, this.field_146128_h, this.field_146129_i + this.field_146121_g + 1, this.cosmeticType.getRarety().getContourColors(), this.cosmeticType.getRarety().getContourColors());
		this.drawGradientRect(this.field_146128_h + this.field_146120_f, this.field_146129_i, this.field_146128_h + this.field_146120_f + 1, this.field_146129_i + this.field_146121_g, this.cosmeticType.getRarety().getContourColors(), this.cosmeticType.getRarety().getContourColors());
		this.drawGradientRect(this.field_146128_h, this.field_146129_i - 1, this.field_146128_h + this.field_146120_f + 1, this.field_146129_i, this.cosmeticType.getRarety().getContourColors(), this.cosmeticType.getRarety().getContourColors());
		this.drawGradientRect(this.field_146128_h, this.field_146129_i + this.field_146121_g, this.field_146128_h + this.field_146120_f + 1, this.field_146129_i + this.field_146121_g + 1, this.cosmeticType.getRarety().getContourColors(), this.cosmeticType.getRarety().getContourColors());

		//TODO Draw large borders is hovered
		if (isHovered) {
			this.drawGradientRect(this.field_146128_h - 2, this.field_146129_i - 2, this.field_146128_h, this.field_146129_i + this.field_146121_g + 2, new Color(250, 180, 50).getRGB(), new Color(250, 180, 50).getRGB());
			this.drawGradientRect(this.field_146128_h + this.field_146120_f, this.field_146129_i, this.field_146128_h + this.field_146120_f + 2, this.field_146129_i + this.field_146121_g, new Color(250, 180, 50).getRGB(), new Color(250, 180, 50).getRGB());
			this.drawGradientRect(this.field_146128_h, this.field_146129_i - 2, this.field_146128_h + this.field_146120_f + 2, this.field_146129_i, new Color(250, 180, 50).getRGB(), new Color(250, 180, 50).getRGB());
			this.drawGradientRect(this.field_146128_h, this.field_146129_i + this.field_146121_g, this.field_146128_h + this.field_146120_f + 2, this.field_146129_i + this.field_146121_g + 2, new Color(250, 180, 50).getRGB(), new Color(250, 180, 50).getRGB());
		}

		//TODO Draw article name
		ClientUtils.drawCenteredSizedString("§f§l" + this.title, this.field_146128_h + this.field_146120_f / 2, this.field_146129_i + (this.field_146121_g + textPosY) / 2, true, textSize);

		//TODO Draw Outfit Series
		/*if(this.cosmeticType.getOutfitType() != OutfitType.NONE) {
			ClientUtils.drawCenteredSizedString(this.cosmeticType.getOutfitType().getColor() + "§l" + this.cosmeticType.getOutfitType().getName().toUpperCase(), this.field_146128_h + this.field_146120_f / 2, this.field_146129_i + (this.field_146121_g + textPosYOutfit) / 2, true, textSizeOutfit);
		}*/
		
		if (isHovered && this.hoveringText != null) {
			this.drawHoveringText(hoveringText, mouseX, this.field_146129_i, Minecraft.getMinecraft().fontRenderer, this.field_146128_h, mouseY);
		}
	}
}