package fr.vigoria.client.casino.types.dogfight;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @Author DreaMzy
 * @create 06/09/2023
 */
@Getter @AllArgsConstructor
public class DogFightBet {
    private double betLimit;
    private double money;
    private double firstDogMoney;
    private double secondDogMoney;
    private boolean launched;

    public boolean isDefined() {
        return this.firstDogMoney > 0.0D || this.secondDogMoney > 0.0D;
    }
}
