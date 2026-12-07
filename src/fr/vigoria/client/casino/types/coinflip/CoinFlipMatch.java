package fr.vigoria.client.casino.types.coinflip;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.Map;

/**
 * @Author DreaMzy
 * @create 05/09/2023
 */
@Getter @AllArgsConstructor
public class CoinFlipMatch {
    private final Map<CoinFlipFace, String> participants;
    private final double money;
    private @Setter
    CoinFlipFace lastFace;
}
