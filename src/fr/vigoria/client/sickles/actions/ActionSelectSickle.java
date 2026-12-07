package fr.vigoria.client.sickles.actions;

import fr.vigoria.client.guis.elements.actions.Action;
import fr.vigoria.client.sickles.GuiSickle;
import fr.vigoria.client.sickles.Sickle;

public class ActionSelectSickle implements Action {

	private GuiSickle current;
	private Sickle sickle; 
	
	public ActionSelectSickle(GuiSickle current, Sickle sickle) {
		this.current = current;
		this.sickle = sickle;
	}

	@Override
	public void execute() {
		this.current.setCurrent(this.sickle);
	}
}
