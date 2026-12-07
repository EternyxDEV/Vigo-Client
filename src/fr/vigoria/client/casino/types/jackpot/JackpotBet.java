package fr.vigoria.client.casino.types.jackpot;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @Author DreaMzy
 * @create 08/09/2023
 */
@Getter @AllArgsConstructor
public class JackpotBet {
    private double totalBet;
    private double betLimit;
    private double money;
    private double currentBet;
    private boolean launched;
}
