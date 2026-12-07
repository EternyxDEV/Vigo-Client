package fr.vigoria.client.guis.elements;

import lombok.Getter;
import lombok.Setter;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiTextField;

@Getter
public class ElementTextBox extends Element {

	private final int width;
	private final int height;
	private final GuiTextField textField;
	private @Setter TextUpdate onTextUpdate;
	private final String defaultText;
	private @Setter boolean hideContent, digitOnly;

	public ElementTextBox(String defaultText, int posX, int posY, int width, int height, TextUpdate onTextUpdate) {
		this(defaultText, 120, false, posX, posY, width, height, onTextUpdate);
	}

	public ElementTextBox(String defaultText, int maxChar, boolean hideContent, int posX, int posY, int width, int height, TextUpdate onTextUpdate) {
		super(posX, posY, width, height);

		this.defaultText = defaultText;
		this.width = width;
		this.height = height;
		this.textField = new GuiTextField(Minecraft.getMinecraft().fontRenderer, posX, posY, width, height, hideContent, defaultText);
		this.setDefaultText();
		this.textField.func_146203_f(maxChar);
		this.onTextUpdate = onTextUpdate;
	}

	public void setDefaultText() {
		this.textField.setText(defaultText);
		this.textField.setFocused(false);
		this.textField.func_146185_a(false);
	}

	@Override
	public void display() {
		this.textField.drawTextBox();
	}

	public static abstract class TextUpdate {
		public abstract void onTextUpdate(String text);
	}
}
