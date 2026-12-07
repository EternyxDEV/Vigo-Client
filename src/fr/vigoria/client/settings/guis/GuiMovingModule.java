package fr.vigoria.client.settings.guis;

import java.awt.Color;
import java.util.List;

import fr.vigoria.client.configs.ConfigManager;
import fr.vigoria.client.modules.Module;
import fr.vigoria.client.modules.ModuleManager;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;

public class GuiMovingModule extends GuiScreen {
	
	private final GuiScreen lastGui;
	private int lastMouseX;
	private int lastMouseY;
	private Module currentModule;

	public GuiMovingModule(GuiScreen lastGui) {
		this.lastGui = lastGui;
	}
	
	@Override
	public void initGui() {
		this.buttonList.clear();
		this.buttonList.add(new GuiButton(0, this.width / 2 - 50, this.height - 30, 100, 20, "Retour"));
	}
	
	@Override
	protected void actionPerformed(GuiButton button) {
		if (button.id == 0) {
			this.mc.displayGuiScreen(this.lastGui);	
		}
	}
	
	@Override
	public void onGuiClosed() {
		ModuleManager.getInstance().save();
		ConfigManager.getInstance().saveOptions();
	}
	
	@Override
	public void updateScreen() {
		super.updateScreen();
	}
	
	protected void mouseReleased(int mouseX, int mouseY, int action) {
		if (this.currentModule != null) {
			this.currentModule.save();
			this.currentModule = null;
		}
	}
	
	@Override
	protected void mouseClicked(int mouseX, int mouseY, int mouseState) {
		super.mouseClicked(mouseX, mouseY, mouseState);
		if (this.currentModule != null && !this.currentModule.isHovered()) {
			this.currentModule = null;	
		}
		ModuleManager.getInstance().getModules().forEach(element -> {
			if (element.isHovered()) {
				this.currentModule = element;
				this.lastMouseX = mouseX;
				this.lastMouseY = mouseY;
			}
		});
	}
	
	protected void mouseClickMove(int mouseX, int mouseY, int lastButtonClicked, long timeSinceMouseClick) {
		super.mouseClickMove(mouseX, mouseY, lastButtonClicked, timeSinceMouseClick);

		if (this.currentModule != null) {
			if(this.currentModule.canMove()) {
				int newX = this.currentModule.getPosX() + (mouseX - this.lastMouseX);
				int newY = this.currentModule.getPosY() + (mouseY - this.lastMouseY);

				if (newX + this.currentModule.getWidth() > this.width) {
					newX = this.width - this.currentModule.getWidth();

				}
				if (newX < 0) {
					newX = 0;
				}

				if (newY + this.currentModule.getHeight() > this.height) {
					newY = this.height - this.currentModule.getHeight();
				}
				
				if (newY < 0) {
					newY = 0;
				}

				this.currentModule.setPosX(newX);
				this.currentModule.setPosY(newY);
			}
		}

		this.lastMouseX = mouseX;
		this.lastMouseY = mouseY;
	}
	
	@Override
	public void drawScreen(int x, int y, float p_73863_3_) {

        if (this.mc.theWorld == null) {
            this.drawDefaultBackground();
        }

		if (this.currentModule != null) {
			Module tmpModule = ModuleManager.getInstance().hasSameCoordinate(1, currentModule);

			if (tmpModule != null)
				this.drawHorizontalLine(this.currentModule.getPosX() - 2, tmpModule.getPosX() - 2, this.currentModule.getPosY() - 2,
						new Color(180, 40, 40).getRGB());
			tmpModule = ModuleManager.getInstance().hasSameCoordinate(2, this.currentModule);
			if (tmpModule != null)
				this.drawVerticalLine(this.currentModule.getPosX() - 2, this.currentModule.getPosY() - 2, tmpModule.getPosY() - 2,
						new Color(180, 250, 40).getRGB());
			tmpModule = ModuleManager.getInstance().hasSameCoordinate(3, this.currentModule);
			if (tmpModule != null)
				this.drawHorizontalLine(this.currentModule.getPosX() - 2, (tmpModule.getPosX() - 2) + (tmpModule.getWidth() + 2),
						this.currentModule.getPosY() - 2, new Color(180, 20, 190).getRGB());
			tmpModule = ModuleManager.getInstance().hasSameCoordinate(4, currentModule);
			if (tmpModule != null)
				this.drawVerticalLine(this.currentModule.getPosX() - 2, this.currentModule.getPosY() - 2,
						(tmpModule.getPosY() - 2) + (tmpModule.getHeight() + 2), new Color(10, 250, 250).getRGB());
		}

		List<Module> modules = ModuleManager.getInstance().getModules();
		for(Module module : modules) {
			if(!module.canMove()) {
				continue;
			}
            if (this.mc.thePlayer != null) {
                module.display(module.getPosX(), module.getPosY(), true);
            }

			int color = (this.currentModule != null && this.currentModule.equals(module) ? Color.GREEN.getRGB()
					: Color.ORANGE.getRGB());
			
			this.drawRectangle(module.getPosX() - 2, module.getPosY() - 2, module.getPosX() + module.getWidth() + 2,
					module.getPosY() + module.getHeight() + 2, color);

			int posX = module.getPosX() - 2 + (module.getWidth() + 2) / 2;

			this.drawCenteredString(this.fontRendererObj, module.getName(), posX, module.getPosY() - 12, color);
		}

		super.drawScreen(x, y, p_73863_3_);
	}
	
}
