package fr.vigoria.client.duels.actions;

import fr.vigoria.client.duels.DuelManager;
import fr.vigoria.client.duels.DuelMatch;
import fr.vigoria.client.duels.GuiShowDuel;
import fr.vigoria.client.guis.elements.actions.Action;
import fr.vigoria.client.utils.Utils;

/**
 * @Author DreaMzy
 * @create 18/08/2022
 */
public class ActionCancelDuel implements Action {

    private final GuiShowDuel current;

    public ActionCancelDuel(GuiShowDuel current) {
        this.current = current;
    }

    @Override
    public void execute() {
        DuelMatch selectedMatch = this.current.getMatch();
        if(selectedMatch != null) {
            DuelManager.getInstance().sendCancelDuelPacket(selectedMatch);
            Utils.closeCurrentScreen();
        }
    }
}
