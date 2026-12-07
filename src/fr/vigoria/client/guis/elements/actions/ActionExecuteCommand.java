package fr.vigoria.client.guis.elements.actions;

import fr.vigoria.client.utils.Utils;

public class ActionExecuteCommand implements Action {

	private final String command;
	private final boolean closeScreen;

	public ActionExecuteCommand(String command) {
		this(command, true);
	}

	public ActionExecuteCommand(String command, boolean closeScreen) {
		this.command = command;
		this.closeScreen = closeScreen;
	}
	
	@Override
	public void execute() {
		Utils.sendChatMessage(this.command);
		if(this.closeScreen) {
			Utils.closeCurrentScreen();
		}
	}
}
