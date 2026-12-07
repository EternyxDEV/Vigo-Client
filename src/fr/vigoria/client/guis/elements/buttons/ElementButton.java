package fr.vigoria.client.guis.elements.buttons;

import java.util.Arrays;
import java.util.List;

import fr.vigoria.client.guis.elements.Element;
import fr.vigoria.client.guis.elements.ElementBlock;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL12;

import com.google.common.collect.Lists;

import fr.vigoria.client.guis.elements.actions.Action;
import fr.vigoria.client.utils.Colors;
import fr.vigoria.client.utils.Utils;
import lombok.Getter;
import lombok.Setter;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.item.ItemStack;

@Getter @Setter
public class ElementButton extends Element {

	private Action action, otherAction;
	private String title;
	private Colors color, secondColor; 
	private List<String> lines;
	private @Setter boolean cancel;
	private @Setter boolean side;
		
	public ElementButton(Action action, String title, int posX, int posY, int width, int height, Colors color) {
		super(posX, posY, width, height);
		this.action = action;
		this.title = title;
		this.color = color;
		this.secondColor = Colors.GRAY;
		this.lines = Lists.newArrayList();
		this.side = true;
	}

	public void integrateItemDescription(ItemStack item) {
		List descriptionLines = item.getTooltip(Utils.minecraft.thePlayer, Utils.minecraft.gameSettings.advancedItemTooltips);
		for(int count = 0; count < descriptionLines.size(); count++) {
			String descriptionLine = (String) descriptionLines.get(count);
			String finalLine = "&7" + descriptionLine;
			if (count == 0) {
				finalLine = item.getRarity().rarityColor + descriptionLine;
			}
			this.lines.add(Utils.color(finalLine));
		}
	}
	
	public void addLines(String... lines) {
		for(String line : lines) {
			this.lines.add(Utils.color(line));
		}
	}

	public void setLines(String... lines) {
		this.lines.clear();
		this.addLines(lines);
	}

	public void addLines(List<String> lines) {
		for(String line : lines) {
			this.lines.add(Utils.color(line));
		}
	}

	public void setLines(List<String> lines) {
		this.lines.clear();
		this.addLines(lines);
	}

	
	@Override
	public void display() {
		Colors buttonColor = !this.isActive() ? this.color : (this.isHovered() ? this.color : this.secondColor);	
		ElementBlock background = new ElementBlock(this.getPosX(), this.getPosY(), this.getWidth(), this.getHeight(), buttonColor, 1.0F);
		background.display();		
		this.modifiers();
		this.displayHoverLines();
	}
	
	public void modifiers() {
		Utils.displayString(this.title, this.getPosX() + 1 + (this.getWidth() - Utils.getStringWidth(Utils.color(this.title))) / 2, this.getPosY() + (this.getHeight() - 8) / 2);
	}

	public void displayHoverLines() {
		if(!this.lines.isEmpty() && !this.cancel) {
			if(this.isHovered()) {
				int height = this.lines.size() * 10;
				if(this.side) {
					Utils.minecraft.currentScreen.func_146283_a(this.lines, this.getPosX() - 10 - Utils.getListWidth(this.lines), this.getPosY() + 35 - height);
				} else {
					Utils.minecraft.currentScreen.func_146283_a(this.lines, this.getPosX()  + 25, this.getPosY() + 20);
				}
				GL11.glDisable(GL12.GL_RESCALE_NORMAL);
				RenderHelper.disableStandardItemLighting();
				GL11.glDisable(GL11.GL_LIGHTING);
				GL11.glDisable(GL11.GL_DEPTH_TEST);
			}
		}
	}
}