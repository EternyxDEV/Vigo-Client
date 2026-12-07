package fr.vigoria.client.casino.types.dogfight.guis.actions;

import fr.vigoria.client.casino.types.dogfight.DogFightManager;
import fr.vigoria.client.guis.elements.actions.Action;
import fr.vigoria.client.utils.Utils;

/**
 * @Author DreaMzy
 * @create 06/09/2023
 */
public class ActionUpdateBet implements Action {

    private final double firstDogMoney;
    private final double secondDogMoney;

    public ActionUpdateBet(double firstDogMoney, double secondDogMoney) {
        this.firstDogMoney = firstDogMoney;
        this.secondDogMoney = secondDogMoney;
    }

    @Override
    public void execute() {
        Utils.closeCurrentScreen();
        DogFightManager.getInstance().sendUpdateBetPacket(this.firstDogMoney, this.secondDogMoney);
    }
}
