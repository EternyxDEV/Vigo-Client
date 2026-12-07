package fr.vigoria.client.duels.actions;

import fr.vigoria.client.duels.GuiDuels;
import fr.vigoria.client.guis.elements.actions.Action;

/**
 * @Author DreaMzy
 * @create 18/08/2022
 */
public class ActionUnselectDuel implements Action {

    private final GuiDuels current;

    public ActionUnselectDuel(GuiDuels current) {
        this.current = current;
    }

    @Override
    public void execute() {
        this.current.resetInformations();
        this.current.activeElements(true);
    }
}
