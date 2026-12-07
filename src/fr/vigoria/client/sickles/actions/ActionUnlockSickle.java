package fr.vigoria.client.sickles.actions;

import fr.vigoria.client.guis.elements.actions.Action;
import fr.vigoria.client.sickles.GuiSickle;
import fr.vigoria.client.sickles.SickleManager;
import fr.vigoria.client.utils.Utils;

public class ActionUnlockSickle implements Action {

	private SickleManager sickleManager = SickleManager.getInstance();
	private GuiSickle current;
	
	public ActionUnlockSickle(GuiSickle current) {
		this.current = current;
	}
	
	@Override
	public void execute() {
		this.sickleManager.sendUnlockPacket(this.current.getCurrent());
		Utils.closeCurrentScreen();
	}
}
