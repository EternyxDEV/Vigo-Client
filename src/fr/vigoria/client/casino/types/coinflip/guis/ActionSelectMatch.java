package fr.vigoria.client.casino.types.coinflip.guis;

import fr.vigoria.client.casino.types.coinflip.CoinFlipBet;
import fr.vigoria.client.casino.types.coinflip.CoinFlipManager;
import fr.vigoria.client.guis.elements.actions.Action;
import fr.vigoria.client.utils.Utils;

/**
 * @Author DreaMzy
 * @create 06/09/2023
 */
public class ActionSelectMatch implements Action {

    private final CoinFlipBet bet;

    public ActionSelectMatch(CoinFlipBet bet) {
        this.bet = bet;
    }

    @Override
    public void execute() {
        Utils.closeCurrentScreen();
        if(this.bet.isOwner()) {
            CoinFlipManager.getInstance().sendDeleteBetPacket();
            return;
        }
        CoinFlipManager.getInstance().sendSelectMatchPacket(this.bet);
    }
}
