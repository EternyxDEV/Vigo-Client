package fr.vigoria.client.auths;

import fr.vigoria.client.guis.elements.ElementTextBox;
import fr.vigoria.client.guis.elements.actions.Action;
import fr.vigoria.client.guis.elements.actions.ActionDisconnect;
import fr.vigoria.client.guis.elements.buttons.ElementTexturedButton;
import fr.vigoria.client.guis.screens.IGuiScreen;
import fr.vigoria.client.guis.screens.Unsized;
import fr.vigoria.client.resources.Resource;
import fr.vigoria.client.utils.Utils;
import net.minecraft.client.gui.GuiTextField;

import java.util.List;

public class GuiAuth extends IGuiScreen implements Unsized {

	private final String title;
	private ElementTextBox password, confirmPassword;
	private ElementTexturedButton connect;

	public GuiAuth(String title) {
		this.title = title;
	}
	
	@Override
	public void initInterface() {
		this.setCanClose(false);
		
		ElementTexturedButton close = new ElementTexturedButton(new ActionDisconnect(), Resource.BUTTON_CLOSE, this.getSplitWidth() + 85, this.getSplitHeight() - 80, 18, 18);
		this.addElement("close", close);
				
		boolean hidden = this.title.equalsIgnoreCase("Connexion");

		this.password = new ElementTextBox("", 30, hidden, this.getSplitWidth() - 42, this.getSplitHeight() - 4, 78, 18, null);
		this.password.setHideContent(hidden);
		this.password.getTextField().setFocused(true);
		this.addElement(this.password);

		Resource resource = Resource.BUTTON_LOGIN;
		Resource hoverResource = Resource.BUTTON_LOGIN_HOVER;
		if(!hidden) {
			this.confirmPassword = new ElementTextBox("", 30, false, this.getSplitWidth() - 42, this.getSplitHeight() + 20, 78, 18, null);
			this.addElement(this.confirmPassword);
			resource = Resource.BUTTON_REGISTER;
			hoverResource = Resource.BUTTON_REGISTER_HOVER;
		}

		this.connect = new ElementTexturedButton(new ActionAuthProcessLogin(this.title, this.password, this.confirmPassword), resource, this.getSplitWidth() - 40, this.getSplitHeight() + 38, 80, 25);
		this.connect.setHoverResource(hoverResource);
		this.addElement(this.connect);

	}

	@Override
	public void updateInterface() {
		if (this.connect != null) {
			if (this.password != null) {
				GuiTextField field = password.getTextField();
				if (field != null) {
					String text = field.getText();
					if(this.title.equalsIgnoreCase("Connexion")) {
						if (Utils.isEmpty(text)) {
							connect.setActive(false);
						} else {
							connect.setActive(true);
						}
					} else {
						if(this.confirmPassword != null) {
							GuiTextField fieldConfirm = this.confirmPassword.getTextField();
							if(fieldConfirm != null) {
								String textConfirm = fieldConfirm.getText();
								if (Utils.isEmpty(text) || Utils.isEmpty(textConfirm)) {
									connect.setActive(false);
								} else {
									connect.setActive(true);
								}
							}
						}
					}
				}
			}
		}
	}

	protected void keyTyped(char typedChar, int keyCode) {
		super.keyTyped(typedChar, keyCode);
        if(keyCode == 28 && this.connect.isActive()) {
        	Action action = new ActionAuthProcessLogin(this.title, this.password, this.confirmPassword);
        	action.execute();
        }
    }
	
	@Override
	public void displayObjects() {
		this.displayDefaultBackground();
		Resource backgroundResource = this.title.equalsIgnoreCase("Connexion") ? Resource.BACKGROUND_LOGIN : Resource.BACKGROUND_REGISTER;
		Utils.displayIcon(backgroundResource, this.getSplitWidth() - 170, this.getSplitHeight() - 163, 340, 326);

		String informationsValue = "Ne divulguez jamais votre mot de passe à qui que ce soit";
		List<String> lines = Utils.truncateText(informationsValue, 33);
		for(int count = 0; count < lines.size(); count++) {
			String line = "&7&l" + lines.get(count);
			int heightModifier = this.getSplitHeight() + 80 + (count * 10);
			Utils.displayString(line, this.getSplitWidth() + 4 - (Utils.getStringWidth(line) / 2), heightModifier);
		}
	}
}
