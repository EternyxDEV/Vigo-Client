package fr.vigoria.client.rankings;

import lombok.Getter;

@Getter
public enum RankingPacketAction {

    OPEN("&cAucun"),
    OPEN_FIGHTER("&aPvp"),
    OPEN_FARMER("&aFarm");

    private final String name;

    RankingPacketAction(String name) {
        this.name = name;
    }

}
