package fr.vigoria.client.auths;

import fr.vigoria.client.guis.elements.ElementTextBox;
import fr.vigoria.client.guis.elements.actions.Action;
import fr.vigoria.client.utils.Utils;

public class ActionAuthProcessLogin implements Action {

	private final String title;
	private final ElementTextBox password;
	private final ElementTextBox confirmPassword;
	
	public ActionAuthProcessLogin(String title, ElementTextBox password, ElementTextBox confirmPassword) {
		this.title = title;
		this.password = password;
		this.confirmPassword = confirmPassword;
	}
	
	@Override
	public void execute() {
		String text = password.getTextField().getText();
		if(this.title.contains("Enregistrement")) {
			if(this.confirmPassword != null) {
				String confirmText = this.confirmPassword.getTextField().getText();
				Utils.sendChatMessage("/register " + text + " " + confirmText);
			}
		} else {
			Utils.sendChatMessage("/login " + text);
		}
		Utils.closeCurrentScreen();
	}
}
