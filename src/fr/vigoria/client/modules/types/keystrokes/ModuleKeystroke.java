package fr.vigoria.client.modules.types.keystrokes;

import fr.vigoria.client.modules.Module;
import fr.vigoria.client.utils.Colors;
import fr.vigoria.client.utils.Utils;

public class ModuleKeystroke extends Module {

	private final boolean showingMouseButtons;
	private final Key[] movementKeys = new Key[4];
	private final MouseButton[] mouseButtons = new MouseButton[2];

	public ModuleKeystroke(int posX, int posY) {
		super("Keystroke", posX, posY, 74, 50);
		this.showingMouseButtons = true;
		this.movementKeys[0] = new Key(Utils.minecraft.gameSettings.keyBindForward, 26, 2);
		this.movementKeys[1] = new Key(Utils.minecraft.gameSettings.keyBindBack, 26, 26);
		this.movementKeys[2] = new Key(Utils.minecraft.gameSettings.keyBindLeft, 2, 26);
		this.movementKeys[3] = new Key(Utils.minecraft.gameSettings.keyBindRight, 50, 26);
		this.mouseButtons[0] = new MouseButton(0, 2, 50);
		this.mouseButtons[1] = new MouseButton(1, 38, 50);
	}

	@Override
	public boolean canDisplay() {
		return this.getConfig().isEnableOtherHud() && this.getConfig().isEnableKeystrokes();
	}

	@Override
	public void display(int width, int height, boolean edit) {
		this.setHeight(this.showingMouseButtons ? 74 : 50);
		this.drawMovementKeys(this.getPosX(), this.getPosY(), Colors.ORANGE.getLightValue());
		if (this.showingMouseButtons) {
			this.drawMouseButtons(this.getPosX(), this.getPosY(),  Colors.ORANGE.getLightValue());
		}
	}

	private void drawMovementKeys(int posX, int posY, int textColor) {
		Key[] keys = this.movementKeys;
		for (int count = 0; count < keys.length; ++count) {
			Key key = keys[count];
			key.renderKey(posX, posY, textColor);
		}

	}

	private void drawMouseButtons(int posX, int posY, int textColor) {
		MouseButton[] mouses = this.mouseButtons;
		for (int count = 0; count < mouses.length; ++count) {
			MouseButton button = mouses[count];
			button.renderMouseButton(posX, posY, textColor);
		}
	}
	
	@Override
	public boolean canMove() {
		return true;
	}
	
	@Override
	public void save() {
		this.getConfig().setKeystrokePosX(this.getPosX());
		this.getConfig().setKeystrokePosY(this.getPosY());
	}
}
