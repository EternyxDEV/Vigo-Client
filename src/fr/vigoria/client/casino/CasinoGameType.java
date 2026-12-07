package fr.vigoria.client.casino;

import fr.vigoria.client.resources.Resource;
import lombok.Getter;

/**
 * @Author DreaMzy
 * @create 03/09/2023
 */
@Getter
public enum CasinoGameType {

    RPS(Resource.BUTTON_CASINO_RPS, Resource.BUTTON_CASINO_RPS_HOVER, "/pfc"),
    COINFLIP(Resource.BUTTON_CASINO_COINFLIP, Resource.BUTTON_CASINO_COINFLIP_HOVER, "/cf"),
    JACKPOT(Resource.BUTTON_CASINO_JACKPOT, Resource.BUTTON_CASINO_JACKPOT_HOVER, "/jackpot"),
    DOGFIGHT(Resource.BUTTON_CASINO_DOGFIGHT, Resource.BUTTON_CASINO_DOGFIGHT_HOVER, "/dogfight"),
    ;

    private final Resource resource;
    private final Resource hoverResource;
    private final String command;

    CasinoGameType(Resource resource, Resource hoverResource, String command) {
        this.resource = resource;
        this.hoverResource = hoverResource;
        this.command = command;
    }
}
