package fr.vigoria.client.sickles.actions;

import fr.vigoria.client.guis.elements.actions.Action;
import fr.vigoria.client.sickles.GuiSickle;

public class ActionUnselectSickle implements Action {

	private GuiSickle current;
	
	public ActionUnselectSickle(GuiSickle current) {
		this.current = current;
	}
	
	@Override
	public void execute() {
		this.current.resetInformations();
		this.current.activeElements(true);  
	}
}
