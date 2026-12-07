package fr.vigoria.client.trades.guis.actions;

import fr.vigoria.client.guis.elements.actions.Action;
import fr.vigoria.client.trades.guis.GuiTrade;

public class ActionCancelEdit implements Action {

	private final GuiTrade current;
	
	public ActionCancelEdit(GuiTrade current) {
		this.current = current;
	}
	
	@Override
	public void execute() {
		this.current.activeElements(true);
		this.current.resetInformations();
	}
}
