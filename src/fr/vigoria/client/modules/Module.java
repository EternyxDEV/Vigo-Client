package fr.vigoria.client.modules;

import fr.vigoria.client.configs.Config;
import fr.vigoria.client.configs.ConfigManager;
import fr.vigoria.client.utils.Utils;
import lombok.Getter;
import lombok.Setter;
import net.minecraft.client.gui.Gui;

@Getter @Setter
public abstract class Module {

	private String name;
	private int posX, posY, width, height;
	private float scale = 1.0f; // Échelle du module (0.5 à 2.0)
	private boolean isResizing = false; // En train de redimensionner
	protected final Config config = ConfigManager.getInstance().getConfig();

	public Module(String name, int posX, int posY, int width, int height) {
		this.name = name;
		this.posX = posX;
		this.posY = posY;
		this.width = width;
		this.height = height;
	}

	public abstract boolean canDisplay();
	public abstract void display(int width, int height, boolean edit);
	public abstract void save();
	public abstract boolean canMove();

	// Vérifie si on peut redimensionner ce module
	public boolean canResize() {
		return true; // Par défaut tous les modules sont redimensionnables
	}

	public boolean isHovered() {
		return Utils.getMouseX() >= this.getPosX() && Utils.getMouseY() >= this.getPosY()
				&& Utils.getMouseX() < this.getPosX() + (this.width * scale)
				&& Utils.getMouseY() < this.getPosY() + (this.height * scale);
	}

	// Vérifie si la souris est sur la poignée de redimensionnement
	public boolean isResizeHandleHovered() {
		if (!canResize()) return false;

		int handleSize = 8;
		int handleX = this.getPosX() + (int)(this.width * scale) - handleSize;
		int handleY = this.getPosY() + (int)(this.height * scale) - handleSize;

		return Utils.getMouseX() >= handleX && Utils.getMouseY() >= handleY
				&& Utils.getMouseX() < handleX + handleSize
				&& Utils.getMouseY() < handleY + handleSize;
	}

	// Dessine la poignée de redimensionnement (à appeler dans display en mode edit)
	public void drawResizeHandle() {
		if (!canResize()) return;

		int handleSize = 8;
		int handleX = this.getPosX() + (int)(this.width * scale) - handleSize;
		int handleY = this.getPosY() + (int)(this.height * scale) - handleSize;

		// Fond de la poignée
		int color = isResizeHandleHovered() ? 0x80FFFFFF : 0x80888888;
		Gui.drawRect(handleX, handleY, handleX + handleSize, handleY + handleSize, color);

		// Petit triangle pour indiquer le redimensionnement
		Gui.drawRect(handleX + 4, handleY + 6, handleX + 8, handleY + 7, 0xFF000000);
		Gui.drawRect(handleX + 6, handleY + 4, handleX + 7, handleY + 8, 0xFF000000);
	}

	// Met à jour l'échelle en fonction du mouvement de la souris
	public void updateScale(int mouseX, int mouseY) {
		// Calcule la distance depuis le coin supérieur gauche
		float newWidth = mouseX - this.getPosX();
		float newHeight = mouseY - this.getPosY();

		// Utilise la plus grande dimension pour calculer l'échelle
		float scaleX = newWidth / this.width;
		float scaleY = newHeight / this.height;

		this.scale = Math.max(scaleX, scaleY);

		// Limite l'échelle entre 0.5x et 3.0x
		this.scale = Math.max(0.5f, Math.min(3.0f, this.scale));
	}

	// Getters pour les dimensions avec échelle
	public int getScaledWidth() {
		return (int)(this.width * scale);
	}

	public int getScaledHeight() {
		return (int)(this.height * scale);
	}
}
