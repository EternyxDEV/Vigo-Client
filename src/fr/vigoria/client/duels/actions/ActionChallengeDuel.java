package fr.vigoria.client.duels.actions;

import fr.vigoria.client.duels.DuelManager;
import fr.vigoria.client.duels.DuelMatch;
import fr.vigoria.client.duels.GuiDuels;
import fr.vigoria.client.guis.elements.actions.Action;
import fr.vigoria.client.utils.Utils;

/**
 * @Author DreaMzy
 * @create 18/08/2022
 */
public class ActionChallengeDuel implements Action {

    private final GuiDuels current;

    public ActionChallengeDuel(GuiDuels current) {
        this.current = current;
    }

    @Override
    public void execute() {
        DuelMatch selectedMatch = this.current.getCurrent();
        if(selectedMatch != null) {
            DuelManager.getInstance().sendChallengeDuelPacket(selectedMatch);
            Utils.closeCurrentScreen();
        }
    }
}
