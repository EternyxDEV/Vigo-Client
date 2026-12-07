package fr.vigoria.client.casino;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @Author DreaMzy
 * @create 03/09/2023
 */
@Getter @AllArgsConstructor
public class CasinoGame {
    private CasinoGameType type;
    private String displayName;
}
