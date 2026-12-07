package fr.vigoria.client.duels.actions;

import fr.vigoria.client.duels.DuelManager;
import fr.vigoria.client.duels.DuelMatch;
import fr.vigoria.client.duels.GuiDuels;
import fr.vigoria.client.guis.elements.actions.Action;

/**
 * @Author DreaMzy
 * @create 18/08/2022
 */
public class ActionSelectDuel implements Action {

    private final GuiDuels current;
    private final DuelMatch match;

    public ActionSelectDuel(GuiDuels current, DuelMatch match) {
        this.current = current;
        this.match = match;
    }

    @Override
    public void execute() {
        if(this.match.isOwner()) {
            //DuelManager.getInstance().sendCancelDuelPacket();
            return;
        }
        this.current.setCurrent(this.match);
    }
}
