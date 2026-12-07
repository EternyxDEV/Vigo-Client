package fr.vigoria.client.casino.types.jackpot.guis.actions;

import fr.vigoria.client.casino.types.jackpot.JackpotManager;
import fr.vigoria.client.guis.elements.actions.Action;
import fr.vigoria.client.utils.Utils;

/**
 * @Author DreaMzy
 * @create 09/09/2023
 */
public class ActionUpdateBet implements Action {

    private final double newBet;

    public ActionUpdateBet(double newBet) {
        this.newBet = newBet;
    }

    @Override
    public void execute() {
        JackpotManager.getInstance().sendUpdateBetPacket(this.newBet);
        Utils.closeCurrentScreen();
    }
}
